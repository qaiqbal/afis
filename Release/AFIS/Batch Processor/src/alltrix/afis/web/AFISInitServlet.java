// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.web;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Date;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import alltrix.afis.model.AFISStatus;

public class AFISInitServlet extends HttpServlet
{
    Thread t;
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = AFISInitServlet.class$0) == null) {
            try {
                class$0 = (AFISInitServlet.class$0 = Class.forName("alltrix.afis.web.AFISInitServlet"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        AFISInitServlet.log = LogFactory.getLog(class$0);
    }
    
    public void init(final ServletConfig conf) throws ServletException {
        super.init(conf);
        String name = conf.getInitParameter("ServerName");
        final String diskSize = conf.getInitParameter("DiskSizeGB");
        InetAddress addr = null;
        if (name == null) {
            try {
                addr = InetAddress.getLocalHost();
                final byte[] ipAddr = addr.getAddress();
                final String hostname = name = addr.getHostName();
            }
            catch (UnknownHostException e) {
                name = addr.toString();
            }
        }
        final AFISStatus status = AFISStatus.getINSTANCE();
        status.setServerName(name);
        status.setDiskSize(diskSize);
        status.setStartDate(new Date());
        status.initStats();
        (this.t = new Thread(status)).start();
        AFISInitServlet.log.info((Object)("init servlet started , ServerName=" + name));
    }
}
