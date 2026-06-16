// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.xml;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.xml.sax.EntityResolver;
import org.xml.sax.InputSource;

public class AFISEntityResolver implements EntityResolver
{
    ClassLoader resourceLoader;
    private static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = AFISEntityResolver.class$0) == null) {
            try {
                class$0 = (AFISEntityResolver.class$0 = Class.forName("alltrix.afis.xml.AFISEntityResolver"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        AFISEntityResolver.log = LogFactory.getLog(class$0);
    }
    
    public AFISEntityResolver() {
        AFISEntityResolver.log.debug((Object)"initiated");
        this.resourceLoader = this.getClass().getClassLoader();
    }
    
    public InputSource resolveEntity(final String publicId, final String systemId) {
        AFISEntityResolver.log.debug((Object)("resolve entity " + systemId));
        return null;
    }
}
