// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.query;

public interface ResponseType
{
    String getStatus();
    
    void setStatus(final String p0);
    
    LftMinutiaeType getLftMinutiae();
    
    void setLftMinutiae(final LftMinutiaeType p0);
    
    RgtMinutiaeType getRgtMinutiae();
    
    void setRgtMinutiae(final RgtMinutiaeType p0);
    
    String getIC();
    
    void setIC(final String p0);
    
    String getVerifyChannel();
    
    void setVerifyChannel(final String p0);
    
    String getDTVerify();
    
    void setDTVerify(final String p0);
    
    String getCIFNO();
    
    void setCIFNO(final String p0);
}
