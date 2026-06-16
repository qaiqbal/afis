// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.model;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Blob;
import java.sql.SQLException;
import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Hibernate;

public class EPFMember2
{
    static Log log;
    String IC_NO;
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
    Date DT_VERIFY_REPLACE;
    String VERIFY_CHANNEL;
    Date DT_REPLACE;
    Date LAST_MODIFIED;
    Date DT_VERIFY_REMOVED;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = EPFMember2.class$0) == null) {
            try {
                class$0 = (EPFMember2.class$0 = Class.forName("alltrix.afis.model.EPFMember2"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        EPFMember2.log = LogFactory.getLog(class$0);
    }
    
    public String getIC_NO() {
        return this.IC_NO;
    }
    
    public void setIC_NO(final String ic_no) {
        this.IC_NO = ic_no;
    }
    
    public String getCIF_NO() {
        return this.CIF_NO;
    }
    
    public void setCIF_NO(final String cif_no) {
        this.CIF_NO = cif_no;
    }
    
    public String getSTG_MEMNO() {
        return this.STG_MEMNO;
    }
    
    public void setSTG_MEMNO(final String stg_memno) {
        this.STG_MEMNO = stg_memno;
    }
    
    public byte[] getSTG_LFTMINRaw() {
        return this.STG_LFTMIN;
    }
    
    public void setSTG_LFTMINRaw(final byte[] stg_lftmin) {
        this.STG_LFTMIN = stg_lftmin;
    }
    
    public void setSTG_LFTMIN(final Blob iBlob) {
        EPFMember2.log.info((Object)("setLFTMINBlob iBlob=" + iBlob));
        if (iBlob != null) {
            this.STG_LFTMIN = this.toByteArray(iBlob);
        }
    }
    
    public Blob getSTG_LFTMIN() {
        if (this.STG_LFTMIN != null) {
            return Hibernate.createBlob(this.STG_LFTMIN);
        }
        return null;
    }
    
    public byte[] getSTG_RGTMINRaw() {
        return this.STG_RGTMIN;
    }
    
    public void setSTG_RGTMINRaw(final byte[] stg_rgtmin) {
        this.STG_RGTMIN = stg_rgtmin;
    }
    
    public void setSTG_RGTMIN(final Blob iBlob) {
        EPFMember2.log.info((Object)("setRGTMINBlob iBlob=" + iBlob));
        if (iBlob != null) {
            this.STG_RGTMIN = this.toByteArray(iBlob);
        }
    }
    
    public Blob getSTG_RGTMIN() {
        if (this.STG_RGTMIN != null) {
            return Hibernate.createBlob(this.STG_RGTMIN);
        }
        return null;
    }
    
    public String getSTG_LFTHUMBPR() {
        return this.STG_LFTHUMBPR;
    }
    
    public void setSTG_LFTHUMBPR(final String stg_lfthumbpr) {
        this.STG_LFTHUMBPR = stg_lfthumbpr;
    }
    
    public String getSTG_RGTHUMBPR() {
        return this.STG_RGTHUMBPR;
    }
    
    public void setSTG_RGTHUMBPR(final String stg_rgthumbpr) {
        this.STG_RGTHUMBPR = stg_rgthumbpr;
    }
    
    public String getDATA_CHANNEL() {
        return this.DATA_CHANNEL;
    }
    
    public void setDATA_CHANNEL(final String data_channel) {
        this.DATA_CHANNEL = data_channel;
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
    
    public Date getDT_DOWNLOAD_JPN() {
        return this.DT_DOWNLOAD_JPN;
    }
    
    public void setDT_DOWNLOAD_JPN(final Date dt_download_jpn) {
        this.DT_DOWNLOAD_JPN = dt_download_jpn;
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
    
    public String getVERIFY_CHANNEL() {
        return this.VERIFY_CHANNEL;
    }
    
    public void setVERIFY_CHANNEL(final String verified_indicator) {
        this.VERIFY_CHANNEL = verified_indicator;
    }
    
    public Date getDT_REPLACE() {
        return this.DT_REPLACE;
    }
    
    public void setDT_REPLACE(final Date dt_repalce) {
        this.DT_REPLACE = dt_repalce;
    }
    
    public Date getDT_VERIFY_REMOVED() {
        return this.DT_VERIFY_REMOVED;
    }
    
    public void setDT_VERIFY_REMOVED(final Date dt_verify_removed) {
        this.DT_VERIFY_REMOVED = dt_verify_removed;
    }
    
    public Date getLAST_MODIFIED() {
        return this.LAST_MODIFIED;
    }
    
    public void setLAST_MODIFIED(final Date last_modified) {
        this.LAST_MODIFIED = last_modified;
    }
    
    private byte[] toByteArray(final Blob fromBlob) {
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            return this.toByteArrayImpl(fromBlob, baos);
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
        catch (IOException e2) {
            throw new RuntimeException(e2);
        }
        finally {
            if (baos != null) {
                try {
                    baos.close();
                }
                catch (IOException ex) {}
            }
        }
    }
    
    private byte[] toByteArrayImpl(final Blob fromBlob, final ByteArrayOutputStream baos) throws SQLException, IOException {
        final byte[] buf = new byte[4000];
        final InputStream is = fromBlob.getBinaryStream();
        try {
            while (true) {
                final int dataSize = is.read(buf);
                if (dataSize == -1) {
                    break;
                }
                baos.write(buf, 0, dataSize);
            }
        }
        finally {
            if (is != null) {
                try {
                    is.close();
                }
                catch (IOException ex) {}
            }
        }
        if (is != null) {
            try {
                is.close();
            }
            catch (IOException ex2) {}
        }
        return baos.toByteArray();
    }
    
    public void update(final EPFMember2 mem) {
    }
}
