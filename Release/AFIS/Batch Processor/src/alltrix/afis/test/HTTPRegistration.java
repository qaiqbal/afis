// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.test;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.StringTokenizer;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpMethod;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import alltrix.afis.query.AFISQuery;
import alltrix.afis.query.FirstFinger;
import alltrix.afis.query.ObjectFactory;
import alltrix.afis.query.Registration;
import alltrix.afis.query.Request;
import alltrix.afis.query.SecondFinger;

public class HTTPRegistration
{
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = HTTPRegistration.class$0) == null) {
            try {
                class$0 = (HTTPRegistration.class$0 = Class.forName("alltrix.afis.test.HTTPRegistration"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        HTTPRegistration.log = LogFactory.getLog(class$0);
    }
    
    public void sendRequest(final String fName) {
        try {
            final File f = new File(fName);
            final FileReader reader = new FileReader(f);
            final BufferedReader br = new BufferedReader(reader);
            String d = br.readLine();
            int count = 1;
            while (d != null) {
                final ByteArrayOutputStream buff = new ByteArrayOutputStream();
                HTTPRegistration.log.info((Object)("Count " + count++));
                final StringTokenizer st = new StringTokenizer(d, " ");
                final JAXBContext jaxbcontext = JAXBContext.newInstance("alltrix.afis.query");
                final ObjectFactory of = new ObjectFactory();
                final Registration r = of.createRegistration();
                r.setCIFNo(st.nextToken());
                r.setMemNo(st.nextToken());
                final FirstFinger firstF = of.createFirstFinger();
                firstF.setIndicator(st.nextToken());
                firstF.setValue(st.nextToken());
                firstF.setEncoding("base64");
                final SecondFinger secondF = of.createSecondFinger();
                secondF.setIndicator(st.nextToken());
                secondF.setValue(st.nextToken());
                secondF.setEncoding("base64");
                r.setFirstFinger(firstF);
                r.setSecondFinger(secondF);
                r.setTypeStore(st.nextToken());
                r.setDateCaptured(st.nextToken());
                final Marshaller marshaller = jaxbcontext.createMarshaller();
                marshaller.setProperty("jaxb.formatted.output", (Object)new Boolean(true));
                marshaller.marshal((Object)r, (OutputStream)buff);
                HTTPRegistration.log.info((Object)("Registration " + new String(buff.toByteArray())));
                final ByteArrayInputStream in = new ByteArrayInputStream(buff.toByteArray());
                final HttpClient client = new HttpClient();
                final PostMethod post = new PostMethod("http://10.0.34.10:18080/afis/AFISRegister");
                post.setRequestBody((InputStream)in);
                final int statusCode = client.executeMethod((HttpMethod)post);
                HTTPRegistration.log.info((Object)("status " + statusCode));
                final InputStream response = post.getResponseBodyAsStream();
                final ByteArrayOutputStream bb = new ByteArrayOutputStream();
                int k = 0;
                while ((k = response.read()) != -1) {
                    bb.write(k);
                }
                HTTPRegistration.log.info((Object)("received " + new String(bb.toByteArray())));
                d = br.readLine();
            }
        }
        catch (Exception e) {
            HTTPRegistration.log.error((Object)"error", (Throwable)e);
        }
    }
    
    public void sendAFISRequest(final String cif) {
        final ByteArrayOutputStream buff = new ByteArrayOutputStream();
        try {
            final JAXBContext jaxbcontext = JAXBContext.newInstance("alltrix.afis.query");
            final ObjectFactory of = new ObjectFactory();
            final AFISQuery afs = of.createAFISQuery();
            afs.setTransid("123");
            final Request r = of.createRequest();
            r.setIC("123456789");
            r.setCIFNO(cif);
            afs.setRequest(r);
            afs.setTransid("tx223573");
            final Marshaller marshaller = jaxbcontext.createMarshaller();
            marshaller.setProperty("jaxb.formatted.output", (Object)new Boolean(true));
            marshaller.marshal((Object)afs, (OutputStream)buff);
            HTTPRegistration.log.info((Object)("Request " + new String(buff.toByteArray())));
            final ByteArrayInputStream in = new ByteArrayInputStream(buff.toByteArray());
            final HttpClient client = new HttpClient();
            final PostMethod post = new PostMethod("http://10.0.34.9:18080/afis/AFISProcessor");
            post.setRequestBody((InputStream)in);
            final int statusCode = client.executeMethod((HttpMethod)post);
            HTTPRegistration.log.info((Object)("status " + statusCode));
            final InputStream response = post.getResponseBodyAsStream();
        }
        catch (Exception e) {
            HTTPRegistration.log.error((Object)"error", (Throwable)e);
        }
    }
    
    public static void main(final String[] argv) {
        final long s = System.currentTimeMillis();
        for (int i = 0; i < 1; ++i) {
            final HTTPRegistration test = new HTTPRegistration();
            test.sendRequest(argv[0]);
        }
        final long e = System.currentTimeMillis();
        final long diff = e - s;
        HTTPRegistration.log.info((Object)("time diff =" + diff + " rate " + 600.0 / (diff / 1000.0)));
    }
}
