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

import alltrix.afis.query.FirstFingerType;
import alltrix.afis.query.RegistrationType;
import alltrix.afis.query.SecondFingerType;
import alltrix.afis.query.impl.runtime.AbstractUnmarshallingEventHandlerImpl;
import alltrix.afis.query.impl.runtime.UnmarshallableObject;
import alltrix.afis.query.impl.runtime.UnmarshallingContext;
import alltrix.afis.query.impl.runtime.UnmarshallingEventHandler;
import alltrix.afis.query.impl.runtime.Util;
import alltrix.afis.query.impl.runtime.ValidatableObject;
import alltrix.afis.query.impl.runtime.XMLSerializable;
import alltrix.afis.query.impl.runtime.XMLSerializer;

public class RegistrationTypeImpl implements RegistrationType, JAXBObject, UnmarshallableObject, XMLSerializable, ValidatableObject
{
    protected String _CIFNo;
    protected FirstFingerType _FirstFinger;
    protected String _MemNo;
    protected SecondFingerType _SecondFinger;
    protected String _TypeStore;
    protected String _DateCaptured;
    public static final Class version;
    private static Grammar schemaFragment;
    static /* synthetic */ Class class$0;
    static /* synthetic */ Class class$1;
    
    static {
        Class class$0;
        if ((class$0 = RegistrationTypeImpl.class$0) == null) {
            try {
                class$0 = (RegistrationTypeImpl.class$0 = Class.forName("alltrix.afis.query.impl.JAXBVersion"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        version = class$0;
    }
    
    private static final Class PRIMARY_INTERFACE_CLASS() {
        Class class$1;
        if ((class$1 = RegistrationTypeImpl.class$1) == null) {
            try {
                class$1 = (RegistrationTypeImpl.class$1 = Class.forName("alltrix.afis.query.RegistrationType"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        return class$1;
    }
    
    public String getCIFNo() {
        return this._CIFNo;
    }
    
    public void setCIFNo(final String value) {
        this._CIFNo = value;
    }
    
    public FirstFingerType getFirstFinger() {
        return this._FirstFinger;
    }
    
    public void setFirstFinger(final FirstFingerType value) {
        this._FirstFinger = value;
    }
    
    public String getMemNo() {
        return this._MemNo;
    }
    
    public void setMemNo(final String value) {
        this._MemNo = value;
    }
    
    public SecondFingerType getSecondFinger() {
        return this._SecondFinger;
    }
    
    public void setSecondFinger(final SecondFingerType value) {
        this._SecondFinger = value;
    }
    
    public String getTypeStore() {
        return this._TypeStore;
    }
    
    public void setTypeStore(final String value) {
        this._TypeStore = value;
    }
    
    public String getDateCaptured() {
        return this._DateCaptured;
    }
    
    public void setDateCaptured(final String value) {
        this._DateCaptured = value;
    }
    
    public UnmarshallingEventHandler createUnmarshaller(final UnmarshallingContext context) {
        return new Unmarshaller(context);
    }
    
    public void serializeBody(final XMLSerializer context) throws SAXException {
        if (this._FirstFinger instanceof Element) {
            context.childAsBody((JAXBObject)this._FirstFinger, "FirstFinger");
        }
        else {
            context.startElement("", "FirstFinger");
            context.childAsURIs((JAXBObject)this._FirstFinger, "FirstFinger");
            context.endNamespaceDecls();
            context.childAsAttributes((JAXBObject)this._FirstFinger, "FirstFinger");
            context.endAttributes();
            context.childAsBody((JAXBObject)this._FirstFinger, "FirstFinger");
            context.endElement();
        }
        if (this._SecondFinger instanceof Element) {
            context.childAsBody((JAXBObject)this._SecondFinger, "SecondFinger");
        }
        else {
            context.startElement("", "SecondFinger");
            context.childAsURIs((JAXBObject)this._SecondFinger, "SecondFinger");
            context.endNamespaceDecls();
            context.childAsAttributes((JAXBObject)this._SecondFinger, "SecondFinger");
            context.endAttributes();
            context.childAsBody((JAXBObject)this._SecondFinger, "SecondFinger");
            context.endElement();
        }
    }
    
    public void serializeAttributes(final XMLSerializer context) throws SAXException {
        context.startAttribute("", "CIFNo");
        try {
            context.text(this._CIFNo, "CIFNo");
        }
        catch (Exception e) {
            Util.handlePrintConversionException(this, e, context);
        }
        context.endAttribute();
        context.startAttribute("", "DateCaptured");
        try {
            context.text(this._DateCaptured, "DateCaptured");
        }
        catch (Exception e) {
            Util.handlePrintConversionException(this, e, context);
        }
        context.endAttribute();
        context.startAttribute("", "MemNo");
        try {
            context.text(this._MemNo, "MemNo");
        }
        catch (Exception e) {
            Util.handlePrintConversionException(this, e, context);
        }
        context.endAttribute();
        context.startAttribute("", "TypeStore");
        try {
            context.text(this._TypeStore, "TypeStore");
        }
        catch (Exception e) {
            Util.handlePrintConversionException(this, e, context);
        }
        context.endAttribute();
        if (this._FirstFinger instanceof Element) {
            context.childAsAttributes((JAXBObject)this._FirstFinger, "FirstFinger");
        }
        if (this._SecondFinger instanceof Element) {
            context.childAsAttributes((JAXBObject)this._SecondFinger, "SecondFinger");
        }
    }
    
    public void serializeURIs(final XMLSerializer context) throws SAXException {
        if (this._FirstFinger instanceof Element) {
            context.childAsURIs((JAXBObject)this._FirstFinger, "FirstFinger");
        }
        if (this._SecondFinger instanceof Element) {
            context.childAsURIs((JAXBObject)this._SecondFinger, "SecondFinger");
        }
    }
    
    public Class getPrimaryInterface() {
        Class class$1;
        if ((class$1 = RegistrationTypeImpl.class$1) == null) {
            try {
                class$1 = (RegistrationTypeImpl.class$1 = Class.forName("alltrix.afis.query.RegistrationType"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        return class$1;
    }
    
    public DocumentDeclaration createRawValidator() {
        if (RegistrationTypeImpl.schemaFragment == null) {
            RegistrationTypeImpl.schemaFragment = SchemaDeserializer.deserialize("¬\u00ed\u0000\u0005sr\u0000\u001fcom.sun.msv.grammar.SequenceExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000\u001dcom.sun.msv.grammar.BinaryExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\u0004exp1t\u0000 Lcom/sun/msv/grammar/Expression;L\u0000\u0004exp2q\u0000~\u0000\u0002xr\u0000\u001ecom.sun.msv.grammar.Expression\u00f8\u0018\u0082\u00e8N5~O\u0002\u0000\u0002L\u0000\u0013epsilonReducibilityt\u0000\u0013Ljava/lang/Boolean;L\u0000\u000bexpandedExpq\u0000~\u0000\u0002xpppsq\u0000~\u0000\u0000ppsq\u0000~\u0000\u0000ppsq\u0000~\u0000\u0000ppsq\u0000~\u0000\u0000ppsr\u0000\u001dcom.sun.msv.grammar.ChoiceExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0001ppsr\u0000'com.sun.msv.grammar.trex.ElementPattern\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\tnameClasst\u0000\u001fLcom/sun/msv/grammar/NameClass;xr\u0000\u001ecom.sun.msv.grammar.ElementExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002Z\u0000\u001aignoreUndeclaredAttributesL\u0000\fcontentModelq\u0000~\u0000\u0002xq\u0000~\u0000\u0003pp\u0000sq\u0000~\u0000\nppsr\u0000 com.sun.msv.grammar.OneOrMoreExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000\u001ccom.sun.msv.grammar.UnaryExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\u0003expq\u0000~\u0000\u0002xq\u0000~\u0000\u0003sr\u0000\u0011java.lang.Boolean\u00cd r\u0080\u00d5\u009c\u00fa\u00ee\u0002\u0000\u0001Z\u0000\u0005valuexp\u0000psr\u0000 com.sun.msv.grammar.AttributeExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\u0003expq\u0000~\u0000\u0002L\u0000\tnameClassq\u0000~\u0000\rxq\u0000~\u0000\u0003q\u0000~\u0000\u0015psr\u00002com.sun.msv.grammar.Expression$AnyStringExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0003sq\u0000~\u0000\u0014\u0001psr\u0000 com.sun.msv.grammar.AnyNameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000\u001dcom.sun.msv.grammar.NameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xpsr\u00000com.sun.msv.grammar.Expression$EpsilonExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0003q\u0000~\u0000\u001apsr\u0000#com.sun.msv.grammar.SimpleNameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\tlocalNamet\u0000\u0012Ljava/lang/String;L\u0000\fnamespaceURIq\u0000~\u0000!xq\u0000~\u0000\u001ct\u0000\u001ealltrix.afis.query.FirstFingert\u0000+http://java.sun.com/jaxb/xjc/dummy-elementssq\u0000~\u0000\fpp\u0000sq\u0000~\u0000\u0000ppsq\u0000~\u0000\fpp\u0000sq\u0000~\u0000\nppsq\u0000~\u0000\u0011q\u0000~\u0000\u0015psq\u0000~\u0000\u0016q\u0000~\u0000\u0015pq\u0000~\u0000\u0019q\u0000~\u0000\u001dq\u0000~\u0000\u001fsq\u0000~\u0000 t\u0000\"alltrix.afis.query.FirstFingerTypeq\u0000~\u0000$sq\u0000~\u0000\nppsq\u0000~\u0000\u0016q\u0000~\u0000\u0015psr\u0000\u001bcom.sun.msv.grammar.DataExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\u0002dtt\u0000\u001fLorg/relaxng/datatype/Datatype;L\u0000\u0006exceptq\u0000~\u0000\u0002L\u0000\u0004namet\u0000\u001dLcom/sun/msv/util/StringPair;xq\u0000~\u0000\u0003ppsr\u0000\"com.sun.msv.datatype.xsd.QnameType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000*com.sun.msv.datatype.xsd.BuiltinAtomicType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000%com.sun.msv.datatype.xsd.ConcreteType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000'com.sun.msv.datatype.xsd.XSDatatypeImpl\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\fnamespaceUriq\u0000~\u0000!L\u0000\btypeNameq\u0000~\u0000!L\u0000\nwhiteSpacet\u0000.Lcom/sun/msv/datatype/xsd/WhiteSpaceProcessor;xpt\u0000 http://www.w3.org/2001/XMLSchemat\u0000\u0005QNamesr\u00005com.sun.msv.datatype.xsd.WhiteSpaceProcessor$Collapse\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000,com.sun.msv.datatype.xsd.WhiteSpaceProcessor\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xpsr\u00000com.sun.msv.grammar.Expression$NullSetExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0003ppsr\u0000\u001bcom.sun.msv.util.StringPair\u00d0t\u001ejB\u008f\u008d \u0002\u0000\u0002L\u0000\tlocalNameq\u0000~\u0000!L\u0000\fnamespaceURIq\u0000~\u0000!xpq\u0000~\u0000:q\u0000~\u00009sq\u0000~\u0000 t\u0000\u0004typet\u0000)http://www.w3.org/2001/XMLSchema-instanceq\u0000~\u0000\u001fsq\u0000~\u0000 t\u0000\u000bFirstFingert\u0000\u0000sq\u0000~\u0000\nppsq\u0000~\u0000\fpp\u0000sq\u0000~\u0000\nppsq\u0000~\u0000\u0011q\u0000~\u0000\u0015psq\u0000~\u0000\u0016q\u0000~\u0000\u0015pq\u0000~\u0000\u0019q\u0000~\u0000\u001dq\u0000~\u0000\u001fsq\u0000~\u0000 t\u0000\u001falltrix.afis.query.SecondFingerq\u0000~\u0000$sq\u0000~\u0000\fpp\u0000sq\u0000~\u0000\u0000ppsq\u0000~\u0000\fpp\u0000sq\u0000~\u0000\nppsq\u0000~\u0000\u0011q\u0000~\u0000\u0015psq\u0000~\u0000\u0016q\u0000~\u0000\u0015pq\u0000~\u0000\u0019q\u0000~\u0000\u001dq\u0000~\u0000\u001fsq\u0000~\u0000 t\u0000#alltrix.afis.query.SecondFingerTypeq\u0000~\u0000$sq\u0000~\u0000\nppsq\u0000~\u0000\u0016q\u0000~\u0000\u0015pq\u0000~\u00002q\u0000~\u0000Bq\u0000~\u0000\u001fsq\u0000~\u0000 t\u0000\fSecondFingerq\u0000~\u0000Gsq\u0000~\u0000\u0016ppsq\u0000~\u0000/ppsr\u0000#com.sun.msv.datatype.xsd.StringType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001Z\u0000\risAlwaysValidxq\u0000~\u00004q\u0000~\u00009t\u0000\u0006stringsr\u00005com.sun.msv.datatype.xsd.WhiteSpaceProcessor$Preserve\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000<\u0001q\u0000~\u0000?sq\u0000~\u0000@q\u0000~\u0000_q\u0000~\u00009sq\u0000~\u0000 t\u0000\u0005CIFNoq\u0000~\u0000Gsq\u0000~\u0000\u0016ppq\u0000~\u0000\\sq\u0000~\u0000 t\u0000\fDateCapturedq\u0000~\u0000Gsq\u0000~\u0000\u0016ppq\u0000~\u0000\\sq\u0000~\u0000 t\u0000\u0005MemNoq\u0000~\u0000Gsq\u0000~\u0000\u0016ppq\u0000~\u0000\\sq\u0000~\u0000 t\u0000\tTypeStoreq\u0000~\u0000Gsr\u0000\"com.sun.msv.grammar.ExpressionPool\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\bexpTablet\u0000/Lcom/sun/msv/grammar/ExpressionPool$ClosedHash;xpsr\u0000-com.sun.msv.grammar.ExpressionPool$ClosedHash\u00d7j\u00d0N\u00ef\u00e8\u00ed\u001c\u0003\u0000\u0003I\u0000\u0005countB\u0000\rstreamVersionL\u0000\u0006parentt\u0000$Lcom/sun/msv/grammar/ExpressionPool;xp\u0000\u0000\u0000\u0013\u0001pq\u0000~\u0000-q\u0000~\u0000Wq\u0000~\u0000\bq\u0000~\u0000\u000bq\u0000~\u0000Hq\u0000~\u0000\u0007q\u0000~\u0000\u0010q\u0000~\u0000(q\u0000~\u0000Jq\u0000~\u0000Rq\u0000~\u0000\tq\u0000~\u0000\u0005q\u0000~\u0000\u0006q\u0000~\u0000&q\u0000~\u0000Pq\u0000~\u0000\u0013q\u0000~\u0000)q\u0000~\u0000Kq\u0000~\u0000Sx");
        }
        return (DocumentDeclaration)new REDocumentDeclaration(RegistrationTypeImpl.schemaFragment);
    }
    
    public class Unmarshaller extends AbstractUnmarshallingEventHandlerImpl
    {
        /*static /* synthetic */ Class class$0;
        /*static /* synthetic */ Class class$1;
        /*static /* synthetic */ Class class$2;
        /*static /* synthetic */ Class class$3;
        
        public Unmarshaller(final UnmarshallingContext context) {
            super(context, "-------------------");
        }
        
//        protected Unmarshaller(final RegistrationTypeImpl registrationTypeImpl, final UnmarshallingContext context, final int startState) {
//            this(registrationTypeImpl, context);
//            this.state = startState;
//        }
        
        public Object owner() {
            return RegistrationTypeImpl.this;
        }
        
        public void enterElement(final String ___uri, final String ___local, final String ___qname, final Attributes __atts) throws SAXException {
        Label_0610:
            while (true) {
                switch (this.state) {
                    case 14: {
                        this.revertToParentFromEnterElement(___uri, ___local, ___qname, __atts);
                        return;
                    }
                    case 17: {
                        final int attIdx = this.context.getAttribute("", "Indicator");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().enterElement(___uri, ___local, ___qname, __atts);
                            return;
                        }
                        break Label_0610;
                    }
                    case 15: {
                        final int attIdx = this.context.getAttribute("", "Indicator");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().enterElement(___uri, ___local, ___qname, __atts);
                            return;
                        }
                        break Label_0610;
                    }
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "CIFNo");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText1(v);
                            continue;
                        }
                        break Label_0610;
                    }
                    case 12: {
                        if ("FirstFinger" == ___local && "" == ___uri) {
                            final RegistrationTypeImpl this$0 = RegistrationTypeImpl.this;
                            Class class$0;
                            if ((class$0 = Unmarshaller.this.class$0) == null) {
                                try {
                                    class$0 = (Unmarshaller.this.class$0 = Class.forName("alltrix.afis.query.impl.FirstFingerImpl"));
                                }
                                catch (ClassNotFoundException ex) {
                                    throw new NoClassDefFoundError(ex.getMessage());
                                }
                            }
                            this$0._FirstFinger = (FirstFingerImpl)this.spawnChildFromEnterElement(class$0, 13, ___uri, ___local, ___qname, __atts);
                            return;
                        }
                        if ("FirstFinger" == ___local && "" == ___uri) {
                            this.context.pushAttributes(__atts, true);
                            this.state = 17;
                            return;
                        }
                        break Label_0610;
                    }
                    case 13: {
                        if ("SecondFinger" == ___local && "" == ___uri) {
                            final RegistrationTypeImpl this$2 = RegistrationTypeImpl.this;
                            Class class$2;
                            if ((class$2 = Unmarshaller.this.class$1) == null) {
                                try {
                                    class$2 = (Unmarshaller.this.class$1 = Class.forName("alltrix.afis.query.impl.SecondFingerImpl"));
                                }
                                catch (ClassNotFoundException ex2) {
                                    throw new NoClassDefFoundError(ex2.getMessage());
                                }
                            }
                            this$2._SecondFinger = (SecondFingerImpl)this.spawnChildFromEnterElement(class$2, 14, ___uri, ___local, ___qname, __atts);
                            return;
                        }
                        if ("SecondFinger" == ___local && "" == ___uri) {
                            this.context.pushAttributes(__atts, true);
                            this.state = 15;
                            return;
                        }
                        break Label_0610;
                    }
                    case 3: {
                        final int attIdx = this.context.getAttribute("", "DateCaptured");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 6;
                            this.eatText2(v);
                            continue;
                        }
                        break Label_0610;
                    }
                    case 9: {
                        final int attIdx = this.context.getAttribute("", "TypeStore");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 12;
                            this.eatText3(v);
                            continue;
                        }
                        break Label_0610;
                    }
                    case 6: {
                        final int attIdx = this.context.getAttribute("", "MemNo");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 9;
                            this.eatText4(v);
                            continue;
                        }
                        break Label_0610;
                    }
                    default: {
                        break Label_0610;
                    }
                }
            }
            super.enterElement(___uri, ___local, ___qname, __atts);
        }
        
        private void eatText1(final String value) throws SAXException {
            try {
                RegistrationTypeImpl.this._CIFNo = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
        
        private void eatText2(final String value) throws SAXException {
            try {
                RegistrationTypeImpl.this._DateCaptured = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
        
        private void eatText3(final String value) throws SAXException {
            try {
                RegistrationTypeImpl.this._TypeStore = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
        
        private void eatText4(final String value) throws SAXException {
            try {
                RegistrationTypeImpl.this._MemNo = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
        
        public void leaveElement(final String ___uri, final String ___local, final String ___qname) throws SAXException {
        Label_0470:
            while (true) {
                switch (this.state) {
                    case 16: {
                        if ("SecondFinger" == ___local && "" == ___uri) {
                            this.context.popAttributes();
                            this.state = 14;
                            return;
                        }
                        break Label_0470;
                    }
                    case 14: {
                        this.revertToParentFromLeaveElement(___uri, ___local, ___qname);
                        return;
                    }
                    case 17: {
                        final int attIdx = this.context.getAttribute("", "Indicator");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().leaveElement(___uri, ___local, ___qname);
                            return;
                        }
                        break Label_0470;
                    }
                    case 15: {
                        final int attIdx = this.context.getAttribute("", "Indicator");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().leaveElement(___uri, ___local, ___qname);
                            return;
                        }
                        break Label_0470;
                    }
                    case 18: {
                        if ("FirstFinger" == ___local && "" == ___uri) {
                            this.context.popAttributes();
                            this.state = 13;
                            return;
                        }
                        break Label_0470;
                    }
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "CIFNo");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText1(v);
                            continue;
                        }
                        break Label_0470;
                    }
                    case 3: {
                        final int attIdx = this.context.getAttribute("", "DateCaptured");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 6;
                            this.eatText2(v);
                            continue;
                        }
                        break Label_0470;
                    }
                    case 9: {
                        final int attIdx = this.context.getAttribute("", "TypeStore");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 12;
                            this.eatText3(v);
                            continue;
                        }
                        break Label_0470;
                    }
                    case 6: {
                        final int attIdx = this.context.getAttribute("", "MemNo");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 9;
                            this.eatText4(v);
                            continue;
                        }
                        break Label_0470;
                    }
                    default: {
                        break Label_0470;
                    }
                }
            }
            super.leaveElement(___uri, ___local, ___qname);
        }
        
        public void enterAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
            switch (this.state) {
                case 14: {
                    this.revertToParentFromEnterAttribute(___uri, ___local, ___qname);
                    return;
                }
                case 17: {
                    if ("Indicator" == ___local && "" == ___uri) {
                        final RegistrationTypeImpl this$0 = RegistrationTypeImpl.this;
                        Class class$2;
                        if ((class$2 = Unmarshaller.this.class$2) == null) {
                            try {
                                class$2 = (Unmarshaller.this.class$2 = Class.forName("alltrix.afis.query.impl.FirstFingerTypeImpl"));
                            }
                            catch (ClassNotFoundException ex) {
                                throw new NoClassDefFoundError(ex.getMessage());
                            }
                        }
                        this$0._FirstFinger = (FirstFingerTypeImpl)this.spawnChildFromEnterAttribute(class$2, 18, ___uri, ___local, ___qname);
                        return;
                    }
                    break;
                }
                case 15: {
                    if ("Indicator" == ___local && "" == ___uri) {
                        final RegistrationTypeImpl this$2 = RegistrationTypeImpl.this;
                        Class class$3;
                        if ((class$3 = Unmarshaller.this.class$3) == null) {
                            try {
                                class$3 = (Unmarshaller.this.class$3 = Class.forName("alltrix.afis.query.impl.SecondFingerTypeImpl"));
                            }
                            catch (ClassNotFoundException ex2) {
                                throw new NoClassDefFoundError(ex2.getMessage());
                            }
                        }
                        this$2._SecondFinger = (SecondFingerTypeImpl)this.spawnChildFromEnterAttribute(class$3, 16, ___uri, ___local, ___qname);
                        return;
                    }
                    break;
                }
                case 0: {
                    if ("CIFNo" == ___local && "" == ___uri) {
                        this.state = 1;
                        return;
                    }
                    break;
                }
                case 3: {
                    if ("DateCaptured" == ___local && "" == ___uri) {
                        this.state = 4;
                        return;
                    }
                    break;
                }
                case 9: {
                    if ("TypeStore" == ___local && "" == ___uri) {
                        this.state = 10;
                        return;
                    }
                    break;
                }
                case 6: {
                    if ("MemNo" == ___local && "" == ___uri) {
                        this.state = 7;
                        return;
                    }
                    break;
                }
            }
            super.enterAttribute(___uri, ___local, ___qname);
        }
        
        public void leaveAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
        Label_0491:
            while (true) {
                switch (this.state) {
                    case 14: {
                        this.revertToParentFromLeaveAttribute(___uri, ___local, ___qname);
                        return;
                    }
                    case 11: {
                        if ("TypeStore" == ___local && "" == ___uri) {
                            this.state = 12;
                            return;
                        }
                        break Label_0491;
                    }
                    case 17: {
                        final int attIdx = this.context.getAttribute("", "Indicator");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().leaveAttribute(___uri, ___local, ___qname);
                            return;
                        }
                        break Label_0491;
                    }
                    case 15: {
                        final int attIdx = this.context.getAttribute("", "Indicator");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().leaveAttribute(___uri, ___local, ___qname);
                            return;
                        }
                        break Label_0491;
                    }
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "CIFNo");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText1(v);
                            continue;
                        }
                        break Label_0491;
                    }
                    case 5: {
                        if ("DateCaptured" == ___local && "" == ___uri) {
                            this.state = 6;
                            return;
                        }
                        break Label_0491;
                    }
                    case 3: {
                        final int attIdx = this.context.getAttribute("", "DateCaptured");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 6;
                            this.eatText2(v);
                            continue;
                        }
                        break Label_0491;
                    }
                    case 2: {
                        if ("CIFNo" == ___local && "" == ___uri) {
                            this.state = 3;
                            return;
                        }
                        break Label_0491;
                    }
                    case 9: {
                        final int attIdx = this.context.getAttribute("", "TypeStore");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 12;
                            this.eatText3(v);
                            continue;
                        }
                        break Label_0491;
                    }
                    case 6: {
                        final int attIdx = this.context.getAttribute("", "MemNo");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 9;
                            this.eatText4(v);
                            continue;
                        }
                        break Label_0491;
                    }
                    case 8: {
                        if ("MemNo" == ___local && "" == ___uri) {
                            this.state = 9;
                            return;
                        }
                        break Label_0491;
                    }
                    default: {
                        break Label_0491;
                    }
                }
            }
            super.leaveAttribute(___uri, ___local, ___qname);
        }
        
        public void handleText(final String value) throws SAXException {
            while (true) {
                try {
                    switch (this.state) {
                        case 14: {
                            this.revertToParentFromText(value);
                            return;
                        }
                        case 17: {
                            final int attIdx = this.context.getAttribute("", "Indicator");
                            if (attIdx >= 0) {
                                this.context.consumeAttribute(attIdx);
                                this.context.getCurrentHandler().text(value);
                                return;
                            }
                            break;
                        }
                        case 15: {
                            final int attIdx = this.context.getAttribute("", "Indicator");
                            if (attIdx >= 0) {
                                this.context.consumeAttribute(attIdx);
                                this.context.getCurrentHandler().text(value);
                                return;
                            }
                            break;
                        }
                        case 0: {
                            final int attIdx = this.context.getAttribute("", "CIFNo");
                            if (attIdx >= 0) {
                                final String v = this.context.eatAttribute(attIdx);
                                this.state = 3;
                                this.eatText1(v);
                                continue;
                            }
                            break;
                        }
                        case 7: {
                            this.state = 8;
                            this.eatText4(value);
                            return;
                        }
                        case 4: {
                            this.state = 5;
                            this.eatText2(value);
                            return;
                        }
                        case 1: {
                            this.state = 2;
                            this.eatText1(value);
                            return;
                        }
                        case 3: {
                            final int attIdx = this.context.getAttribute("", "DateCaptured");
                            if (attIdx >= 0) {
                                final String v = this.context.eatAttribute(attIdx);
                                this.state = 6;
                                this.eatText2(v);
                                continue;
                            }
                            break;
                        }
                        case 9: {
                            final int attIdx = this.context.getAttribute("", "TypeStore");
                            if (attIdx >= 0) {
                                final String v = this.context.eatAttribute(attIdx);
                                this.state = 12;
                                this.eatText3(v);
                                continue;
                            }
                            break;
                        }
                        case 6: {
                            final int attIdx = this.context.getAttribute("", "MemNo");
                            if (attIdx >= 0) {
                                final String v = this.context.eatAttribute(attIdx);
                                this.state = 9;
                                this.eatText4(v);
                                continue;
                            }
                            break;
                        }
                        case 10: {
                            this.state = 11;
                            this.eatText3(value);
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
