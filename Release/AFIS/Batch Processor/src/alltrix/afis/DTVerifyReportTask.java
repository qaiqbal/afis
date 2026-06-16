// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.quartz.Job;
import org.quartz.JobDetail;
import org.quartz.JobExecutionContext;
import org.springframework.context.ApplicationContext;

import alltrix.AppContext;
import alltrix.afis.dao.DtVerifyStatusDao;
import alltrix.afis.dao.EPFMemberDao2;
import alltrix.afis.model.DTVerifyStatus;
import alltrix.afis.model.EPFMember2;
import alltrix.util.DTVerifyEncoder;

public class DTVerifyReportTask implements Job
{
    private static Log log;
    EPFMemberDao2 eDao;
    DtVerifyStatusDao sDao;
    ApplicationContext ctx;
    SimpleDateFormat sdf;
    static SimpleDateFormat sdfHeader;
    static SimpleDateFormat sdfFileName;
    static DTVerifyEncoder coder;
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
    String outDir;
    String archiveDir;
    String batchName;
    String serverName;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = DTVerifyReportTask.class$0) == null) {
            try {
                class$0 = (DTVerifyReportTask.class$0 = Class.forName("alltrix.afis.DTVerifyReportTask"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        DTVerifyReportTask.log = LogFactory.getLog(class$0);
        DTVerifyReportTask.sdfHeader = new SimpleDateFormat("yyyyMMddHHmmss");
        DTVerifyReportTask.sdfFileName = new SimpleDateFormat("yyMMdd-HHmmss");
        DTVerifyReportTask.coder = new DTVerifyEncoder();
        DTVerifyReportTask.COUNT = 1;
        DTVerifyReportTask.batchSeq = 1;
        DTVerifyReportTask.sdf1 = new SimpleDateFormat("yyyy-MM-dd");
        DTVerifyReportTask.DELIMITER = ' ';
        DTVerifyReportTask.FILLER10 = "          ";
        DTVerifyReportTask.FILLER23 = "                       ";
    }
    
    public DTVerifyReportTask() {
        this.first = true;
        this.hashTotal = 0L;
        this.recordCount = 0;
    }
    
    public void init() {
        this.ctx = AppContext.getApplicationContext();
        this.eDao = (EPFMemberDao2)this.ctx.getBean("epfMemberDAO2");
        this.sDao = (DtVerifyStatusDao)this.ctx.getBean("dtVerifyStatusDAO");
        this.sdf = new SimpleDateFormat("yyyyMMdd HH:mm:ss");
    }
    
    public void execute(final JobExecutionContext context) {
        try {
            this.setup(context);
            DTVerifyReportTask.log.info((Object)"Start batch dump");
            final Calendar now = Calendar.getInstance();
            final Calendar old24 = Calendar.getInstance();
            old24.add(10, -24);
            DTVerifyReportTask.log.info((Object)("end " + this.sdf.format(now.getTime()) + " start " + this.sdf.format(old24.getTime())));
            final DTVerifyStatus batchStatus = this.sDao.getLatestDTVerifyStatus();
            if (batchStatus != null) {
                final Date d = batchStatus.getMostRecentDate();
                DTVerifyReportTask.log.info((Object)("previous DT_Verify status " + d + ", dump to now"));
                final List l = this.eDao.getEPFMemberWithDTVerifyUpdated(d, new Date());
                this.dumpList(l);
            }
            else {
                DTVerifyReportTask.log.info((Object)"no previous DT_Verify status, dump entire table");
                final List list = this.eDao.getAllEPFMemberWithDTVerifyUpdated();
                this.dumpList(list);
            }
        }
        catch (Exception e) {
            DTVerifyReportTask.log.error((Object)"DTVerify batch dump execute error", (Throwable)e);
        }
        DTVerifyReportTask.log.info((Object)"complete DTVerify batch dump job for job");
    }
    
    protected void setup(final JobExecutionContext context) throws Exception {
        try {
            final JobDetail jd = context.getJobDetail();
            this.outDir = jd.getJobDataMap().getString("outDir");
            this.archiveDir = jd.getJobDataMap().getString("archiveDir");
            this.batchName = jd.getJobDataMap().getString("batchName");
            this.serverName = jd.getJobDataMap().getString("serverName");
            DTVerifyReportTask.log.info((Object)("batch task : outDir " + this.outDir));
            DTVerifyReportTask.log.info((Object)("batch task : archiveDir " + this.archiveDir));
            DTVerifyReportTask.log.info((Object)("batch task : batchName " + this.batchName));
            DTVerifyReportTask.log.info((Object)("batch task : serverName " + this.serverName));
            this.init();
        }
        catch (Exception e) {
            DTVerifyReportTask.log.error((Object)"Configuration exception ", (Throwable)e);
            throw e;
        }
    }
    
    public String getHeader() {
        final StringBuffer b = new StringBuffer();
        b.append("01");
        b.append(DTVerifyReportTask.DELIMITER);
        b.append(this.getBatchNumber());
        b.append(DTVerifyReportTask.DELIMITER);
        b.append(DTVerifyReportTask.FILLER10);
        b.append(DTVerifyReportTask.DELIMITER);
        b.append(DTVerifyReportTask.sdf1.format(new Date()));
        b.append(DTVerifyReportTask.DELIMITER);
        b.append(getBatchSequence());
        b.append(DTVerifyReportTask.DELIMITER);
        b.append(DTVerifyReportTask.FILLER10);
        return b.toString();
    }
    
    public String getFooter() {
        final StringBuffer b = new StringBuffer();
        b.append("03");
        b.append(DTVerifyReportTask.DELIMITER);
        b.append(this.getHash());
        b.append(DTVerifyReportTask.DELIMITER);
        b.append(this.getRecordCount());
        b.append(DTVerifyReportTask.DELIMITER);
        b.append(DTVerifyReportTask.FILLER23);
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
        final int tmp = DTVerifyReportTask.batchSeq;
        ++DTVerifyReportTask.batchSeq;
        if (DTVerifyReportTask.batchSeq > 9) {
            DTVerifyReportTask.batchSeq = 1;
        }
        return Integer.toString(tmp);
    }
    
    public synchronized void addHash(final String cifno) {
        final int last4 = Integer.parseInt(cifno.substring(cifno.length() - 4, cifno.length()));
        this.hashTotal += last4;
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
    
    void copyClosedLogFile(final String filename) {
        DTVerifyReportTask.log.info((Object)("copy to batch file, File name " + filename));
        final File src = new File(String.valueOf(this.archiveDir) + "/" + filename);
        final File dst = new File(String.valueOf(this.outDir) + "/" + this.batchName);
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
    
    void appendClosedLogFile(final String filename) {
        DTVerifyReportTask.log.info((Object)("append to batch file, File name " + filename));
        final File src = new File(String.valueOf(this.archiveDir) + "/" + filename);
        final File dst = new File(String.valueOf(this.outDir) + "/" + this.batchName);
        try {
            final InputStream in = new FileInputStream(src);
            final OutputStream out = new FileOutputStream(dst, true);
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
    
    private void dumpList(final List l) {
        final Date d = new Date();
        Date fd = null;
        this.header = DTVerifyReportTask.sdfHeader.format(d);
        DTVerifyReportTask.log.info((Object)("dump [" + l.size() + "] entries"));
        final String fileName = String.valueOf(this.batchName) + DTVerifyReportTask.sdfFileName.format(d) + ".log";
        FileWriter writer = null;
        BufferedWriter bw = null;
        final DTVerifyStatus s = new DTVerifyStatus();
        s.setBatchCompleted(d);
        s.setServerName(this.serverName);
        try {
            writer = new FileWriter(new File(String.valueOf(this.archiveDir) + "/" + fileName));
            bw = new BufferedWriter(writer);
            final String head = this.getHeader();
            bw.write(String.valueOf(head) + "\n");
            DTVerifyReportTask.log.info((Object)("dump header " + head));
            for (int i = 0; i < l.size(); ++i) {
                final EPFMember2 mm = (EPFMember2)l.get(i);
                fd = mm.getDT_VERIFY();
                DTVerifyReportTask.log.info((Object)(String.valueOf(i) + " dump " + mm.getCIF_NO() + " " + mm.getDT_VERIFY()));
                final String t = DTVerifyReportTask.coder.encode(mm);
                bw.write(String.valueOf(t) + "\n");
                ++this.recordCount;
                this.addHash(mm.getCIF_NO());
            }
            final String foot = this.getFooter();
            bw.write(String.valueOf(foot) + "\n");
            DTVerifyReportTask.log.info((Object)("dump footer " + foot));
            bw.close();
            writer.close();
            final File batchFile = new File(String.valueOf(this.outDir) + "/" + this.batchName);
            if (batchFile.exists()) {
                this.appendClosedLogFile(fileName);
            }
            else {
                this.copyClosedLogFile(fileName);
            }
            if (fd == null) {
                fd = d;
            }
            s.setMostRecentDate(fd);
            s.setStatus(200);
        }
        catch (IOException e) {
            DTVerifyReportTask.log.error((Object)("Error writing batch output file " + this.archiveDir + "/" + fileName));
            if (fd == null) {
                fd = d;
            }
            s.setMostRecentDate(fd);
            s.setStatus(400);
        }
        finally {
            try {
                if (writer != null) {
                    bw.close();
                    writer.close();
                }
            }
            catch (IOException ex) {}
        }
        try {
            if (writer != null) {
                bw.close();
                writer.close();
            }
        }
        catch (IOException ex2) {}
        this.sDao.saveStatus(s);
    }
}
