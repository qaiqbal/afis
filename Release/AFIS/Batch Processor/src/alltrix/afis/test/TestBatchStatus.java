// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.test;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationContext;

import alltrix.AppContext;
import alltrix.afis.dao.BatchStatusDao;
import alltrix.afis.model.BatchStatus;

public class TestBatchStatus
{
    static Log log;
    ApplicationContext ctx;
    BatchStatusDao eDao;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = TestBatchStatus.class$0) == null) {
            try {
                class$0 = (TestBatchStatus.class$0 = Class.forName("alltrix.afis.test.TestEPFMember"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        TestBatchStatus.log = LogFactory.getLog(class$0);
    }
    
    public void init() {
        this.ctx = AppContext.getApplicationContext();
        this.eDao = (BatchStatusDao)this.ctx.getBean("batchStatusService");
    }
    
    public void getCount() {
        final List list = this.eDao.getRecentBatchStatus(10);
        TestBatchStatus.log.info((Object)("count =" + list.size()));
        for (int i = 0; i < list.size(); ++i) {
            final BatchStatus mmm = (BatchStatus)list.get(i);
            TestBatchStatus.log.info((Object)("retrieved " + mmm.getServerName() + " " + mmm.getBatchFilename() + " " + mmm.getStatusCode() + " " + mmm.getCount() + " " + mmm.getBatchLogFilename()));
        }
    }
    
    public void deleteAll() {
        this.eDao.deleteAll();
    }
    
    public void getRecentStatus(final Date start, final int days) {
        final List list = this.eDao.getRecentBatchStatus(start, days);
        TestBatchStatus.log.info((Object)("recent status count =" + list.size()));
        for (int i = 0; i < list.size(); ++i) {
            final BatchStatus mmm = (BatchStatus)list.get(i);
            TestBatchStatus.log.info((Object)("retrieved " + mmm.getServerName() + " " + mmm.getBatchFilename() + " " + mmm.getStatusCode() + " " + mmm.getCount() + " " + mmm.getBatchLogFilename()));
        }
    }
    
    public static void main(final String[] argv) {
        final TestBatchStatus tt = new TestBatchStatus();
        tt.init();
        tt.getCount();
        tt.getRecentStatus(new Date(), 10);
    }
}
