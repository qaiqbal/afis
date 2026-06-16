// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.model;

import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationContext;

import alltrix.AppContext;
import alltrix.afis.service.StatisticsService;
import alltrix.util.DiskUtil;

public class AFISStatus implements Runnable
{
    private static AFISStatus INSTANCE;
    static Log log;
    Date startDate;
    int liveConnections;
    int totalQueryRequests;
    int totalDTVerifyRequests;
    int totalLiveRegistration;
    int intervalSuccessQueryRequests;
    int intervalSuccessDTVerifyRequests;
    int intervalSuccessLiveRegistration;
    int intervalTotalQueryRequests;
    int intervalTotalDTVerifyRequests;
    int intervalTotalLiveRegistration;
    int diskSize;
    String sVersion;
    String qVersion;
    String serverName;
    static StatisticsService STATS;
    DiskUtil du;
    boolean stop;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = AFISStatus.class$0) == null) {
            try {
                class$0 = (AFISStatus.class$0 = Class.forName("alltrix.afis.model.AFISStatus"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        AFISStatus.log = LogFactory.getLog(class$0);
    }
    
    private AFISStatus() {
        this.sVersion = "1.0.0";
        this.qVersion = "1.0.0";
        this.serverName = "not defined";
        this.du = new DiskUtil();
        this.stop = false;
        final ApplicationContext ctx = AppContext.getApplicationContext();
        AFISStatus.STATS = (StatisticsService)ctx.getBean("statsService");
        final Date startTime = new Date();
    }
    
    public void initStats() {
        AFISStatus.STATS.createStats(this.serverName);
    }
    
    public static AFISStatus getINSTANCE() {
        if (AFISStatus.INSTANCE == null) {
            AFISStatus.INSTANCE = new AFISStatus();
        }
        return AFISStatus.INSTANCE;
    }
    
    public void run() {
        while (!this.stop) {
            if (this.du == null) {
                this.du = new DiskUtil();
            }
            AFISStatus.log.debug((Object)"run get free disk sapce");
            this.du.getFreeSpace();
            try {
                Thread.sleep(60000L);
                this.updateStats();
            }
            catch (Exception e) {
                AFISStatus.log.error((Object)"AFISStatus run error", (Throwable)e);
            }
        }
    }
    
    public void updateStats() {
        AFISStatus.STATS.updateFetchStatistics(this.intervalTotalQueryRequests, this.intervalSuccessQueryRequests);
        AFISStatus.STATS.updateRegStatistics(this.intervalTotalLiveRegistration, this.intervalSuccessLiveRegistration);
        AFISStatus.STATS.save(this.serverName);
        AFISStatus.log.info((Object)("[STATS] [" + this.serverName + "] " + this.intervalTotalQueryRequests + "," + this.intervalSuccessQueryRequests + "," + this.intervalTotalLiveRegistration + "," + this.intervalSuccessLiveRegistration));
        this.intervalSuccessQueryRequests = 0;
        this.intervalSuccessDTVerifyRequests = 0;
        this.intervalSuccessLiveRegistration = 0;
        this.intervalTotalQueryRequests = 0;
        this.intervalTotalDTVerifyRequests = 0;
        this.intervalTotalLiveRegistration = 0;
    }
    
    public void incrementQueryRequestSuccess() {
        ++this.intervalSuccessQueryRequests;
        ++this.intervalTotalQueryRequests;
    }
    
    public void incrementQueryRequestFail() {
        ++this.intervalTotalQueryRequests;
    }
    
    public void incrementLiveRegSuccess() {
        ++this.intervalSuccessLiveRegistration;
        ++this.intervalTotalLiveRegistration;
    }
    
    public void incrementLiveRegFail() {
        ++this.intervalTotalLiveRegistration;
    }
    
    public String getDiskFreeSpace() {
        return this.du.getSize();
    }
    
    public double getDiskUtilization() {
        double rv = -1.0;
        final String space = this.du.getSize();
        final String sp1 = space.replaceAll(",", "").trim();
        final int index = sp1.indexOf(" ");
        final String sp2 = sp1.substring(0, index).trim();
        try {
            if (this.diskSize > 0) {
                final double nSpace = Double.parseDouble(sp2);
                rv = nSpace / (this.diskSize * 1.073741824E9) * 100.0;
            }
        }
        catch (NumberFormatException e) {
            AFISStatus.log.error((Object)("Error formating disk space value " + space));
        }
        return rv;
    }
    
    public synchronized void incLiveConnections() {
        ++this.liveConnections;
    }
    
    public synchronized void decLiveConnections() {
        if (this.liveConnections > 0) {
            --this.liveConnections;
        }
    }
    
    public int getLiveConnections() {
        return this.liveConnections;
    }
    
    public void setLiveConnections(final int liveConnections) {
        this.liveConnections = liveConnections;
    }
    
    public Date getStartDate() {
        return this.startDate;
    }
    
    public void setStartDate(final Date startDate) {
        this.startDate = startDate;
    }
    
    public void incDTVerifyRequests() {
        ++this.totalDTVerifyRequests;
    }
    
    public int getTotalDTVerifyRequests() {
        return this.totalDTVerifyRequests;
    }
    
    public void setTotalDTVerifyRequests(final int totalDTVerifyRequests) {
        this.totalDTVerifyRequests = totalDTVerifyRequests;
    }
    
    public void incLiveRegistration() {
        ++this.totalLiveRegistration;
    }
    
    public int getTotalLiveRegistration() {
        return this.totalLiveRegistration;
    }
    
    public void setTotalLiveRegistration(final int totalLiveRegistration) {
        this.totalLiveRegistration = totalLiveRegistration;
    }
    
    public void incQueryRequests() {
        ++this.totalQueryRequests;
    }
    
    public int getTotalQueryRequests() {
        return this.totalQueryRequests;
    }
    
    public void setTotalQueryRequests(final int totalQueryRequests) {
        this.totalQueryRequests = totalQueryRequests;
    }
    
    public String getQVersion() {
        return this.qVersion;
    }
    
    public void setQVersion(final String version) {
        this.qVersion = version;
    }
    
    public String getSVersion() {
        return this.sVersion;
    }
    
    public void setSVersion(final String version) {
        this.sVersion = version;
    }
    
    public String getServerName() {
        return this.serverName;
    }
    
    public void setServerName(final String serverName) {
        this.serverName = serverName;
    }
    
    public int getIntervalSuccessDTVerifyRequests() {
        return this.intervalSuccessDTVerifyRequests;
    }
    
    public void setIntervalSuccessDTVerifyRequests(final int intervalSuccessDTVerifyRequests) {
        this.intervalSuccessDTVerifyRequests = intervalSuccessDTVerifyRequests;
    }
    
    public int getIntervalSuccessLiveRegistration() {
        return this.intervalSuccessLiveRegistration;
    }
    
    public void setIntervalSuccessLiveRegistration(final int intervalSuccessLiveRegistration) {
        this.intervalSuccessLiveRegistration = intervalSuccessLiveRegistration;
    }
    
    public int getIntervalSuccessQueryRequests() {
        return this.intervalSuccessQueryRequests;
    }
    
    public void setIntervalSuccessQueryRequests(final int intervalSuccessQueryRequests) {
        this.intervalSuccessQueryRequests = intervalSuccessQueryRequests;
    }
    
    public int getIntervalTotalDTVerifyRequests() {
        return this.intervalTotalDTVerifyRequests;
    }
    
    public void setIntervalTotalDTVerifyRequests(final int intervalTotalDTVerifyRequests) {
        this.intervalTotalDTVerifyRequests = intervalTotalDTVerifyRequests;
    }
    
    public int getIntervalTotalLiveRegistration() {
        return this.intervalTotalLiveRegistration;
    }
    
    public void setIntervalTotalLiveRegistration(final int intervalTotalLiveRegistration) {
        this.intervalTotalLiveRegistration = intervalTotalLiveRegistration;
    }
    
    public int getIntervalTotalQueryRequests() {
        return this.intervalTotalQueryRequests;
    }
    
    public void setIntervalTotalQueryRequests(final int intervalTotalQueryRequests) {
        this.intervalTotalQueryRequests = intervalTotalQueryRequests;
    }
    
    public int getDiskSize() {
        return this.diskSize;
    }
    
    public void setDiskSize(final int diskSize) {
        this.diskSize = diskSize;
    }
    
    public void setDiskSize(final String diskSize) {
        try {
            this.diskSize = Integer.parseInt(diskSize);
        }
        catch (NumberFormatException e) {
            AFISStatus.log.error((Object)("number format error for disk size " + diskSize + " default to 0"), (Throwable)e);
            this.diskSize = 0;
        }
    }
}
