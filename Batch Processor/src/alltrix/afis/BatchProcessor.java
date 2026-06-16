// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.log4j.Appender;
import org.apache.log4j.FileAppender;
import org.apache.log4j.Layout;
import org.apache.log4j.Logger;
import org.apache.log4j.PatternLayout;
import org.springframework.context.ApplicationContext;

import alltrix.AppContext;
import alltrix.afis.dao.BatchStatusDao;
import alltrix.afis.dao.EPFMemberDao2;
import alltrix.afis.model.BatchStatus;
import alltrix.afis.model.EPFMember2;

public class BatchProcessor implements Runnable
{
    Thread thread;
    String inDir;
    String outDir;
    String problemDir;
    String logDir;
    String serverName;
    boolean stop;
    SimpleDateFormat sdf;
    SimpleDateFormat timeStamp;
    static Log log;
    static Log baLog;
    ApplicationContext ctx;
    EPFMemberDao2 eDao;
    BatchStatusDao bsDao;
    ServerSocket sock;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = BatchProcessor.class$0) == null) {
            try {
                class$0 = (BatchProcessor.class$0 = Class.forName("alltrix.afis.BatchProcessor"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        BatchProcessor.log = LogFactory.getLog(class$0);
        BatchProcessor.baLog = LogFactory.getLog("BatchAudit");
    }
    
    public BatchProcessor() {
        this.stop = false;
    }
    
    public void init(final String monitorDir, final String outDir, final String probDir, final String logDir, final String serverName) {
        this.ctx = AppContext.getApplicationContext();
        this.eDao = (EPFMemberDao2)this.ctx.getBean("epfMemberDAO2");
        this.bsDao = (BatchStatusDao)this.ctx.getBean("batchStatusService");
        this.inDir = monitorDir;
        this.outDir = outDir;
        this.problemDir = probDir;
        this.logDir = logDir;
        this.serverName = serverName;
        this.sdf = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
        this.timeStamp = new SimpleDateFormat("yyMMdd-HHmmss.SSS");
        final MyBatchShutdown sh = new MyBatchShutdown(this);
        Runtime.getRuntime().addShutdownHook(sh);
        try {
            this.sock = new ServerSocket(18088);
            BatchProcessor.log.info((Object)"bind to socket 18088, success");
            (this.thread = new Thread(this)).start();
        }
        catch (IOException e) {
            BatchProcessor.log.error((Object)"cannot bind to port 18088, another instance of batch processor is running, shutting down");
        }
    }
    
    public void run() {
        BatchProcessor.log.info((Object)("start processing incomig batch files from [" + this.inDir + "]"));
        while (!this.stop) {
            try {
                this.processDir();
                Thread.sleep(300000L);
            }
            catch (Exception ex) {}
        }
        BatchProcessor.log.info((Object)"Batch Processor stopped");
        try {
            this.sock.close();
        }
        catch (Exception e) {
            BatchProcessor.log.error((Object)"Error stopping socket", (Throwable)e);
        }
    }
    
    public void processDir() {
        final File src_dir = new File(this.inDir);
        final File[] files = src_dir.listFiles();
        Arrays.sort(files, new FileDateComparator());
        final File archive_dir = new File(this.outDir);
        File probDir = null;
        final Date now = new Date();
        final long nowMilli = now.getTime();
        if (this.problemDir != null) {
            probDir = new File(this.problemDir);
        }
        BatchProcessor.baLog.info((Object)("number of files to process " + files.length));
        for (int j = 0; j < files.length; ++j) {
            if (!files[j].isDirectory() && !files[j].isHidden()) {
                BatchProcessor.baLog.info((Object)("process file " + files[j].getName() + " last modified " + this.sdf.format(new Date(files[j].lastModified()))));
                if (nowMilli - files[j].lastModified() > 120000L) {
                    try {
                        final String src_path = String.valueOf(this.inDir) + "/" + files[j].getName();
                        BatchProcessor.baLog.info((Object)("Process file " + files[j].getName()));
                        final String src_file = files[j].getName();
                        boolean result = false;
                        try {
                            result = this.process(src_path, now);
                        }
                        catch (Exception e) {
                            BatchProcessor.log.error((Object)"process error store batch file to problem dir");
                            if (probDir != null) {
                                final File newF = new File(probDir, String.valueOf(src_file) + "_" + this.timeStamp.format(now));
                                final boolean rv = this.copy(files[j], newF);
                                BatchProcessor.baLog.info((Object)("copy file [" + src_path + "] to new path [" + newF.getAbsolutePath() + "] outcome=" + rv));
                                if (rv) {
                                    final boolean deleteOutcome = files[j].delete();
                                    BatchProcessor.baLog.info((Object)("Delete file " + src_path + " outcome=" + deleteOutcome));
                                }
                            }
                        }
                        if (result) {
                            final File newF2 = new File(archive_dir, String.valueOf(src_file) + "_" + this.timeStamp.format(now));
                            final boolean rv2 = this.copy(files[j], newF2);
                            BatchProcessor.baLog.info((Object)("copy file [" + src_path + "] to new path [" + newF2.getAbsolutePath() + "] outcome=" + rv2));
                            if (rv2) {
                                final boolean deleteOutcome2 = files[j].delete();
                                BatchProcessor.baLog.info((Object)("Delete file " + src_path + " outcome=" + deleteOutcome2));
                            }
                        }
                        else if (probDir != null) {
                            final File newF2 = new File(probDir, String.valueOf(src_file) + "_" + this.timeStamp.format(now));
                            final boolean rv2 = this.copy(files[j], newF2);
                            BatchProcessor.baLog.info((Object)("copy file [" + src_path + "] to new path [" + newF2.getAbsolutePath() + "] outcome=" + rv2));
                            if (rv2) {
                                final boolean deleteOutcome2 = files[j].delete();
                                BatchProcessor.baLog.info((Object)("Delete file " + src_path + " outcome=" + deleteOutcome2));
                            }
                        }
                    }
                    catch (Exception e2) {
                        BatchProcessor.baLog.error((Object)("error process file " + files[j]));
                    }
                }
            }
        }
    }
    
    protected boolean process(final String fname, final Date now) {
        boolean outcome = true;
        boolean errorExists = false;
        int count = 0;
        final String lname = String.valueOf(fname) + "_" + this.timeStamp.format(now);
        final Logger llog = Logger.getLogger(lname);
        llog.setAdditivity(false);
        final Layout layout = (Layout)new PatternLayout("%d [%p] - %m%n");
        final File f = new File(fname);
        FileAppender fa = null;
        FileInputStream in = null;
        BufferedInputStream bin = null;
        try {
            fa = new FileAppender(layout, String.valueOf(this.logDir) + "/" + f.getName() + "_" + this.timeStamp.format(now) + ".log");
            llog.addAppender((Appender)fa);
            llog.info((Object)("Process file " + fname));
            in = new FileInputStream(f);
            bin = new BufferedInputStream(in);
            final StringBuffer buf = new StringBuffer();
            ByteArrayOutputStream bb = new ByteArrayOutputStream();
            final ByteArrayOutputStream ss = new ByteArrayOutputStream();
            EPFMember2 member = new EPFMember2();
            int r = bin.read();
            int i = 0;
            String typeStore = "";
            while (r != -1) {
                bb.write(r);
                ss.write(r);
                try {
                    if (i == 11) {
                        member.setIC_NO(new String(bb.toByteArray()));
                        BatchProcessor.log.debug((Object)("ic " + member.getIC_NO()));
                        bb = new ByteArrayOutputStream();
                        r = bin.read();
                        ++i;
                        if (r != 32) {
                            BatchProcessor.log.error((Object)"format error, space expected");
                            llog.error((Object)"format error, space expected");
                            throw new Exception("Batch file  format error");
                        }
                    }
                    if (i == 524) {
                        member.setSTG_LFTMINRaw(bb.toByteArray());
                        BatchProcessor.log.debug((Object)("left minutiae length" + member.getSTG_LFTMINRaw().length));
                        bb = new ByteArrayOutputStream();
                        r = bin.read();
                        ++i;
                        if (r != 32) {
                            BatchProcessor.log.error((Object)"format error, space expected");
                            llog.error((Object)"format error, space expected");
                            throw new Exception("Batch file  format error");
                        }
                    }
                    if (i == 1037) {
                        member.setSTG_RGTMINRaw(bb.toByteArray());
                        BatchProcessor.log.debug((Object)("right minutiae length" + member.getSTG_RGTMINRaw().length));
                        bb = new ByteArrayOutputStream();
                        r = bin.read();
                        ++i;
                        if (r != 32) {
                            BatchProcessor.log.error((Object)"format error, space expected");
                            llog.error((Object)"format error, space expected");
                            throw new Exception("Batch file  format error");
                        }
                    }
                    if (i == 1041) {
                        final String lftInd = new String(bb.toByteArray());
                        member.setLFT_INDICATOR(lftInd.trim());
                        BatchProcessor.log.debug((Object)("left indicator " + member.getLFT_INDICATOR()));
                        bb = new ByteArrayOutputStream();
                        r = bin.read();
                        ++i;
                        if (r != 32) {
                            BatchProcessor.log.error((Object)"format error, space expected");
                            llog.error((Object)"format error, space expected");
                            throw new Exception("Batch file  format error");
                        }
                    }
                    if (i == 1045) {
                        final String rgtInd = new String(bb.toByteArray());
                        member.setRGT_INDICATOR(rgtInd.trim());
                        BatchProcessor.log.debug((Object)("right indicator " + member.getRGT_INDICATOR()));
                        bb = new ByteArrayOutputStream();
                        r = bin.read();
                        ++i;
                        if (r != 32) {
                            BatchProcessor.log.error((Object)"format error, space expected");
                            llog.error((Object)"format error, space expected");
                            throw new Exception("Batch file  format error");
                        }
                    }
                    if (i == 1056) {
                        member.setSTG_MEMNO(new String(bb.toByteArray()));
                        BatchProcessor.log.debug((Object)("member number " + member.getSTG_MEMNO()));
                        bb = new ByteArrayOutputStream();
                        r = bin.read();
                        ++i;
                        if (r != 32) {
                            BatchProcessor.log.error((Object)("format error, space expected , " + r));
                            llog.error((Object)"format error, space expected");
                            throw new Exception("Batch file  format error");
                        }
                    }
                    if (i == 1076) {
                        member.setCIF_NO(this.removeLeadingZeros(new String(bb.toByteArray())));
                        BatchProcessor.log.debug((Object)("cif number " + member.getCIF_NO()));
                        bb = new ByteArrayOutputStream();
                        r = bin.read();
                        ++i;
                        if (r != 32) {
                            BatchProcessor.log.error((Object)("format error, space expected , " + r));
                            llog.error((Object)"format error, space expected");
                            throw new Exception("Batch file  format error");
                        }
                    }
                    if (i == 1087) {
                        member.setDT_DOWNLOAD_JPN(this.parseDate(new String(bb.toByteArray())));
                        BatchProcessor.log.debug((Object)("download date " + this.sdf.format(member.getDT_DOWNLOAD_JPN())));
                        bb = new ByteArrayOutputStream();
                        r = bin.read();
                        ++i;
                        if (r != 32) {
                            BatchProcessor.log.error((Object)("format error, space expected , " + r));
                            llog.error((Object)"format error, space expected");
                            throw new Exception("Batch file  format error");
                        }
                    }
                    if (i == 1089) {
                        typeStore = new String(bb.toByteArray());
                        BatchProcessor.log.info((Object)("store " + typeStore));
                        bb = new ByteArrayOutputStream();
                        r = bin.read();
                        ++i;
                        if (r != 32) {
                            BatchProcessor.log.error((Object)("format error, space expected , " + r));
                            llog.error((Object)"format error, space expected");
                            throw new Exception("Batch file  format error");
                        }
                    }
                    if (i == 1091) {
                        member.setDATA_CHANNEL(new String(bb.toByteArray()));
                        BatchProcessor.log.debug((Object)("channel " + member.getDATA_CHANNEL()));
                        bb = new ByteArrayOutputStream();
                        r = bin.read();
                        ++i;
                        if (r != 32) {
                            BatchProcessor.log.error((Object)("format error, space expected , " + r));
                            llog.error((Object)"format error, space expected");
                            throw new Exception("Batch file  format error");
                        }
                    }
                    if (i == 1093) {
                        final String t = new String(bb.toByteArray());
                        BatchProcessor.log.debug((Object)("verified=" + t));
                        r = bin.read();
                        if (r != 13) {
                            BatchProcessor.log.error((Object)("format error , expect [13] , get " + r));
                            llog.error((Object)("format error, expect [13] , get " + r));
                            throw new Exception("Batch file  format error");
                        }
                        r = bin.read();
                        if (r != 10) {
                            llog.error((Object)("format error, expect [10] , get " + r));
                            throw new Exception("Batch file  format error");
                        }
                        i = -1;
                        ++count;
                        EPFMember2 existing = null;
                        try {
                            existing = this.eDao.getEPFMember(member.getCIF_NO());
                        }
                        catch (Exception e) {
                            BatchProcessor.log.error((Object)"Error accesing to db", (Throwable)e);
                            llog.error((Object)"Error accesing to db", (Throwable)e);
                            outcome = false;
                        }
                        if (typeStore.equalsIgnoreCase("1")) {
                            if (existing != null) {
                                BatchProcessor.baLog.error((Object)("CIFNo [" + member.getCIF_NO() + "] exist in database, typeStore=" + typeStore + " no update to database"));
                                llog.error((Object)("CIFNo [" + member.getCIF_NO() + "] exist in database, typeStore=" + typeStore + " no update to database"));
                                errorExists = true;
                            }
                            else {
                                this.eDao.saveEPFMemebr(member);
                                BatchProcessor.baLog.info((Object)("CIFNo [" + member.getCIF_NO() + "] ,typeStore=" + typeStore + " saved"));
                                llog.info((Object)("CIFNo [" + member.getCIF_NO() + "] ,typeStore=" + typeStore + " saved"));
                            }
                        }
                        else if (typeStore.equalsIgnoreCase("2")) {
                            if (existing == null) {
                                BatchProcessor.baLog.error((Object)("CIFNo [" + member.getCIF_NO() + "] non-exist in database, typeStore=" + typeStore + " new entry created"));
                                llog.error((Object)("CIFNo  [" + member.getCIF_NO() + "] non-exist in database, typeStore=" + typeStore + " new entry created"));
                                this.eDao.saveEPFMemebr(member);
                                errorExists = true;
                            }
                            else {
                                if (existing.getDT_VERIFY() != null) {
                                    BatchProcessor.log.info((Object)("remove exisitng minutiae DT_Verify " + existing.getCIF_NO() + " " + member.getCIF_NO()));
                                    member.setDT_VERIFY_REMOVED(new Date());
                                    member.setDT_VERIFY(null);
                                }
                                this.eDao.saveEPFMemebr(member);
                                BatchProcessor.baLog.info((Object)("CIFNo [" + member.getCIF_NO() + "] ,typeStore=" + typeStore + " saved"));
                                llog.info((Object)("CIFNo [" + member.getCIF_NO() + "] ,typeStore=" + typeStore + " saved"));
                            }
                        }
                        else {
                            BatchProcessor.baLog.error((Object)("CIFNo [" + member.getCIF_NO() + "] invalid typeStore=" + typeStore + " no update to database"));
                            llog.error((Object)("CIFNo [" + member.getCIF_NO() + "] invalid typeStore=" + typeStore + " no update to database"));
                            errorExists = true;
                        }
                        existing = null;
                        member = new EPFMember2();
                        bb = new ByteArrayOutputStream();
                        typeStore = "";
                    }
                }
                catch (Exception e2) {
                    BatchProcessor.baLog.error((Object)("Error processing batch file " + fname), (Throwable)e2);
                    outcome = false;
                }
                r = bin.read();
                ++i;
            }
            BatchProcessor.log.debug((Object)buf.toString());
            BatchProcessor.baLog.info((Object)("Filename:" + fname + " number of entries batch processed [" + count + "]"));
            llog.info((Object)("Filename:" + fname + " number of entries batch processed [" + count + "]"));
            bin.close();
            in.close();
        }
        catch (Exception e3) {
            BatchProcessor.baLog.error((Object)("process file " + fname + " problem "), (Throwable)e3);
            llog.error((Object)("process file " + fname + " problem "), (Throwable)e3);
            outcome = false;
        }
        try {
            final BatchStatus bs = new BatchStatus();
            bs.setBatchFilename(f.getName());
            bs.setServerName(this.serverName);
            bs.setBatchLogFilename(String.valueOf(f.getName()) + "_" + this.timeStamp.format(now) + ".log");
            bs.setProcessed(new Date());
            if (outcome && !errorExists) {
                bs.setStatusCode(BatchStatus.OK);
                bs.setCount(count);
            }
            else {
                bs.setStatusCode(BatchStatus.ERROR);
                bs.setCount(count);
            }
            this.bsDao.saveBatchStatus(bs);
        }
        catch (Exception e3) {
            BatchProcessor.log.error((Object)"update batch status to db error", (Throwable)e3);
        }
        finally {
            try {
                if (in != null) {
                    in.close();
                }
                if (bin != null) {
                    bin.close();
                }
            }
            catch (Exception ex) {}
        }
        try {
            if (in != null) {
                in.close();
            }
            if (bin != null) {
                bin.close();
            }
        }
        catch (Exception ex2) {}
        if (fa != null) {
            fa.close();
        }
        return outcome;
    }
    
    protected Date parseDate(final String v) throws Exception {
        final Calendar c = Calendar.getInstance();
        final StringTokenizer t = new StringTokenizer(v, "-");
        final String yr = t.nextToken();
        final String m = t.nextToken();
        final String d = t.nextToken();
        c.set(1, Integer.parseInt(yr));
        c.set(2, Integer.parseInt(m) - 1);
        c.set(5, Integer.parseInt(d));
        c.set(10, 0);
        c.set(12, 0);
        c.set(13, 0);
        c.set(14, 0);
        return c.getTime();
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
    
    public String removeLeadingZeros(final String text) {
        final StringBuffer b = new StringBuffer();
        int i;
        for (i = 0; i < text.length() && text.charAt(i) == '0'; ++i) {}
        BatchProcessor.log.info((Object)("CIF = " + text.substring(i, text.length())));
        return text.substring(i, text.length());
    }
    
    public void stop() {
        this.stop = true;
        this.thread.interrupt();
    }
    
    public static void main(final String[] argv) {
        final BatchProcessor bp = new BatchProcessor();
        bp.init(argv[0], argv[1], argv[2], argv[3], argv[4]);
    }
}
