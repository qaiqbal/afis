// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class Validator
{
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = Validator.class$0) == null) {
            try {
                class$0 = (Validator.class$0 = Class.forName("alltrix.afis.Validator"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        Validator.log = LogFactory.getLog(class$0);
    }
    
    public static void main(final String[] argv) {
//        final NativeInterfaces a = new NativeInterfaces();
//        final EthernetAddress ea1 = NativeInterfaces.getPrimaryInterface();
//        Validator.log.info((Object)("MAC address 1 " + ea1.toString()));
//        final EthernetAddress ea2 = EthernetAddress.getPrimaryAdapter();
//        Validator.log.info((Object)("MAC address 2 " + ea1.toString()));
    }
}
