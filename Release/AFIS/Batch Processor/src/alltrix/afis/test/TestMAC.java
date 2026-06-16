// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.test;

import java.io.File;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.doomdark.uuid.EthernetAddress;
import org.doomdark.uuid.NativeInterfaces;

public class TestMAC
{
    static Log log;
    static Log auditLog;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = TestMAC.class$0) == null) {
            try {
                class$0 = (TestMAC.class$0 = Class.forName("alltrix.afis.test.TestMAC"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        TestMAC.log = LogFactory.getLog(class$0);
        TestMAC.auditLog = LogFactory.getLog("FetchAudit");
    }
    
    public static void main(final String[] argv) {
        final File f = new File("c:\\JavaLibs\\JUG\\jug-native");
        NativeInterfaces.setLibDir(f);
        for (int k = 0; k < 20; ++k) {
            final EthernetAddress[] eas = NativeInterfaces.getAllInterfaces();
            TestMAC.log.info((Object)("number of ethernet address " + eas.length));
            for (int i = 0; i < eas.length; ++i) {
                TestMAC.log.info((Object)("addr :=" + eas[i]));
                TestMAC.auditLog.info((Object)("addr=" + eas[i]));
            }
        }
    }
}
