// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.web;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Enumeration;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationContext;

import alltrix.afis.dao.EPFMemberDao2;
import alltrix.afis.model.AFISStatus;
import alltrix.afis.model.EPFMember2;
import alltrix.afis.query.AFISQuery;
import alltrix.afis.query.LftMinutiae;
import alltrix.afis.query.ObjectFactory;
import alltrix.afis.query.RequestType;
import alltrix.afis.query.Response;
import alltrix.afis.query.RgtMinutiae;
import alltrix.util.Encoder;

public class AFISProcessorServlet extends HttpServlet
{
    String left;
    String right;
    ApplicationContext ctx;
    static Log log;
    static SimpleDateFormat sdf;
    static Log auditLog;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = AFISProcessorServlet.class$0) == null) {
            try {
                class$0 = (AFISProcessorServlet.class$0 = Class.forName("alltrix.afis.web.AFISProcessorServlet"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        AFISProcessorServlet.log = LogFactory.getLog(class$0);
        AFISProcessorServlet.sdf = new SimpleDateFormat("ddMMyyyy");
        AFISProcessorServlet.auditLog = LogFactory.getLog("FetchAudit");
    }
    
    public void init(final ServletConfig conf) throws ServletException {
        super.init(conf);
        final ServletContext sctx = conf.getServletContext();
        this.ctx = (ApplicationContext)sctx.getAttribute("interface org.springframework.web.context.WebApplicationContext.ROOT");
        AFISProcessorServlet.log.info((Object)("get application context " + this.ctx));
        final Enumeration enum1 = sctx.getAttributeNames();
        while (enum1.hasMoreElements()) {
            final String name = (String)enum1.nextElement();
            final Object obj = sctx.getAttribute("name");
            AFISProcessorServlet.log.info((Object)("context attribute " + name + " obj " + obj));
        }
    }
    
    public void doPost(final HttpServletRequest request, final HttpServletResponse res) throws IOException, ServletException {
        final String rv = this.generateResponse(request);
        final OutputStream out = (OutputStream)res.getOutputStream();
        res.setContentType("application/x.afis+xml");
        out.write(rv.getBytes());
    }
    
    public void doGet(final HttpServletRequest request, final HttpServletResponse res) throws IOException, ServletException {
        final String rv = this.generateResponse(request);
        final OutputStream out = (OutputStream)res.getOutputStream();
        res.setContentType("application/x.afis+xml");
        out.write(rv.getBytes());
    }
    
    public String generateResponse(final HttpServletRequest request) {
        final EPFMemberDao2 eDao = (EPFMemberDao2)this.ctx.getBean("epfMemberDAO2");
        final ByteArrayOutputStream buff = new ByteArrayOutputStream();
        String cifno = request.getParameter("cifno");
        final String memNo = null;
        String txId = null;
        AFISProcessorServlet.log.info((Object)("Request for : CIFNO " + cifno));
        AFISQuery s = null;
        try {
            AFISStatus.getINSTANCE().incLiveConnections();
            final JAXBContext c = JAXBContext.newInstance("alltrix.afis.query");
            AFISProcessorServlet.log.info((Object)("method = " + request.getMethod()));
            if (cifno == null && request.getMethod().equalsIgnoreCase("POST")) {
                final InputStream in = (InputStream)request.getInputStream();
                final BufferedInputStream buf = new BufferedInputStream(in);
                final Unmarshaller um = c.createUnmarshaller();
                um.setValidating(false);
                s = (AFISQuery)um.unmarshal((InputStream)buf);
                final RequestType r = s.getRequest();
                cifno = r.getCIFNO();
                txId = s.getTransid();
            }
            AFISProcessorServlet.auditLog.info((Object)("FetchRequest:" + request.getRemoteAddr() + ":" + "user:" + cifno + ":" + txId));
            AFISStatus.getINSTANCE().incQueryRequests();
            AFISProcessorServlet.log.info((Object)("Retrieve cif number info " + cifno + " transid " + txId));
            if (cifno != null) {
                final EPFMember2 rm = eDao.getEPFMember(cifno);
                if (rm != null) {
                    final byte[] left = rm.getSTG_LFTMINRaw();
                    final byte[] right = rm.getSTG_RGTMINRaw();
                    final ObjectFactory of = new ObjectFactory();
                    final AFISQuery afs = of.createAFISQuery();
                    if (s == null) {
                        afs.setTransid("0000");
                    }
                    else {
                        afs.setTransid(txId);
                    }
                    final Response response = of.createResponse();
                    response.setStatus("OK");
                    response.setIC(rm.getSTG_MEMNO());
                    response.setCIFNO(cifno);
                    if (rm.getDT_VERIFY() != null) {
                        AFISProcessorServlet.log.info((Object)("DT verify " + AFISProcessorServlet.sdf.format(rm.getDT_VERIFY()) + " v channle " + rm.getVERIFY_CHANNEL()));
                        response.setDTVerify(AFISProcessorServlet.sdf.format(rm.getDT_VERIFY()));
                        response.setVerifyChannel(rm.getVERIFY_CHANNEL());
                    }
                    else {
                        response.setDTVerify("none");
                    }
                    final LftMinutiae lft = of.createLftMinutiae();
                    lft.setEncoding("base64");
                    lft.setValue(new String(Encoder.encode(left)));
                    lft.setIndicator(rm.getLFT_INDICATOR());
                    response.setLftMinutiae(lft);
                    final RgtMinutiae rgt = of.createRgtMinutiae();
                    rgt.setEncoding("base64");
                    rgt.setIndicator(rm.getRGT_INDICATOR());
                    rgt.setValue(new String(Encoder.encode(right)));
                    response.setRgtMinutiae(rgt);
                    afs.setResponse(response);
                    final Marshaller marshaller = c.createMarshaller();
                    marshaller.setProperty("jaxb.formatted.output", (Object)new Boolean(true));
                    marshaller.marshal((Object)afs, (OutputStream)buff);
                    AFISStatus.getINSTANCE().incrementQueryRequestSuccess();
                }
                else {
                    final ObjectFactory of2 = new ObjectFactory();
                    final AFISQuery afs2 = of2.createAFISQuery();
                    if (s == null) {
                        afs2.setTransid("0000");
                    }
                    else {
                        afs2.setTransid(txId);
                    }
                    final Response response2 = of2.createResponse();
                    response2.setStatus("ERROR_NOT_FOUND");
                    response2.setIC("none");
                    response2.setCIFNO(cifno);
                    afs2.setResponse(response2);
                    final Marshaller marshaller2 = c.createMarshaller();
                    marshaller2.setProperty("jaxb.formatted.output", (Object)new Boolean(true));
                    marshaller2.marshal((Object)afs2, (OutputStream)buff);
                    AFISStatus.getINSTANCE().incrementQueryRequestFail();
                }
            }
            else {
                final ObjectFactory of3 = new ObjectFactory();
                final AFISQuery afs3 = of3.createAFISQuery();
                if (s == null) {
                    afs3.setTransid("0000");
                }
                else {
                    afs3.setTransid(txId);
                }
                final Response response3 = of3.createResponse();
                response3.setStatus("CIFNO_ERROR");
                response3.setIC("none");
                response3.setCIFNO("NONE");
                afs3.setResponse(response3);
                final Marshaller marshaller3 = c.createMarshaller();
                marshaller3.setProperty("jaxb.formatted.output", (Object)new Boolean(true));
                marshaller3.marshal((Object)afs3, (OutputStream)buff);
                AFISStatus.getINSTANCE().incrementQueryRequestFail();
            }
            AFISStatus.getINSTANCE().decLiveConnections();
        }
        catch (Exception e) {
            AFISProcessorServlet.log.error((Object)"Error", (Throwable)e);
            AFISStatus.getINSTANCE().decLiveConnections();
        }
        AFISProcessorServlet.auditLog.info((Object)("FetchResponse:" + request.getRemoteAddr() + ":" + "user:" + cifno + ":" + txId + ":" + new String(buff.toByteArray())));
        return new String(buff.toByteArray());
    }
}
