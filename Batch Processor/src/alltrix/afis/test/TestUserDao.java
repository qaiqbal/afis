// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.test;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationContext;

import alltrix.AppContext;
import alltrix.afis.dao.UserDao;
import alltrix.afis.model.User;

public class TestUserDao
{
    static Log log;
    ApplicationContext ctx;
    UserDao eDao;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = TestUserDao.class$0) == null) {
            try {
                class$0 = (TestUserDao.class$0 = Class.forName("alltrix.afis.test.TestUserDao"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        TestUserDao.log = LogFactory.getLog(class$0);
    }
    
    public void init() {
        this.ctx = AppContext.getApplicationContext();
        this.eDao = (UserDao)this.ctx.getBean("userService");
    }
    
    public void getCount() {
        final List list = this.eDao.getUsers();
        TestUserDao.log.info((Object)("count =" + list.size()));
        for (int i = 0; i < list.size(); ++i) {
            final User mmm = (User)list.get(i);
            TestUserDao.log.info((Object)("retrieved " + mmm.getName() + " " + mmm.getPassword()));
        }
    }
    
    public static void main(final String[] argv) {
        final TestUserDao tt = new TestUserDao();
        tt.init();
        tt.getCount();
    }
}
