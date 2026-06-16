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

import alltrix.afis.query.DTVERIFY;
import alltrix.afis.query.ObjectFactory;
import alltrix.afis.query.UpdateDTVerify;
import alltrix.afis.query.VERIFYCHANNEL;

public class TestDTVerify
{
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = TestDTVerify.class$0) == null) {
            try {
                class$0 = (TestDTVerify.class$0 = Class.forName("alltrix.afis.test.TestDTVerify"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        TestDTVerify.log = LogFactory.getLog(class$0);
    }
    
    public static void main(final String[] argv) {
        final ByteArrayOutputStream buff = new ByteArrayOutputStream();
        try {
            final JAXBContext jaxbcontext = JAXBContext.newInstance("alltrix.afis.query");
            final ObjectFactory of = new ObjectFactory();
            final UpdateDTVerify afs = of.createUpdateDTVerify();
            afs.setCIFNo("1600000002");
            final DTVERIFY dtf = of.createDTVERIFY();
            dtf.setValue("01012006");
            afs.setDTVERIFY(dtf);
            final VERIFYCHANNEL vc = of.createVERIFYCHANNEL();
            vc.setValue("w");
            afs.setVERIFYCHANNEL(vc);
            final Marshaller marshaller = jaxbcontext.createMarshaller();
            marshaller.setProperty("jaxb.formatted.output", (Object)new Boolean(true));
            marshaller.marshal((Object)afs, (OutputStream)buff);
        }
        catch (Exception e) {
            TestDTVerify.log.error((Object)"Error", (Throwable)e);
        }
        TestDTVerify.log.info((Object)("result of response " + new String(buff.toByteArray())));
    }
}
