// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.util;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.log4j.Layout;
import org.apache.log4j.RollingFileAppender;
import org.apache.log4j.helpers.LogLog;

public class DateFileAppender extends RollingFileAppender
{
    static SimpleDateFormat sdf;
    static int COUNT;
    String filePrefix;
    
    static {
        DateFileAppender.sdf = new SimpleDateFormat("yyMMdd-HHmmss");
        DateFileAppender.COUNT = 1;
    }
    
    public DateFileAppender() {
    }
    
    public DateFileAppender(final Layout layout, final String filename, final boolean append) throws IOException {
        super(layout, String.valueOf(filename) + DateFileAppender.sdf.format(new Date()) + "." + getCOUNT() + ".log", append);
        this.filePrefix = filename;
    }
    
    public DateFileAppender(final Layout layout, final String filename) throws IOException {
        super(layout, String.valueOf(filename) + DateFileAppender.sdf.format(new Date()) + "." + getCOUNT() + ".log");
        this.filePrefix = filename;
    }
    
    public void setFile(String filename) {
        this.filePrefix = filename;
        final Date d = new Date();
        filename = String.valueOf(this.filePrefix) + DateFileAppender.sdf.format(d) + "." + getCOUNT() + ".log";
        super.setFile(filename);
    }
    
    public void rollOver() {
        final Date d = new Date();
        this.fileName = String.valueOf(this.filePrefix) + DateFileAppender.sdf.format(d) + "." + getCOUNT() + ".log";
        try {
            this.setFile(this.fileName, false, this.bufferedIO, this.bufferSize);
        }
        catch (IOException e) {
            LogLog.error("setFile(" + this.fileName + ", false) call failed.", (Throwable)e);
        }
    }
    
    static int getCOUNT() {
        final int i = DateFileAppender.COUNT++;
        if (DateFileAppender.COUNT > 100) {
            DateFileAppender.COUNT = 1;
        }
        return i;
    }
}
