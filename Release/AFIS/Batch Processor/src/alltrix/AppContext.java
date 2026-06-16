// 
// Decompiled by Procyon v0.5.36
// 

package alltrix;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppContext
{
    private static ApplicationContext ctx;
    
    static {
        AppContext.ctx = null;
    }
    
    private AppContext() {
    }
    
    public static ApplicationContext getApplicationContext() {
        if (AppContext.ctx == null) {
            final String[] paths = { "applicationContext.xml" };
            AppContext.ctx = (ApplicationContext)new ClassPathXmlApplicationContext(paths);
        }
        return AppContext.ctx;
    }
}
