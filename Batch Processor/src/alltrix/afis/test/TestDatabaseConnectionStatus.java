// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.test;

import java.sql.Connection;
import java.sql.SQLException;

import org.apache.commons.dbcp.BasicDataSource;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationContext;

import alltrix.AppContext;

public class TestDatabaseConnectionStatus
{
    static Log log;
    ApplicationContext ctx;
    BasicDataSource ds;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = TestDatabaseConnectionStatus.class$0) == null) {
            try {
                class$0 = (TestDatabaseConnectionStatus.class$0 = Class.forName("alltrix.afis.test.TestEPFMember"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        TestDatabaseConnectionStatus.log = LogFactory.getLog(class$0);
    }
    
    public void init() {
        this.ctx = AppContext.getApplicationContext();
        this.ds = (BasicDataSource)this.ctx.getBean("dataSource");
    }
    
    public void getStatus() {
        try {
            final Connection conn = this.ds.getConnection();
        }
        catch (SQLException e) {
            TestDatabaseConnectionStatus.log.error((Object)"SQL Error", (Throwable)e);
        }
    }
    
    public static void main(final String[] args) {
        final TestDatabaseConnectionStatus s = new TestDatabaseConnectionStatus();
        s.init();
        s.getStatus();
    }
}
