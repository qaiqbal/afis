// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.test;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationContext;

import alltrix.AppContext;
import alltrix.afis.dao.StatisticsDao;
import alltrix.afis.model.Statistics;

public class TestStats
{
    static Log log;
    ApplicationContext ctx;
    StatisticsDao eDao;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = TestStats.class$0) == null) {
            try {
                class$0 = (TestStats.class$0 = Class.forName("alltrix.afis.test.TestEPFMember"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        TestStats.log = LogFactory.getLog(class$0);
    }
    
    public void init() {
        this.ctx = AppContext.getApplicationContext();
        this.eDao = (StatisticsDao)this.ctx.getBean("statsDAO");
    }
    
    public void getCount() {
        final List list = this.eDao.getStatistics();
        TestStats.log.info((Object)("count =" + list.size()));
        for (int i = 0; i < list.size(); ++i) {
            final Statistics mmm = (Statistics)list.get(i);
            TestStats.log.info((Object)("retrieved " + mmm.getServerName() + " " + mmm.getDay() + " " + mmm.getFetchTotal() + " " + mmm.getFetchSuccess() + " " + mmm.getRegTotal() + " " + mmm.getRegSuccess() + " " + mmm.getModified()));
        }
    }
    
    public void deleteAll() {
        this.eDao.deleteAll();
    }
    
    public void getRecentStats(final Date start, final Date end) {
        final List list = this.eDao.getStatistics(start, end);
        TestStats.log.info((Object)("recent status count =" + list.size()));
        for (int i = 0; i < list.size(); ++i) {
            final Statistics mmm = (Statistics)list.get(i);
            TestStats.log.info((Object)("retrieved " + mmm.getFetchTotal() + " " + mmm.getFetchSuccess() + " " + mmm.getRegTotal() + " " + mmm.getRegSuccess()));
        }
    }
    
    public void createStat(final String day, final String name) {
        final Statistics s = new Statistics();
        s.setDay(day);
        s.setServerName(name);
        this.eDao.saveStatistics(s);
    }
    
    public void getStat(final String day, final String serverName) {
        final Statistics mmm = this.eDao.getStatistics(day, serverName);
        if (mmm != null) {
            TestStats.log.info((Object)("retrieved " + mmm.getServerName() + " " + mmm.getFetchTotal() + " " + mmm.getFetchSuccess() + " " + mmm.getRegTotal() + " " + mmm.getRegSuccess()));
        }
    }
    
    public void getAllStats() {
        final List list = this.eDao.getStatistics();
        TestStats.log.info((Object)("recent status count =" + list.size()));
        for (int i = 0; i < list.size(); ++i) {
            final Statistics mmm = (Statistics)list.get(i);
            TestStats.log.info((Object)("retrieved serverName =[" + mmm.getServerName() + "] " + mmm.getFetchTotal() + " " + mmm.getFetchSuccess() + " " + mmm.getRegTotal() + " " + mmm.getRegSuccess()));
        }
    }
    
    public static void main(final String[] argv) {
        final TestStats tt = new TestStats();
        tt.init();
        tt.getCount();
        final Calendar start = Calendar.getInstance();
        start.add(5, -5);
        final Date end = new Date();
        tt.getStat("291206", "replaceMe");
    }
}
