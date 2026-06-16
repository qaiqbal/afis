// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.model;

import java.util.Date;

public class EPFMember
{
    String CIF_NO;
    String STG_MEMNO;
    byte[] STG_LFTMIN;
    byte[] STG_RGTMIN;
    String STG_LFTHUMBPR;
    String STG_RGTHUMBPR;
    String DATA_CHANNEL;
    String LFT_INDICATOR;
    String RGT_INDICATOR;
    Date DT_DOWNLOAD_JPN;
    Date DT_UPLOAD_DB;
    Date DT_VERIFY;
    Date DT_REPALCE;
    
    public String getCIF_NO() {
        return this.CIF_NO;
    }
    
    public void setCIF_NO(final String cif_no) {
        this.CIF_NO = cif_no;
    }
    
    public String getDATA_CHANNEL() {
        return this.DATA_CHANNEL;
    }
    
    public void setDATA_CHANNEL(final String data_channel) {
        this.DATA_CHANNEL = data_channel;
    }
    
    public Date getDT_DOWNLOAD_JPN() {
        return this.DT_DOWNLOAD_JPN;
    }
    
    public void setDT_DOWNLOAD_JPN(final Date dt_download_jpn) {
        this.DT_DOWNLOAD_JPN = dt_download_jpn;
    }
    
    public Date getDT_REPALCE() {
        return this.DT_REPALCE;
    }
    
    public void setDT_REPALCE(final Date dt_repalce) {
        this.DT_REPALCE = dt_repalce;
    }
    
    public Date getDT_UPLOAD_DB() {
        return this.DT_UPLOAD_DB;
    }
    
    public void setDT_UPLOAD_DB(final Date dt_upload_db) {
        this.DT_UPLOAD_DB = dt_upload_db;
    }
    
    public Date getDT_VERIFY() {
        return this.DT_VERIFY;
    }
    
    public void setDT_VERIFY(final Date dt_verify) {
        this.DT_VERIFY = dt_verify;
    }
    
    public String getLFT_INDICATOR() {
        return this.LFT_INDICATOR;
    }
    
    public void setLFT_INDICATOR(final String lft_indicator) {
        this.LFT_INDICATOR = lft_indicator;
    }
    
    public String getRGT_INDICATOR() {
        return this.RGT_INDICATOR;
    }
    
    public void setRGT_INDICATOR(final String rgt_indicator) {
        this.RGT_INDICATOR = rgt_indicator;
    }
    
    public String getSTG_LFTHUMBPR() {
        return this.STG_LFTHUMBPR;
    }
    
    public void setSTG_LFTHUMBPR(final String stg_lfthumbpr) {
        this.STG_LFTHUMBPR = stg_lfthumbpr;
    }
    
    public byte[] getSTG_LFTMIN() {
        return this.STG_LFTMIN;
    }
    
    public void setSTG_LFTMIN(final byte[] stg_lftmin) {
        this.STG_LFTMIN = stg_lftmin;
    }
    
    public String getSTG_MEMNO() {
        return this.STG_MEMNO;
    }
    
    public void setSTG_MEMNO(final String stg_memno) {
        this.STG_MEMNO = stg_memno;
    }
    
    public String getSTG_RGTHUMBPR() {
        return this.STG_RGTHUMBPR;
    }
    
    public void setSTG_RGTHUMBPR(final String stg_rgthumbpr) {
        this.STG_RGTHUMBPR = stg_rgthumbpr;
    }
    
    public byte[] getSTG_RGTMIN() {
        return this.STG_RGTMIN;
    }
    
    public void setSTG_RGTMIN(final byte[] stg_rgtmin) {
        this.STG_RGTMIN = stg_rgtmin;
    }
}
