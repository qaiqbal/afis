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

import alltrix.afis.query.AFISQuery;
import alltrix.afis.query.ObjectFactory;
import alltrix.afis.query.Request;

public class HttpPostTest
{
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = HttpPostTest.class$0) == null) {
            try {
                class$0 = (HttpPostTest.class$0 = Class.forName("alltrix.afis.test.HttpPostTest"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        HttpPostTest.log = LogFactory.getLog(class$0);
    }
    
    public void sendRequest() {
        final ByteArrayOutputStream buff = new ByteArrayOutputStream();
        try {
            final JAXBContext jaxbcontext = JAXBContext.newInstance("alltrix.afis.query");
            final ObjectFactory of = new ObjectFactory();
            final AFISQuery afs = of.createAFISQuery();
            afs.setTransid("123");
            final Request r = of.createRequest();
            r.setIC("123456789");
            r.setCIFNO("10000000001");
            afs.setRequest(r);
            afs.setTransid("tx223573");
            final Marshaller marshaller = jaxbcontext.createMarshaller();
            marshaller.setProperty("jaxb.formatted.output", (Object)new Boolean(true));
            marshaller.marshal((Object)afs, (OutputStream)buff);
            HttpPostTest.log.info((Object)("Request " + new String(buff.toByteArray())));
            final ByteArrayInputStream in = new ByteArrayInputStream(buff.toByteArray());
            final HttpClient client = new HttpClient();
            final PostMethod post = new PostMethod("http://10.0.34.10:18080/afis/AFISProcessor");
            post.setRequestBody((InputStream)in);
            final int statusCode = client.executeMethod((HttpMethod)post);
            HttpPostTest.log.info((Object)("status " + statusCode));
            final InputStream response = post.getResponseBodyAsStream();
            final ByteArrayOutputStream bb = new ByteArrayOutputStream();
            int k = 0;
            while ((k = response.read()) != -1) {
                bb.write(k);
            }
            HttpPostTest.log.info((Object)("received " + new String(bb.toByteArray())));
        }
        catch (Exception e) {
            HttpPostTest.log.error((Object)"error", (Throwable)e);
        }
    }
    
    public static void main(final String[] argv) {
        final long s = System.currentTimeMillis();
        for (int i = 0; i < 50; ++i) {
            final HttpPostTest test = new HttpPostTest();
            test.sendRequest();
        }
        final long e = System.currentTimeMillis();
        final long diff = e - s;
        HttpPostTest.log.info((Object)("time diff =" + diff + " rate " + 1000.0 / (diff / 1000.0)));
    }
}
