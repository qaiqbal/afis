// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpMethod;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import alltrix.afis.query.DTVERIFY;
import alltrix.afis.query.ObjectFactory;
import alltrix.afis.query.UpdateDTVerify;
import alltrix.afis.query.VERIFYCHANNEL;

public class TestSendDTVerify
{
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = TestSendDTVerify.class$0) == null) {
            try {
                class$0 = (TestSendDTVerify.class$0 = Class.forName("alltrix.afis.test.TestSendDTVerify"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        TestSendDTVerify.log = LogFactory.getLog(class$0);
    }
    
    public void updateDTVerify(final String cifno) {
        final ByteArrayOutputStream buff = new ByteArrayOutputStream();
        try {
            final JAXBContext jaxbcontext = JAXBContext.newInstance("alltrix.afis.query");
            final ObjectFactory of = new ObjectFactory();
            final UpdateDTVerify afs = of.createUpdateDTVerify();
            afs.setCIFNo(cifno);
            final DTVERIFY dtf = of.createDTVERIFY();
            dtf.setValue("");
            afs.setDTVERIFY(dtf);
            final VERIFYCHANNEL vc = of.createVERIFYCHANNEL();
            vc.setValue("W");
            afs.setVERIFYCHANNEL(vc);
            final Marshaller marshaller = jaxbcontext.createMarshaller();
            marshaller.setProperty("jaxb.formatted.output", (Object)new Boolean(true));
            marshaller.marshal((Object)afs, (OutputStream)buff);
            final ByteArrayInputStream in = new ByteArrayInputStream(buff.toByteArray());
            final HttpClient client = new HttpClient();
            final PostMethod post = new PostMethod("http://10.0.34.10:18080/afis/AFISDTVerify");
            post.setRequestBody((InputStream)in);
            final int statusCode = client.executeMethod((HttpMethod)post);
            TestSendDTVerify.log.info((Object)("status " + statusCode));
            final InputStream response = post.getResponseBodyAsStream();
            final ByteArrayOutputStream bb = new ByteArrayOutputStream();
            int k = 0;
            while ((k = response.read()) != -1) {
                bb.write(k);
            }
            TestSendDTVerify.log.info((Object)("received " + new String(bb.toByteArray())));
        }
        catch (Exception e) {
            TestSendDTVerify.log.error((Object)"Error", (Throwable)e);
        }
    }
    
    public static void main(final String[] argv) {
        final TestSendDTVerify tt = new TestSendDTVerify();
        tt.updateDTVerify("9990000999");
    }
}
