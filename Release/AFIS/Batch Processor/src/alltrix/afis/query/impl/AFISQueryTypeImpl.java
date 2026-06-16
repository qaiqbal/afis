// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.query.impl;

import javax.xml.bind.Element;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

import com.sun.msv.grammar.Grammar;
import com.sun.msv.verifier.DocumentDeclaration;
import com.sun.msv.verifier.regexp.REDocumentDeclaration;
import com.sun.xml.bind.JAXBObject;
import com.sun.xml.bind.validator.SchemaDeserializer;

import alltrix.afis.query.AFISQueryType;
import alltrix.afis.query.RequestType;
import alltrix.afis.query.ResponseType;
import alltrix.afis.query.impl.runtime.AbstractUnmarshallingEventHandlerImpl;
import alltrix.afis.query.impl.runtime.UnmarshallableObject;
import alltrix.afis.query.impl.runtime.UnmarshallingContext;
import alltrix.afis.query.impl.runtime.UnmarshallingEventHandler;
import alltrix.afis.query.impl.runtime.Util;
import alltrix.afis.query.impl.runtime.ValidatableObject;
import alltrix.afis.query.impl.runtime.XMLSerializable;
import alltrix.afis.query.impl.runtime.XMLSerializer;

public class AFISQueryTypeImpl implements AFISQueryType, JAXBObject, UnmarshallableObject, XMLSerializable, ValidatableObject
{
    protected ResponseType _Response;
    protected String _Transid;
    protected RequestType _Request;
    public static final Class version;
    private static Grammar schemaFragment;
    static /* synthetic */ Class class$0;
    static /* synthetic */ Class class$1;
    
    static {
        Class class$0;
        if ((class$0 = AFISQueryTypeImpl.class$0) == null) {
            try {
                class$0 = (AFISQueryTypeImpl.class$0 = Class.forName("alltrix.afis.query.impl.JAXBVersion"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        version = class$0;
    }
    
    private static final Class PRIMARY_INTERFACE_CLASS() {
        Class class$1;
        if ((class$1 = AFISQueryTypeImpl.class$1) == null) {
            try {
                class$1 = (AFISQueryTypeImpl.class$1 = Class.forName("alltrix.afis.query.AFISQueryType"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        return class$1;
    }
    
    public ResponseType getResponse() {
        return this._Response;
    }
    
    public void setResponse(final ResponseType value) {
        this._Response = value;
    }
    
    public String getTransid() {
        return this._Transid;
    }
    
    public void setTransid(final String value) {
        this._Transid = value;
    }
    
    public RequestType getRequest() {
        return this._Request;
    }
    
    public void setRequest(final RequestType value) {
        this._Request = value;
    }
    
    public UnmarshallingEventHandler createUnmarshaller(final UnmarshallingContext context) {
        return new Unmarshaller(context);
    }
    
    public void serializeBody(final XMLSerializer context) throws SAXException {
        if (this._Response == null && this._Request != null) {
            if (this._Request instanceof Element) {
                context.childAsBody((JAXBObject)this._Request, "Request");
            }
            else {
                context.startElement("", "Request");
                context.childAsURIs((JAXBObject)this._Request, "Request");
                context.endNamespaceDecls();
                context.childAsAttributes((JAXBObject)this._Request, "Request");
                context.endAttributes();
                context.childAsBody((JAXBObject)this._Request, "Request");
                context.endElement();
            }
        }
        else if (this._Response != null && this._Request == null) {
            if (this._Response instanceof Element) {
                context.childAsBody((JAXBObject)this._Response, "Response");
            }
            else {
                context.startElement("", "Response");
                context.childAsURIs((JAXBObject)this._Response, "Response");
                context.endNamespaceDecls();
                context.childAsAttributes((JAXBObject)this._Response, "Response");
                context.endAttributes();
                context.childAsBody((JAXBObject)this._Response, "Response");
                context.endElement();
            }
        }
    }
    
    public void serializeAttributes(final XMLSerializer context) throws SAXException {
        context.startAttribute("", "transid");
        try {
            context.text(this._Transid, "Transid");
        }
        catch (Exception e) {
            Util.handlePrintConversionException(this, e, context);
        }
        context.endAttribute();
        if (this._Response == null && this._Request != null) {
            if (this._Request instanceof Element) {
                context.childAsAttributes((JAXBObject)this._Request, "Request");
            }
        }
        else if (this._Response != null && this._Request == null && this._Response instanceof Element) {
            context.childAsAttributes((JAXBObject)this._Response, "Response");
        }
    }
    
    public void serializeURIs(final XMLSerializer context) throws SAXException {
        if (this._Response == null && this._Request != null) {
            if (this._Request instanceof Element) {
                context.childAsURIs((JAXBObject)this._Request, "Request");
            }
        }
        else if (this._Response != null && this._Request == null && this._Response instanceof Element) {
            context.childAsURIs((JAXBObject)this._Response, "Response");
        }
    }
    
    public Class getPrimaryInterface() {
        Class class$1;
        if ((class$1 = AFISQueryTypeImpl.class$1) == null) {
            try {
                class$1 = (AFISQueryTypeImpl.class$1 = Class.forName("alltrix.afis.query.AFISQueryType"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        return class$1;
    }
    
    public DocumentDeclaration createRawValidator() {
        if (AFISQueryTypeImpl.schemaFragment == null) {
            AFISQueryTypeImpl.schemaFragment = SchemaDeserializer.deserialize("¬\u00ed\u0000\u0005sr\u0000\u001fcom.sun.msv.grammar.SequenceExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000\u001dcom.sun.msv.grammar.BinaryExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\u0004exp1t\u0000 Lcom/sun/msv/grammar/Expression;L\u0000\u0004exp2q\u0000~\u0000\u0002xr\u0000\u001ecom.sun.msv.grammar.Expression\u00f8\u0018\u0082\u00e8N5~O\u0002\u0000\u0002L\u0000\u0013epsilonReducibilityt\u0000\u0013Ljava/lang/Boolean;L\u0000\u000bexpandedExpq\u0000~\u0000\u0002xpppsr\u0000\u001dcom.sun.msv.grammar.ChoiceExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0001ppsq\u0000~\u0000\u0006ppsq\u0000~\u0000\u0006ppsr\u0000'com.sun.msv.grammar.trex.ElementPattern\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\tnameClasst\u0000\u001fLcom/sun/msv/grammar/NameClass;xr\u0000\u001ecom.sun.msv.grammar.ElementExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002Z\u0000\u001aignoreUndeclaredAttributesL\u0000\fcontentModelq\u0000~\u0000\u0002xq\u0000~\u0000\u0003pp\u0000sq\u0000~\u0000\u0006ppsr\u0000 com.sun.msv.grammar.OneOrMoreExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000\u001ccom.sun.msv.grammar.UnaryExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\u0003expq\u0000~\u0000\u0002xq\u0000~\u0000\u0003sr\u0000\u0011java.lang.Boolean\u00cd r\u0080\u00d5\u009c\u00fa\u00ee\u0002\u0000\u0001Z\u0000\u0005valuexp\u0000psr\u0000 com.sun.msv.grammar.AttributeExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\u0003expq\u0000~\u0000\u0002L\u0000\tnameClassq\u0000~\u0000\u000bxq\u0000~\u0000\u0003q\u0000~\u0000\u0013psr\u00002com.sun.msv.grammar.Expression$AnyStringExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0003sq\u0000~\u0000\u0012\u0001psr\u0000 com.sun.msv.grammar.AnyNameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000\u001dcom.sun.msv.grammar.NameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xpsr\u00000com.sun.msv.grammar.Expression$EpsilonExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0003q\u0000~\u0000\u0018psr\u0000#com.sun.msv.grammar.SimpleNameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\tlocalNamet\u0000\u0012Ljava/lang/String;L\u0000\fnamespaceURIq\u0000~\u0000\u001fxq\u0000~\u0000\u001at\u0000\u001aalltrix.afis.query.Requestt\u0000+http://java.sun.com/jaxb/xjc/dummy-elementssq\u0000~\u0000\npp\u0000sq\u0000~\u0000\u0000ppsq\u0000~\u0000\npp\u0000sq\u0000~\u0000\u0006ppsq\u0000~\u0000\u000fq\u0000~\u0000\u0013psq\u0000~\u0000\u0014q\u0000~\u0000\u0013pq\u0000~\u0000\u0017q\u0000~\u0000\u001bq\u0000~\u0000\u001dsq\u0000~\u0000\u001et\u0000\u001ealltrix.afis.query.RequestTypeq\u0000~\u0000\"sq\u0000~\u0000\u0006ppsq\u0000~\u0000\u0014q\u0000~\u0000\u0013psr\u0000\u001bcom.sun.msv.grammar.DataExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\u0002dtt\u0000\u001fLorg/relaxng/datatype/Datatype;L\u0000\u0006exceptq\u0000~\u0000\u0002L\u0000\u0004namet\u0000\u001dLcom/sun/msv/util/StringPair;xq\u0000~\u0000\u0003ppsr\u0000\"com.sun.msv.datatype.xsd.QnameType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000*com.sun.msv.datatype.xsd.BuiltinAtomicType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000%com.sun.msv.datatype.xsd.ConcreteType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000'com.sun.msv.datatype.xsd.XSDatatypeImpl\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\fnamespaceUriq\u0000~\u0000\u001fL\u0000\btypeNameq\u0000~\u0000\u001fL\u0000\nwhiteSpacet\u0000.Lcom/sun/msv/datatype/xsd/WhiteSpaceProcessor;xpt\u0000 http://www.w3.org/2001/XMLSchemat\u0000\u0005QNamesr\u00005com.sun.msv.datatype.xsd.WhiteSpaceProcessor$Collapse\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000,com.sun.msv.datatype.xsd.WhiteSpaceProcessor\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xpsr\u00000com.sun.msv.grammar.Expression$NullSetExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0003ppsr\u0000\u001bcom.sun.msv.util.StringPair\u00d0t\u001ejB\u008f\u008d \u0002\u0000\u0002L\u0000\tlocalNameq\u0000~\u0000\u001fL\u0000\fnamespaceURIq\u0000~\u0000\u001fxpq\u0000~\u00008q\u0000~\u00007sq\u0000~\u0000\u001et\u0000\u0004typet\u0000)http://www.w3.org/2001/XMLSchema-instanceq\u0000~\u0000\u001dsq\u0000~\u0000\u001et\u0000\u0007Requestt\u0000\u0000sq\u0000~\u0000\npp\u0000sq\u0000~\u0000\u0006ppsq\u0000~\u0000\u000fq\u0000~\u0000\u0013psq\u0000~\u0000\u0014q\u0000~\u0000\u0013pq\u0000~\u0000\u0017q\u0000~\u0000\u001bq\u0000~\u0000\u001dsq\u0000~\u0000\u001et\u0000\u001balltrix.afis.query.Responseq\u0000~\u0000\"sq\u0000~\u0000\npp\u0000sq\u0000~\u0000\u0000ppsq\u0000~\u0000\npp\u0000sq\u0000~\u0000\u0006ppsq\u0000~\u0000\u000fq\u0000~\u0000\u0013psq\u0000~\u0000\u0014q\u0000~\u0000\u0013pq\u0000~\u0000\u0017q\u0000~\u0000\u001bq\u0000~\u0000\u001dsq\u0000~\u0000\u001et\u0000\u001falltrix.afis.query.ResponseTypeq\u0000~\u0000\"sq\u0000~\u0000\u0006ppsq\u0000~\u0000\u0014q\u0000~\u0000\u0013pq\u0000~\u00000q\u0000~\u0000@q\u0000~\u0000\u001dsq\u0000~\u0000\u001et\u0000\bResponseq\u0000~\u0000Esq\u0000~\u0000\u0014ppsq\u0000~\u0000-ppsr\u0000#com.sun.msv.datatype.xsd.StringType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001Z\u0000\risAlwaysValidxq\u0000~\u00002q\u0000~\u00007t\u0000\u0006stringsr\u00005com.sun.msv.datatype.xsd.WhiteSpaceProcessor$Preserve\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000:\u0001q\u0000~\u0000=sq\u0000~\u0000>q\u0000~\u0000\\q\u0000~\u00007sq\u0000~\u0000\u001et\u0000\u0007transidq\u0000~\u0000Esr\u0000\"com.sun.msv.grammar.ExpressionPool\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\bexpTablet\u0000/Lcom/sun/msv/grammar/ExpressionPool$ClosedHash;xpsr\u0000-com.sun.msv.grammar.ExpressionPool$ClosedHash\u00d7j\u00d0N\u00ef\u00e8\u00ed\u001c\u0003\u0000\u0003I\u0000\u0005countB\u0000\rstreamVersionL\u0000\u0006parentt\u0000$Lcom/sun/msv/grammar/ExpressionPool;xp\u0000\u0000\u0000\u0010\u0001pq\u0000~\u0000+q\u0000~\u0000Tq\u0000~\u0000\tq\u0000~\u0000\u000eq\u0000~\u0000&q\u0000~\u0000Gq\u0000~\u0000Oq\u0000~\u0000\u0007q\u0000~\u0000$q\u0000~\u0000Mq\u0000~\u0000\bq\u0000~\u0000\u0011q\u0000~\u0000'q\u0000~\u0000Hq\u0000~\u0000Pq\u0000~\u0000\u0005x");
        }
        return (DocumentDeclaration)new REDocumentDeclaration(AFISQueryTypeImpl.schemaFragment);
    }
    
    public class Unmarshaller extends AbstractUnmarshallingEventHandlerImpl
    {
        /*static /* synthetic */ Class class$0;
        /*static /* synthetic */ Class class$1;
        /*static /* synthetic */ Class class$2;
        /*static /* synthetic */ Class class$3;
        
        public Unmarshaller(final UnmarshallingContext context) {
            super(context, "---------");
        }
        
//        protected Unmarshaller(final AFISQueryTypeImpl afisQueryTypeImpl, final UnmarshallingContext context, final int startState) {
//            this(afisQueryTypeImpl, context);
//            this.state = startState;
//        }
        
        public Object owner() {
            return AFISQueryTypeImpl.this;
        }
        
        public void enterElement(final String ___uri, final String ___local, final String ___qname, final Attributes __atts) throws SAXException {
        Label_0411:
            while (true) {
                switch (this.state) {
                    case 3: {
                        if ("Request" == ___local && "" == ___uri) {
                            final AFISQueryTypeImpl this$0 = AFISQueryTypeImpl.this;
                            Class class$0;
                            if ((class$0 = Unmarshaller.this.class$0) == null) {
                                try {
                                    class$0 = (Unmarshaller.this.class$0 = Class.forName("alltrix.afis.query.impl.RequestImpl"));
                                }
                                catch (ClassNotFoundException ex) {
                                    throw new NoClassDefFoundError(ex.getMessage());
                                }
                            }
                            this$0._Request = (RequestImpl)this.spawnChildFromEnterElement(class$0, 4, ___uri, ___local, ___qname, __atts);
                            return;
                        }
                        if ("Request" == ___local && "" == ___uri) {
                            this.context.pushAttributes(__atts, false);
                            this.state = 5;
                            return;
                        }
                        if ("Response" == ___local && "" == ___uri) {
                            final AFISQueryTypeImpl this$2 = AFISQueryTypeImpl.this;
                            Class class$2;
                            if ((class$2 = Unmarshaller.this.class$1) == null) {
                                try {
                                    class$2 = (Unmarshaller.this.class$1 = Class.forName("alltrix.afis.query.impl.ResponseImpl"));
                                }
                                catch (ClassNotFoundException ex2) {
                                    throw new NoClassDefFoundError(ex2.getMessage());
                                }
                            }
                            this$2._Response = (ResponseImpl)this.spawnChildFromEnterElement(class$2, 4, ___uri, ___local, ___qname, __atts);
                            return;
                        }
                        if ("Response" == ___local && "" == ___uri) {
                            this.context.pushAttributes(__atts, false);
                            this.state = 7;
                            return;
                        }
                        break Label_0411;
                    }
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "transid");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText1(v);
                            continue;
                        }
                        break Label_0411;
                    }
                    case 5: {
                        final int attIdx = this.context.getAttribute("", "CIFNO");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().enterElement(___uri, ___local, ___qname, __atts);
                            return;
                        }
                        break Label_0411;
                    }
                    case 4: {
                        this.revertToParentFromEnterElement(___uri, ___local, ___qname, __atts);
                        return;
                    }
                    case 7: {
                        final int attIdx = this.context.getAttribute("", "CIFNO");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().enterElement(___uri, ___local, ___qname, __atts);
                            return;
                        }
                        break Label_0411;
                    }
                    default: {
                        break Label_0411;
                    }
                }
            }
            super.enterElement(___uri, ___local, ___qname, __atts);
        }
        
        private void eatText1(final String value) throws SAXException {
            try {
                AFISQueryTypeImpl.this._Transid = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
        
        public void leaveElement(final String ___uri, final String ___local, final String ___qname) throws SAXException {
        Label_0275:
            while (true) {
                switch (this.state) {
                    case 6: {
                        if ("Request" == ___local && "" == ___uri) {
                            this.context.popAttributes();
                            this.state = 4;
                            return;
                        }
                        break Label_0275;
                    }
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "transid");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText1(v);
                            continue;
                        }
                        break Label_0275;
                    }
                    case 5: {
                        final int attIdx = this.context.getAttribute("", "CIFNO");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().leaveElement(___uri, ___local, ___qname);
                            return;
                        }
                        break Label_0275;
                    }
                    case 4: {
                        this.revertToParentFromLeaveElement(___uri, ___local, ___qname);
                        return;
                    }
                    case 7: {
                        final int attIdx = this.context.getAttribute("", "CIFNO");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().leaveElement(___uri, ___local, ___qname);
                            return;
                        }
                        break Label_0275;
                    }
                    case 8: {
                        if ("Response" == ___local && "" == ___uri) {
                            this.context.popAttributes();
                            this.state = 4;
                            return;
                        }
                        break Label_0275;
                    }
                    default: {
                        break Label_0275;
                    }
                }
            }
            super.leaveElement(___uri, ___local, ___qname);
        }
        
        public void enterAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
            switch (this.state) {
                case 0: {
                    if ("transid" == ___local && "" == ___uri) {
                        this.state = 1;
                        return;
                    }
                    break;
                }
                case 5: {
                    if ("CIFNO" == ___local && "" == ___uri) {
                        final AFISQueryTypeImpl this$0 = AFISQueryTypeImpl.this;
                        Class class$2;
                        if ((class$2 = Unmarshaller.this.class$2) == null) {
                            try {
                                class$2 = (Unmarshaller.this.class$2 = Class.forName("alltrix.afis.query.impl.RequestTypeImpl"));
                            }
                            catch (ClassNotFoundException ex) {
                                throw new NoClassDefFoundError(ex.getMessage());
                            }
                        }
                        this$0._Request = (RequestTypeImpl)this.spawnChildFromEnterAttribute(class$2, 6, ___uri, ___local, ___qname);
                        return;
                    }
                    break;
                }
                case 4: {
                    this.revertToParentFromEnterAttribute(___uri, ___local, ___qname);
                    return;
                }
                case 7: {
                    if ("CIFNO" == ___local && "" == ___uri) {
                        final AFISQueryTypeImpl this$2 = AFISQueryTypeImpl.this;
                        Class class$3;
                        if ((class$3 = Unmarshaller.this.class$3) == null) {
                            try {
                                class$3 = (Unmarshaller.this.class$3 = Class.forName("alltrix.afis.query.impl.ResponseTypeImpl"));
                            }
                            catch (ClassNotFoundException ex2) {
                                throw new NoClassDefFoundError(ex2.getMessage());
                            }
                        }
                        this$2._Response = (ResponseTypeImpl)this.spawnChildFromEnterAttribute(class$3, 8, ___uri, ___local, ___qname);
                        return;
                    }
                    break;
                }
            }
            super.enterAttribute(___uri, ___local, ___qname);
        }
        
        public void leaveAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
        Label_0232:
            while (true) {
                switch (this.state) {
                    case 2: {
                        if ("transid" == ___local && "" == ___uri) {
                            this.state = 3;
                            return;
                        }
                        break Label_0232;
                    }
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "transid");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText1(v);
                            continue;
                        }
                        break Label_0232;
                    }
                    case 5: {
                        final int attIdx = this.context.getAttribute("", "CIFNO");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().leaveAttribute(___uri, ___local, ___qname);
                            return;
                        }
                        break Label_0232;
                    }
                    case 4: {
                        this.revertToParentFromLeaveAttribute(___uri, ___local, ___qname);
                        return;
                    }
                    case 7: {
                        final int attIdx = this.context.getAttribute("", "CIFNO");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().leaveAttribute(___uri, ___local, ___qname);
                            return;
                        }
                        break Label_0232;
                    }
                    default: {
                        break Label_0232;
                    }
                }
            }
            super.leaveAttribute(___uri, ___local, ___qname);
        }
        
        public void handleText(final String value) throws SAXException {
            while (true) {
                try {
                    switch (this.state) {
                        case 1: {
                            this.state = 2;
                            this.eatText1(value);
                            return;
                        }
                        case 0: {
                            final int attIdx = this.context.getAttribute("", "transid");
                            if (attIdx >= 0) {
                                final String v = this.context.eatAttribute(attIdx);
                                this.state = 3;
                                this.eatText1(v);
                                continue;
                            }
                            break;
                        }
                        case 5: {
                            final int attIdx = this.context.getAttribute("", "CIFNO");
                            if (attIdx >= 0) {
                                this.context.consumeAttribute(attIdx);
                                this.context.getCurrentHandler().text(value);
                                return;
                            }
                            break;
                        }
                        case 4: {
                            this.revertToParentFromText(value);
                            return;
                        }
                        case 7: {
                            final int attIdx = this.context.getAttribute("", "CIFNO");
                            if (attIdx >= 0) {
                                this.context.consumeAttribute(attIdx);
                                this.context.getCurrentHandler().text(value);
                                return;
                            }
                            break;
                        }
                    }
                    break;
                }
                catch (RuntimeException e) {
                    this.handleUnexpectedTextException(value, e);
                    break;
                }
            }
        }
    }
}
