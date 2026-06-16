// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.model;

import java.util.Date;

public class Statistics
{
    int id;
    int fetchTotal;
    int fetchSuccess;
    int regTotal;
    int regSuccess;
    int batchTotal;
    int batchSucess;
    String day;
    Date modified;
    String serverName;
    
    public int getBatchSucess() {
        return this.batchSucess;
    }
    
    public void setBatchSucess(final int batchSucess) {
        this.batchSucess = batchSucess;
    }
    
    public int getBatchTotal() {
        return this.batchTotal;
    }
    
    public void setBatchTotal(final int batchTotal) {
        this.batchTotal = batchTotal;
    }
    
    public String getDay() {
        return this.day;
    }
    
    public void setDay(final String day) {
        this.day = day;
    }
    
    public int getFetchSuccess() {
        return this.fetchSuccess;
    }
    
    public void setFetchSuccess(final int fetchSuccess) {
        this.fetchSuccess = fetchSuccess;
    }
    
    public int getFetchTotal() {
        return this.fetchTotal;
    }
    
    public void setFetchTotal(final int fetchTotal) {
        this.fetchTotal = fetchTotal;
    }
    
    public int getRegSuccess() {
        return this.regSuccess;
    }
    
    public void setRegSuccess(final int regSuccess) {
        this.regSuccess = regSuccess;
    }
    
    public int getRegTotal() {
        return this.regTotal;
    }
    
    public void setRegTotal(final int regTotal) {
        this.regTotal = regTotal;
    }
    
    public void addFetch(final int count, final int success) {
        this.fetchTotal += count;
        this.fetchSuccess += success;
    }
    
    public void addReg(final int count, final int success) {
        this.regTotal += count;
        this.regSuccess += success;
    }
    
    public void addBatch(final int count, final int success) {
        this.batchTotal += count;
        this.batchSucess += success;
    }
    
    public Date getModified() {
        return this.modified;
    }
    
    public void setModified(final Date modified) {
        this.modified = modified;
    }
    
    public String getServerName() {
        return this.serverName;
    }
    
    public void setServerName(final String serverName) {
        this.serverName = serverName;
    }
    
    public int getId() {
        return this.id;
    }
    
    public void setId(final int id) {
        this.id = id;
    }
}
