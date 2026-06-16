// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.test;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import alltrix.afis.query.AFISQuery;
import alltrix.afis.query.LftMinutiae;
import alltrix.afis.query.ObjectFactory;
import alltrix.afis.query.Response;
import alltrix.afis.query.RgtMinutiae;

public class Test
{
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = Test.class$0) == null) {
            try {
                class$0 = (Test.class$0 = Class.forName("alltrix.afis.test.Test"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        Test.log = LogFactory.getLog(class$0);
    }
    
    public static void main(final String[] argv) {
        final ByteArrayOutputStream buff = new ByteArrayOutputStream();
        try {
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
            lft.setValue("FNGERPRINTGOESHERRE");
            r.setLftMinutiae(lft);
            final RgtMinutiae rgt = of.createRgtMinutiae();
            rgt.setEncoding("base64");
            rgt.setValue("FNGERPRINTGOESHERRE");
            r.setRgtMinutiae(rgt);
            afs.setResponse(r);
            final Marshaller marshaller = jaxbcontext.createMarshaller();
            marshaller.setProperty("jaxb.formatted.output", (Object)new Boolean(true));
            marshaller.marshal((Object)afs, (OutputStream)buff);
        }
        catch (Exception e) {
            Test.log.error((Object)"Error", (Throwable)e);
        }
        Test.log.info((Object)("result of response " + new String(buff.toByteArray())));
    }
}
