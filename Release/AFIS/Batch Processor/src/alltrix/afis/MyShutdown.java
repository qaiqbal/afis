// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

class MyShutdown extends Thread
{
    static Log log;
    Application app;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = MyShutdown.class$0) == null) {
            try {
                class$0 = (MyShutdown.class$0 = Class.forName("alltrix.afis.Application"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        MyShutdown.log = LogFactory.getLog(class$0);
    }
    
    public MyShutdown(final Application app) {
        this.app = app;
    }
    
    public void run() {
        MyShutdown.log.info((Object)"Shutting down...");
        try {
            this.app.stop();
        }
        catch (Exception e) {
            MyShutdown.log.error((Object)"shutdown", (Throwable)e);
        }
    }
}
