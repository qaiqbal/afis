// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.orm.hibernate3.HibernateCallback;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import alltrix.afis.model.EPFMember;

public class EPFMemberDao extends HibernateDaoSupport
{
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = EPFMemberDao.class$0) == null) {
            try {
                class$0 = (EPFMemberDao.class$0 = Class.forName("alltrix.afis.dao.EPFMemberDao"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        EPFMemberDao.log = LogFactory.getLog(class$0);
    }
    
    public List getSubscribers() {
        return this.getHibernateTemplate().find("from EPFMember");
    }
    
    public void saveEPFMemebr(final EPFMember lm) {
        this.getHibernateTemplate().saveOrUpdate((Object)lm);
        if (EPFMemberDao.log.isDebugEnabled()) {
            EPFMemberDao.log.debug((Object)("EPFMember set to: " + lm.getCIF_NO()));
        }
    }
    
    public EPFMember getEPFMember(final String cifNo) {
        final List result = this.getHibernateTemplate().find("from EPFMember mem where mem.CIF_NO=?", (Object)cifNo);
        if (result.size() == 0) {
            return null;
        }
        return (EPFMember)result.get(0);
    }
    
    public void deleteAll() {
        final HibernateCallback callback = (HibernateCallback)new HibernateCallback() {
            public Object doInHibernate(final Session session) throws HibernateException {
                final String query = "delete Subscriber";
                final Query queryObject = session.createQuery(query);
                queryObject.executeUpdate();
                return null;
            }
        };
        this.getHibernateTemplate().execute(callback);
    }
}
