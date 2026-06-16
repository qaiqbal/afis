// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.service;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import alltrix.afis.dao.StatisticsDao;
import alltrix.afis.model.Statistics;

public class StatisticsService
{
    StatisticsDao dao;
    static Statistics STATS;
    SimpleDateFormat sdf;
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = StatisticsService.class$0) == null) {
            try {
                class$0 = (StatisticsService.class$0 = Class.forName("alltrix.afis.service.StatisticsService"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        StatisticsService.log = LogFactory.getLog(class$0);
    }
    
    public StatisticsService() {
        this.sdf = new SimpleDateFormat("ddMMyy");
    }
    
    public void updateFetchStatistics(final int fetchCount, final int fetchSuccess) {
        StatisticsService.STATS.addFetch(fetchCount, fetchSuccess);
    }
    
    public void updateRegStatistics(final int regCount, final int regSuccess) {
        StatisticsService.STATS.addReg(regCount, regSuccess);
    }
    
    public void updateBatchStatistics(final int batchCount, final int batchSuccess) {
        StatisticsService.STATS.addBatch(batchCount, batchSuccess);
    }
    
    public Statistics getStatistics(final String date, final String serverName) {
        this.dao.saveStatistics(StatisticsService.STATS);
        return this.dao.getStatistics(date, serverName);
    }
    
    public void createStats(final String day, final String serverName) {
        Statistics s = this.dao.getStatistics(day, serverName);
        if (s == null) {
            s = new Statistics();
            s.setDay(day);
            s.setServerName(serverName);
            s.setModified(new Date());
            StatisticsService.log.info((Object)("create and save new stats " + day + " " + serverName));
            this.dao.saveStatistics(s);
        }
        else {
            StatisticsService.log.info((Object)("existing stats found " + s.getDay() + " " + s.getServerName()));
        }
        StatisticsService.STATS = s;
    }
    
    public void createStats(final Date day, final String serverName) {
        this.createStats(this.sdf.format(day), serverName);
    }
    
    public void createStats(final String serverName) {
        this.createStats(this.sdf.format(new Date()), serverName);
    }
    
    public void save(final String serverName) {
        final Date d = new Date();
        final String f = this.sdf.format(d);
        if (!f.equalsIgnoreCase(StatisticsService.STATS.getDay())) {
            StatisticsService.STATS.setModified(new Date());
            this.dao.saveStatistics(StatisticsService.STATS);
            this.createStats(f, serverName);
        }
        else {
            StatisticsService.STATS.setModified(new Date());
            this.dao.saveStatistics(StatisticsService.STATS);
        }
    }
    
    public StatisticsDao getDao() {
        return this.dao;
    }
    
    public void setDao(final StatisticsDao dao) {
        this.dao = dao;
    }
}
