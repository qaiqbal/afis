// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.web;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import alltrix.afis.model.AFISStatus;

public class ContextShutdownListener implements ServletContextListener
{
    private ServletContext context;
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = ContextShutdownListener.class$0) == null) {
            try {
                class$0 = (ContextShutdownListener.class$0 = Class.forName("alltrix.afis.web.ContextShutdownListener"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        ContextShutdownListener.log = LogFactory.getLog(class$0);
    }
    
    public ContextShutdownListener() {
        this.context = null;
    }
    
    public void contextDestroyed(final ServletContextEvent event) {
        ContextShutdownListener.log.warn((Object)"AFIS Query Server context destroyed");
        AFISStatus.getINSTANCE().updateStats();
        this.context = null;
    }
    
    public void contextInitialized(final ServletContextEvent event) {
        this.context = event.getServletContext();
        ContextShutdownListener.log.info((Object)"AFIS Query Server context initialized");
    }
}
