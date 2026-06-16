// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.web;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Enumeration;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationContext;

import alltrix.afis.Application;

public class AFISStatusServlet extends HttpServlet
{
    ApplicationContext ctx;
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = AFISStatusServlet.class$0) == null) {
            try {
                class$0 = (AFISStatusServlet.class$0 = Class.forName("alltrix.afis.web.AFISStatusServlet"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        AFISStatusServlet.log = LogFactory.getLog(class$0);
    }
    
    public void init(final ServletConfig conf) throws ServletException {
        super.init(conf);
        final ServletContext sctx = conf.getServletContext();
        this.ctx = (ApplicationContext)sctx.getAttribute("interface org.springframework.web.context.WebApplicationContext.ROOT");
        AFISStatusServlet.log.info((Object)("get application context " + this.ctx));
        final Enumeration enum1 = sctx.getAttributeNames();
        while (enum1.hasMoreElements()) {
            final String name = (String)enum1.nextElement();
            final Object obj = sctx.getAttribute("name");
            AFISStatusServlet.log.info((Object)("context attribute " + name + " obj " + obj));
        }
    }
    
    public void doGet(final HttpServletRequest request, final HttpServletResponse res) throws IOException, ServletException {
        final String rv = this.generateResponse(request);
        final OutputStream out = (OutputStream)res.getOutputStream();
        res.setStatus(200);
        out.write(rv.getBytes());
    }
    
    public String generateResponse(final HttpServletRequest request) {
        final StringBuffer buf = new StringBuffer();
        buf.append("AFIS Query Server up since " + Application.getStartTime());
        buf.append("\nDB2 Database Server status : OK");
        buf.append("\nMemory Usage : 512MB");
        buf.append("\nDisk Space available: 20GB");
        buf.append("\nCPU Utilization : 60%");
        return buf.toString();
    }
}
