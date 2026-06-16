// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.web.template;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.Velocity;
import org.apache.velocity.context.Context;

public class Template
{
    String template;
    String fname;
    static Log logger;
    static /* synthetic */ Class class$0;
    
    static {
        Class class$0;
        if ((class$0 = Template.class$0) == null) {
            try {
                class$0 = (Template.class$0 = Class.forName("alltrix.afis.web.template.Template"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        Template.logger = LogFactory.getLog(class$0);
    }
    
    public void init(final String fileName) {
        this.getTemplateFromFile(this.fname = fileName);
    }
    
    public String getTemplateFromFile(final String name) {
        final StringBuffer buf = new StringBuffer();
        try {
            final FileReader r = new FileReader(name);
            final BufferedReader br = new BufferedReader(r);
            for (String in = br.readLine(); in != null; in = br.readLine()) {
                buf.append(in);
            }
        }
        catch (IOException e) {
            Template.logger.error((Object)e);
        }
        return buf.toString();
    }
    
    public String getTemplate() {
        if (this.template == null) {
            this.template = this.getTemplateFromFile(this.fname);
        }
        return this.template;
    }
    
    public String generate(final VelocityContext context) throws Exception {
        Velocity.init();
        final Reader reader = new StringReader(this.getTemplate());
        final StringWriter writer = new StringWriter();
        Velocity.evaluate((Context)context, (Writer)writer, "test", reader);
        return writer.toString();
    }
}
