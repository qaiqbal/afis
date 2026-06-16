// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.util;

import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class DiskUtil
{
    String size;
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = DiskUtil.class$0) == null) {
            try {
                class$0 = (DiskUtil.class$0 = Class.forName("alltrix.util.DiskUtil"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        DiskUtil.log = LogFactory.getLog(class$0);
    }
    
    public void getFreeSpace() {
        try {
            final Runtime rr = Runtime.getRuntime();
            final String osName = System.getProperty("os.name");
            String cmd = null;
            if (osName.equals("Windows NT") || osName.equals("Windows XP")) {
                cmd = "cmd.exe /C dir C:\\";
            }
            else if (osName.equals("Windows 95")) {
                cmd = "command.exe /C dir C:\\";
            }
            else {
                cmd = "cmd.exe /C dir C:\\";
            }
            final Process proc = rr.exec(cmd);
            final StreamGobbler outputGobbler = new StreamGobbler(proc.getInputStream(), this);
            outputGobbler.start();
            final int exitVal = proc.waitFor();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public String getSize() {
        return this.size;
    }
    
    public void setSize(final String size) {
        this.size = size;
    }
    
    public static List getFilesInDir(final String dir) {
        List r = null;
        final File f = new File(dir);
        if (f.isDirectory()) {
            final File[] files = f.listFiles();
            r = new Vector();
            for (int i = 0; i < files.length; ++i) {
                r.add(files[i]);
            }
        }
        return r;
    }
    
    public static boolean getFileStatusOlder24Hours(final String dir, final String fileName) {
        boolean status = true;
        final File f = new File(dir);
        File ff = null;
        if (f.isDirectory()) {
            final File[] files = f.listFiles();
            for (int i = 0; i < files.length; ++i) {
                if (files[i].getName().equalsIgnoreCase(fileName)) {
                    ff = files[i];
                }
            }
        }
        if (ff == null) {
            DiskUtil.log.error((Object)("file " + fileName + " not found in " + dir));
            status = false;
        }
        else {
            final Date now = new Date();
            status = (ff.lastModified() < now.getTime() - 86400000L);
        }
        return status;
    }
    
    public static boolean getFileStatusOlder24Hours(final String dir) {
        boolean status = false;
        final File f = new File(dir);
        final Date now = new Date();
        if (f.exists() && f.isDirectory()) {
            final File[] files = f.listFiles();
            for (int i = 0; i < files.length; ++i) {
                if (files[i].lastModified() < now.getTime() - 86400000L) {
                    status = true;
                }
            }
        }
        return status;
    }
    
    public static void main(final String[] argv) {
        final boolean r = getFileStatusOlder24Hours("C:/FTPAFIS/OUTGOING", "AIVRFDTE");
        DiskUtil.log.info((Object)("result " + r));
    }
}
