// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.query;

public interface AFISQueryType
{
    ResponseType getResponse();
    
    void setResponse(final ResponseType p0);
    
    String getTransid();
    
    void setTransid(final String p0);
    
    RequestType getRequest();
    
    void setRequest(final RequestType p0);
}
