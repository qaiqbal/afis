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
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.SocketAddress;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Properties;
import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.quartz.CronTrigger;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.SchedulerFactory;
import org.quartz.Trigger;
import org.quartz.impl.StdSchedulerFactory;

public class DTVerifyReportProcessor2 implements Runnable
{
    Thread thread;
    String inDir;
    String outDir;
    String archiveDir;
    String cron;
    String sleepIntervalSec;
    String batchFilename;
    String serverName;
    int sleep;
    boolean stop;
    SimpleDateFormat sdf;
    SimpleDateFormat timeStamp;
    String filePrefix;
    String fileSuffix;
    ServerSocket sock;
    static Log log;
    static /* synthetic */ Class class$0;
    static /* synthetic */ Class class$1;
    
    static {
        Class class$0;
        if ((class$0 = DTVerifyReportProcessor2.class$0) == null) {
            try {
                class$0 = (DTVerifyReportProcessor2.class$0 = Class.forName("alltrix.afis.DTVerifyReportProcessor2"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        DTVerifyReportProcessor2.log = LogFactory.getLog(class$0);
    }
    
    public DTVerifyReportProcessor2() {
        this.serverName = "";
        this.sleep = 300;
        this.stop = false;
        this.filePrefix = "AIVRFDTE-";
        this.fileSuffix = ".log";
    }
    
    public void init(final String propFile, final String quartzConf) throws IOException, Exception {
        final FileInputStream fin = new FileInputStream(propFile);
        final Properties p = new Properties(System.getProperties());
        p.load(fin);
        this.inDir = p.getProperty("monitorDir");
        this.outDir = p.getProperty("outDir");
        this.archiveDir = p.getProperty("archiveDir");
        this.cron = p.getProperty("cron");
        this.sleepIntervalSec = p.getProperty("sleepIntervalSec");
        this.batchFilename = p.getProperty("batchName");
        this.serverName = p.getProperty("serverName");
        DTVerifyReportProcessor2.log.info((Object)("inDir=[" + this.inDir + "]"));
        DTVerifyReportProcessor2.log.info((Object)("outDir=[" + this.outDir + "]"));
        DTVerifyReportProcessor2.log.info((Object)("archiveDir=[" + this.archiveDir + "]"));
        DTVerifyReportProcessor2.log.info((Object)("batch dump cron=[" + this.cron + "]"));
        DTVerifyReportProcessor2.log.info((Object)("sleepIntervalSec=[" + this.sleepIntervalSec + "]"));
        DTVerifyReportProcessor2.log.info((Object)("batch filename=[" + this.batchFilename + "]"));
        this.sdf = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
        this.timeStamp = new SimpleDateFormat("yyMMdd-HHmmss.SSS");
        try {
            this.sock = new ServerSocket(18089);
            final SocketAddress sa = this.sock.getLocalSocketAddress();
            final InetAddress ia = InetAddress.getLocalHost();
            DTVerifyReportProcessor2.log.info((Object)("bind to socket 18089, success " + sa.toString() + " " + ia.getHostName()));
            (this.thread = new Thread(this)).start();
        }
        catch (IOException e2) {
            DTVerifyReportProcessor2.log.error((Object)"cannot bind to port 18089, another instance of DTVerifyReport Processor is running, shutting down");
        }
        try {
            final SchedulerFactory schedFact = (SchedulerFactory)new StdSchedulerFactory(quartzConf);
            final Scheduler sched = schedFact.getScheduler();
            sched.start();
            Class class$1;
            if ((class$1 = DTVerifyReportProcessor2.class$1) == null) {
                try {
                    class$1 = (DTVerifyReportProcessor2.class$1 = Class.forName("alltrix.afis.DTVerifyReportTask"));
                }
                catch (ClassNotFoundException ex) {
                    throw new NoClassDefFoundError(ex.getMessage());
                }
            }
            final Class jobClass = class$1;
            final JobDetail jobDetail = new JobDetail("DTVBerifyTask", "1", jobClass);
            jobDetail.getJobDataMap().put("outDir", this.outDir);
            jobDetail.getJobDataMap().put("archiveDir", this.archiveDir);
            jobDetail.getJobDataMap().put("batchName", this.batchFilename);
            jobDetail.getJobDataMap().put("serverName", this.serverName);
            final CronTrigger trigger = new CronTrigger("DTVerifyTask", "1", this.cron);
            sched.scheduleJob(jobDetail, (Trigger)trigger);
            this.sleep = Integer.parseInt(this.sleepIntervalSec);
        }
        catch (SchedulerException e) {
            DTVerifyReportProcessor2.log.error((Object)"Scheduler exception", (Throwable)e);
            throw new Exception("Init error");
        }
        catch (NumberFormatException e3) {
            DTVerifyReportProcessor2.log.error((Object)("Sleep Interval number format exception, default to 300 seconds " + this.sleepIntervalSec));
        }
        final MyDTShutdown sh = new MyDTShutdown(this);
        Runtime.getRuntime().addShutdownHook(sh);
    }
    
    public void run() {
        DTVerifyReportProcessor2.log.info((Object)"start processing incoming batch report files");
        while (!this.stop) {
            try {
                this.processDir();
                Thread.sleep(this.sleep * 1000);
            }
            catch (Exception ex) {}
        }
    }
    
    public void processDir() {
        final File src_dir = new File(this.inDir);
        if (!src_dir.exists()) {
            DTVerifyReportProcessor2.log.error((Object)(String.valueOf(this.inDir) + " do not exists"));
        }
        else {
            final File[] files = src_dir.listFiles();
            Arrays.sort(files, new FileDateComparator());
            final File archive_dir = new File(this.archiveDir);
            final Date now = new Date();
            final long nowMilli = now.getTime();
            for (int j = 0; j < files.length; ++j) {
                if (!files[j].isDirectory() && !files[j].isHidden()) {
                    if (files[j].getName().equalsIgnoreCase("AIVDBAST")) {
                        DTVerifyReportProcessor2.log.info((Object)("report file found " + files[j]));
                        if (nowMilli - files[j].lastModified() > 120000L) {
                            try {
                                DTVerifyReportProcessor2.log.info((Object)("process report file " + files[j]));
                                final String src_path = String.valueOf(this.inDir) + "/" + files[j].getName();
                                final String src_file = files[j].getName();
                                this.process(src_path, now);
                                final File newF = new File(archive_dir, String.valueOf(src_file) + "_" + this.timeStamp.format(now));
                                final boolean rv = this.copy(files[j], newF);
                                DTVerifyReportProcessor2.log.info((Object)("copy file [" + src_path + "] to new path [" + newF.getAbsolutePath() + "] outcome=" + rv));
                                if (rv) {
                                    final boolean deleteOutcome = files[j].delete();
                                    DTVerifyReportProcessor2.log.info((Object)("Delete file " + src_path + " outcome=" + deleteOutcome));
                                }
                            }
                            catch (Exception e) {
                                DTVerifyReportProcessor2.log.error((Object)("error process file " + files[j]));
                            }
                        }
                        else {
                            DTVerifyReportProcessor2.log.info((Object)"File timstamp too fresh, not processed");
                        }
                    }
                    else {
                        DTVerifyReportProcessor2.log.info((Object)("File [" + files[j].getName() + "] ignored"));
                    }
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
            DTVerifyReportProcessor2.log.error((Object)("process file " + fname + " problem "), (Throwable)e);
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
            DTVerifyReportProcessor2.log.info((Object)("DTVerify batch status:[" + batchNumber + "] " + batchDate + " " + batchSequence + " " + hashTotal + " " + recordCount + " " + batchProcessingStatus));
            if (batchProcessingStatus.equalsIgnoreCase("F")) {
                final File out_dir = new File(this.outDir);
                final File archive_dir = new File(this.archiveDir);
                final String bb = this.getFilename(batchNumber);
                DTVerifyReportProcessor2.log.info((Object)("copy batch file name " + bb + " to " + this.outDir));
                final File newF = new File(out_dir, this.batchFilename);
                final File origF = new File(archive_dir, bb);
                if (origF.exists()) {
                    final boolean rv = this.copy(origF, newF);
                    DTVerifyReportProcessor2.log.info((Object)("copy " + origF + " to " + newF + " status=[" + rv + "]"));
                }
                else {
                    DTVerifyReportProcessor2.log.error((Object)("Batch file " + origF + " do not exists for batch number " + batchNumber));
                }
            }
        }
        catch (Exception e) {
            DTVerifyReportProcessor2.log.error((Object)("Error parsing status [" + status + "]"));
        }
    }
    
    protected String getFilename(final String batchNumber) {
        final String date = batchNumber.substring(7, 13);
        final String time = batchNumber.substring(13, 19);
        DTVerifyReportProcessor2.log.info((Object)(String.valueOf(date) + " " + time));
        return String.valueOf(this.batchFilename) + date + "-" + time + ".log";
    }
    
    public void stop() {
        this.stop = true;
        this.thread.interrupt();
    }
    
    protected boolean copy(final File src, final File dst) throws IOException {
        boolean rv = false;
        OutputStream out = null;
        try {
            final InputStream in = new FileInputStream(src);
            if (dst.exists()) {
                DTVerifyReportProcessor2.log.info((Object)("appending to existing " + dst.getName()));
                out = new FileOutputStream(dst, true);
            }
            else {
                out = new FileOutputStream(dst, true);
            }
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
        final DTVerifyReportProcessor2 bp = new DTVerifyReportProcessor2();
        try {
            bp.init(argv[0], argv[1]);
        }
        catch (IOException e) {
            DTVerifyReportProcessor2.log.error((Object)("Error processing properties file " + argv[0]), (Throwable)e);
        }
        catch (Exception e2) {
            DTVerifyReportProcessor2.log.error((Object)"Error initializing ", (Throwable)e2);
        }
    }
}
