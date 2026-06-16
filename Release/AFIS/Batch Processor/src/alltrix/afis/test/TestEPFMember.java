// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.test;

import java.io.File;
import java.io.FileInputStream;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationContext;

import alltrix.AppContext;
import alltrix.afis.dao.EPFMemberDao2;
import alltrix.afis.model.EPFMember2;

public class TestEPFMember
{
    static Log log;
    ApplicationContext ctx;
    EPFMemberDao2 eDao;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = TestEPFMember.class$0) == null) {
            try {
                class$0 = (TestEPFMember.class$0 = Class.forName("alltrix.afis.test.TestEPFMember"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        TestEPFMember.log = LogFactory.getLog(class$0);
    }
    
    public void init() {
        this.ctx = AppContext.getApplicationContext();
        this.eDao = (EPFMemberDao2)this.ctx.getBean("epfMemberDAO2");
    }
    
    public void getCount() {
        final List list = this.eDao.getSubscribers();
        TestEPFMember.log.info((Object)("count =" + list.size()));
        for (int i = 0; i < list.size(); ++i) {
            final EPFMember2 mmm = (EPFMember2)list.get(i);
            TestEPFMember.log.info((Object)("retrieved " + mmm.getCIF_NO() + " " + mmm.getDT_VERIFY() + " " + mmm.getDT_VERIFY_REMOVED()));
        }
    }
    
    public void deleteAll() {
        this.eDao.deleteAll();
    }
    
    public void insert(final String cifNumber, final String memberNo) {
        final EPFMember2 member = new EPFMember2();
        member.setCIF_NO(cifNumber);
        member.setSTG_MEMNO(memberNo);
        byte[] leftFileContents = null;
        byte[] rightFileContents = null;
        try {
            final File lFile = new File("./deploy/minutiae/Shahrizanleft.pk");
            if (lFile.exists()) {
                final FileInputStream myFileContents = new FileInputStream(lFile);
                leftFileContents = new byte[(int)lFile.length()];
                myFileContents.read(leftFileContents);
            }
            final File rFile = new File("./deploy/minutiae/Shahrizanright.pk");
            if (rFile.exists()) {
                final FileInputStream myFileContents2 = new FileInputStream(rFile);
                rightFileContents = new byte[(int)rFile.length()];
                myFileContents2.read(rightFileContents);
            }
            member.setSTG_LFTMINRaw(leftFileContents);
            member.setSTG_RGTMINRaw(rightFileContents);
            member.setRGT_INDICATOR("011");
            member.setLFT_INDICATOR("061");
            this.eDao.saveEPFMemebr(member);
            final EPFMember2 rm = this.eDao.getEPFMember(cifNumber);
            TestEPFMember.log.info((Object)("CIFNO " + rm.getCIF_NO()));
            final byte[] left = rm.getSTG_LFTMINRaw();
            final byte[] right = rm.getSTG_RGTMINRaw();
            TestEPFMember.log.info((Object)("retrieved left minutiae compare " + left.length + " orig " + leftFileContents.length));
            for (int i = 0; i < left.length; ++i) {
                if (left[i] != leftFileContents[i]) {
                    TestEPFMember.log.error((Object)"Error with left minutiae");
                }
            }
            TestEPFMember.log.info((Object)("from left orig file " + dumpHex(leftFileContents)));
            TestEPFMember.log.info((Object)("from left database " + dumpHex(left)));
            TestEPFMember.log.info((Object)("retrieved right minutiae compare " + right.length + " orig " + rightFileContents.length));
            for (int i = 0; i < right.length; ++i) {
                if (right[i] != rightFileContents[i]) {
                    TestEPFMember.log.error((Object)"Error with right minutiae");
                }
            }
            TestEPFMember.log.info((Object)("from right orig file " + dumpHex(rightFileContents)));
            TestEPFMember.log.info((Object)("from right database " + dumpHex(right)));
        }
        catch (Exception e) {
            TestEPFMember.log.error((Object)"error", (Throwable)e);
        }
    }
    
    public static String dumpHex(final byte[] data) {
        final StringBuffer buf = new StringBuffer();
        for (int i = 0; i < data.length; ++i) {
            buf.append(Byte.toString(data[i]));
            buf.append(" ");
        }
        return buf.toString();
    }
    
    public static void main(final String[] argv) {
        final TestEPFMember tt = new TestEPFMember();
        tt.init();
        tt.getCount();
    }
}
