// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.test;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import alltrix.afis.model.EPFMember2;

public class Duplicator
{
    static Log log;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = Duplicator.class$0) == null) {
            try {
                class$0 = (Duplicator.class$0 = Class.forName("alltrix.afis.test.Duplicator"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        Duplicator.log = LogFactory.getLog(class$0);
    }
    
    public static void main(final String[] argv) {
        final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
        final File f = new File("./in/ALISBatch_Output.txt");
        final File f2 = new File("./in/ALISBatch_Output_100.txt");
        try {
            final FileInputStream in = new FileInputStream(f);
            final BufferedInputStream bin = new BufferedInputStream(in);
            final StringBuffer buf = new StringBuffer();
            ByteArrayOutputStream bb = new ByteArrayOutputStream();
            final EPFMember2 member = new EPFMember2();
            for (int r = bin.read(), i = 0; r != -1; r = bin.read(), ++i) {
                bb.write(r);
                if (i == 11) {
                    member.setIC_NO(new String(bb.toByteArray()));
                    Duplicator.log.debug((Object)("ic " + member.getIC_NO()));
                    bb = new ByteArrayOutputStream();
                    r = bin.read();
                    ++i;
                    if (r != 32) {
                        Duplicator.log.error((Object)"space expected");
                    }
                }
                if (i == 524) {
                    member.setSTG_LFTMINRaw(bb.toByteArray());
                    Duplicator.log.debug((Object)("left minutiae length" + member.getSTG_LFTMINRaw().length));
                    bb = new ByteArrayOutputStream();
                    r = bin.read();
                    ++i;
                    if (r != 32) {
                        Duplicator.log.error((Object)"space expected");
                    }
                }
                if (i == 1037) {
                    member.setSTG_RGTMINRaw(bb.toByteArray());
                    Duplicator.log.debug((Object)("right minutiae length" + member.getSTG_RGTMINRaw().length));
                    bb = new ByteArrayOutputStream();
                    r = bin.read();
                    ++i;
                    if (r != 32) {
                        Duplicator.log.error((Object)"space expected");
                    }
                }
                if (i == 1040) {
                    member.setLFT_INDICATOR(new String(bb.toByteArray()));
                    Duplicator.log.debug((Object)("left indicator " + member.getLFT_INDICATOR()));
                    bb = new ByteArrayOutputStream();
                    r = bin.read();
                    ++i;
                    if (r != 32) {
                        Duplicator.log.error((Object)"space expected");
                    }
                }
                if (i == 1043) {
                    member.setRGT_INDICATOR(new String(bb.toByteArray()));
                    Duplicator.log.debug((Object)("right indicator " + member.getRGT_INDICATOR()));
                    bb = new ByteArrayOutputStream();
                    r = bin.read();
                    ++i;
                    if (r != 32) {
                        Duplicator.log.error((Object)"space expected");
                    }
                }
                if (i == 1054) {
                    member.setSTG_MEMNO(new String(bb.toByteArray()));
                    Duplicator.log.debug((Object)("member number " + member.getSTG_MEMNO()));
                    bb = new ByteArrayOutputStream();
                    r = bin.read();
                    ++i;
                    if (r != 32) {
                        Duplicator.log.error((Object)("space expected , " + r));
                    }
                }
                if (i == 1074) {
                    member.setCIF_NO(new String(bb.toByteArray()));
                    Duplicator.log.debug((Object)("cif number " + member.getCIF_NO()));
                    bb = new ByteArrayOutputStream();
                    r = bin.read();
                    ++i;
                    if (r != 32) {
                        Duplicator.log.error((Object)("space expected , " + r));
                    }
                }
                if (i == 1085) {
                    member.setDT_DOWNLOAD_JPN(parseDate(new String(bb.toByteArray())));
                    Duplicator.log.debug((Object)("download date " + sdf.format(member.getDT_DOWNLOAD_JPN())));
                    bb = new ByteArrayOutputStream();
                    r = bin.read();
                    ++i;
                    if (r != 32) {
                        Duplicator.log.error((Object)("space expected , " + r));
                    }
                }
                if (i == 1087) {
                    Duplicator.log.debug((Object)("store " + new String(bb.toByteArray())));
                    bb = new ByteArrayOutputStream();
                    r = bin.read();
                    ++i;
                    if (r != 32) {
                        Duplicator.log.error((Object)("space expected , " + r));
                    }
                }
                if (i == 1089) {
                    member.setDATA_CHANNEL(new String(bb.toByteArray()));
                    Duplicator.log.debug((Object)("channel " + member.getDATA_CHANNEL()));
                    bb = new ByteArrayOutputStream();
                    r = bin.read();
                    ++i;
                    if (r != 32) {
                        Duplicator.log.error((Object)("space expected , " + r));
                    }
                }
                if (i == 1091) {
                    final String t = new String(bb.toByteArray());
                    if (t.equalsIgnoreCase("v")) {
                        member.setDT_VERIFY(new Date());
                        Duplicator.log.debug((Object)("verified date " + sdf.format(member.getDT_VERIFY())));
                    }
                    else {
                        member.setDT_VERIFY(null);
                    }
                }
            }
            bin.close();
            in.close();
            final FileOutputStream fout = new FileOutputStream(f2);
            Duplicator.log.info((Object)("memebr data " + member.getCIF_NO()));
            for (int k = 0; k < 100; ++k) {
                fout.write(member.getIC_NO().getBytes());
                fout.write(32);
                fout.write(member.getSTG_LFTMINRaw());
                fout.write(32);
                fout.write(member.getSTG_RGTMINRaw());
                fout.write(32);
                fout.write(member.getLFT_INDICATOR().getBytes());
                fout.write(32);
                fout.write(member.getRGT_INDICATOR().getBytes());
                fout.write(32);
                fout.write(genNumber(k, 10, "9999").getBytes());
                fout.write(32);
                fout.write(genNumber(k, 19, "9999").getBytes());
                fout.write(32);
                fout.write("2006-03-20".getBytes());
                fout.write(32);
                fout.write("1".getBytes());
                fout.write(32);
                fout.write("A".getBytes());
                fout.write(32);
                fout.write("V".getBytes());
                fout.write("\r\n".getBytes());
            }
            fout.close();
        }
        catch (Exception ex) {}
    }
    
    public static String genNumber(final int num, final int length, final String prefix) {
        final String nmStr = Integer.toString(num);
        final int len = nmStr.length();
        final int numberOfZeros = length - len - prefix.length();
        final StringBuffer b = new StringBuffer();
        b.append(prefix);
        for (int i = 0; i < numberOfZeros; ++i) {
            b.append("0");
        }
        b.append(nmStr);
        return b.toString();
    }
    
    public static Date parseDate(final String v) throws Exception {
        final Calendar c = Calendar.getInstance();
        final StringTokenizer t = new StringTokenizer(v, "-");
        final String yr = t.nextToken();
        final String m = t.nextToken();
        final String d = t.nextToken();
        c.set(1, Integer.parseInt(yr));
        c.set(2, Integer.parseInt(m) - 1);
        c.set(5, Integer.parseInt(d));
        c.set(10, 0);
        c.set(12, 0);
        c.set(13, 0);
        c.set(14, 0);
        return c.getTime();
    }
}
