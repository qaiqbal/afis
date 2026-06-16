// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.test;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import alltrix.afis.web.DateFormatException;

public class TestDate
{
    Pattern datePattern;
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = TestDate.class$0) == null) {
            try {
                class$0 = (TestDate.class$0 = Class.forName("alltrix.afis.test.TestDate"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        TestDate.log = LogFactory.getLog(class$0);
    }
    
    public TestDate() {
        this.datePattern = Pattern.compile("\\d\\d\\d\\d\\d\\d\\d\\d");
    }
    
    public Date parseValidateDate(final String v) throws DateFormatException {
        final Matcher m = this.datePattern.matcher(v);
        Date d = null;
        if (m.matches()) {
            try {
                final int day = Integer.parseInt(v.substring(0, 2));
                final int month = Integer.parseInt(v.substring(2, 4));
                final int year = Integer.parseInt(v.substring(5, v.length()));
                final boolean dateErr = this.checkDays(day, month);
                if (month > 12 || month <= 0) {
                    throw new DateFormatException("Wrong date format, month " + month + " " + v);
                }
                if (dateErr) {
                    throw new DateFormatException("Wrong date format, date " + v);
                }
                final Calendar c = Calendar.getInstance();
                c.set(5, day);
                c.set(2, month - 1);
                c.set(1, year);
                d = c.getTime();
                return d;
            }
            catch (NumberFormatException e) {
                throw new DateFormatException("Wrong date format, number parsing " + v);
            }
//            throw new DateFormatException("Wrong date format, not 8 digits " + v);
        }
        throw new DateFormatException("Wrong date format, not 8 digits " + v);
    }
    
    public boolean checkDays(final int dayofmonth, final int month) {
        final GregorianCalendar gc = new GregorianCalendar();
        gc.set(2, month - 1);
        return dayofmonth > gc.getActualMaximum(5);
    }
    
    public static void main(final String[] argv) {
        final TestDate td = new TestDate();
        final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            Date d = td.parseValidateDate("23062006");
            TestDate.log.info((Object)("23062006 " + sdf.format(d)));
            d = td.parseValidateDate("01052006");
            TestDate.log.info((Object)("01052006 " + sdf.format(d)));
            d = td.parseValidateDate("30042006");
            TestDate.log.info((Object)("30042006 " + sdf.format(d)));
            d = td.parseValidateDate("30152006");
            TestDate.log.info((Object)("30042006 " + sdf.format(d)));
        }
        catch (Exception e) {
            TestDate.log.error((Object)e);
        }
    }
}
