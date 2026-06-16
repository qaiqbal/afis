// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.query.impl.runtime;

import javax.xml.bind.DatatypeConverter;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.PropertyException;
import javax.xml.bind.Unmarshaller;
import javax.xml.bind.Validator;

import com.sun.msv.grammar.Grammar;
import com.sun.xml.bind.DatatypeConverterImpl;
import com.sun.xml.bind.Messages;

public class DefaultJAXBContextImpl extends JAXBContext
{
    private GrammarInfo gi;
    private Grammar grammar;
    
    public DefaultJAXBContextImpl(final String contextPath, final ClassLoader classLoader) throws JAXBException {
        this(GrammarInfoFacade.createGrammarInfoFacade(contextPath, classLoader));
        DatatypeConverter.setDatatypeConverter(DatatypeConverterImpl.theInstance);
    }
    
    public DefaultJAXBContextImpl(final GrammarInfo gi) {
        this.gi = null;
        this.grammar = null;
        this.gi = gi;
    }
    
    public GrammarInfo getGrammarInfo() {
        return this.gi;
    }
    
    public synchronized Grammar getGrammar() throws JAXBException {
        if (this.grammar == null) {
            this.grammar = this.gi.getGrammar();
        }
        return this.grammar;
    }
    
    public Marshaller createMarshaller() throws JAXBException {
        return (Marshaller)new MarshallerImpl(this);
    }
    
    public Unmarshaller createUnmarshaller() throws JAXBException {
        return (Unmarshaller)new UnmarshallerImpl(this, this.gi);
    }
    
    public Validator createValidator() throws JAXBException {
        return (Validator)new ValidatorImpl(this);
    }
    
    public Object newInstance(final Class javaContentInterface) throws JAXBException {
        if (javaContentInterface == null) {
            throw new JAXBException(Messages.format("DefaultJAXBContextImpl.CINotNull"));
        }
        try {
            final Class c = this.gi.getDefaultImplementation(javaContentInterface);
            if (c == null) {
                throw new JAXBException(Messages.format("ImplementationRegistry.MissingInterface", (Object)javaContentInterface));
            }
            return c.newInstance();
        }
        catch (Exception e) {
            throw new JAXBException((Throwable)e);
        }
    }
    
    public void setProperty(final String name, final Object value) throws PropertyException {
        throw new PropertyException(name, value);
    }
    
    public Object getProperty(final String name) throws PropertyException {
        throw new PropertyException(name);
    }
}
