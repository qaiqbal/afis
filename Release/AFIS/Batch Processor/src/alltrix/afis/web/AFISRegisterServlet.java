// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.web;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationContext;

import alltrix.afis.dao.EPFMemberDao2;
import alltrix.afis.model.AFISStatus;
import alltrix.afis.model.EPFMember2;
import alltrix.afis.query.FirstFinger;
import alltrix.afis.query.Registration;
import alltrix.afis.query.SecondFinger;
import alltrix.util.Encoder;

public class AFISRegisterServlet extends HttpServlet
{
    ApplicationContext ctx;
    static Log log;
    static Log auditLog;
    static String ok;
    static String fail;
    boolean enforceTypeStore;
    boolean showReason;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = AFISRegisterServlet.class$0) == null) {
            try {
                class$0 = (AFISRegisterServlet.class$0 = Class.forName("alltrix.afis.web.AFISProcessorServlet"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        AFISRegisterServlet.log = LogFactory.getLog(class$0);
        AFISRegisterServlet.auditLog = LogFactory.getLog("RegistrationAudit");
        AFISRegisterServlet.ok = "ok";
        AFISRegisterServlet.fail = "fail";
    }
    
    public AFISRegisterServlet() {
        this.enforceTypeStore = false;
        this.showReason = false;
    }
    
    public void init(final ServletConfig conf) throws ServletException {
        super.init(conf);
        final ServletContext sctx = conf.getServletContext();
        this.ctx = (ApplicationContext)sctx.getAttribute("interface org.springframework.web.context.WebApplicationContext.ROOT");
        AFISRegisterServlet.log.info((Object)("get application context " + this.ctx));
        final Enumeration enum1 = sctx.getAttributeNames();
        String t = conf.getInitParameter("EnforceTypeStore");
        if (t != null && t.equalsIgnoreCase("true")) {
            this.enforceTypeStore = true;
        }
        t = conf.getInitParameter("ShowReason");
        if (t != null && t.equalsIgnoreCase("true")) {
            this.showReason = true;
        }
        while (enum1.hasMoreElements()) {
            final String name = (String)enum1.nextElement();
            final Object obj = sctx.getAttribute("name");
            AFISRegisterServlet.log.info((Object)("context attribute " + name + " obj " + obj));
        }
    }
    
    public void doPost(final HttpServletRequest request, final HttpServletResponse res) throws IOException, ServletException {
        final String rv = this.generateResponse(request);
        final OutputStream out = (OutputStream)res.getOutputStream();
        res.setContentType("application/x.afis+xml");
        res.setStatus(200);
        out.write(rv.getBytes());
    }
    
    public void doGet(final HttpServletRequest request, final HttpServletResponse res) throws IOException, ServletException {
        final String rv = this.generateResponse(request);
        final OutputStream out = (OutputStream)res.getOutputStream();
        res.setContentType("application/x.afis+xml");
        res.setStatus(200);
        out.write(rv.getBytes());
    }
    
    public String generateResponse(final HttpServletRequest request) {
        String status = AFISRegisterServlet.fail;
        final EPFMemberDao2 eDao = (EPFMemberDao2)this.ctx.getBean("epfMemberDAO2");
        final ByteArrayOutputStream buff = new ByteArrayOutputStream();
        String cifno = null;
        String reason = "";
        Registration reg = null;
        try {
            AFISStatus.getINSTANCE().incLiveConnections();
            AFISStatus.getINSTANCE().incLiveRegistration();
            final JAXBContext c = JAXBContext.newInstance("alltrix.afis.query");
            if (request.getContentLength() > 0) {
                final InputStream in = (InputStream)request.getInputStream();
                final BufferedInputStream buf = new BufferedInputStream(in);
                buf.mark(0);
                final ByteArrayOutputStream bb = new ByteArrayOutputStream();
                int a = 0;
                while ((a = buf.read()) != -1) {
                    bb.write(a);
                }
                buf.reset();
                final Unmarshaller um = c.createUnmarshaller();
                um.setValidating(false);
                reg = (Registration)um.unmarshal((InputStream)buf);
                cifno = reg.getCIFNo();
                final String typeStore = reg.getTypeStore();
                AFISRegisterServlet.log.info((Object)("Registration for : CIFNO " + cifno));
                AFISRegisterServlet.auditLog.info((Object)("LiveRegRequest:" + request.getRemoteAddr() + ":" + "user:" + cifno + ":" + typeStore + ":" + this.enforceTypeStore + ":" + new String(bb.toByteArray())));
                final EPFMember2 member = new EPFMember2();
                member.setCIF_NO(cifno);
                member.setSTG_MEMNO(reg.getMemNo());
                final FirstFinger ff = (FirstFinger)reg.getFirstFinger();
                final SecondFinger sf = (SecondFinger)reg.getSecondFinger();
                final EPFMember2 existing = eDao.getEPFMember(cifno);
                try {
                    if (existing != null) {
                        if (this.enforceTypeStore) {
                            if (typeStore.equalsIgnoreCase("2")) {
                                existing.setSTG_LFTMINRaw(Encoder.decode(sf.getValue().getBytes()));
                                existing.setSTG_RGTMINRaw(Encoder.decode(ff.getValue().getBytes()));
                                existing.setRGT_INDICATOR(ff.getIndicator());
                                existing.setLFT_INDICATOR(sf.getIndicator());
                                existing.setDATA_CHANNEL("C");
                                eDao.saveEPFMemebr(existing);
                                status = AFISRegisterServlet.ok;
                            }
                            else if (typeStore.equalsIgnoreCase("1")) {
                                if (existing.getSTG_LFTMINRaw().length > 0 || existing.getSTG_LFTMINRaw().length > 0) {
                                    status = AFISRegisterServlet.fail;
                                    reason = "replace existing minutiae denied";
                                }
                                else {
                                    existing.setSTG_LFTMINRaw(Encoder.decode(sf.getValue().getBytes()));
                                    existing.setSTG_RGTMINRaw(Encoder.decode(ff.getValue().getBytes()));
                                    existing.setRGT_INDICATOR(ff.getIndicator());
                                    existing.setLFT_INDICATOR(sf.getIndicator());
                                    existing.setDATA_CHANNEL("C");
                                    eDao.saveEPFMemebr(existing);
                                }
                            }
                            else {
                                status = AFISRegisterServlet.fail;
                                reason = "TypeStore value [" + typeStore + "] unrecognized";
                            }
                        }
                        else {
                            existing.setSTG_LFTMINRaw(Encoder.decode(sf.getValue().getBytes()));
                            existing.setSTG_RGTMINRaw(Encoder.decode(ff.getValue().getBytes()));
                            existing.setRGT_INDICATOR(ff.getIndicator());
                            existing.setLFT_INDICATOR(sf.getIndicator());
                            existing.setDATA_CHANNEL("C");
                            eDao.saveEPFMemebr(existing);
                            status = AFISRegisterServlet.ok;
                        }
                    }
                    else {
                        member.setSTG_LFTMINRaw(Encoder.decode(sf.getValue().getBytes()));
                        member.setSTG_RGTMINRaw(Encoder.decode(ff.getValue().getBytes()));
                        member.setRGT_INDICATOR(ff.getIndicator());
                        member.setLFT_INDICATOR(sf.getIndicator());
                        member.setDATA_CHANNEL("C");
                        eDao.saveEPFMemebr(member);
                        status = AFISRegisterServlet.ok;
                    }
                    if (status.equalsIgnoreCase(AFISRegisterServlet.ok)) {
                        AFISRegisterServlet.auditLog.info((Object)("LiveRegResponse:" + request.getRemoteAddr() + ":" + "user:" + cifno + ":Success"));
                        AFISStatus.getINSTANCE().incrementLiveRegSuccess();
                    }
                    AFISStatus.getINSTANCE().decLiveConnections();
                }
                catch (Exception e) {
                    AFISRegisterServlet.log.error((Object)"Error", (Throwable)e);
                    if (status.equalsIgnoreCase(AFISRegisterServlet.fail)) {
                        AFISRegisterServlet.auditLog.info((Object)("LiveRegResponse:" + request.getRemoteAddr() + ":" + "user:" + cifno + ":Failed"));
                        AFISStatus.getINSTANCE().incrementLiveRegFail();
                    }
                    reason = "System error";
                    AFISStatus.getINSTANCE().decLiveConnections();
                }
            }
        }
        catch (Exception e2) {
            AFISRegisterServlet.log.error((Object)"Error", (Throwable)e2);
            AFISStatus.getINSTANCE().decLiveConnections();
        }
        if (this.showReason) {
            return String.valueOf(status) + "\n" + reason;
        }
        return status;
    }
}
