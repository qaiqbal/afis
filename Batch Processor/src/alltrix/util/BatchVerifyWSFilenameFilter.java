// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.util;

import java.io.File;
import java.io.FilenameFilter;

public class BatchVerifyWSFilenameFilter implements FilenameFilter
{
    public boolean accept(final File arg0, final String arg1) {
        return arg1.startsWith("BatchVerify");
    }
}
