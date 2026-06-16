// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.web;

import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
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

import alltrix.afis.model.AFISStatus;

public class AFISStatsServlet extends HttpServlet
{
    ApplicationContext ctx;
    SimpleDateFormat sdf;
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = AFISStatsServlet.class$0) == null) {
            try {
                class$0 = (AFISStatsServlet.class$0 = Class.forName("alltrix.afis.web.AFISStatsServlet"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        AFISStatsServlet.log = LogFactory.getLog(class$0);
    }
    
    public AFISStatsServlet() {
        this.sdf = new SimpleDateFormat("ddMMyy");
    }
    
    public void init(final ServletConfig conf) throws ServletException {
        super.init(conf);
        final ServletContext sctx = conf.getServletContext();
        this.ctx = (ApplicationContext)sctx.getAttribute("interface org.springframework.web.context.WebApplicationContext.ROOT");
        AFISStatsServlet.log.info((Object)("get application context " + this.ctx));
        final Enumeration enum1 = sctx.getAttributeNames();
        while (enum1.hasMoreElements()) {
            final String name = (String)enum1.nextElement();
            final Object obj = sctx.getAttribute("name");
            AFISStatsServlet.log.info((Object)("context attribute " + name + " obj " + obj));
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
        buf.append("Statistics for " + this.sdf.format(new Date()) + " \n");
        buf.append("fetch count/ success\t registration count /success\t \n");
        final AFISStatus status = AFISStatus.getINSTANCE();
        buf.append(status.getTotalQueryRequests());
        buf.append("/" + status.getIntervalSuccessQueryRequests());
        buf.append("\t");
        buf.append(status.getTotalLiveRegistration());
        buf.append("/" + status.getIntervalSuccessLiveRegistration());
        return buf.toString();
    }
}
