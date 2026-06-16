// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.test;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.log4j.Appender;
import org.apache.log4j.FileAppender;
import org.apache.log4j.Layout;
import org.apache.log4j.Logger;
import org.apache.log4j.PatternLayout;

public class TestLog4J
{
    public static void main(final String[] args) {
        final String fname = "123";
        final String logDir = "./log";
        final Date now = new Date();
        final SimpleDateFormat timeStamp = new SimpleDateFormat("yyMMdd-HHmmss.SSS");
        final String lname = String.valueOf(fname) + "_" + timeStamp.format(now);
        final Logger llog = Logger.getLogger(lname);
        llog.setAdditivity(false);
        final Layout layout = (Layout)new PatternLayout("%d [%p] - %m%n");
        final String nn = String.valueOf(logDir) + "/" + lname;
        try {
            final FileAppender fa = new FileAppender(layout, nn);
            fa.setName("aaa");
            llog.addAppender((Appender)fa);
            llog.info((Object)"12345678");
            Logger.shutdown();
            fa.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
