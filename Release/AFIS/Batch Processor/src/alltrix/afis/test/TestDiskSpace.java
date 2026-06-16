// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.test;

import alltrix.util.DiskUtil;

public class TestDiskSpace
{
    public static void main(final String[] argv) {
        final DiskUtil du = new DiskUtil();
        du.getFreeSpace();
        for (int i = 0; i < 100; ++i) {
            System.out.println(String.valueOf(i) + " Size " + du.getSize());
            try {
                Thread.sleep(10L);
            }
            catch (Exception ex) {}
        }
    }
}
