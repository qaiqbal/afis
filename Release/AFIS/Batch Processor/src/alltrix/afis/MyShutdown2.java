// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

class MyShutdown2 extends Thread
{
    static Log log;
    Application2 app;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = MyShutdown2.class$0) == null) {
            try {
                class$0 = (MyShutdown2.class$0 = Class.forName("alltrix.afis.Application2"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        MyShutdown2.log = LogFactory.getLog(class$0);
    }
    
    public MyShutdown2(final Application2 app) {
        this.app = app;
    }
    
    public void run() {
        MyShutdown2.log.info((Object)"Shutting down...");
        try {
            this.app.stop();
        }
        catch (Exception e) {
            MyShutdown2.log.error((Object)"shutdown", (Throwable)e);
        }
    }
}
