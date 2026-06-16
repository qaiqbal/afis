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

import alltrix.afis.model.BatchStatus;

public class BatchStatusDao extends HibernateDaoSupport
{
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = BatchStatusDao.class$0) == null) {
            try {
                class$0 = (BatchStatusDao.class$0 = Class.forName("alltrix.afis.dao.UserDao"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        BatchStatusDao.log = LogFactory.getLog(class$0);
    }
    
    public List getStatistics() {
        return this.getHibernateTemplate().find("from BatchStatus");
    }
    
    public void saveBatchStatus(final BatchStatus lm) {
        this.getHibernateTemplate().saveOrUpdate((Object)lm);
        if (BatchStatusDao.log.isDebugEnabled()) {
            BatchStatusDao.log.debug((Object)("save BatchStatus " + lm.getBatchFilename()));
        }
    }
    
    public BatchStatus getBatchStatus(final String name) {
        final List result = this.getHibernateTemplate().find("from BatchStatus s where s.batchFilename=?", (Object)name);
        if (result.size() == 0) {
            return null;
        }
        return (BatchStatus)result.get(0);
    }
    
    public List getRecentBatchStatus(final int days) {
        final Session session = this.getSession();
        final Calendar c = Calendar.getInstance();
        final Calendar d = Calendar.getInstance();
        final int deduct = 0 - days;
        d.add(5, deduct);
        final Query q = session.createQuery("from BatchStatus n where n.processed>=:starttime and n.processed<=:endtime order by n.processed desc");
        q.setTimestamp("starttime", d.getTime());
        q.setTimestamp("endtime", c.getTime());
        final List l = q.list();
        session.close();
        return l;
    }
    
    public List getRecentBatchStatus(final Date date, final int days) {
        final Session session = this.getSession();
        final Calendar c = Calendar.getInstance();
        c.setTime(date);
        final Calendar d = Calendar.getInstance();
        d.setTime(date);
        final int deduct = 0 - days;
        d.add(5, deduct);
        final Query q = session.createQuery("from BatchStatus n where n.processed>=:starttime and n.processed<=:endtime order by n.processed desc");
        q.setTimestamp("starttime", d.getTime());
        q.setTimestamp("endtime", c.getTime());
        final List l = q.list();
        session.close();
        return l;
    }
    
    public void deleteAll() {
        final HibernateCallback callback = (HibernateCallback)new HibernateCallback() {
            public Object doInHibernate(final Session session) throws HibernateException {
                final String query = "delete BatchStatus";
                final Query queryObject = session.createQuery(query);
                queryObject.executeUpdate();
                return null;
            }
        };
        this.getHibernateTemplate().execute(callback);
    }
}
