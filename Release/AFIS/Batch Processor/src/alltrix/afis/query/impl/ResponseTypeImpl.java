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

import alltrix.afis.query.LftMinutiaeType;
import alltrix.afis.query.ResponseType;
import alltrix.afis.query.RgtMinutiaeType;
import alltrix.afis.query.impl.runtime.AbstractUnmarshallingEventHandlerImpl;
import alltrix.afis.query.impl.runtime.UnmarshallableObject;
import alltrix.afis.query.impl.runtime.UnmarshallingContext;
import alltrix.afis.query.impl.runtime.UnmarshallingEventHandler;
import alltrix.afis.query.impl.runtime.Util;
import alltrix.afis.query.impl.runtime.ValidatableObject;
import alltrix.afis.query.impl.runtime.XMLSerializable;
import alltrix.afis.query.impl.runtime.XMLSerializer;

public class ResponseTypeImpl implements ResponseType, JAXBObject, UnmarshallableObject, XMLSerializable, ValidatableObject
{
    protected String _Status;
    protected LftMinutiaeType _LftMinutiae;
    protected RgtMinutiaeType _RgtMinutiae;
    protected String _IC;
    protected String _VerifyChannel;
    protected String _DTVerify;
    protected String _CIFNO;
    public static final Class version;
    private static Grammar schemaFragment;
    static /* synthetic */ Class class$0;
    static /* synthetic */ Class class$1;
    
    static {
        Class class$0;
        if ((class$0 = ResponseTypeImpl.class$0) == null) {
            try {
                class$0 = (ResponseTypeImpl.class$0 = Class.forName("alltrix.afis.query.impl.JAXBVersion"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        version = class$0;
    }
    
    private static final Class PRIMARY_INTERFACE_CLASS() {
        Class class$1;
        if ((class$1 = ResponseTypeImpl.class$1) == null) {
            try {
                class$1 = (ResponseTypeImpl.class$1 = Class.forName("alltrix.afis.query.ResponseType"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        return class$1;
    }
    
    public String getStatus() {
        return this._Status;
    }
    
    public void setStatus(final String value) {
        this._Status = value;
    }
    
    public LftMinutiaeType getLftMinutiae() {
        return this._LftMinutiae;
    }
    
    public void setLftMinutiae(final LftMinutiaeType value) {
        this._LftMinutiae = value;
    }
    
    public RgtMinutiaeType getRgtMinutiae() {
        return this._RgtMinutiae;
    }
    
    public void setRgtMinutiae(final RgtMinutiaeType value) {
        this._RgtMinutiae = value;
    }
    
    public String getIC() {
        return this._IC;
    }
    
    public void setIC(final String value) {
        this._IC = value;
    }
    
    public String getVerifyChannel() {
        return this._VerifyChannel;
    }
    
    public void setVerifyChannel(final String value) {
        this._VerifyChannel = value;
    }
    
    public String getDTVerify() {
        return this._DTVerify;
    }
    
    public void setDTVerify(final String value) {
        this._DTVerify = value;
    }
    
    public String getCIFNO() {
        return this._CIFNO;
    }
    
    public void setCIFNO(final String value) {
        this._CIFNO = value;
    }
    
    public UnmarshallingEventHandler createUnmarshaller(final UnmarshallingContext context) {
        return new Unmarshaller(context);
    }
    
    public void serializeBody(final XMLSerializer context) throws SAXException {
        if (this._LftMinutiae != null) {
            if (this._LftMinutiae instanceof Element) {
                context.childAsBody((JAXBObject)this._LftMinutiae, "LftMinutiae");
            }
            else {
                context.startElement("", "lftMinutiae");
                context.childAsURIs((JAXBObject)this._LftMinutiae, "LftMinutiae");
                context.endNamespaceDecls();
                context.childAsAttributes((JAXBObject)this._LftMinutiae, "LftMinutiae");
                context.endAttributes();
                context.childAsBody((JAXBObject)this._LftMinutiae, "LftMinutiae");
                context.endElement();
            }
        }
        if (this._RgtMinutiae != null) {
            if (this._RgtMinutiae instanceof Element) {
                context.childAsBody((JAXBObject)this._RgtMinutiae, "RgtMinutiae");
            }
            else {
                context.startElement("", "rgtMinutiae");
                context.childAsURIs((JAXBObject)this._RgtMinutiae, "RgtMinutiae");
                context.endNamespaceDecls();
                context.childAsAttributes((JAXBObject)this._RgtMinutiae, "RgtMinutiae");
                context.endAttributes();
                context.childAsBody((JAXBObject)this._RgtMinutiae, "RgtMinutiae");
                context.endElement();
            }
        }
    }
    
    public void serializeAttributes(final XMLSerializer context) throws SAXException {
        context.startAttribute("", "CIFNO");
        try {
            context.text(this._CIFNO, "CIFNO");
        }
        catch (Exception e) {
            Util.handlePrintConversionException(this, e, context);
        }
        context.endAttribute();
        if (this._DTVerify != null) {
            context.startAttribute("", "DTVerify");
            try {
                context.text(this._DTVerify, "DTVerify");
            }
            catch (Exception e) {
                Util.handlePrintConversionException(this, e, context);
            }
            context.endAttribute();
        }
        if (this._IC != null) {
            context.startAttribute("", "IC");
            try {
                context.text(this._IC, "IC");
            }
            catch (Exception e) {
                Util.handlePrintConversionException(this, e, context);
            }
            context.endAttribute();
        }
        if (this._VerifyChannel != null) {
            context.startAttribute("", "VerifyChannel");
            try {
                context.text(this._VerifyChannel, "VerifyChannel");
            }
            catch (Exception e) {
                Util.handlePrintConversionException(this, e, context);
            }
            context.endAttribute();
        }
        context.startAttribute("", "status");
        try {
            context.text(this._Status, "Status");
        }
        catch (Exception e) {
            Util.handlePrintConversionException(this, e, context);
        }
        context.endAttribute();
        if (this._LftMinutiae != null && this._LftMinutiae instanceof Element) {
            context.childAsAttributes((JAXBObject)this._LftMinutiae, "LftMinutiae");
        }
        if (this._RgtMinutiae != null && this._RgtMinutiae instanceof Element) {
            context.childAsAttributes((JAXBObject)this._RgtMinutiae, "RgtMinutiae");
        }
    }
    
    public void serializeURIs(final XMLSerializer context) throws SAXException {
        if (this._LftMinutiae != null && this._LftMinutiae instanceof Element) {
            context.childAsURIs((JAXBObject)this._LftMinutiae, "LftMinutiae");
        }
        if (this._RgtMinutiae != null && this._RgtMinutiae instanceof Element) {
            context.childAsURIs((JAXBObject)this._RgtMinutiae, "RgtMinutiae");
        }
    }
    
    public Class getPrimaryInterface() {
        Class class$1;
        if ((class$1 = ResponseTypeImpl.class$1) == null) {
            try {
                class$1 = (ResponseTypeImpl.class$1 = Class.forName("alltrix.afis.query.ResponseType"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        return class$1;
    }
    
    public DocumentDeclaration createRawValidator() {
        if (ResponseTypeImpl.schemaFragment == null) {
            ResponseTypeImpl.schemaFragment = SchemaDeserializer.deserialize("¬\u00ed\u0000\u0005sr\u0000\u001fcom.sun.msv.grammar.SequenceExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000\u001dcom.sun.msv.grammar.BinaryExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\u0004exp1t\u0000 Lcom/sun/msv/grammar/Expression;L\u0000\u0004exp2q\u0000~\u0000\u0002xr\u0000\u001ecom.sun.msv.grammar.Expression\u00f8\u0018\u0082\u00e8N5~O\u0002\u0000\u0002L\u0000\u0013epsilonReducibilityt\u0000\u0013Ljava/lang/Boolean;L\u0000\u000bexpandedExpq\u0000~\u0000\u0002xpppsq\u0000~\u0000\u0000ppsq\u0000~\u0000\u0000ppsq\u0000~\u0000\u0000ppsq\u0000~\u0000\u0000ppsq\u0000~\u0000\u0000ppsr\u0000\u001dcom.sun.msv.grammar.ChoiceExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0001ppsq\u0000~\u0000\u000bsr\u0000\u0011java.lang.Boolean\u00cd r\u0080\u00d5\u009c\u00fa\u00ee\u0002\u0000\u0001Z\u0000\u0005valuexp\u0000psr\u0000'com.sun.msv.grammar.trex.ElementPattern\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\tnameClasst\u0000\u001fLcom/sun/msv/grammar/NameClass;xr\u0000\u001ecom.sun.msv.grammar.ElementExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002Z\u0000\u001aignoreUndeclaredAttributesL\u0000\fcontentModelq\u0000~\u0000\u0002xq\u0000~\u0000\u0003q\u0000~\u0000\u000fp\u0000sq\u0000~\u0000\u000bppsr\u0000 com.sun.msv.grammar.OneOrMoreExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000\u001ccom.sun.msv.grammar.UnaryExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\u0003expq\u0000~\u0000\u0002xq\u0000~\u0000\u0003q\u0000~\u0000\u000fpsr\u0000 com.sun.msv.grammar.AttributeExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\u0003expq\u0000~\u0000\u0002L\u0000\tnameClassq\u0000~\u0000\u0011xq\u0000~\u0000\u0003q\u0000~\u0000\u000fpsr\u00002com.sun.msv.grammar.Expression$AnyStringExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0003sq\u0000~\u0000\u000e\u0001psr\u0000 com.sun.msv.grammar.AnyNameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000\u001dcom.sun.msv.grammar.NameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xpsr\u00000com.sun.msv.grammar.Expression$EpsilonExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0003q\u0000~\u0000\u001cpsr\u0000#com.sun.msv.grammar.SimpleNameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\tlocalNamet\u0000\u0012Ljava/lang/String;L\u0000\fnamespaceURIq\u0000~\u0000#xq\u0000~\u0000\u001et\u0000\u001ealltrix.afis.query.LftMinutiaet\u0000+http://java.sun.com/jaxb/xjc/dummy-elementssq\u0000~\u0000\u0010q\u0000~\u0000\u000fp\u0000sq\u0000~\u0000\u0000ppsq\u0000~\u0000\u0010pp\u0000sq\u0000~\u0000\u000bppsq\u0000~\u0000\u0015q\u0000~\u0000\u000fpsq\u0000~\u0000\u0018q\u0000~\u0000\u000fpq\u0000~\u0000\u001bq\u0000~\u0000\u001fq\u0000~\u0000!sq\u0000~\u0000\"t\u0000\"alltrix.afis.query.LftMinutiaeTypeq\u0000~\u0000&sq\u0000~\u0000\u000bppsq\u0000~\u0000\u0018q\u0000~\u0000\u000fpsr\u0000\u001bcom.sun.msv.grammar.DataExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\u0002dtt\u0000\u001fLorg/relaxng/datatype/Datatype;L\u0000\u0006exceptq\u0000~\u0000\u0002L\u0000\u0004namet\u0000\u001dLcom/sun/msv/util/StringPair;xq\u0000~\u0000\u0003ppsr\u0000\"com.sun.msv.datatype.xsd.QnameType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000*com.sun.msv.datatype.xsd.BuiltinAtomicType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000%com.sun.msv.datatype.xsd.ConcreteType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000'com.sun.msv.datatype.xsd.XSDatatypeImpl\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\fnamespaceUriq\u0000~\u0000#L\u0000\btypeNameq\u0000~\u0000#L\u0000\nwhiteSpacet\u0000.Lcom/sun/msv/datatype/xsd/WhiteSpaceProcessor;xpt\u0000 http://www.w3.org/2001/XMLSchemat\u0000\u0005QNamesr\u00005com.sun.msv.datatype.xsd.WhiteSpaceProcessor$Collapse\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000,com.sun.msv.datatype.xsd.WhiteSpaceProcessor\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xpsr\u00000com.sun.msv.grammar.Expression$NullSetExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0003ppsr\u0000\u001bcom.sun.msv.util.StringPair\u00d0t\u001ejB\u008f\u008d \u0002\u0000\u0002L\u0000\tlocalNameq\u0000~\u0000#L\u0000\fnamespaceURIq\u0000~\u0000#xpq\u0000~\u0000<q\u0000~\u0000;sq\u0000~\u0000\"t\u0000\u0004typet\u0000)http://www.w3.org/2001/XMLSchema-instanceq\u0000~\u0000!sq\u0000~\u0000\"t\u0000\u000blftMinutiaet\u0000\u0000q\u0000~\u0000!sq\u0000~\u0000\u000bppsq\u0000~\u0000\u000bq\u0000~\u0000\u000fpsq\u0000~\u0000\u0010q\u0000~\u0000\u000fp\u0000sq\u0000~\u0000\u000bppsq\u0000~\u0000\u0015q\u0000~\u0000\u000fpsq\u0000~\u0000\u0018q\u0000~\u0000\u000fpq\u0000~\u0000\u001bq\u0000~\u0000\u001fq\u0000~\u0000!sq\u0000~\u0000\"t\u0000\u001ealltrix.afis.query.RgtMinutiaeq\u0000~\u0000&sq\u0000~\u0000\u0010q\u0000~\u0000\u000fp\u0000sq\u0000~\u0000\u0000ppsq\u0000~\u0000\u0010pp\u0000sq\u0000~\u0000\u000bppsq\u0000~\u0000\u0015q\u0000~\u0000\u000fpsq\u0000~\u0000\u0018q\u0000~\u0000\u000fpq\u0000~\u0000\u001bq\u0000~\u0000\u001fq\u0000~\u0000!sq\u0000~\u0000\"t\u0000\"alltrix.afis.query.RgtMinutiaeTypeq\u0000~\u0000&sq\u0000~\u0000\u000bppsq\u0000~\u0000\u0018q\u0000~\u0000\u000fpq\u0000~\u00004q\u0000~\u0000Dq\u0000~\u0000!sq\u0000~\u0000\"t\u0000\u000brgtMinutiaeq\u0000~\u0000Iq\u0000~\u0000!sq\u0000~\u0000\u0018ppsq\u0000~\u00001ppsr\u0000#com.sun.msv.datatype.xsd.StringType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001Z\u0000\risAlwaysValidxq\u0000~\u00006q\u0000~\u0000;t\u0000\u0006stringsr\u00005com.sun.msv.datatype.xsd.WhiteSpaceProcessor$Preserve\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000>\u0001q\u0000~\u0000Asq\u0000~\u0000Bq\u0000~\u0000bq\u0000~\u0000;sq\u0000~\u0000\"t\u0000\u0005CIFNOq\u0000~\u0000Isq\u0000~\u0000\u000bppsq\u0000~\u0000\u0018q\u0000~\u0000\u000fpq\u0000~\u0000_sq\u0000~\u0000\"t\u0000\bDTVerifyq\u0000~\u0000Iq\u0000~\u0000!sq\u0000~\u0000\u000bppsq\u0000~\u0000\u0018q\u0000~\u0000\u000fpq\u0000~\u0000_sq\u0000~\u0000\"t\u0000\u0002ICq\u0000~\u0000Iq\u0000~\u0000!sq\u0000~\u0000\u000bppsq\u0000~\u0000\u0018q\u0000~\u0000\u000fpq\u0000~\u0000_sq\u0000~\u0000\"t\u0000\rVerifyChannelq\u0000~\u0000Iq\u0000~\u0000!sq\u0000~\u0000\u0018ppq\u0000~\u0000_sq\u0000~\u0000\"t\u0000\u0006statusq\u0000~\u0000Isr\u0000\"com.sun.msv.grammar.ExpressionPool\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\bexpTablet\u0000/Lcom/sun/msv/grammar/ExpressionPool$ClosedHash;xpsr\u0000-com.sun.msv.grammar.ExpressionPool$ClosedHash\u00d7j\u00d0N\u00ef\u00e8\u00ed\u001c\u0003\u0000\u0003I\u0000\u0005countB\u0000\rstreamVersionL\u0000\u0006parentt\u0000$Lcom/sun/msv/grammar/ExpressionPool;xp\u0000\u0000\u0000\u0019\u0001pq\u0000~\u0000/q\u0000~\u0000Zq\u0000~\u0000\bq\u0000~\u0000\u0007q\u0000~\u0000\u0005q\u0000~\u0000\rq\u0000~\u0000Kq\u0000~\u0000\u0014q\u0000~\u0000*q\u0000~\u0000Mq\u0000~\u0000Uq\u0000~\u0000\nq\u0000~\u0000lq\u0000~\u0000\u0006q\u0000~\u0000(q\u0000~\u0000Sq\u0000~\u0000\tq\u0000~\u0000\u0017q\u0000~\u0000+q\u0000~\u0000Nq\u0000~\u0000Vq\u0000~\u0000pq\u0000~\u0000hq\u0000~\u0000\fq\u0000~\u0000Jx");
        }
        return (DocumentDeclaration)new REDocumentDeclaration(ResponseTypeImpl.schemaFragment);
    }
    
    public class Unmarshaller extends AbstractUnmarshallingEventHandlerImpl
    {
        /*static /* synthetic */ Class class$0;
        /*static /* synthetic */ Class class$1;
        /*static /* synthetic */ Class class$2;
        /*static /* synthetic */ Class class$3;
        
        public Unmarshaller(final UnmarshallingContext context) {
            super(context, "----------------------");
        }
        
//        protected Unmarshaller(final ResponseTypeImpl responseTypeImpl, final UnmarshallingContext context, final int startState) {
//            this(responseTypeImpl, context);
//            this.state = startState;
//        }
        
        public Object owner() {
            return ResponseTypeImpl.this;
        }
        
        public void enterElement(final String ___uri, final String ___local, final String ___qname, final Attributes __atts) throws SAXException {
        Label_0706:
            while (true) {
                switch (this.state) {
                    case 6: {
                        final int attIdx = this.context.getAttribute("", "IC");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 9;
                            this.eatText1(v);
                            continue;
                        }
                        this.state = 9;
                        continue;
                    }
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "CIFNO");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText2(v);
                            continue;
                        }
                        break Label_0706;
                    }
                    case 15: {
                        if ("lftMinutiae" == ___local && "" == ___uri) {
                            final ResponseTypeImpl this$0 = ResponseTypeImpl.this;
                            Class class$0;
                            if ((class$0 = Unmarshaller.this.class$0) == null) {
                                try {
                                    class$0 = (Unmarshaller.this.class$0 = Class.forName("alltrix.afis.query.impl.LftMinutiaeImpl"));
                                }
                                catch (ClassNotFoundException ex) {
                                    throw new NoClassDefFoundError(ex.getMessage());
                                }
                            }
                            this$0._LftMinutiae = (LftMinutiaeImpl)this.spawnChildFromEnterElement(class$0, 16, ___uri, ___local, ___qname, __atts);
                            return;
                        }
                        if ("lftMinutiae" == ___local && "" == ___uri) {
                            this.context.pushAttributes(__atts, true);
                            this.state = 20;
                            return;
                        }
                        this.state = 16;
                        continue;
                    }
                    case 17: {
                        final int attIdx = this.context.getAttribute("", "encoding");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().enterElement(___uri, ___local, ___qname, __atts);
                            return;
                        }
                        break Label_0706;
                    }
                    case 12: {
                        final int attIdx = this.context.getAttribute("", "status");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 15;
                            this.eatText3(v);
                            continue;
                        }
                        break Label_0706;
                    }
                    case 20: {
                        final int attIdx = this.context.getAttribute("", "encoding");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().enterElement(___uri, ___local, ___qname, __atts);
                            return;
                        }
                        break Label_0706;
                    }
                    case 16: {
                        if ("rgtMinutiae" == ___local && "" == ___uri) {
                            final ResponseTypeImpl this$2 = ResponseTypeImpl.this;
                            Class class$2;
                            if ((class$2 = Unmarshaller.this.class$1) == null) {
                                try {
                                    class$2 = (Unmarshaller.this.class$1 = Class.forName("alltrix.afis.query.impl.RgtMinutiaeImpl"));
                                }
                                catch (ClassNotFoundException ex2) {
                                    throw new NoClassDefFoundError(ex2.getMessage());
                                }
                            }
                            this$2._RgtMinutiae = (RgtMinutiaeImpl)this.spawnChildFromEnterElement(class$2, 19, ___uri, ___local, ___qname, __atts);
                            return;
                        }
                        if ("rgtMinutiae" == ___local && "" == ___uri) {
                            this.context.pushAttributes(__atts, true);
                            this.state = 17;
                            return;
                        }
                        this.state = 19;
                        continue;
                    }
                    case 19: {
                        this.revertToParentFromEnterElement(___uri, ___local, ___qname, __atts);
                        return;
                    }
                    case 9: {
                        final int attIdx = this.context.getAttribute("", "VerifyChannel");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 12;
                            this.eatText4(v);
                            continue;
                        }
                        this.state = 12;
                        continue;
                    }
                    case 3: {
                        final int attIdx = this.context.getAttribute("", "DTVerify");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 6;
                            this.eatText5(v);
                            continue;
                        }
                        this.state = 6;
                        continue;
                    }
                    default: {
                        break Label_0706;
                    }
                }
            }
            super.enterElement(___uri, ___local, ___qname, __atts);
        }
        
        private void eatText1(final String value) throws SAXException {
            try {
                ResponseTypeImpl.this._IC = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
        
        private void eatText2(final String value) throws SAXException {
            try {
                ResponseTypeImpl.this._CIFNO = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
        
        private void eatText3(final String value) throws SAXException {
            try {
                ResponseTypeImpl.this._Status = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
        
        private void eatText4(final String value) throws SAXException {
            try {
                ResponseTypeImpl.this._VerifyChannel = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
        
        private void eatText5(final String value) throws SAXException {
            try {
                ResponseTypeImpl.this._DTVerify = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
        
        public void leaveElement(final String ___uri, final String ___local, final String ___qname) throws SAXException {
        Label_0572:
            while (true) {
                switch (this.state) {
                    case 21: {
                        if ("lftMinutiae" == ___local && "" == ___uri) {
                            this.context.popAttributes();
                            this.state = 16;
                            return;
                        }
                        break Label_0572;
                    }
                    case 6: {
                        final int attIdx = this.context.getAttribute("", "IC");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 9;
                            this.eatText1(v);
                            continue;
                        }
                        this.state = 9;
                        continue;
                    }
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "CIFNO");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText2(v);
                            continue;
                        }
                        break Label_0572;
                    }
                    case 15: {
                        this.state = 16;
                        continue;
                    }
                    case 18: {
                        if ("rgtMinutiae" == ___local && "" == ___uri) {
                            this.context.popAttributes();
                            this.state = 19;
                            return;
                        }
                        break Label_0572;
                    }
                    case 17: {
                        final int attIdx = this.context.getAttribute("", "encoding");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().leaveElement(___uri, ___local, ___qname);
                            return;
                        }
                        break Label_0572;
                    }
                    case 12: {
                        final int attIdx = this.context.getAttribute("", "status");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 15;
                            this.eatText3(v);
                            continue;
                        }
                        break Label_0572;
                    }
                    case 20: {
                        final int attIdx = this.context.getAttribute("", "encoding");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().leaveElement(___uri, ___local, ___qname);
                            return;
                        }
                        break Label_0572;
                    }
                    case 16: {
                        this.state = 19;
                        continue;
                    }
                    case 19: {
                        this.revertToParentFromLeaveElement(___uri, ___local, ___qname);
                        return;
                    }
                    case 9: {
                        final int attIdx = this.context.getAttribute("", "VerifyChannel");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 12;
                            this.eatText4(v);
                            continue;
                        }
                        this.state = 12;
                        continue;
                    }
                    case 3: {
                        final int attIdx = this.context.getAttribute("", "DTVerify");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 6;
                            this.eatText5(v);
                            continue;
                        }
                        this.state = 6;
                        continue;
                    }
                    default: {
                        break Label_0572;
                    }
                }
            }
            super.leaveElement(___uri, ___local, ___qname);
        }
        
        public void enterAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
        Label_0390:
            while (true) {
                switch (this.state) {
                    case 6: {
                        if ("IC" == ___local && "" == ___uri) {
                            this.state = 7;
                            return;
                        }
                        this.state = 9;
                        continue;
                    }
                    case 0: {
                        if ("CIFNO" == ___local && "" == ___uri) {
                            this.state = 1;
                            return;
                        }
                        break Label_0390;
                    }
                    case 15: {
                        this.state = 16;
                        continue;
                    }
                    case 17: {
                        if ("encoding" == ___local && "" == ___uri) {
                            final ResponseTypeImpl this$0 = ResponseTypeImpl.this;
                            Class class$2;
                            if ((class$2 = Unmarshaller.this.class$2) == null) {
                                try {
                                    class$2 = (Unmarshaller.this.class$2 = Class.forName("alltrix.afis.query.impl.RgtMinutiaeTypeImpl"));
                                }
                                catch (ClassNotFoundException ex) {
                                    throw new NoClassDefFoundError(ex.getMessage());
                                }
                            }
                            this$0._RgtMinutiae = (RgtMinutiaeTypeImpl)this.spawnChildFromEnterAttribute(class$2, 18, ___uri, ___local, ___qname);
                            return;
                        }
                        break Label_0390;
                    }
                    case 12: {
                        if ("status" == ___local && "" == ___uri) {
                            this.state = 13;
                            return;
                        }
                        break Label_0390;
                    }
                    case 20: {
                        if ("encoding" == ___local && "" == ___uri) {
                            final ResponseTypeImpl this$2 = ResponseTypeImpl.this;
                            Class class$3;
                            if ((class$3 = Unmarshaller.this.class$3) == null) {
                                try {
                                    class$3 = (Unmarshaller.this.class$3 = Class.forName("alltrix.afis.query.impl.LftMinutiaeTypeImpl"));
                                }
                                catch (ClassNotFoundException ex2) {
                                    throw new NoClassDefFoundError(ex2.getMessage());
                                }
                            }
                            this$2._LftMinutiae = (LftMinutiaeTypeImpl)this.spawnChildFromEnterAttribute(class$3, 21, ___uri, ___local, ___qname);
                            return;
                        }
                        break Label_0390;
                    }
                    case 16: {
                        this.state = 19;
                        continue;
                    }
                    case 19: {
                        this.revertToParentFromEnterAttribute(___uri, ___local, ___qname);
                        return;
                    }
                    case 9: {
                        if ("VerifyChannel" == ___local && "" == ___uri) {
                            this.state = 10;
                            return;
                        }
                        this.state = 12;
                        continue;
                    }
                    case 3: {
                        if ("DTVerify" == ___local && "" == ___uri) {
                            this.state = 4;
                            return;
                        }
                        this.state = 6;
                        continue;
                    }
                    default: {
                        break Label_0390;
                    }
                }
            }
            super.enterAttribute(___uri, ___local, ___qname);
        }
        
        public void leaveAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
        Label_0615:
            while (true) {
                switch (this.state) {
                    case 2: {
                        if ("CIFNO" == ___local && "" == ___uri) {
                            this.state = 3;
                            return;
                        }
                        break Label_0615;
                    }
                    case 8: {
                        if ("IC" == ___local && "" == ___uri) {
                            this.state = 9;
                            return;
                        }
                        break Label_0615;
                    }
                    case 11: {
                        if ("VerifyChannel" == ___local && "" == ___uri) {
                            this.state = 12;
                            return;
                        }
                        break Label_0615;
                    }
                    case 6: {
                        final int attIdx = this.context.getAttribute("", "IC");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 9;
                            this.eatText1(v);
                            continue;
                        }
                        this.state = 9;
                        continue;
                    }
                    case 5: {
                        if ("DTVerify" == ___local && "" == ___uri) {
                            this.state = 6;
                            return;
                        }
                        break Label_0615;
                    }
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "CIFNO");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText2(v);
                            continue;
                        }
                        break Label_0615;
                    }
                    case 15: {
                        this.state = 16;
                        continue;
                    }
                    case 17: {
                        final int attIdx = this.context.getAttribute("", "encoding");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().leaveAttribute(___uri, ___local, ___qname);
                            return;
                        }
                        break Label_0615;
                    }
                    case 12: {
                        final int attIdx = this.context.getAttribute("", "status");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 15;
                            this.eatText3(v);
                            continue;
                        }
                        break Label_0615;
                    }
                    case 20: {
                        final int attIdx = this.context.getAttribute("", "encoding");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().leaveAttribute(___uri, ___local, ___qname);
                            return;
                        }
                        break Label_0615;
                    }
                    case 16: {
                        this.state = 19;
                        continue;
                    }
                    case 14: {
                        if ("status" == ___local && "" == ___uri) {
                            this.state = 15;
                            return;
                        }
                        break Label_0615;
                    }
                    case 19: {
                        this.revertToParentFromLeaveAttribute(___uri, ___local, ___qname);
                        return;
                    }
                    case 9: {
                        final int attIdx = this.context.getAttribute("", "VerifyChannel");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 12;
                            this.eatText4(v);
                            continue;
                        }
                        this.state = 12;
                        continue;
                    }
                    case 3: {
                        final int attIdx = this.context.getAttribute("", "DTVerify");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 6;
                            this.eatText5(v);
                            continue;
                        }
                        this.state = 6;
                        continue;
                    }
                    default: {
                        break Label_0615;
                    }
                }
            }
            super.leaveAttribute(___uri, ___local, ___qname);
        }
        
        public void handleText(final String value) throws SAXException {
            while (true) {
                try {
                    switch (this.state) {
                        case 6: {
                            final int attIdx = this.context.getAttribute("", "IC");
                            if (attIdx >= 0) {
                                final String v = this.context.eatAttribute(attIdx);
                                this.state = 9;
                                this.eatText1(v);
                                continue;
                            }
                            this.state = 9;
                            continue;
                        }
                        case 0: {
                            final int attIdx = this.context.getAttribute("", "CIFNO");
                            if (attIdx >= 0) {
                                final String v = this.context.eatAttribute(attIdx);
                                this.state = 3;
                                this.eatText2(v);
                                continue;
                            }
                            break;
                        }
                        case 15: {
                            this.state = 16;
                            continue;
                        }
                        case 4: {
                            this.state = 5;
                            this.eatText5(value);
                            return;
                        }
                        case 17: {
                            final int attIdx = this.context.getAttribute("", "encoding");
                            if (attIdx >= 0) {
                                this.context.consumeAttribute(attIdx);
                                this.context.getCurrentHandler().text(value);
                                return;
                            }
                            break;
                        }
                        case 1: {
                            this.state = 2;
                            this.eatText2(value);
                            return;
                        }
                        case 12: {
                            final int attIdx = this.context.getAttribute("", "status");
                            if (attIdx >= 0) {
                                final String v = this.context.eatAttribute(attIdx);
                                this.state = 15;
                                this.eatText3(v);
                                continue;
                            }
                            break;
                        }
                        case 20: {
                            final int attIdx = this.context.getAttribute("", "encoding");
                            if (attIdx >= 0) {
                                this.context.consumeAttribute(attIdx);
                                this.context.getCurrentHandler().text(value);
                                return;
                            }
                            break;
                        }
                        case 16: {
                            this.state = 19;
                            continue;
                        }
                        case 19: {
                            this.revertToParentFromText(value);
                            return;
                        }
                        case 13: {
                            this.state = 14;
                            this.eatText3(value);
                            return;
                        }
                        case 9: {
                            final int attIdx = this.context.getAttribute("", "VerifyChannel");
                            if (attIdx >= 0) {
                                final String v = this.context.eatAttribute(attIdx);
                                this.state = 12;
                                this.eatText4(v);
                                continue;
                            }
                            this.state = 12;
                            continue;
                        }
                        case 3: {
                            final int attIdx = this.context.getAttribute("", "DTVerify");
                            if (attIdx >= 0) {
                                final String v = this.context.eatAttribute(attIdx);
                                this.state = 6;
                                this.eatText5(v);
                                continue;
                            }
                            this.state = 6;
                            continue;
                        }
                        case 7: {
                            this.state = 8;
                            this.eatText1(value);
                            return;
                        }
                        case 10: {
                            this.state = 11;
                            this.eatText4(value);
                            return;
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
