// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.web;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationContext;

import alltrix.afis.dao.EPFMemberDao2;
import alltrix.afis.model.AFISStatus;
import alltrix.afis.model.EPFMember2;
import alltrix.afis.query.DTVERIFY;
import alltrix.afis.query.ObjectFactory;
import alltrix.afis.query.UpdateDTVerify;
import alltrix.afis.query.UpdateDTVerifyResponse;
import alltrix.afis.query.VERIFYCHANNEL;

public class AFISDTVerifyServlet extends HttpServlet
{
    String left;
    String right;
    ApplicationContext ctx;
    Pattern datePattern;
    static char DELIMITER;
    static char FILLER;
    static Log log;
    static Log auditLog;
    static Log batchLog;
    static /* synthetic */ Class class$0;
    
    static {
        AFISDTVerifyServlet.DELIMITER = ' ';
        AFISDTVerifyServlet.FILLER = ' ';
        Class class$0;
        if ((class$0 = AFISDTVerifyServlet.class$0) == null) {
            try {
                class$0 = (AFISDTVerifyServlet.class$0 = Class.forName("alltrix.afis.web.AFISProcessorServlet"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        AFISDTVerifyServlet.log = LogFactory.getLog(class$0);
        AFISDTVerifyServlet.auditLog = LogFactory.getLog("DTVerifyAudit");
        AFISDTVerifyServlet.batchLog = LogFactory.getLog("BatchDTVerify");
    }
    
    public void init(final ServletConfig conf) throws ServletException {
        super.init(conf);
        final ServletContext sctx = conf.getServletContext();
        this.ctx = (ApplicationContext)sctx.getAttribute("interface org.springframework.web.context.WebApplicationContext.ROOT");
        this.datePattern = Pattern.compile("\\d\\d\\d\\d\\d\\d\\d\\d");
        AFISDTVerifyServlet.log.info((Object)("get application context " + this.ctx));
    }
    
    public void doPost(final HttpServletRequest request, final HttpServletResponse res) throws IOException, ServletException {
        final String rv = this.generateResponse(request);
        final OutputStream out = (OutputStream)res.getOutputStream();
        res.setContentType("application/x.afis+xml");
        out.write(rv.getBytes());
    }
    
    public void doGet(final HttpServletRequest request, final HttpServletResponse res) throws IOException, ServletException {
        final String rv = this.generateResponse(request);
        final OutputStream out = (OutputStream)res.getOutputStream();
        res.setContentType("application/x.afis+xml");
        out.write(rv.getBytes());
    }
    
    public String generateResponse(final HttpServletRequest request) {
        final EPFMemberDao2 eDao = (EPFMemberDao2)this.ctx.getBean("epfMemberDAO2");
        final ByteArrayOutputStream buff = new ByteArrayOutputStream();
        UpdateDTVerify s = null;
        String cifno = null;
        String result = null;
        String reason = null;
        try {
            AFISStatus.getINSTANCE().incLiveConnections();
            AFISStatus.getINSTANCE().incDTVerifyRequests();
            final JAXBContext c = JAXBContext.newInstance("alltrix.afis.query");
            AFISDTVerifyServlet.log.info((Object)("method = " + request.getMethod()));
            if (!request.getMethod().equalsIgnoreCase("POST")) {
                return "Request not processed";
            }
            final InputStream in = (InputStream)request.getInputStream();
            final BufferedInputStream buf = new BufferedInputStream(in);
            final Unmarshaller um = c.createUnmarshaller();
            um.setValidating(false);
            s = (UpdateDTVerify)um.unmarshal((InputStream)buf);
            final DTVERIFY r = (DTVERIFY)s.getDTVERIFY();
            final VERIFYCHANNEL vc = (VERIFYCHANNEL)s.getVERIFYCHANNEL();
            cifno = s.getCIFNo();
            AFISDTVerifyServlet.auditLog.info((Object)("Update DTVerify:" + request.getRemoteAddr() + ":" + "user:" + cifno + ":" + vc.getValue()));
            if (cifno != null) {
                final EPFMember2 rm = eDao.getEPFMember(cifno);
                if (rm != null) {
                    if (rm.getDT_VERIFY() == null) {
                        try {
                            final Date d = this.parseValidateDate(r.getValue());
                            if (d != null) {
                                if (vc.getValue().equalsIgnoreCase("r") || vc.getValue().equalsIgnoreCase("w") || vc.getValue().equalsIgnoreCase("k")) {
                                    rm.setDT_VERIFY(d);
                                    rm.setVERIFY_CHANNEL(vc.getValue().toUpperCase());
                                    if (rm.getDT_VERIFY_REMOVED() != null) {
                                        rm.setDT_VERIFY_REMOVED(null);
                                    }
                                    eDao.saveEPFMemebr(rm);
                                    result = "success";
                                    AFISDTVerifyServlet.batchLog.info((Object)rm);
                                }
                                else {
                                    result = "fail";
                                    reason = "Invalid Verify Channel Error " + vc.getValue();
                                }
                            }
                            else {
                                AFISDTVerifyServlet.log.info((Object)("no date in DT_Verify update, system date used for " + rm.getCIF_NO()));
                                if (vc.getValue().equalsIgnoreCase("r") || vc.getValue().equalsIgnoreCase("w") || vc.getValue().equalsIgnoreCase("k")) {
                                    rm.setDT_VERIFY(new Date());
                                    rm.setVERIFY_CHANNEL(vc.getValue().toUpperCase());
                                    if (rm.getDT_VERIFY_REMOVED() != null) {
                                        rm.setDT_VERIFY_REMOVED(null);
                                    }
                                    eDao.saveEPFMemebr(rm);
                                    result = "success";
                                    AFISDTVerifyServlet.batchLog.info((Object)rm);
                                }
                                else {
                                    result = "fail";
                                    reason = "Invalid Verify Channel Error " + vc.getValue();
                                }
                            }
                        }
                        catch (DateFormatException e) {
                            result = "fail";
                            reason = "DT Verify Date Format Error";
                            AFISDTVerifyServlet.log.error((Object)"Date format error", (Throwable)e);
                        }
                        catch (Exception e2) {
                            result = "fail";
                            reason = "DT Verify Update System Error";
                            AFISDTVerifyServlet.log.error((Object)"DT verify update error", (Throwable)e2);
                        }
                    }
                    else {
                        AFISDTVerifyServlet.log.info((Object)(String.valueOf(rm.getCIF_NO()) + " DT_Verify not updated, DT_Verify exists."));
                        result = "fail";
                        reason = "DT_Verify Exists";
                    }
                }
                else {
                    result = "fail";
                    reason = "Member not found";
                }
            }
            else {
                result = "fail";
                reason = "CIFNO missing";
            }
            if (reason == null) {
                AFISDTVerifyServlet.auditLog.info((Object)("Update Result DTVerify:" + request.getRemoteAddr() + ":" + "user:" + cifno + ":" + vc.getValue() + ":" + result));
            }
            else {
                AFISDTVerifyServlet.auditLog.info((Object)("Update Result DTVerify:" + request.getRemoteAddr() + ":" + "user:" + cifno + ":" + vc.getValue() + ":" + result + ":" + reason));
            }
            final ObjectFactory of = new ObjectFactory();
            AFISDTVerifyServlet.log.info((Object)("status " + result + " reason " + reason));
            final UpdateDTVerifyResponse response = of.createUpdateDTVerifyResponse();
            response.setCIFNo(cifno);
            response.setStatus(result);
            if (reason != null) {
                response.setReason(reason);
            }
            final Marshaller marshaller = c.createMarshaller();
            marshaller.setProperty("jaxb.formatted.output", (Object)new Boolean(true));
            marshaller.marshal((Object)response, (OutputStream)buff);
            AFISStatus.getINSTANCE().decLiveConnections();
        }
        catch (Exception e3) {
            AFISDTVerifyServlet.log.error((Object)"Error", (Throwable)e3);
            AFISStatus.getINSTANCE().decLiveConnections();
        }
        AFISDTVerifyServlet.auditLog.info((Object)("Update DTVerify Response:" + request.getRemoteAddr() + ":" + "user:" + cifno + ":" + new String(buff.toByteArray())));
        return new String(buff.toByteArray());
    }
    
    public Date parseValidateDate(final String v) throws DateFormatException {
        final Matcher m = this.datePattern.matcher(v);
        Date d = null;
        if (m.matches()) {
            try {
                final int day = Integer.parseInt(v.substring(0, 2));
                final int month = Integer.parseInt(v.substring(2, 4));
                final int year = Integer.parseInt(v.substring(4, v.length()));
                final boolean dateErr = this.checkDays(day, month);
                if (month > 12 || month <= 0) {
                    throw new DateFormatException("Wrong date format " + v);
                }
                if (dateErr) {
                    throw new DateFormatException("Wrong date format " + v);
                }
                final Calendar c = Calendar.getInstance();
                c.set(5, day);
                c.set(2, month - 1);
                c.set(1, year);
                d = c.getTime();
                return d;
            }
            catch (NumberFormatException e) {
                throw new DateFormatException("Wrong date format " + v);
            }
        }
        if (v.length() == 0) {
            return new Date();
        }
        throw new DateFormatException("Wrong date format " + v);
    }
    
    public boolean checkDays(final int dayofmonth, final int month) {
        final GregorianCalendar gc = new GregorianCalendar();
        gc.set(2, month - 1);
        return dayofmonth > gc.getActualMaximum(5);
    }
}
