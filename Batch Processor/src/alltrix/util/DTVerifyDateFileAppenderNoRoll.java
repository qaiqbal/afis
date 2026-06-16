// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.log4j.Category;
import org.apache.log4j.Layout;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.apache.log4j.Priority;
import org.apache.log4j.RollingFileAppender;
import org.apache.log4j.helpers.LogLog;
import org.apache.log4j.spi.LoggingEvent;

import alltrix.afis.model.EPFMember2;

public class DTVerifyDateFileAppenderNoRoll extends RollingFileAppender
{
    static SimpleDateFormat sdf;
    static SimpleDateFormat sdfHeader;
    static int COUNT;
    String filePrefix;
    boolean first;
    static int batchSeq;
    static SimpleDateFormat sdf1;
    static char DELIMITER;
    static String FILLER10;
    static String FILLER23;
    long hashTotal;
    int recordCount;
    String header;
    String destinationDir;
    static DTVerifyEncoder coder;
    
    static {
        DTVerifyDateFileAppenderNoRoll.sdf = new SimpleDateFormat("yyMMdd-HHmmss");
        DTVerifyDateFileAppenderNoRoll.sdfHeader = new SimpleDateFormat("yyyyMMddHHmmss");
        DTVerifyDateFileAppenderNoRoll.COUNT = 1;
        DTVerifyDateFileAppenderNoRoll.batchSeq = 1;
        DTVerifyDateFileAppenderNoRoll.sdf1 = new SimpleDateFormat("yyyy-MM-dd");
        DTVerifyDateFileAppenderNoRoll.DELIMITER = ' ';
        DTVerifyDateFileAppenderNoRoll.FILLER10 = "          ";
        DTVerifyDateFileAppenderNoRoll.FILLER23 = "                       ";
        DTVerifyDateFileAppenderNoRoll.coder = new DTVerifyEncoder();
    }
    
    public DTVerifyDateFileAppenderNoRoll() {
        this.first = true;
        this.hashTotal = 0L;
        this.recordCount = 0;
    }
    
    public DTVerifyDateFileAppenderNoRoll(final Layout layout, final String filename, final boolean append) throws IOException {
        super(layout, String.valueOf(filename) + DTVerifyDateFileAppenderNoRoll.sdf.format(new Date()) + "." + getCOUNT() + ".log", append);
        this.first = true;
        this.hashTotal = 0L;
        this.recordCount = 0;
        this.filePrefix = filename;
    }
    
    public DTVerifyDateFileAppenderNoRoll(final Layout layout, final String filename) throws IOException {
        super(layout, String.valueOf(filename) + DTVerifyDateFileAppenderNoRoll.sdf.format(new Date()) + "." + getCOUNT() + ".log");
        this.first = true;
        this.hashTotal = 0L;
        this.recordCount = 0;
        this.filePrefix = filename;
    }
    
    public void setFile(String filename) {
        this.filePrefix = filename;
        final Date d = new Date();
        final int count = getCOUNT();
        this.header = String.valueOf(DTVerifyDateFileAppenderNoRoll.sdfHeader.format(d)) + this.pad(3, Integer.toString(count));
        filename = String.valueOf(this.filePrefix) + DTVerifyDateFileAppenderNoRoll.sdf.format(d) + "." + this.pad(3, Integer.toString(count)) + ".log";
        super.setFile(filename);
    }
    
    public void setDestinationDir(final String dir) {
        this.destinationDir = dir;
    }
    
    public void append(final LoggingEvent event) {
        if (this.first) {
            this.first = false;
            final LoggingEvent e = new LoggingEvent("BatchDTVerify", (Category)Logger.getLogger("BatchDTVerify"), (Priority)Level.INFO, (Object)this.getHeader(), (Throwable)null);
            this.qw.write(this.layout.format(e));
        }
        final EPFMember2 mm = (EPFMember2)event.getMessage();
        final String t = DTVerifyDateFileAppenderNoRoll.coder.encode(mm);
        ++this.recordCount;
        this.addHash(mm.getCIF_NO());
        final LoggingEvent e2 = new LoggingEvent("BatchDTVerify", (Category)Logger.getLogger("BatchDTVerify"), (Priority)Level.INFO, (Object)t, (Throwable)null);
        super.append(e2);
    }
    
    public void rollOver() {
        System.out.println(" --- roll over called");
        final Date d = new Date();
        final int count = getCOUNT();
        this.header = String.valueOf(DTVerifyDateFileAppenderNoRoll.sdfHeader.format(d)) + this.pad(3, Integer.toString(count));
        final String prevFileName = this.fileName;
        this.fileName = String.valueOf(this.filePrefix) + DTVerifyDateFileAppenderNoRoll.sdf.format(d) + "." + this.pad(3, Integer.toString(count)) + ".log";
        try {
            final LoggingEvent e1 = new LoggingEvent("BatchDTVerify", (Category)Logger.getLogger("BatchDTVerify"), (Priority)Level.INFO, (Object)this.getFooter(), (Throwable)null);
            this.qw.write(this.layout.format(e1));
            this.resetCounters();
            this.setFile(this.fileName, false, this.bufferedIO, this.bufferSize);
            final LoggingEvent e2 = new LoggingEvent("BatchDTVerify", (Category)Logger.getLogger("BatchDTVerify"), (Priority)Level.INFO, (Object)this.getHeader(), (Throwable)null);
            this.qw.write(this.layout.format(e2));
            this.copyClosedLogFile(prevFileName);
        }
        catch (IOException e3) {
            LogLog.error("setFile(" + this.fileName + ", false) call failed.", (Throwable)e3);
        }
    }
    
    static int getCOUNT() {
        final int i = DTVerifyDateFileAppenderNoRoll.COUNT++;
        if (DTVerifyDateFileAppenderNoRoll.COUNT > 100) {
            DTVerifyDateFileAppenderNoRoll.COUNT = 1;
        }
        return i;
    }
    
    public String getHeader() {
        final StringBuffer b = new StringBuffer();
        b.append("01");
        b.append(DTVerifyDateFileAppenderNoRoll.DELIMITER);
        b.append(this.getBatchNumber());
        b.append(DTVerifyDateFileAppenderNoRoll.DELIMITER);
        b.append(DTVerifyDateFileAppenderNoRoll.FILLER10);
        b.append(DTVerifyDateFileAppenderNoRoll.DELIMITER);
        b.append(DTVerifyDateFileAppenderNoRoll.sdf1.format(new Date()));
        b.append(DTVerifyDateFileAppenderNoRoll.DELIMITER);
        b.append(getBatchSequence());
        b.append(DTVerifyDateFileAppenderNoRoll.DELIMITER);
        b.append(DTVerifyDateFileAppenderNoRoll.FILLER10);
        return b.toString();
    }
    
    public String getFooter() {
        final StringBuffer b = new StringBuffer();
        b.append("03");
        b.append(DTVerifyDateFileAppenderNoRoll.DELIMITER);
        b.append(this.getHash());
        b.append(DTVerifyDateFileAppenderNoRoll.DELIMITER);
        b.append(this.getRecordCount());
        b.append(DTVerifyDateFileAppenderNoRoll.DELIMITER);
        b.append(DTVerifyDateFileAppenderNoRoll.FILLER23);
        return b.toString();
    }
    
    public String getBatchNumber() {
        final String t = this.header;
        final StringBuffer b = new StringBuffer();
        if (t.length() >= 19) {
            b.append(t.substring(0, 19));
        }
        else {
            for (int zz = 19 - t.length(), k = 0; k < zz; ++k) {
                b.append("0");
            }
            b.append(t);
        }
        return b.toString();
    }
    
    public static synchronized String getBatchSequence() {
        final int tmp = DTVerifyDateFileAppenderNoRoll.batchSeq;
        ++DTVerifyDateFileAppenderNoRoll.batchSeq;
        if (DTVerifyDateFileAppenderNoRoll.batchSeq > 9) {
            DTVerifyDateFileAppenderNoRoll.batchSeq = 1;
        }
        return Integer.toString(tmp);
    }
    
    public String getHash() {
        final String t = Long.toString(this.hashTotal);
        final StringBuffer b = new StringBuffer();
        if (t.length() >= 19) {
            b.append(t.substring(0, 19));
        }
        else {
            for (int zz = 19 - t.length(), k = 0; k < zz; ++k) {
                b.append("0");
            }
            b.append(t);
        }
        return b.toString();
    }
    
    public String getRecordCount() {
        final String t = Integer.toString(this.recordCount);
        final StringBuffer b = new StringBuffer();
        for (int zz = 10 - t.length(), k = 0; k < zz; ++k) {
            b.append("0");
        }
        b.append(t);
        return b.toString();
    }
    
    protected void subAppend(final LoggingEvent event) {
        super.subAppend(event);
    }
    
    public synchronized void addHash(final String cifno) {
        final int last4 = Integer.parseInt(cifno.substring(cifno.length() - 4, cifno.length()));
        this.hashTotal += last4;
    }
    
    void resetCounters() {
        this.recordCount = 0;
        this.hashTotal = 0L;
    }
    
    void copyClosedLogFile(final String filename) {
        System.out.println("File name " + filename);
        final File src = new File(filename);
        final File dst = new File(String.valueOf(this.destinationDir) + "/" + src.getName());
        try {
            final InputStream in = new FileInputStream(src);
            final OutputStream out = new FileOutputStream(dst);
            final byte[] buf = new byte[1024];
            int len;
            while ((len = in.read(buf)) > 0) {
                out.write(buf, 0, len);
            }
            in.close();
            out.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public String pad(final int z, final String a) {
        final int zz = z - a.length();
        final StringBuffer b = new StringBuffer();
        for (int k = 0; k < zz; ++k) {
            b.append("0");
        }
        b.append(a);
        return b.toString();
    }
}
