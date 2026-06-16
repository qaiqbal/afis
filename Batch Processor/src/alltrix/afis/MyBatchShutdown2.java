// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

class MyBatchShutdown2 extends Thread
{
    static Log log;
    BatchPreProcessor app;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = MyBatchShutdown2.class$0) == null) {
            try {
                class$0 = (MyBatchShutdown2.class$0 = Class.forName("alltrix.afis.Application"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        MyBatchShutdown2.log = LogFactory.getLog(class$0);
    }
    
    public MyBatchShutdown2(final BatchPreProcessor app) {
        this.app = app;
    }
    
    public void run() {
        MyBatchShutdown2.log.info((Object)"Shutting down...");
        try {
            this.app.stop();
        }
        catch (Exception e) {
            MyBatchShutdown2.log.error((Object)"shutdown", (Throwable)e);
        }
    }
}
