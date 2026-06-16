// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.util;

import java.text.SimpleDateFormat;

import alltrix.afis.model.EPFMember2;

public class DTVerifyEncoder
{
    static char DELIMITER;
    static char FILLER;
    static SimpleDateFormat sdf;
    
    static {
        DTVerifyEncoder.DELIMITER = ' ';
        DTVerifyEncoder.FILLER = ' ';
        DTVerifyEncoder.sdf = new SimpleDateFormat("yyyy-MM-dd");
    }
    
    public String encode(final EPFMember2 member) {
        final StringBuffer b = new StringBuffer();
        b.append("02");
        b.append(DTVerifyEncoder.DELIMITER);
        b.append(this.pad(19, member.getCIF_NO()));
        b.append(DTVerifyEncoder.DELIMITER);
        b.append(this.pad(10, member.getSTG_MEMNO()));
        b.append(DTVerifyEncoder.DELIMITER);
        if (member.getDT_VERIFY() != null) {
            b.append(DTVerifyEncoder.sdf.format(member.getDT_VERIFY()));
        }
        else {
            b.append("0000-00-00");
        }
        b.append(DTVerifyEncoder.DELIMITER);
        if (member.getVERIFY_CHANNEL() != null) {
            b.append(member.getVERIFY_CHANNEL());
        }
        else {
            b.append("-");
        }
        b.append(DTVerifyEncoder.DELIMITER);
        if (member.getDT_VERIFY_REMOVED() != null) {
            b.append(DTVerifyEncoder.sdf.format(member.getDT_VERIFY_REMOVED()));
        }
        else {
            b.append("0000-00-00");
        }
        return b.toString();
    }
    
    public String pad(final int z, final String a) {
        final int zz = z - a.length();
        final StringBuffer b = new StringBuffer();
        for (int k = 0; k < zz; ++k) {
            b.append("0");
        }
        b.append(a);
        return b.toString();
    }
}
