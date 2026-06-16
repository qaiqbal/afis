// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.service;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationContext;

import alltrix.AppContext;
import alltrix.afis.dao.BatchStatusDao;
import alltrix.afis.dao.StatisticsDao;
import alltrix.afis.model.Statistics;
import alltrix.util.AFISFilenameFilter;
import alltrix.util.AccessAuditFilenameFilter;
import alltrix.util.BatchVerifyWSFilenameFilter;
import alltrix.util.FetchAuditFilenameFilter;
import alltrix.util.RegAuditFilenameFilter;

public class LogFileService
{
    static Log log;
    static SimpleDateFormat sdf;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = LogFileService.class$0) == null) {
            try {
                class$0 = (LogFileService.class$0 = Class.forName("alltrix.afis.service.LogFileService"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        LogFileService.log = LogFactory.getLog(class$0);
        LogFileService.sdf = new SimpleDateFormat("yyyy-MM-dd");
    }
    
    public List getAuditRegLogFileList(final Date day, final int count) {
        final File f = new File("./audit/");
        if (day != null) {
            LogFileService.log.info((Object)("Get Audit Reg Log files for date = " + LogFileService.sdf.format(day)));
        }
        final Vector list = new Vector();
        int numbers = 10;
        if (count > 0) {
            numbers = count;
        }
        final File[] files = f.listFiles(new RegAuditFilenameFilter());
        Arrays.sort(files, new FileDateComparator());
        if (day == null) {
            for (int i = 0; i < numbers; ++i) {
                if (i >= files.length) {
                    break;
                }
                final File file = files[i];
                if (file.length() > 0L) {
                    list.add(new String(file.getName()));
                }
            }
        }
        else {
            final Calendar start = Calendar.getInstance();
            start.setTime(day);
            start.set(11, 0);
            start.set(12, 0);
            start.set(13, 0);
            final long startTimestamp = start.getTimeInMillis();
            final Calendar end = Calendar.getInstance();
            end.setTime(day);
            end.set(11, 23);
            end.set(12, 59);
            end.set(13, 59);
            final long endTimestamp = end.getTimeInMillis();
            final int j = 0;
            for (int k = 0; k < numbers && k < files.length; ++k) {
                final File file2 = files[k];
                LogFileService.log.info((Object)("process file " + file2.getName()));
                final long timestamp = file2.lastModified();
                LogFileService.log.info((Object)("time : " + startTimestamp + " " + timestamp + " " + endTimestamp));
                if (timestamp > startTimestamp && timestamp < endTimestamp && file2.length() > 0L) {
                    list.add(file2.getName());
                    LogFileService.log.info((Object)"found");
                }
            }
        }
        return list;
    }
    
    public List getAuditFetchLogFileList(final Date day, final int count) {
        final File f = new File("./audit/");
        if (day != null) {
            LogFileService.log.info((Object)("Get Fetch Audit Log files for date = " + LogFileService.sdf.format(day)));
        }
        final Vector list = new Vector();
        int numbers = 10;
        if (count > 0) {
            numbers = count;
        }
        final File[] files = f.listFiles(new FetchAuditFilenameFilter());
        Arrays.sort(files, new FileDateComparator());
        if (day == null) {
            for (int i = 0; i < numbers; ++i) {
                if (i >= files.length) {
                    break;
                }
                final File file = files[i];
                if (file.length() > 0L) {
                    list.add(new String(file.getName()));
                }
            }
        }
        else {
            final Calendar start = Calendar.getInstance();
            start.setTime(day);
            start.set(11, 0);
            start.set(12, 0);
            start.set(13, 0);
            final long startTimestamp = start.getTimeInMillis();
            final Calendar end = Calendar.getInstance();
            end.setTime(day);
            end.set(11, 23);
            end.set(12, 59);
            end.set(13, 59);
            final long endTimestamp = end.getTimeInMillis();
            final int j = 0;
            for (int k = 0; k < numbers && k < files.length; ++k) {
                final File file2 = files[k];
                LogFileService.log.info((Object)("process file " + file2.getName()));
                final long timestamp = file2.lastModified();
                LogFileService.log.info((Object)("time : " + startTimestamp + " " + timestamp + " " + endTimestamp));
                if (timestamp > startTimestamp && timestamp < endTimestamp && file2.length() > 0L) {
                    list.add(file2.getName());
                    LogFileService.log.info((Object)"found");
                }
            }
        }
        return list;
    }
    
    public List getBatchVerifyWSLogFileList(final Date day, final int count) {
        final File f = new File("C:\\BatchVerifyWS\\Log");
        if (day != null) {
            LogFileService.log.info((Object)("Get BatchVerifyWS Log files for date = " + LogFileService.sdf.format(day)));
        }
        final Vector list = new Vector();
        int numbers = 10;
        if (count > 0) {
            numbers = count;
        }
        LogFileService.log.info((Object)("looking for log files in " + f.getAbsolutePath() + " dir exists " + f.exists()));
        final File[] files = f.listFiles(new BatchVerifyWSFilenameFilter());
        LogFileService.log.info((Object)("number of files found " + files.length));
        Arrays.sort(files, new FileDateComparator());
        if (day == null) {
            for (int i = 0; i < numbers; ++i) {
                if (i >= files.length) {
                    break;
                }
                final File file = files[i];
                if (file.length() > 0L) {
                    list.add(new String(file.getName()));
                }
            }
        }
        else {
            final Calendar start = Calendar.getInstance();
            start.setTime(day);
            start.set(11, 0);
            start.set(12, 0);
            start.set(13, 0);
            final long startTimestamp = start.getTimeInMillis();
            final Calendar end = Calendar.getInstance();
            end.setTime(day);
            end.set(11, 23);
            end.set(12, 59);
            end.set(13, 59);
            final long endTimestamp = end.getTimeInMillis();
            final int j = 0;
            for (int k = 0; k < numbers && k < files.length; ++k) {
                final File file2 = files[k];
                LogFileService.log.info((Object)("process file " + file2.getName()));
                final long timestamp = file2.lastModified();
                LogFileService.log.info((Object)("time : " + startTimestamp + " " + timestamp + " " + endTimestamp));
                if (timestamp > startTimestamp && timestamp < endTimestamp && file2.length() > 0L) {
                    list.add(file2.getName());
                    LogFileService.log.info((Object)"found");
                }
            }
        }
        return list;
    }
    
    public List getBatchLogFileList(final Date day, final int count) {
        final File f = new File("../BatchProcessor/log/");
        if (day != null) {
            LogFileService.log.info((Object)("Get Batch Log files for date = " + LogFileService.sdf.format(day)));
        }
        final Vector list = new Vector();
        int numbers = 10;
        if (count > 0) {
            numbers = count;
        }
        final File[] files = f.listFiles(new RegAuditFilenameFilter());
        Arrays.sort(files, new FileDateComparator());
        if (day == null) {
            for (int i = 0; i < numbers; ++i) {
                if (i >= files.length) {
                    break;
                }
                final File file = files[i];
                if (file.length() > 0L) {
                    list.add(new String(file.getName()));
                }
            }
        }
        else {
            final Calendar start = Calendar.getInstance();
            start.setTime(day);
            start.set(11, 0);
            start.set(12, 0);
            start.set(13, 0);
            final long startTimestamp = start.getTimeInMillis();
            final Calendar end = Calendar.getInstance();
            end.setTime(day);
            end.set(11, 23);
            end.set(12, 59);
            end.set(13, 59);
            final long endTimestamp = end.getTimeInMillis();
            final int j = 0;
            for (int k = 0; k < numbers && k < files.length; ++k) {
                final File file2 = files[k];
                LogFileService.log.info((Object)("process file " + file2.getName()));
                final long timestamp = file2.lastModified();
                LogFileService.log.info((Object)("time : " + startTimestamp + " " + timestamp + " " + endTimestamp));
                if (timestamp > startTimestamp && timestamp < endTimestamp && file2.length() > 0L) {
                    list.add(file2.getName());
                    LogFileService.log.info((Object)"found");
                }
            }
        }
        return list;
    }
    
    public List getLogFileList(final Date day, final int count) {
        final File f = new File("./log/");
        if (day != null) {
            LogFileService.log.info((Object)("Get Log files for date = " + LogFileService.sdf.format(day)));
        }
        final Vector list = new Vector();
        int numbers = 10;
        if (count > 0) {
            numbers = count;
        }
        final File[] files = f.listFiles(new AFISFilenameFilter());
        Arrays.sort(files, new FileDateComparator());
        if (day == null) {
            for (int i = 0; i < numbers; ++i) {
                if (i >= files.length) {
                    break;
                }
                final File file = files[i];
                if (file.length() > 0L) {
                    list.add(new String(file.getName()));
                }
            }
        }
        else {
            final Calendar start = Calendar.getInstance();
            start.setTime(day);
            start.set(11, 0);
            start.set(12, 0);
            start.set(13, 0);
            final long startTimestamp = start.getTimeInMillis();
            final Calendar end = Calendar.getInstance();
            end.setTime(day);
            end.set(11, 23);
            end.set(12, 59);
            end.set(13, 59);
            final long endTimestamp = end.getTimeInMillis();
            final int j = 0;
            for (int k = 0; k < numbers && k < files.length; ++k) {
                final File file2 = files[k];
                LogFileService.log.info((Object)("process file " + file2.getName()));
                final long timestamp = file2.lastModified();
                LogFileService.log.info((Object)("time : " + startTimestamp + " " + timestamp + " " + endTimestamp));
                if (timestamp > startTimestamp && timestamp < endTimestamp && file2.length() > 0L) {
                    list.add(file2.getName());
                    LogFileService.log.info((Object)"found");
                }
            }
        }
        return list;
    }
    
    public List getAccessFileList(final Date day, final int count) {
        final File f = new File("./log/");
        if (day != null) {
            LogFileService.log.info((Object)("Get Log files for date = " + LogFileService.sdf.format(day)));
        }
        final Vector list = new Vector();
        int numbers = 10;
        if (count > 0) {
            numbers = count;
        }
        final File[] files = f.listFiles(new AccessAuditFilenameFilter());
        Arrays.sort(files, new FileDateComparator());
        if (day == null) {
            for (int i = 0; i < numbers; ++i) {
                if (i >= files.length) {
                    break;
                }
                final File file = files[i];
                if (file.length() > 0L) {
                    list.add(new String(file.getName()));
                }
            }
        }
        else {
            final Calendar start = Calendar.getInstance();
            start.setTime(day);
            start.set(11, 0);
            start.set(12, 0);
            start.set(13, 0);
            final long startTimestamp = start.getTimeInMillis();
            final Calendar end = Calendar.getInstance();
            end.setTime(day);
            end.set(11, 23);
            end.set(12, 59);
            end.set(13, 59);
            final long endTimestamp = end.getTimeInMillis();
            final int j = 0;
            for (int k = 0; k < numbers && k < files.length; ++k) {
                final File file2 = files[k];
                LogFileService.log.info((Object)("process file " + file2.getName()));
                final long timestamp = file2.lastModified();
                LogFileService.log.info((Object)("time : " + startTimestamp + " " + timestamp + " " + endTimestamp));
                if (timestamp > startTimestamp && timestamp < endTimestamp && file2.length() > 0L) {
                    list.add(file2.getName());
                    LogFileService.log.info((Object)"found");
                }
            }
        }
        return list;
    }
    
    public String getLogFile(final String filename) {
        final String curDir = System.getProperty("user.dir");
        final File f = new File("./log/" + filename);
        LogFileService.log.info((Object)("get log file " + f.getAbsolutePath() + " " + filename));
        final StringBuffer buffer = new StringBuffer();
        if (f.exists()) {
            try {
                final FileReader r = new FileReader(f);
                final BufferedReader br = new BufferedReader(r);
                for (String t = br.readLine(); t != null; t = br.readLine()) {
                    buffer.append(t);
                    buffer.append("\r\n");
                }
                br.close();
                r.close();
            }
            catch (Exception e) {
                LogFileService.log.error((Object)"Error reading log file");
            }
        }
        else {
            LogFileService.log.error((Object)("File " + filename + " do not exists"));
        }
        return buffer.toString();
    }
    
    public String getAuditLogFile(final String filename) {
        final File f = new File("./audit/" + filename);
        LogFileService.log.info((Object)("get audit log file " + f.getAbsolutePath() + " " + filename));
        final StringBuffer buffer = new StringBuffer();
        if (f.exists()) {
            try {
                final FileReader r = new FileReader(f);
                final BufferedReader br = new BufferedReader(r);
                for (String t = br.readLine(); t != null; t = br.readLine()) {
                    buffer.append(t);
                    buffer.append("\r\n");
                }
                br.close();
                r.close();
            }
            catch (Exception e) {
                LogFileService.log.error((Object)"Error reading log file");
            }
        }
        return buffer.toString();
    }
    
    public String getBatchVerifyWSLogFile(final String filename) {
        final File f = new File("C:\\BatchVerifyWS\\Log\\" + filename);
        LogFileService.log.info((Object)("get BatchVerifyWS log file " + f.getAbsolutePath() + " " + filename));
        final StringBuffer buffer = new StringBuffer();
        if (f.exists()) {
            try {
                final FileReader r = new FileReader(f);
                final BufferedReader br = new BufferedReader(r);
                for (String t = br.readLine(); t != null; t = br.readLine()) {
                    buffer.append(t);
                    buffer.append("\r\n");
                }
                br.close();
                r.close();
            }
            catch (Exception e) {
                LogFileService.log.error((Object)"Error reading log file");
            }
        }
        return buffer.toString();
    }
    
    public String getBatchLogFile(final String filename) {
        final File f = new File("../BatchProcessor/log/" + filename);
        final StringBuffer buffer = new StringBuffer();
        if (f.exists()) {
            try {
                final FileReader r = new FileReader(f);
                final BufferedReader br = new BufferedReader(r);
                for (String t = br.readLine(); t != null; t = br.readLine()) {
                    buffer.append(t);
                    buffer.append("\r\n");
                }
                br.close();
                r.close();
            }
            catch (Exception e) {
                LogFileService.log.error((Object)"Error reading log file");
            }
        }
        return buffer.toString();
    }
    
    public String getBatchRunLogFile(final String filename) {
        final File f = new File("../BatchProcessor/batchLog/" + filename);
        final StringBuffer buffer = new StringBuffer();
        if (f.exists()) {
            try {
                final FileReader r = new FileReader(f);
                final BufferedReader br = new BufferedReader(r);
                for (String t = br.readLine(); t != null; t = br.readLine()) {
                    buffer.append(t);
                    buffer.append("\r\n");
                }
                br.close();
                r.close();
            }
            catch (Exception e) {
                LogFileService.log.error((Object)"Error reading log file");
            }
        }
        return buffer.toString();
    }
    
    public List getBatchRunStatus(final Date start, final int days) {
        LogFileService.log.info((Object)("Get Batch status start date " + LogFileService.sdf.format(start) + " num Days " + days));
        final ApplicationContext ctx = AppContext.getApplicationContext();
        List list = null;
        final BatchStatusDao dao = (BatchStatusDao)ctx.getBean("batchStatusService");
        if (start != null) {
            final Calendar end = Calendar.getInstance();
            end.setTime(start);
            end.set(11, 23);
            end.set(12, 59);
            end.set(13, 59);
            list = dao.getRecentBatchStatus(end.getTime(), days);
        }
        else {
            list = dao.getRecentBatchStatus(days);
        }
        return list;
    }
    
    public List getStatsList(final Date start, final int days) {
        LogFileService.log.info((Object)("getStatsList " + start + " days " + days));
        final Calendar cs = Calendar.getInstance();
        cs.setTime(start);
        cs.set(11, 23);
        cs.set(12, 59);
        cs.set(13, 59);
        final Calendar ds = Calendar.getInstance();
        ds.setTime(start);
        ds.set(11, 23);
        ds.set(12, 59);
        ds.set(13, 59);
        ds.add(5, -days);
        LogFileService.log.info((Object)("end " + cs.getTime() + " start " + ds.getTime()));
        final ApplicationContext ctx = AppContext.getApplicationContext();
        final StatisticsDao eDao = (StatisticsDao)ctx.getBean("statsDAO");
        final List list = eDao.getStatistics(ds.getTime(), cs.getTime());
        LogFileService.log.info((Object)("recent status count =" + list.size()));
        for (int i = 0; i < list.size(); ++i) {
            final Statistics mmm = (Statistics)list.get(i);
            LogFileService.log.info((Object)("retrieved " + mmm.getFetchTotal() + " " + mmm.getFetchSuccess() + " " + mmm.getRegTotal() + " " + mmm.getRegSuccess()));
        }
        return list;
    }
    
    public static void main(final String[] argv) {
        final LogFileService s = new LogFileService();
        final Date today = new Date();
        List ff = s.getLogFileList(null, 0);
        for (int i = 0; i < ff.size(); ++i) {
            LogFileService.log.info((Object)("File " + ff.get(i)));
        }
        ff = s.getAuditRegLogFileList(null, 0);
        for (int i = 0; i < ff.size(); ++i) {
            LogFileService.log.info((Object)("File " + ff.get(i)));
        }
        ff = s.getAuditFetchLogFileList(null, 0);
        for (int i = 0; i < ff.size(); ++i) {
            LogFileService.log.info((Object)("File " + ff.get(i)));
        }
    }
}
