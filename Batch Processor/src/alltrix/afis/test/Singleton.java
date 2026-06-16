// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.test;

public class Singleton
{
    private static Singleton INSTANCE;
    
    private Singleton() {
    }
    
    public static Singleton getInstance() {
        if (Singleton.INSTANCE == null) {
            Singleton.INSTANCE = new Singleton();
        }
        return Singleton.INSTANCE;
    }
}
