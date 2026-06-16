// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.test;

public class Run implements Runnable
{
    public void run() {
        while (true) {}
    }
    
    public static void main(final String[] argv) {
        final Run r = new Run();
        final Thread t = new Thread(r);
        t.start();
    }
}
