// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis;

import java.net.InetAddress;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.catalina.Container;
import org.apache.catalina.Context;
import org.apache.catalina.Engine;
import org.apache.catalina.Host;
import org.apache.catalina.connector.Connector;
import org.apache.catalina.startup.Embedded;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationContext;

import alltrix.AppContext;

public class Application2 implements Runnable
{
    static Log log;
    String path;
    Embedded embedded;
    Host host;
    InetAddress addr;
    ApplicationContext ctx;
    static Date startTime;
    static SimpleDateFormat sdf;
    static SimpleDateFormat sdf2;
    Thread thread;
    boolean stop;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = Application2.class$0) == null) {
            try {
                class$0 = (Application2.class$0 = Class.forName("alltrix.afis.Application2"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        Application2.log = LogFactory.getLog(class$0);
    }
    
    public Application2() {
        this.embedded = null;
        this.host = null;
        this.addr = null;
        this.stop = false;
    }
    
    public String getPath() {
        return this.path;
    }
    
    public void setPath(final String path) {
        this.path = path;
    }
    
    public void start() throws Exception {
        this.ctx = AppContext.getApplicationContext();
        Application2.sdf = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
        Application2.sdf2 = new SimpleDateFormat("ddMMyy");
        Application2.startTime = new Date();
        Engine engine = null;
        System.setProperty("catalina.home", this.getPath());
        this.embedded = new Embedded();
        engine = this.embedded.createEngine();
        engine.setDefaultHost("localhost");
        engine.setName("afis");
        engine.addChild((Container)(this.host = this.embedded.createHost("localhost", String.valueOf(this.getPath()) + "/webapps")));
        final Context context = this.embedded.createContext("/afis", String.valueOf(this.getPath()) + "\\webapps\\afis");
        Application2.log.info((Object)("*** Context path " + context.getPath() + " doc base " + context.getDocBase()));
        this.host.addChild((Container)context);
        this.embedded.addEngine(engine);
        final Connector c = this.embedded.createConnector((String)null, 18080, false);
        this.embedded.addConnector(c);
        this.embedded.start();
        final MyShutdown2 sh = new MyShutdown2(this);
        Runtime.getRuntime().addShutdownHook(sh);
        (this.thread = new Thread(this)).start();
        Application2.log.info((Object)("AFIS Query Server started at " + Application2.sdf.format(Application2.startTime)));
    }
    
    public void stop() throws Exception {
        if (this.embedded != null) {
            this.embedded.stop();
        }
        this.stop = true;
        this.thread.interrupt();
    }
    
    public void run() {
        while (!this.stop) {
            try {
                Thread.sleep(300000L);
            }
            catch (Exception ex) {}
        }
    }
    
    public void registerWAR(final String contextPath, final URL warFile) throws Exception {
        if (contextPath == null || warFile == null) {
            throw new Exception("Invalid parameter");
        }
    }
    
    public static String getStartTime() {
        return Application2.sdf.format(Application2.startTime);
    }
    
    public static void main(final String[] argv) {
        final Application2 a = new Application2();
        final String curDir = System.getProperty("user.dir");
        Application2.log.info((Object)("current dir " + curDir));
        a.setPath(curDir);
        try {
            a.start();
            final URL url = new URL("file:" + curDir + "/webapps/afis");
            a.registerWAR("/afis", url);
        }
        catch (Exception ex) {}
    }
}
