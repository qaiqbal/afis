// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.query;

public interface RegistrationType
{
    String getCIFNo();
    
    void setCIFNo(final String p0);
    
    FirstFingerType getFirstFinger();
    
    void setFirstFinger(final FirstFingerType p0);
    
    String getMemNo();
    
    void setMemNo(final String p0);
    
    SecondFingerType getSecondFinger();
    
    void setSecondFinger(final SecondFingerType p0);
    
    String getTypeStore();
    
    void setTypeStore(final String p0);
    
    String getDateCaptured();
    
    void setDateCaptured(final String p0);
}
