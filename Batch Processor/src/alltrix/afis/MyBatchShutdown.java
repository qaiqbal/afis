// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

class MyBatchShutdown extends Thread
{
    static Log log;
    BatchProcessor app;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = MyBatchShutdown.class$0) == null) {
            try {
                class$0 = (MyBatchShutdown.class$0 = Class.forName("alltrix.afis.Application"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        MyBatchShutdown.log = LogFactory.getLog(class$0);
    }
    
    public MyBatchShutdown(final BatchProcessor app) {
        this.app = app;
    }
    
    public void run() {
        MyBatchShutdown.log.info((Object)"Shutting down...");
        try {
            this.app.stop();
        }
        catch (Exception e) {
            MyBatchShutdown.log.error((Object)"shutdown", (Throwable)e);
        }
    }
}
