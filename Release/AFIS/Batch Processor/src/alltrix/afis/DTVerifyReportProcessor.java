// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class DTVerifyReportProcessor implements Runnable
{
    Thread thread;
    String inDir;
    String outDir;
    String archiveDir;
    boolean stop;
    SimpleDateFormat sdf;
    SimpleDateFormat timeStamp;
    String filePrefix;
    String fileSuffix;
    ServerSocket sock;
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = DTVerifyReportProcessor.class$0) == null) {
            try {
                class$0 = (DTVerifyReportProcessor.class$0 = Class.forName("alltrix.afis.DTVerifyReportProcessor"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        DTVerifyReportProcessor.log = LogFactory.getLog(class$0);
    }
    
    public DTVerifyReportProcessor() {
        this.stop = false;
        this.filePrefix = "AIVRFDTE-";
        this.fileSuffix = ".log";
    }
    
    public void init(final String monitorDir, final String outDir, final String archiveDir) {
        this.inDir = monitorDir;
        this.outDir = outDir;
        this.archiveDir = archiveDir;
        this.sdf = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
        this.timeStamp = new SimpleDateFormat("yyMMdd-HHmmss.SSS");
        try {
            this.sock = new ServerSocket(18089);
            DTVerifyReportProcessor.log.info((Object)"bind to socket 18089, success");
            (this.thread = new Thread(this)).start();
        }
        catch (IOException e) {
            DTVerifyReportProcessor.log.error((Object)"cannot bind to port 18089, another instance of DTVerifyReport Processor is running, shutting down");
        }
    }
    
    public void run() {
        DTVerifyReportProcessor.log.info((Object)"start processing incomig batch files");
        while (!this.stop) {
            try {
                this.processDir();
                Thread.sleep(300000L);
            }
            catch (Exception ex) {}
        }
    }
    
    public void processDir() {
        final File src_dir = new File(this.inDir);
        final File[] files = src_dir.listFiles();
        Arrays.sort(files, new FileDateComparator());
        final File archive_dir = new File(this.archiveDir);
        final Date now = new Date();
        final long nowMilli = now.getTime();
        for (int j = 0; j < files.length; ++j) {
            if (!files[j].isDirectory() && !files[j].isHidden()) {
                if (files[j].getName().equalsIgnoreCase("AIVDBAST.txt")) {
                    DTVerifyReportProcessor.log.info((Object)("report file found " + files[j]));
                    if (nowMilli - files[j].lastModified() > 120000L) {
                        try {
                            final String src_path = String.valueOf(this.inDir) + "/" + files[j].getName();
                            final String src_file = files[j].getName();
                            this.process(src_path, now);
                            final File newF = new File(archive_dir, String.valueOf(src_file) + "_" + this.timeStamp.format(now));
                            final boolean rv = this.copy(files[j], newF);
                            DTVerifyReportProcessor.log.info((Object)("copy file [" + src_path + "] to new path [" + newF.getAbsolutePath() + "] outcome=" + rv));
                            if (rv) {
                                final boolean deleteOutcome = files[j].delete();
                                DTVerifyReportProcessor.log.info((Object)("Delete file " + src_path + " outcome=" + deleteOutcome));
                            }
                        }
                        catch (Exception e) {
                            DTVerifyReportProcessor.log.error((Object)("error process file " + files[j]));
                        }
                    }
                }
                else {
                    DTVerifyReportProcessor.log.info((Object)"File timstamp too fresh, nto processed");
                }
            }
        }
    }
    
    protected void process(final String fname, final Date now) {
        final File f = new File(fname);
        try {
            final FileReader in = new FileReader(f);
            final BufferedReader bin = new BufferedReader(in);
            for (String status = bin.readLine(); status != null; status = bin.readLine()) {
                this.parseStatus(status);
            }
            in.close();
            bin.close();
        }
        catch (Exception e) {
            DTVerifyReportProcessor.log.error((Object)("process file " + fname + " problem "), (Throwable)e);
        }
    }
    
    protected void parseStatus(final String status) {
        final boolean st = true;
        try {
            final StringTokenizer t = new StringTokenizer(status, " ");
            final String batchNumber = t.nextToken();
            final String batchDate = t.nextToken();
            final String batchSequence = t.nextToken();
            final String hashTotal = t.nextToken();
            final String recordCount = t.nextToken();
            final String batchProcessingStatus = t.nextToken();
            DTVerifyReportProcessor.log.info((Object)("DTVerify batch status:[" + batchNumber + "] " + batchDate + " " + batchSequence + " " + hashTotal + " " + recordCount + " " + batchProcessingStatus));
            if (batchProcessingStatus.equalsIgnoreCase("F")) {
                final File out_dir = new File(this.outDir);
                final File archive_dir = new File(this.archiveDir);
                final String batchFilename = this.getFilename(batchNumber);
                DTVerifyReportProcessor.log.info((Object)("copy batch file name " + batchFilename + " to " + this.outDir));
                final File newF = new File(out_dir, String.valueOf(this.filePrefix) + batchFilename + this.fileSuffix);
                final File origF = new File(archive_dir, String.valueOf(this.filePrefix) + batchFilename + this.fileSuffix);
                if (origF.exists()) {
                    final boolean rv = this.copy(origF, newF);
                    DTVerifyReportProcessor.log.info((Object)("copy " + origF + " to " + newF + " status=[" + rv + "]"));
                }
                else {
                    DTVerifyReportProcessor.log.error((Object)("Batch file " + origF + " do not exists for batch number " + batchNumber));
                }
            }
        }
        catch (Exception e) {
            DTVerifyReportProcessor.log.error((Object)("Error parsing status [" + status + "]"));
        }
    }
    
    protected String getFilename(final String batchNumber) {
        final String date = batchNumber.substring(4, 10);
        final String time = batchNumber.substring(10, 16);
        final String num = batchNumber.substring(16, batchNumber.length());
        DTVerifyReportProcessor.log.info((Object)(String.valueOf(date) + " " + time + " " + num));
        return String.valueOf(date) + "-" + time + "." + num;
    }
    
    protected boolean copy(final File src, final File dst) throws IOException {
        boolean rv = false;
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
            rv = true;
        }
        catch (IOException e) {
            rv = false;
        }
        return rv;
    }
    
    public static void main(final String[] argv) {
        final DTVerifyReportProcessor bp = new DTVerifyReportProcessor();
        bp.init(argv[0], argv[1], argv[2]);
    }
}
