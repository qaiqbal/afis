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

import alltrix.afis.model.EPFMember2;

public class EPFMemberDao2 extends HibernateDaoSupport
{
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = EPFMemberDao2.class$0) == null) {
            try {
                class$0 = (EPFMemberDao2.class$0 = Class.forName("alltrix.afis.dao.EPFMemberDao2"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        EPFMemberDao2.log = LogFactory.getLog(class$0);
    }
    
    public List getSubscribers() {
        return this.getHibernateTemplate().find("from EPFMember2");
    }
    
    public void saveEPFMemebr(final EPFMember2 lm) {
        this.getHibernateTemplate().saveOrUpdate((Object)lm);
        if (EPFMemberDao2.log.isDebugEnabled()) {
            EPFMemberDao2.log.debug((Object)("save EPFMember2 set to: " + lm.getCIF_NO()));
        }
    }
    
    public EPFMember2 getEPFMember(final String cifNo) {
        final List result = this.getHibernateTemplate().find("from EPFMember2 mem where mem.CIF_NO=?", (Object)cifNo);
        if (result.size() == 0) {
            return null;
        }
        return (EPFMember2)result.get(0);
    }
    
    public List getEPFMemberWithDTVerifyUpdated(final Date start, final Date end) {
        EPFMemberDao2.log.info((Object)"process DTVERIFY updated entries");
        final Session session = this.getSession();
        final Query q = session.createQuery("from EPFMember2 mem where mem.DT_VERIFY>:start and mem.DT_VERIFY<=:end order by mem.DT_VERIFY");
        q.setTimestamp("start", start);
        q.setTimestamp("end", end);
        final List result = q.list();
        session.close();
        final Session sessionR = this.getSession();
        final Query qR = sessionR.createQuery("from EPFMember2 mem where mem.DT_VERIFY_REMOVED>:start and mem.DT_VERIFY_REMOVED<=:end order by mem.DT_VERIFY_REMOVED");
        qR.setTimestamp("start", start);
        qR.setTimestamp("end", end);
        final List resultR = qR.list();
        sessionR.close();
        result.addAll(resultR);
        return result;
    }
    
    public List getAllEPFMemberWithDTVerifyUpdated() {
        final Session session = this.getSession();
        final Query q = session.createQuery("from EPFMember2 mem where mem.DT_VERIFY != null order by mem.DT_VERIFY");
        final List result = q.list();
        session.close();
        final Session sessionR = this.getSession();
        final Query qR = sessionR.createQuery("from EPFMember2 mem where mem.DT_VERIFY_REMOVED!= null order by mem.DT_VERIFY_REMOVED");
        final List resultR = qR.list();
        sessionR.close();
        result.addAll(resultR);
        return result;
    }
    
    public void deleteAll() {
        final HibernateCallback callback = (HibernateCallback)new HibernateCallback() {
            public Object doInHibernate(final Session session) throws HibernateException {
                final String query = "delete EPFMember2";
                final Query queryObject = session.createQuery(query);
                queryObject.executeUpdate();
                return null;
            }
        };
        this.getHibernateTemplate().execute(callback);
    }
}
