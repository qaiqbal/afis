// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.model;

import java.util.Date;

public class BatchStatus
{
    public static int OK;
    public static int ERROR;
    int id;
    int statusCode;
    int count;
    String batchFilename;
    String batchLogFilename;
    String batchLogUrl;
    Date processed;
    String serverName;
    
    static {
        BatchStatus.OK = 0;
        BatchStatus.ERROR = 1;
    }
    
    public int getId() {
        return this.id;
    }
    
    public void setId(final int id) {
        this.id = id;
    }
    
    public String getBatchFilename() {
        return this.batchFilename;
    }
    
    public void setBatchFilename(final String batchFilename) {
        this.batchFilename = batchFilename;
    }
    
    public String getBatchLogFilename() {
        return this.batchLogFilename;
    }
    
    public void setBatchLogFilename(final String batchLogFilename) {
        this.batchLogFilename = batchLogFilename;
    }
    
    public Date getProcessed() {
        return this.processed;
    }
    
    public void setProcessed(final Date processed) {
        this.processed = processed;
    }
    
    public int getStatusCode() {
        return this.statusCode;
    }
    
    public void setStatusCode(final int statusCode) {
        this.statusCode = statusCode;
    }
    
    public int getCount() {
        return this.count;
    }
    
    public void setCount(final int count) {
        this.count = count;
    }
    
    public String getBatchLogUrl() {
        return this.batchLogUrl;
    }
    
    public void setBatchLogUrl(final String batchLogUrl) {
        this.batchLogUrl = batchLogUrl;
    }
    
    public String getServerName() {
        return this.serverName;
    }
    
    public void setServerName(final String serverName) {
        this.serverName = serverName;
    }
}
