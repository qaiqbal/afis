// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

class MyDTShutdown extends Thread
{
    static Log log;
    DTVerifyReportProcessor2 app;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = MyDTShutdown.class$0) == null) {
            try {
                class$0 = (MyDTShutdown.class$0 = Class.forName("alltrix.afis.Application"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        MyDTShutdown.log = LogFactory.getLog(class$0);
    }
    
    public MyDTShutdown(final DTVerifyReportProcessor2 app) {
        this.app = app;
    }
    
    public void run() {
        MyDTShutdown.log.info((Object)"Shutting down...");
        try {
            this.app.stop();
        }
        catch (Exception e) {
            MyDTShutdown.log.error((Object)"shutdown", (Throwable)e);
        }
    }
}
