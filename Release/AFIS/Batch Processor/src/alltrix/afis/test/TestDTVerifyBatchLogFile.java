// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.test;

import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import alltrix.afis.model.EPFMember2;

public class TestDTVerifyBatchLogFile
{
    static Log log;
    
    static {
        TestDTVerifyBatchLogFile.log = LogFactory.getLog("BatchDTVerify");
    }
    
    public static void main(final String[] argv) {
        final int base = 1600000;
        final int membo = 10000;
        for (int i = 0; i < 2000; ++i) {
            final EPFMember2 member = new EPFMember2();
            try {
                Thread.sleep(50L);
            }
            catch (Exception ex) {}
            member.setCIF_NO(Integer.toString(base + i));
            member.setSTG_MEMNO(Integer.toString(membo + i));
            member.setDT_VERIFY(new Date());
            member.setVERIFY_CHANNEL("W");
            TestDTVerifyBatchLogFile.log.info((Object)member);
        }
    }
}
