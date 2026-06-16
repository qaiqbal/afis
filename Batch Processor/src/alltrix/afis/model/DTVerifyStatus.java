// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.model;

import java.util.Date;

public class DTVerifyStatus
{
    Date batchCompleted;
    int status;
    Date mostRecentDate;
    String serverName;
    int id;
    
    public Date getBatchCompleted() {
        return this.batchCompleted;
    }
    
    public void setBatchCompleted(final Date batchCompleted) {
        this.batchCompleted = batchCompleted;
    }
    
    public int getId() {
        return this.id;
    }
    
    public void setId(final int id) {
        this.id = id;
    }
    
    public Date getMostRecentDate() {
        return this.mostRecentDate;
    }
    
    public void setMostRecentDate(final Date mostRecentDate) {
        this.mostRecentDate = mostRecentDate;
    }
    
    public String getServerName() {
        return this.serverName;
    }
    
    public void setServerName(final String serverName) {
        this.serverName = serverName;
    }
    
    public int getStatus() {
        return this.status;
    }
    
    public void setStatus(final int status) {
        this.status = status;
    }
}
