// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.dao;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.orm.hibernate3.HibernateCallback;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import alltrix.afis.model.DTVerifyStatus;

public class DtVerifyStatusDao extends HibernateDaoSupport
{
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = DtVerifyStatusDao.class$0) == null) {
            try {
                class$0 = (DtVerifyStatusDao.class$0 = Class.forName("alltrix.afis.dao.DtVerifyStatusDao"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        DtVerifyStatusDao.log = LogFactory.getLog(class$0);
    }
    
    public List getStatistics() {
        return this.getHibernateTemplate().find("from DTVerifyStatus");
    }
    
    public void saveStatus(final DTVerifyStatus lm) {
        this.getHibernateTemplate().saveOrUpdate((Object)lm);
        if (DtVerifyStatusDao.log.isDebugEnabled()) {
            DtVerifyStatusDao.log.debug((Object)("save BatchStatus " + lm.getBatchCompleted() + " " + lm.getServerName()));
        }
    }
    
    public DTVerifyStatus getBatchStatus(final String serverName) {
        final List result = this.getHibernateTemplate().find("from DTVerifyStatus s where s.serverName=?", (Object)serverName);
        if (result.size() == 0) {
            return null;
        }
        return (DTVerifyStatus)result.get(0);
    }
    
    public List getRecentDTVerifyStatus(final int days) {
        final Session session = this.getSession();
        final Calendar c = Calendar.getInstance();
        final Calendar d = Calendar.getInstance();
        final int deduct = 0 - days;
        d.add(5, deduct);
        final Query q = session.createQuery("from DTVerifyStatus n where n.batchCompleted>=:starttime and n.batchCompleted<=:endtime order by n.batchCompleted desc");
        q.setTimestamp("starttime", d.getTime());
        q.setTimestamp("endtime", c.getTime());
        final List l = q.list();
        session.close();
        return l;
    }
    
    public DTVerifyStatus getLatestDTVerifyStatus() {
        final Session session = this.getSession();
        final Query q = session.createQuery("from DTVerifyStatus n order by n.batchCompleted desc");
        q.setMaxResults(1);
        final List l = q.list();
        session.close();
        if (l.size() == 1) {
            return (DTVerifyStatus)l.get(0);
        }
        return null;
    }
    
    public List getRecentDTVerifyStatus(final Date date, final int days) {
        final Session session = this.getSession();
        final Calendar c = Calendar.getInstance();
        c.setTime(date);
        final Calendar d = Calendar.getInstance();
        d.setTime(date);
        final int deduct = 0 - days;
        d.add(5, deduct);
        final Query q = session.createQuery("from DTVerifyStatus n where n.batchCompleted>=:starttime and n.batchCompleted<=:endtime order by n.batchCompleted desc");
        q.setTimestamp("starttime", d.getTime());
        q.setTimestamp("endtime", c.getTime());
        final List l = q.list();
        session.close();
        return l;
    }
    
    public void deleteAll() {
        final HibernateCallback callback = (HibernateCallback)new HibernateCallback() {
            public Object doInHibernate(final Session session) throws HibernateException {
                final String query = "delete DTVerifyStatus";
                final Query queryObject = session.createQuery(query);
                queryObject.executeUpdate();
                return null;
            }
        };
        this.getHibernateTemplate().execute(callback);
    }
}
