// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.web;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import alltrix.afis.query.AFISQuery;
import alltrix.afis.query.LftMinutiae;
import alltrix.afis.query.ObjectFactory;
import alltrix.afis.query.Response;
import alltrix.afis.query.RgtMinutiae;
import alltrix.util.Encoder;

public class RequestProcessorServlet extends HttpServlet
{
    String left;
    String right;
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = RequestProcessorServlet.class$0) == null) {
            try {
                class$0 = (RequestProcessorServlet.class$0 = Class.forName("alltrix.afis.web.RequestProcessorServlet"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        RequestProcessorServlet.log = LogFactory.getLog(class$0);
    }
    
    public void init(final ServletConfig conf) throws ServletException {
        super.init(conf);
        this.right = conf.getInitParameter("RightFileLocation");
        this.left = conf.getInitParameter("LeftFileLocation");
    }
    
    public void doPost(final HttpServletRequest request, final HttpServletResponse res) throws IOException, ServletException {
        final String rv = this.generateResponse();
        final OutputStream out = (OutputStream)res.getOutputStream();
        res.setContentType("application/x.afis+xml");
        out.write(rv.getBytes());
    }
    
    public void doGet(final HttpServletRequest request, final HttpServletResponse res) throws IOException, ServletException {
        final String rv = this.generateResponse();
        final OutputStream out = (OutputStream)res.getOutputStream();
        res.setContentType("application/x.afis+xml");
        out.write(rv.getBytes());
    }
    
    public String generateResponse() {
        final ByteArrayOutputStream buff = new ByteArrayOutputStream();
        byte[] leftFileContents = null;
        byte[] rightFileContents = null;
        try {
            final File lFile = new File(this.left);
            if (lFile.exists()) {
                final FileInputStream myFileContents = new FileInputStream(lFile);
                leftFileContents = new byte[(int)lFile.length()];
                myFileContents.read(leftFileContents);
            }
            final File rFile = new File(this.right);
            if (rFile.exists()) {
                final FileInputStream myFileContents2 = new FileInputStream(rFile);
                rightFileContents = new byte[(int)rFile.length()];
                myFileContents2.read(rightFileContents);
            }
            final JAXBContext jaxbcontext = JAXBContext.newInstance("alltrix.afis.query");
            final ObjectFactory of = new ObjectFactory();
            final AFISQuery afs = of.createAFISQuery();
            afs.setTransid("123");
            final Response r = of.createResponse();
            r.setStatus("OK");
            r.setIC("123456789");
            r.setCIFNO("2233445566");
            final LftMinutiae lft = of.createLftMinutiae();
            lft.setEncoding("base64");
            lft.setValue(new String(Encoder.encode(leftFileContents)));
            r.setLftMinutiae(lft);
            final RgtMinutiae rgt = of.createRgtMinutiae();
            rgt.setEncoding("base64");
            rgt.setValue(new String(Encoder.encode(rightFileContents)));
            r.setRgtMinutiae(rgt);
            afs.setResponse(r);
            final Marshaller marshaller = jaxbcontext.createMarshaller();
            marshaller.setProperty("jaxb.formatted.output", (Object)new Boolean(true));
            marshaller.marshal((Object)afs, (OutputStream)buff);
        }
        catch (Exception e) {
            RequestProcessorServlet.log.error((Object)"Error", (Throwable)e);
        }
        return new String(buff.toByteArray());
    }
}
