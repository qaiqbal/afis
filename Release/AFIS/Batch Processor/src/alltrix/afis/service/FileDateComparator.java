// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.service;

import java.io.File;
import java.util.Comparator;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class FileDateComparator implements Comparator
{
    static Log logger;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = FileDateComparator.class$0) == null) {
            try {
                class$0 = (FileDateComparator.class$0 = Class.forName("alltrix.afis.service.FileDateComparator"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        FileDateComparator.logger = LogFactory.getLog(class$0);
    }
    
    public int compare(final Object arg0, final Object arg1) {
        final File file0 = (File)arg0;
        final File file2 = (File)arg1;
        FileDateComparator.logger.debug((Object)("time comapre file 0 " + file0.lastModified() + " file 1 " + file2.lastModified()));
        if (file0.lastModified() < file2.lastModified()) {
            return 1;
        }
        return -1;
    }
}
