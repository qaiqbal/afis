// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.web;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.dbcp.BasicDataSource;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.velocity.VelocityContext;
import org.springframework.context.ApplicationContext;

import alltrix.afis.dao.DtVerifyStatusDao;
import alltrix.afis.dao.UserDao;
import alltrix.afis.model.AFISStatus;
import alltrix.afis.model.DTVerifyStatus;
import alltrix.afis.model.User;
import alltrix.afis.service.LogFileService;
import alltrix.afis.web.template.Template;
import alltrix.util.DiskUtil;

public class ConsoleServlet extends HttpServlet
{
    ApplicationContext ctx;
    Template loginTemplate;
    String loginTemplateName;
    Template loginOperatorTemplate;
    String loginOperatorTemplateName;
    Template errloginTemplate;
    String errloginTemplateName;
    Template logoutTemplate;
    String logoutTemplateName;
    Template statusTemplate;
    String statusTemplateName;
    Template statusAFISQueryTemplate;
    String statusAFISQueryTemplateName;
    Template statusBatchTemplate;
    String statusBatchTemplateName;
    Template statusBatchVerifyTemplate;
    String statusBatchVerifyTemplateName;
    String statusBatchVerifyDir;
    Template statusDTVerifyBatchTemplate;
    String statusDTVerifyBatchTemplateName;
    String dtVerifyDir;
    Template statusSystemTemplate;
    String statusSystemTemplateName;
    Template userMgmtTemplate;
    String userMgmtTemplateName;
    Template userAddTemplate;
    String userAddTemplateName;
    Template userDelTemplate;
    String userDelTemplateName;
    Template userUpdateTemplate;
    String userUpdateTemplateName;
    Template userUpdateFormTemplate;
    String userUpdateFormTemplateName;
    Template configTemplate;
    String configTemplateName;
    Template navTemplate;
    String navTemplateName;
    Template navOperatorTemplate;
    String navOperatorTemplateName;
    Template statsTemplate;
    String statsTemplateName;
    Template logTemplate;
    String logTemplateName;
    Template logAFISQueryTemplate;
    String logAFISQueryTemplateName;
    Template logAuditRegTemplate;
    String logAuditRegTemplateName;
    Template logAuditFetchTemplate;
    String logAuditFetchTemplateName;
    Template logBatchVerifyWSTemplate;
    String logBatchVerifyWSTemplateName;
    Template accessTemplate;
    String accessTemplateName;
    String templateDir;
    static Log log;
    static Log aaLog;
    static SimpleDateFormat SDF;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = ConsoleServlet.class$0) == null) {
            try {
                class$0 = (ConsoleServlet.class$0 = Class.forName("alltrix.afis.web.AFISStatusServlet"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        ConsoleServlet.log = LogFactory.getLog(class$0);
        ConsoleServlet.aaLog = LogFactory.getLog("AccessAudit");
        ConsoleServlet.SDF = new SimpleDateFormat("EEEE, dd MMMMM yyyy, HH:mm:ss");
    }
    
    public ConsoleServlet() {
        this.statusBatchVerifyDir = "C:\\FTPAFIS\\INCOMING";
        this.dtVerifyDir = "C:\\FTPAFIS\\OUTGOING";
    }
    
    public void init(final ServletConfig conf) throws ServletException {
        super.init(conf);
        final ServletContext sctx = conf.getServletContext();
        this.ctx = (ApplicationContext)sctx.getAttribute("interface org.springframework.web.context.WebApplicationContext.ROOT");
        ConsoleServlet.log.info((Object)("get application context " + this.ctx));
        this.loginTemplateName = conf.getInitParameter("LoginTemplate");
        this.templateDir = conf.getInitParameter("TemplateDirectory");
        (this.loginTemplate = new Template()).init(this.loginTemplateName);
        this.loginOperatorTemplateName = conf.getInitParameter("LoginOperatorTemplate");
        (this.loginOperatorTemplate = new Template()).init(this.loginOperatorTemplateName);
        this.errloginTemplateName = conf.getInitParameter("ErrLoginTemplate");
        (this.errloginTemplate = new Template()).init(this.errloginTemplateName);
        this.logoutTemplateName = conf.getInitParameter("LogoutTemplate");
        (this.logoutTemplate = new Template()).init(this.logoutTemplateName);
        this.statusTemplateName = conf.getInitParameter("StatusTemplate");
        (this.statusTemplate = new Template()).init(this.statusTemplateName);
        this.navTemplateName = conf.getInitParameter("NavTemplate");
        (this.navTemplate = new Template()).init(this.navTemplateName);
        this.navOperatorTemplateName = conf.getInitParameter("NavOperatorTemplate");
        (this.navOperatorTemplate = new Template()).init(this.navOperatorTemplateName);
        this.statusAFISQueryTemplateName = conf.getInitParameter("StatusAFISQueryTemplate");
        (this.statusAFISQueryTemplate = new Template()).init(this.statusAFISQueryTemplateName);
        this.statusBatchTemplateName = conf.getInitParameter("StatusBatchTemplate");
        (this.statusBatchTemplate = new Template()).init(this.statusBatchTemplateName);
        this.statusBatchVerifyTemplateName = conf.getInitParameter("StatusBatchVerifyTemplate");
        (this.statusBatchVerifyTemplate = new Template()).init(this.statusBatchVerifyTemplateName);
        this.statusDTVerifyBatchTemplateName = conf.getInitParameter("StatusDTVerifyBatchTemplate");
        (this.statusDTVerifyBatchTemplate = new Template()).init(this.statusDTVerifyBatchTemplateName);
        this.statusSystemTemplateName = conf.getInitParameter("StatusSystemTemplate");
        (this.statusSystemTemplate = new Template()).init(this.statusSystemTemplateName);
        this.userMgmtTemplateName = conf.getInitParameter("UserMgmtTemplate");
        (this.userMgmtTemplate = new Template()).init(this.userMgmtTemplateName);
        this.userAddTemplateName = conf.getInitParameter("UserAddTemplate");
        (this.userAddTemplate = new Template()).init(this.userAddTemplateName);
        this.userDelTemplateName = conf.getInitParameter("UserDelTemplate");
        (this.userDelTemplate = new Template()).init(this.userDelTemplateName);
        this.userUpdateTemplateName = conf.getInitParameter("UserUpdateTemplate");
        (this.userUpdateTemplate = new Template()).init(this.userUpdateTemplateName);
        this.userUpdateFormTemplateName = conf.getInitParameter("UserUpdateFormTemplate");
        (this.userUpdateFormTemplate = new Template()).init(this.userUpdateFormTemplateName);
        this.configTemplateName = conf.getInitParameter("ConfigTemplate");
        (this.configTemplate = new Template()).init(this.configTemplateName);
        this.statsTemplateName = conf.getInitParameter("StatsTemplate");
        (this.statsTemplate = new Template()).init(this.statsTemplateName);
        this.logTemplateName = conf.getInitParameter("LogTemplate");
        (this.logTemplate = new Template()).init(this.logTemplateName);
        this.logAFISQueryTemplateName = conf.getInitParameter("LogAFISQueryTemplate");
        (this.logAFISQueryTemplate = new Template()).init(this.logAFISQueryTemplateName);
        this.logAuditRegTemplateName = conf.getInitParameter("LogAuditRegTemplate");
        (this.logAuditRegTemplate = new Template()).init(this.logAuditRegTemplateName);
        this.logAuditFetchTemplateName = conf.getInitParameter("LogAuditFetchTemplate");
        (this.logAuditFetchTemplate = new Template()).init(this.logAuditFetchTemplateName);
        this.logBatchVerifyWSTemplateName = conf.getInitParameter("LogBatchVerifyWSTemplate");
        (this.logBatchVerifyWSTemplate = new Template()).init(this.logBatchVerifyWSTemplateName);
        this.accessTemplateName = conf.getInitParameter("AccessTemplate");
        (this.accessTemplate = new Template()).init(this.accessTemplateName);
        final String tmp = conf.getInitParameter("DTVerifyDir");
        if (tmp != null) {
            this.dtVerifyDir = tmp;
        }
    }
    
    public void doGet(final HttpServletRequest request, final HttpServletResponse res) throws IOException, ServletException {
        String rv = null;
        final String action = request.getParameter("action");
        if (action != null) {
            if (action.equalsIgnoreCase("login")) {
                rv = this.generateLoginResponse(request);
            }
            else {
                final HttpSession session = request.getSession();
                final User uu = (User)session.getAttribute("User");
                if (uu == null) {
                    rv = this.generateLogoutResponse(request);
                }
                else if (action.equalsIgnoreCase("logout")) {
                    rv = this.generateLogoutResponse(request);
                }
                else if (action.equalsIgnoreCase("config")) {
                    rv = this.generateConfigResponse(request);
                }
                else if (action.equalsIgnoreCase("reload")) {
                    this.reloadTemplate();
                    rv = "reloaded";
                }
                else if (action.equalsIgnoreCase("load")) {
                    rv = this.generateLoadResponse(request);
                }
                else if (action.equalsIgnoreCase("status")) {
                    rv = this.generateStatusResponse(request);
                }
                else if (action.equalsIgnoreCase("nav")) {
                    rv = this.generateNavResponse(request);
                }
                else if (action.equalsIgnoreCase("navOperator")) {
                    rv = this.generateNavOperatorResponse(request);
                }
                else if (action.equalsIgnoreCase("getbatchlog")) {
                    rv = this.generateGetBatchLogResponse(request);
                }
                else if (action.equalsIgnoreCase("user")) {
                    rv = this.generateGetUserResponse(request, "");
                }
                else if (action.equalsIgnoreCase("deluser")) {
                    rv = this.generateDelUserResponse(request);
                }
                else if (action.equalsIgnoreCase("updateuser")) {
                    rv = this.generateUpdateUserResponse(request);
                }
                else if (action.equalsIgnoreCase("stats")) {
                    rv = this.generateStatsResponse(request);
                }
                else if (action.equalsIgnoreCase("access")) {
                    rv = this.generateAccessResponse(request);
                }
                else if (action.equalsIgnoreCase("log")) {
                    rv = this.generateLogResponse(request);
                }
                else if (action.equalsIgnoreCase("getfile")) {
                    this.getFile(request, res);
                }
                else if (action.equalsIgnoreCase("getauditfile")) {
                    this.getFile(request, res);
                }
                else if (action.equalsIgnoreCase("getbatchverifywsfile")) {
                    this.getBatchVerifyWSFile(request, res);
                }
                else if (action.equalsIgnoreCase("getbatchstatusfile")) {
                    this.getBatchStatusFile(request, res);
                }
                else {
                    rv = "unsupported request";
                }
            }
        }
        else {
            rv = this.generateLogoutResponse(request);
        }
        if (rv != null) {
            final OutputStream out = (OutputStream)res.getOutputStream();
            res.setStatus(200);
            out.write(rv.getBytes());
        }
    }
    
    public void doPost(final HttpServletRequest request, final HttpServletResponse res) throws IOException, ServletException {
        String rv = null;
        final String action = request.getParameter("action");
        ConsoleServlet.log.info((Object)("post action : " + action));
        if (action.equalsIgnoreCase("login")) {
            rv = this.generateLoginResponse(request);
        }
        else if (action.equalsIgnoreCase("adduser")) {
            rv = this.generateAddUserResponse(request);
        }
        else if (action.equalsIgnoreCase("updateuser")) {
            rv = this.generateUpdateUserResponse(request);
        }
        else {
            rv = "unsupported request";
        }
        final OutputStream out = (OutputStream)res.getOutputStream();
        res.setStatus(200);
        out.write(rv.getBytes());
    }
    
    public String generateAccessResponse(final HttpServletRequest request) {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        try {
            buf.append(this.accessTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String generateUpdateUserResponse(final HttpServletRequest request) {
        final HttpSession session = request.getSession();
        final User uu = (User)session.getAttribute("User");
        final StringBuffer buf = new StringBuffer();
        final VelocityContext context = new VelocityContext();
        if (uu.getName().equalsIgnoreCase("Administrator")) {
            ConsoleServlet.log.info((Object)("user update method " + request.getMethod()));
            if (request.getMethod().equalsIgnoreCase("POST")) {
                final StringBuffer message = new StringBuffer();
                boolean error = false;
                final String userid = request.getParameter("userid");
                final String uname = request.getParameter("name");
                final String passwd = request.getParameter("password");
                final String cpasswd = request.getParameter("cpassword");
                final String email = request.getParameter("email");
                ConsoleServlet.log.info((Object)("params :" + userid + " " + passwd + " " + cpasswd + " " + email));
                if (userid == null) {
                    message.append("User id required</br>");
                    error = true;
                }
                if (passwd == null) {
                    message.append("Password required</br>");
                    error = true;
                }
                if (cpasswd == null) {
                    message.append("Confirm Password required</br>");
                    error = true;
                }
                if (email == null) {
                    message.append("Email required</br>");
                    error = true;
                }
                if (passwd != null && cpasswd != null && !passwd.equals(cpasswd)) {
                    message.append("Password and Confirm Password do not match</br>");
                    error = true;
                }
                if (!error) {
                    try {
                        final UserDao userDao = (UserDao)this.ctx.getBean("userService");
                        final User nUser = userDao.getUserById(userid);
                        if (nUser == null) {
                            message.append("User not found, update failed");
                        }
                        else {
                            nUser.setEmail(email);
                            nUser.setPassword(passwd);
                            userDao.saveUser(nUser);
                        }
                    }
                    catch (Exception e) {
                        ConsoleServlet.log.error((Object)("error update user " + userid), (Throwable)e);
                        error = true;
                        message.append("Database error " + e.getMessage() + "</br>");
                    }
                }
                if (error) {
                    try {
                        context.put("message", (Object)message.toString());
                        context.put("name", (Object)uname);
                        context.put("userid", (Object)userid);
                        context.put("password", (Object)passwd);
                        context.put("cpassword", (Object)cpasswd);
                        context.put("email", (Object)email);
                        buf.append(this.userUpdateFormTemplate.generate(context));
                    }
                    catch (Exception e) {
                        ConsoleServlet.log.error((Object)e);
                    }
                }
                else {
                    final String adduser = this.getUserAdd(uu.getName());
                    context.put("message", (Object)"User succesfully updated");
                    context.put("adduser", (Object)adduser);
                    final String deluser = this.getUserDel(uu.getName());
                    context.put("deluser", (Object)deluser);
                    try {
                        buf.append(this.userMgmtTemplate.generate(context));
                    }
                    catch (Exception e2) {
                        ConsoleServlet.log.error((Object)e2);
                    }
                }
            }
            else {
                try {
                    final String userId = request.getParameter("userid");
                    ConsoleServlet.log.info((Object)("update user " + userId));
                    if (userId != null) {
                        try {
                            final UserDao userDao2 = (UserDao)this.ctx.getBean("userService");
                            final User u = userDao2.getUserById(userId);
                            if (u == null) {
                                buf.append(this.generateGetUserResponse(request, "User not found"));
                                ConsoleServlet.log.error((Object)("user id " + userId + " not found"));
                            }
                            else {
                                context.put("message", (Object)"");
                                context.put("name", (Object)u.getName());
                                context.put("userid", (Object)new Integer(u.getId()));
                                context.put("password", (Object)u.getPassword());
                                context.put("cpassword", (Object)u.getPassword());
                                context.put("email", (Object)u.getEmail());
                                buf.append(this.userUpdateFormTemplate.generate(context));
                            }
                        }
                        catch (Exception e3) {
                            context.put("message", (Object)("User delete failed " + e3.getMessage()));
                            ConsoleServlet.log.error((Object)("user delete failed userId=" + userId), (Throwable)e3);
                        }
                    }
                    else {
                        context.put("message", (Object)"User not found");
                    }
                }
                catch (Exception e4) {
                    ConsoleServlet.log.error((Object)e4);
                }
            }
        }
        else {
            buf.append("No rights to add user");
        }
        return buf.toString();
    }
    
    public String generateAddUserResponse(final HttpServletRequest request) {
        final HttpSession session = request.getSession();
        final User uu = (User)session.getAttribute("User");
        final StringBuffer buf = new StringBuffer();
        if (uu.getName().equalsIgnoreCase("Administrator")) {
            final VelocityContext context = new VelocityContext();
            final StringBuffer message = new StringBuffer();
            boolean error = false;
            String user = request.getParameter("name");
            final String passwd = request.getParameter("password");
            final String cpasswd = request.getParameter("cpassword");
            final String email = request.getParameter("email");
            ConsoleServlet.log.info((Object)("params :" + user + " " + passwd + " " + cpasswd + " " + email));
            if (user == null) {
                message.append("User name required</br>");
                error = true;
            }
            if (passwd == null) {
                message.append("Password required</br>");
                error = true;
            }
            if (cpasswd == null) {
                message.append("Confirm Password required</br>");
                error = true;
            }
            if (email == null) {
                message.append("Email required</br>");
                error = true;
            }
            if (passwd != null && cpasswd != null && !passwd.equals(cpasswd)) {
                message.append("Password and Confirm Password do not match</br>");
                error = true;
            }
            if (user != null && user.length() < 6) {
                message.append("User name should be 6 characters or longer");
                error = true;
            }
            if (!error) {
                try {
                    final UserDao userDao = (UserDao)this.ctx.getBean("userService");
                    final User eUser = userDao.getUser(user);
                    if (eUser != null) {
                        message.append("User name " + user + " already exist, please use new user name");
                        error = true;
                        user = "";
                    }
                    else {
                        final User nUser = new User();
                        nUser.setEmail(email);
                        nUser.setName(user);
                        nUser.setPassword(passwd);
                        userDao.saveUser(nUser);
                    }
                }
                catch (Exception e) {
                    ConsoleServlet.log.error((Object)("error adding user " + user), (Throwable)e);
                    error = true;
                    message.append("Database error " + e.getMessage() + "</br>");
                }
            }
            if (error) {
                try {
                    context.put("message", (Object)message.toString());
                    final String adduser = this.getUserAdd(uu.getName(), user, passwd, cpasswd, email);
                    context.put("adduser", (Object)adduser);
                    final String deluser = this.getUserDel(uu.getName());
                    context.put("deluser", (Object)deluser);
                    buf.append(this.userMgmtTemplate.generate(context));
                }
                catch (Exception e) {
                    ConsoleServlet.log.error((Object)e);
                }
            }
            else {
                final String adduser = this.getUserAdd(uu.getName());
                context.put("message", (Object)("User " + user + " succesfully added"));
                context.put("adduser", (Object)adduser);
                final String deluser = this.getUserDel(uu.getName());
                context.put("deluser", (Object)deluser);
                try {
                    buf.append(this.userMgmtTemplate.generate(context));
                }
                catch (Exception e2) {
                    ConsoleServlet.log.error((Object)e2);
                }
            }
        }
        else {
            buf.append("No rights to add user");
        }
        return buf.toString();
    }
    
    public void getFile(final HttpServletRequest request, final HttpServletResponse res) {
        final String logfile = request.getParameter("logfile");
        ConsoleServlet.log.info((Object)("getfile " + logfile));
        if (logfile != null) {
            final LogFileService s = (LogFileService)this.ctx.getBean("logService");
            final String c = s.getLogFile(logfile);
            res.setContentType("application/x-download");
            res.setHeader("Content-Disposition", "attachment; filename=" + logfile);
            try {
                final OutputStream out = (OutputStream)res.getOutputStream();
                out.write(c.getBytes());
            }
            catch (IOException e) {
                ConsoleServlet.log.error((Object)("Erro processing " + logfile));
            }
        }
    }
    
    public void getBatchVerifyWSFile(final HttpServletRequest request, final HttpServletResponse res) {
        final String logfile = request.getParameter("logfile");
        ConsoleServlet.log.info((Object)("getfile " + logfile));
        if (logfile != null) {
            final LogFileService s = (LogFileService)this.ctx.getBean("logService");
            final String c = s.getBatchVerifyWSLogFile(logfile);
            res.setContentType("application/x-download");
            res.setHeader("Content-Disposition", "attachment; filename=" + logfile);
            try {
                final OutputStream out = (OutputStream)res.getOutputStream();
                out.write(c.getBytes());
            }
            catch (IOException e) {
                ConsoleServlet.log.error((Object)("Erro processing " + logfile));
            }
        }
    }
    
    public void getBatchStatusFile(final HttpServletRequest request, final HttpServletResponse res) {
        final String logfile = request.getParameter("logfile");
        ConsoleServlet.log.info((Object)("getfile " + logfile));
        if (logfile != null) {
            final LogFileService s = (LogFileService)this.ctx.getBean("logService");
            final String c = s.getBatchRunLogFile(logfile);
            res.setContentType("application/x-download");
            res.setHeader("Content-Disposition", "attachment; filename=" + logfile);
            try {
                final OutputStream out = (OutputStream)res.getOutputStream();
                out.write(c.getBytes());
            }
            catch (IOException e) {
                ConsoleServlet.log.error((Object)("Erro processing " + logfile));
            }
        }
    }
    
    public void getAuditFile(final HttpServletRequest request, final HttpServletResponse res) {
        final String logfile = request.getParameter("logfile");
        ConsoleServlet.log.info((Object)("getauditfile " + logfile));
        if (logfile != null) {
            final LogFileService s = (LogFileService)this.ctx.getBean("logService");
            final String c = s.getAuditLogFile(logfile);
            res.setContentType("application/x-download");
            res.setHeader("Content-Disposition", "attachment; filename=" + logfile);
            try {
                final OutputStream out = (OutputStream)res.getOutputStream();
                out.write(c.getBytes());
            }
            catch (IOException e) {
                ConsoleServlet.log.error((Object)("Erro processing " + logfile));
            }
        }
    }
    
    public String generateLogResponse(final HttpServletRequest request) {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        try {
            final String logAFISQuery = this.getLogAfisQuery();
            final String logAuditReg = this.getLogAuditReg();
            final String logAuditFetch = this.getLogAuditFetch();
            final String logBatchVerifyWS = this.getLogBatchVerifyWS();
            ConsoleServlet.log.info((Object)("Query log afis " + logAuditFetch));
            context.put("LogAFISQueryServer", (Object)logAFISQuery);
            context.put("LogAuditReg", (Object)logAuditReg);
            context.put("LogAuditFetch", (Object)logAuditFetch);
            context.put("LogBatchVerifyWS", (Object)logBatchVerifyWS);
            buf.append(this.logTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String generateStatsResponse(final HttpServletRequest request) {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        try {
            buf.append(this.statsTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String generateGetBatchLogResponse(final HttpServletRequest request) {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        final String batchFilename = request.getParameter("batchfilename");
        return buf.toString();
    }
    
    public String generateConfigResponse(final HttpServletRequest request) {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        try {
            final BasicDataSource ds = (BasicDataSource)this.ctx.getBean("dataSource");
            final String url = ds.getUrl();
            final String uname = ds.getUsername();
            final String drivername = ds.getDriverClassName();
            context.put("username", (Object)uname);
            context.put("url", (Object)url);
            context.put("driver", (Object)drivername);
            buf.append(this.configTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String generateLoginResponse(final HttpServletRequest request) {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        final String user = request.getParameter("user");
        final String passwd = request.getParameter("password");
        ConsoleServlet.aaLog.info((Object)("LoginRequest:" + request.getRemoteAddr() + ":" + "user:" + user));
        final UserDao userDao = (UserDao)this.ctx.getBean("userService");
        final User u = userDao.getUser(user);
        if (u != null) {
            ConsoleServlet.log.info((Object)("user " + u.getName() + " found"));
        }
        context.put("user", (Object)user);
        try {
            if (u != null && u.validPasswd(passwd)) {
                ConsoleServlet.aaLog.info((Object)("LoginRequest:" + request.getRemoteAddr() + ":" + "user:" + user + ":success"));
                if (u.getName().equals("Administrator")) {
                    buf.append(this.loginTemplate.generate(context));
                }
                else {
                    buf.append(this.loginOperatorTemplate.generate(context));
                }
                final HttpSession session = request.getSession();
                session.setAttribute("User", (Object)u);
            }
            else {
                ConsoleServlet.aaLog.info((Object)("LoginRequest:" + request.getRemoteAddr() + ":" + "user:" + user + ":fail"));
                context.put("message", (Object)"Login Error");
                buf.append(this.errloginTemplate.generate(context));
            }
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String generateLogoutResponse(final HttpServletRequest request) {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        final HttpSession session = request.getSession();
        final User user = (User)session.getAttribute("User");
        if (user != null) {
            ConsoleServlet.aaLog.info((Object)("LogoutRequest:" + request.getRemoteAddr() + ":" + "user:" + user.getName()));
        }
        session.setAttribute("User", (Object)null);
        context.put("message", (Object)"");
        try {
            buf.append(this.logoutTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String generateLoadResponse(final HttpServletRequest request) {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        final String template = request.getParameter("template");
        final String user = request.getParameter("user");
        context.put("", (Object)"");
        try {
            final Template t = new Template();
            t.init(String.valueOf(this.templateDir) + template);
            buf.append(t.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String generateNavResponse(final HttpServletRequest request) {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        final String user = request.getParameter("user");
        context.put("user", (Object)user);
        try {
            buf.append(this.navTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String generateNavOperatorResponse(final HttpServletRequest request) {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        final String user = request.getParameter("user");
        context.put("user", (Object)user);
        try {
            buf.append(this.navOperatorTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String generateStatusResponse(final HttpServletRequest request) {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        final String statusAFISQuery = this.getStatusAFISQuery();
        final String statusBatch = this.getStatusBatch();
        final String statusBatchVerify = this.getStatusBatchVerify();
        final String statusDTVerifyBatch = this.getStatusDTVerifyBatch();
        final String statusSystem = this.getStatusSystem();
        final String user = request.getParameter("user");
        context.put("user", (Object)user);
        context.put("StatusAFISQueryServerStatus", (Object)statusAFISQuery);
        context.put("StatusBatchStatus", (Object)statusBatch);
        context.put("StatusBatchVerifyStatus", (Object)statusBatchVerify);
        context.put("StatusDTVerifyBatch", (Object)statusDTVerifyBatch);
        context.put("StatusSystem", (Object)statusSystem);
        try {
            buf.append(this.statusTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String generateGetUserResponse(final HttpServletRequest request, final String message) {
        final HttpSession session = request.getSession();
        final User uu = (User)session.getAttribute("User");
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        final String user = request.getParameter("user");
        context.put("user", (Object)user);
        final String adduser = this.getUserAdd(user);
        context.put("message", (Object)message);
        context.put("adduser", (Object)adduser);
        final String deluser = this.getUserDel(user);
        context.put("deluser", (Object)deluser);
        try {
            buf.append(this.userMgmtTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String generateDelUserResponse(final HttpServletRequest request) {
        final HttpSession session = request.getSession();
        final User user = (User)session.getAttribute("User");
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        final String adduser = this.getUserAdd(user.getName());
        context.put("adduser", (Object)adduser);
        try {
            final String userId = request.getParameter("userid");
            ConsoleServlet.log.info((Object)("delete user " + userId));
            if (userId != null) {
                try {
                    final UserDao userDao = (UserDao)this.ctx.getBean("userService");
                    userDao.deleteUser(userId);
                    context.put("message", (Object)"User deleted");
                }
                catch (Exception e) {
                    context.put("message", (Object)("User delete failed " + e.getMessage()));
                    ConsoleServlet.log.error((Object)("user delete failed userId=" + userId), (Throwable)e);
                }
            }
            else {
                context.put("message", (Object)"User not found");
            }
            final String deluser = this.getUserDel(user.getName());
            context.put("deluser", (Object)deluser);
            buf.append(this.userMgmtTemplate.generate(context));
        }
        catch (Exception e2) {
            ConsoleServlet.log.error((Object)e2);
        }
        return buf.toString();
    }
    
    public void reloadTemplate() {
        (this.loginTemplate = new Template()).init(this.loginTemplateName);
        (this.statusTemplate = new Template()).init(this.statusTemplateName);
        (this.statusAFISQueryTemplate = new Template()).init(this.statusAFISQueryTemplateName);
        (this.navTemplate = new Template()).init(this.navTemplateName);
        (this.statusBatchTemplate = new Template()).init(this.statusBatchTemplateName);
        (this.statusDTVerifyBatchTemplate = new Template()).init(this.statusDTVerifyBatchTemplateName);
        (this.statusSystemTemplate = new Template()).init(this.statusSystemTemplateName);
        (this.userMgmtTemplate = new Template()).init(this.userMgmtTemplateName);
        (this.userAddTemplate = new Template()).init(this.userAddTemplateName);
        (this.logoutTemplate = new Template()).init(this.logoutTemplateName);
        (this.configTemplate = new Template()).init(this.configTemplateName);
        (this.statsTemplate = new Template()).init(this.statsTemplateName);
        (this.logTemplate = new Template()).init(this.logTemplateName);
        (this.logAFISQueryTemplate = new Template()).init(this.logAFISQueryTemplateName);
        (this.logAuditRegTemplate = new Template()).init(this.logAuditRegTemplateName);
        (this.logAuditFetchTemplate = new Template()).init(this.logAuditFetchTemplateName);
        (this.accessTemplate = new Template()).init(this.accessTemplateName);
    }
    
    public String getLogAfisQuery() {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        try {
            buf.append(this.logAFISQueryTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)"Error", (Throwable)e);
        }
        return buf.toString();
    }
    
    public String getLogAuditReg() {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        try {
            buf.append(this.logAuditRegTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)"Error", (Throwable)e);
        }
        return buf.toString();
    }
    
    public String getLogAuditFetch() {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        try {
            buf.append(this.logAuditFetchTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)"Error", (Throwable)e);
        }
        return buf.toString();
    }
    
    public String getLogBatchVerifyWS() {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        try {
            buf.append(this.logBatchVerifyWSTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)"Error", (Throwable)e);
        }
        return buf.toString();
    }
    
    public String getStatusAFISQuery() {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        try {
            final InetAddress addr = InetAddress.getLocalHost();
            final byte[] ipAddr = addr.getAddress();
            final String hostname = addr.getHostName();
            final AFISStatus status = AFISStatus.getINSTANCE();
            final Date now = new Date();
            final long diff = (now.getTime() - status.getStartDate().getTime()) / 1000L;
            context.put("hostname", (Object)hostname);
            context.put("dateStart", (Object)ConsoleServlet.SDF.format(status.getStartDate()));
            context.put("currentTime", (Object)ConsoleServlet.SDF.format(now));
            context.put("uptime", (Object)(String.valueOf(diff) + " seconds"));
            context.put("dbStatus", (Object)this.checkDbStatus());
            context.put("version", (Object)status.getSVersion());
            context.put("qversion", (Object)status.getQVersion());
            context.put("liveConnections", (Object)new Integer(status.getLiveConnections()));
            context.put("totalQueryRequests", (Object)new Integer(status.getTotalQueryRequests()));
            context.put("totalDTVerifyRequests", (Object)new Integer(status.getTotalDTVerifyRequests()));
            context.put("totalLiveRegistration", (Object)new Integer(status.getTotalLiveRegistration()));
            buf.append(this.statusAFISQueryTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String getStatusBatch() {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        try {
            buf.append(this.statusBatchTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String getStatusBatchVerify() {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        try {
            final List files = DiskUtil.getFilesInDir(this.statusBatchVerifyDir);
            final String fileList = this.populate(files);
            final boolean errorFileOlder24Hours = DiskUtil.getFileStatusOlder24Hours(this.statusBatchVerifyDir);
            if (errorFileOlder24Hours) {
                context.put("alarm", (Object)"Error, found files olders than 24 hours, contact adminsitrator");
                context.put("alarmColour", (Object)"#FF0000");
            }
            else {
                context.put("alarm", (Object)"OK, no files olders than 24 hours found");
                context.put("alarmColour", (Object)"#00FF00");
            }
            context.put("recentBatchVerifyFiles", (Object)fileList);
            context.put("DirName", (Object)this.statusBatchVerifyDir);
            buf.append(this.statusBatchVerifyTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String getStatusDTVerifyBatch() {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        try {
            final boolean fileOlder24hours = DiskUtil.getFileStatusOlder24Hours(this.dtVerifyDir, "AIVRFDTE");
            if (fileOlder24hours) {
                context.put("alarm", (Object)"File AIVRFDTE older than 24 hours. Please inform Administrator");
                context.put("alarmColour", (Object)"#FF0000");
            }
            else {
                context.put("alarm", (Object)"File AIVRFDTE is ok");
                context.put("alarmColour", (Object)"#00FF00");
            }
            context.put("fileList", (Object)this.populate(DiskUtil.getFilesInDir(this.dtVerifyDir)));
            context.put("DirName", (Object)this.dtVerifyDir);
            context.put("recentDTVerifyBatchStatus", (Object)this.populateBatchStatus());
            buf.append(this.statusDTVerifyBatchTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String populateBatchStatus() {
        final DtVerifyStatusDao bsDao = (DtVerifyStatusDao)this.ctx.getBean("dtVerifyStatusDAO");
        final List l = bsDao.getRecentDTVerifyStatus(30);
        final StringBuffer b = new StringBuffer();
        b.append("<table border=\"1\">");
        b.append("<tr><td align=left>Recent DT_Verify Batch Run Status</td><td>");
        b.append(l.size());
        b.append("</td><td align=left><p></p></td></tr>");
        b.append("<tr><td align=left>Server Name</td><td>");
        b.append("Status");
        b.append("</td><td align=left><p>Completed</p></td></tr>");
        for (int i = 0; i < l.size(); ++i) {
            final DTVerifyStatus bs = (DTVerifyStatus)l.get(i);
            b.append("<tr><td align=left>");
            b.append(bs.getServerName());
            b.append("</td><td align=left><p>");
            b.append(bs.getStatus());
            b.append("</p></td>");
            b.append("<td align=left><p>");
            b.append(bs.getBatchCompleted());
            b.append("</p></td></tr>");
        }
        b.append("</table>");
        return b.toString();
    }
    
    public String populate(final List l) {
        final StringBuffer b = new StringBuffer();
        b.append("<table border=\"1\">");
        b.append("<tr><td align=left>File Count</td><td>");
        b.append(l.size());
        b.append("</td><td align=left><p></p></td></tr>");
        for (int i = 0; i < l.size(); ++i) {
            final File f = (File)l.get(i);
            b.append("<tr><td align=left>");
            b.append(f.getName());
            b.append("</td><td align=left><p>");
            b.append(ConsoleServlet.SDF.format(new Date(f.lastModified())));
            b.append("</p></td></tr>");
        }
        b.append("</table>");
        return b.toString();
    }
    
    public String getStatusSystem() {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        try {
            final AFISStatus status = AFISStatus.getINSTANCE();
            final String free = status.getDiskFreeSpace();
            context.put("free", (Object)free);
            context.put("diskSize", (Object)new Integer(status.getDiskSize()));
            final double util = status.getDiskUtilization();
            if (util < 20.0 && util >= 0.0) {
                context.put("alarm", (Object)"Free Disk Space below 20% threshold. Inform Administrator");
                context.put("alarmColour", (Object)"#FF0000");
            }
            else if (util >= 0.0) {
                context.put("alarm", (Object)"Free Disk Space above 20% threshold");
                context.put("alarmColour", (Object)"#00FF00");
            }
            else if (util < 0.0) {
                context.put("alarm", (Object)"Settings error, cannot calculate free disk spac percentage");
                context.put("alarmColour", (Object)"#FFFF00");
            }
            final StringBuilder sb = new StringBuilder();
            final Object[] obj = { new Double(util) };
            final String sutil = String.format("%.2f", obj);
            context.put("utilization", (Object)sutil);
            buf.append(this.statusSystemTemplate.generate(context));
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String getUserAdd(final String user) {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        try {
            if (user.equalsIgnoreCase("Administrator")) {
                context.put("name", (Object)"");
                context.put("password", (Object)"");
                context.put("cpassword", (Object)"");
                context.put("email", (Object)"");
                buf.append(this.userAddTemplate.generate(context));
            }
            else {
                buf.append("No rights to add user");
            }
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String getUserAdd(final String user, final String name, final String passwd, final String cpasswd, final String email) {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        try {
            if (user.equalsIgnoreCase("Administrator")) {
                if (name != null) {
                    context.put("name", (Object)name);
                }
                else {
                    context.put("name", (Object)"");
                }
                context.put("password", (Object)"");
                context.put("cpassword", (Object)"");
                if (email != null) {
                    context.put("email", (Object)email);
                }
                else {
                    context.put("email", (Object)"");
                }
                buf.append(this.userAddTemplate.generate(context));
            }
            else {
                buf.append("No rights to add user");
            }
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String getUserDel(final String user) {
        final VelocityContext context = new VelocityContext();
        final StringBuffer buf = new StringBuffer();
        final StringBuffer tmp = new StringBuffer();
        try {
            if (user.equalsIgnoreCase("Administrator")) {
                final UserDao userDao = (UserDao)this.ctx.getBean("userService");
                final List l = userDao.getUsers();
                for (int i = 0; i < l.size(); ++i) {
                    final User u = (User)l.get(i);
                    if (!u.getName().equals("Administrator")) {
                        tmp.append("<tr><td >[" + u.getName() + "]</td><td ><a href=\"/afis/Console?action=updateuser&userid=" + u.getId() + "\">edit</a></td><td ><a href=\"/afis/Console?action=deluser&userid=" + u.getId() + "\">delete</a></td></tr>");
                    }
                }
                context.put("deluser_list", (Object)tmp.toString());
                buf.append(this.userDelTemplate.generate(context));
            }
            else {
                buf.append("No rights to delete user");
            }
        }
        catch (Exception e) {
            ConsoleServlet.log.error((Object)e);
        }
        return buf.toString();
    }
    
    public String checkDbStatus() {
        String status = "error";
        try {
            final BasicDataSource ds = (BasicDataSource)this.ctx.getBean("dataSource");
            final Connection conn = ds.getConnection();
            status = "ok";
            conn.close();
        }
        catch (SQLException e) {
            ConsoleServlet.log.error((Object)"SQL Error", (Throwable)e);
            status = "error";
        }
        return status;
    }
}
