// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.dao;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.orm.hibernate3.HibernateCallback;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import alltrix.afis.model.Statistics;

public class StatisticsDao extends HibernateDaoSupport
{
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = StatisticsDao.class$0) == null) {
            try {
                class$0 = (StatisticsDao.class$0 = Class.forName("alltrix.afis.dao.StatisticsDao"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        StatisticsDao.log = LogFactory.getLog(class$0);
    }
    
    public List getStatistics() {
        return this.getHibernateTemplate().find("from Statistics");
    }
    
    public void saveStatistics(final Statistics lm) {
        this.getHibernateTemplate().saveOrUpdate((Object)lm);
        if (StatisticsDao.log.isDebugEnabled()) {
            StatisticsDao.log.debug((Object)("save statistics " + lm.getDay() + " " + lm.getServerName() + " "));
        }
    }
    
    public Statistics getStatistics(final String day, final String serverName) {
        final Session session = this.getSession();
        final Query q = session.createQuery("from Statistics s where s.day=:day and s.serverName=:serverName");
        q.setString("day", day);
        q.setString("serverName", serverName);
        final List l = q.list();
        session.close();
        if (l.size() == 0) {
            return null;
        }
        return (Statistics)l.get(0);
    }
    
    public List getStatistics(final Date start, final Date end) {
        final Session session = this.getSession();
        final Query q = session.createQuery("from Statistics s where s.modified>=:starttime and s.modified <=:endtime");
        q.setTimestamp("starttime", start);
        q.setTimestamp("endtime", end);
        final List l = q.list();
        session.close();
        return l;
    }
    
    public void deleteAll() {
        final HibernateCallback callback = (HibernateCallback)new HibernateCallback() {
            public Object doInHibernate(final Session session) throws HibernateException {
                final String query = "delete Statistics";
                final Query queryObject = session.createQuery(query);
                queryObject.executeUpdate();
                return null;
            }
        };
        this.getHibernateTemplate().execute(callback);
    }
}
