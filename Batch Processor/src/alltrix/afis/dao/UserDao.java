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

import alltrix.afis.model.User;

public class UserDao extends HibernateDaoSupport
{
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = UserDao.class$0) == null) {
            try {
                class$0 = (UserDao.class$0 = Class.forName("alltrix.afis.dao.UserDao"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        UserDao.log = LogFactory.getLog(class$0);
    }
    
    public List getUsers() {
        return this.getHibernateTemplate().find("from User");
    }
    
    public void saveUser(final User lm) {
        this.getHibernateTemplate().saveOrUpdate((Object)lm);
        if (UserDao.log.isDebugEnabled()) {
            UserDao.log.debug((Object)("save user " + lm.getName()));
        }
    }
    
    public User getUser(final String name) {
        final List result = this.getHibernateTemplate().find("from User s where s.name=?", (Object)name);
        if (result.size() == 0) {
            return null;
        }
        return (User)result.get(0);
    }
    
    public User getUserById(final String id) {
        final List result = this.getHibernateTemplate().find("from User s where s.id=?", (Object)id);
        if (result.size() == 0) {
            return null;
        }
        return (User)result.get(0);
    }
    
    public void deleteAll() {
        final HibernateCallback callback = (HibernateCallback)new HibernateCallback() {
            public Object doInHibernate(final Session session) throws HibernateException {
                final String query = "delete User";
                final Query queryObject = session.createQuery(query);
                queryObject.executeUpdate();
                return null;
            }
        };
        this.getHibernateTemplate().execute(callback);
    }
    
    public void deleteUser(final String userId) {
        UserDao.log.info((Object)("delete user " + userId));
        final Session session = this.getSession();
        final String query = "delete User where id=:userId";
        final Query queryObject = session.createQuery(query);
        queryObject.setString("userId", userId);
        queryObject.executeUpdate();
        session.close();
    }
}
