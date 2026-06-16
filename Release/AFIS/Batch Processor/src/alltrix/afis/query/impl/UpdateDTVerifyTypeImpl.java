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

import alltrix.afis.query.DTVERIFYType;
import alltrix.afis.query.UpdateDTVerifyType;
import alltrix.afis.query.VERIFYCHANNELType;
import alltrix.afis.query.impl.runtime.AbstractUnmarshallingEventHandlerImpl;
import alltrix.afis.query.impl.runtime.UnmarshallableObject;
import alltrix.afis.query.impl.runtime.UnmarshallingContext;
import alltrix.afis.query.impl.runtime.UnmarshallingEventHandler;
import alltrix.afis.query.impl.runtime.Util;
import alltrix.afis.query.impl.runtime.ValidatableObject;
import alltrix.afis.query.impl.runtime.XMLSerializable;
import alltrix.afis.query.impl.runtime.XMLSerializer;

public class UpdateDTVerifyTypeImpl implements UpdateDTVerifyType, JAXBObject, UnmarshallableObject, XMLSerializable, ValidatableObject
{
    protected String _CIFNo;
    protected DTVERIFYType _DTVERIFY;
    protected VERIFYCHANNELType _VERIFYCHANNEL;
    public static final Class version;
    private static Grammar schemaFragment;
    static /* synthetic */ Class class$0;
    static /* synthetic */ Class class$1;
    
    static {
        Class class$0;
        if ((class$0 = UpdateDTVerifyTypeImpl.class$0) == null) {
            try {
                class$0 = (UpdateDTVerifyTypeImpl.class$0 = Class.forName("alltrix.afis.query.impl.JAXBVersion"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        version = class$0;
    }
    
    private static final Class PRIMARY_INTERFACE_CLASS() {
        Class class$1;
        if ((class$1 = UpdateDTVerifyTypeImpl.class$1) == null) {
            try {
                class$1 = (UpdateDTVerifyTypeImpl.class$1 = Class.forName("alltrix.afis.query.UpdateDTVerifyType"));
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
    
    public DTVERIFYType getDTVERIFY() {
        return this._DTVERIFY;
    }
    
    public void setDTVERIFY(final DTVERIFYType value) {
        this._DTVERIFY = value;
    }
    
    public VERIFYCHANNELType getVERIFYCHANNEL() {
        return this._VERIFYCHANNEL;
    }
    
    public void setVERIFYCHANNEL(final VERIFYCHANNELType value) {
        this._VERIFYCHANNEL = value;
    }
    
    public UnmarshallingEventHandler createUnmarshaller(final UnmarshallingContext context) {
        return new Unmarshaller(context);
    }
    
    public void serializeBody(final XMLSerializer context) throws SAXException {
        if (this._DTVERIFY instanceof Element) {
            context.childAsBody((JAXBObject)this._DTVERIFY, "DTVERIFY");
        }
        else {
            context.startElement("", "DT_VERIFY");
            context.childAsURIs((JAXBObject)this._DTVERIFY, "DTVERIFY");
            context.endNamespaceDecls();
            context.childAsAttributes((JAXBObject)this._DTVERIFY, "DTVERIFY");
            context.endAttributes();
            context.childAsBody((JAXBObject)this._DTVERIFY, "DTVERIFY");
            context.endElement();
        }
        if (this._VERIFYCHANNEL instanceof Element) {
            context.childAsBody((JAXBObject)this._VERIFYCHANNEL, "VERIFYCHANNEL");
        }
        else {
            context.startElement("", "VERIFY_CHANNEL");
            context.childAsURIs((JAXBObject)this._VERIFYCHANNEL, "VERIFYCHANNEL");
            context.endNamespaceDecls();
            context.childAsAttributes((JAXBObject)this._VERIFYCHANNEL, "VERIFYCHANNEL");
            context.endAttributes();
            context.childAsBody((JAXBObject)this._VERIFYCHANNEL, "VERIFYCHANNEL");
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
        if (this._DTVERIFY instanceof Element) {
            context.childAsAttributes((JAXBObject)this._DTVERIFY, "DTVERIFY");
        }
        if (this._VERIFYCHANNEL instanceof Element) {
            context.childAsAttributes((JAXBObject)this._VERIFYCHANNEL, "VERIFYCHANNEL");
        }
    }
    
    public void serializeURIs(final XMLSerializer context) throws SAXException {
        if (this._DTVERIFY instanceof Element) {
            context.childAsURIs((JAXBObject)this._DTVERIFY, "DTVERIFY");
        }
        if (this._VERIFYCHANNEL instanceof Element) {
            context.childAsURIs((JAXBObject)this._VERIFYCHANNEL, "VERIFYCHANNEL");
        }
    }
    
    public Class getPrimaryInterface() {
        Class class$1;
        if ((class$1 = UpdateDTVerifyTypeImpl.class$1) == null) {
            try {
                class$1 = (UpdateDTVerifyTypeImpl.class$1 = Class.forName("alltrix.afis.query.UpdateDTVerifyType"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        return class$1;
    }
    
    public DocumentDeclaration createRawValidator() {
        if (UpdateDTVerifyTypeImpl.schemaFragment == null) {
            UpdateDTVerifyTypeImpl.schemaFragment = SchemaDeserializer.deserialize("¬\u00ed\u0000\u0005sr\u0000\u001fcom.sun.msv.grammar.SequenceExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000\u001dcom.sun.msv.grammar.BinaryExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\u0004exp1t\u0000 Lcom/sun/msv/grammar/Expression;L\u0000\u0004exp2q\u0000~\u0000\u0002xr\u0000\u001ecom.sun.msv.grammar.Expression\u00f8\u0018\u0082\u00e8N5~O\u0002\u0000\u0002L\u0000\u0013epsilonReducibilityt\u0000\u0013Ljava/lang/Boolean;L\u0000\u000bexpandedExpq\u0000~\u0000\u0002xpppsq\u0000~\u0000\u0000ppsr\u0000\u001dcom.sun.msv.grammar.ChoiceExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0001ppsr\u0000'com.sun.msv.grammar.trex.ElementPattern\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\tnameClasst\u0000\u001fLcom/sun/msv/grammar/NameClass;xr\u0000\u001ecom.sun.msv.grammar.ElementExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002Z\u0000\u001aignoreUndeclaredAttributesL\u0000\fcontentModelq\u0000~\u0000\u0002xq\u0000~\u0000\u0003pp\u0000sq\u0000~\u0000\u0007ppsr\u0000 com.sun.msv.grammar.OneOrMoreExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000\u001ccom.sun.msv.grammar.UnaryExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\u0003expq\u0000~\u0000\u0002xq\u0000~\u0000\u0003sr\u0000\u0011java.lang.Boolean\u00cd r\u0080\u00d5\u009c\u00fa\u00ee\u0002\u0000\u0001Z\u0000\u0005valuexp\u0000psr\u0000 com.sun.msv.grammar.AttributeExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\u0003expq\u0000~\u0000\u0002L\u0000\tnameClassq\u0000~\u0000\nxq\u0000~\u0000\u0003q\u0000~\u0000\u0012psr\u00002com.sun.msv.grammar.Expression$AnyStringExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0003sq\u0000~\u0000\u0011\u0001psr\u0000 com.sun.msv.grammar.AnyNameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000\u001dcom.sun.msv.grammar.NameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xpsr\u00000com.sun.msv.grammar.Expression$EpsilonExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0003q\u0000~\u0000\u0017psr\u0000#com.sun.msv.grammar.SimpleNameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\tlocalNamet\u0000\u0012Ljava/lang/String;L\u0000\fnamespaceURIq\u0000~\u0000\u001exq\u0000~\u0000\u0019t\u0000\u001balltrix.afis.query.DTVERIFYt\u0000+http://java.sun.com/jaxb/xjc/dummy-elementssq\u0000~\u0000\tpp\u0000sq\u0000~\u0000\u0000ppsq\u0000~\u0000\tpp\u0000sq\u0000~\u0000\u0007ppsq\u0000~\u0000\u000eq\u0000~\u0000\u0012psq\u0000~\u0000\u0013q\u0000~\u0000\u0012pq\u0000~\u0000\u0016q\u0000~\u0000\u001aq\u0000~\u0000\u001csq\u0000~\u0000\u001dt\u0000\u001falltrix.afis.query.DTVERIFYTypeq\u0000~\u0000!sq\u0000~\u0000\u0007ppsq\u0000~\u0000\u0013q\u0000~\u0000\u0012psr\u0000\u001bcom.sun.msv.grammar.DataExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\u0002dtt\u0000\u001fLorg/relaxng/datatype/Datatype;L\u0000\u0006exceptq\u0000~\u0000\u0002L\u0000\u0004namet\u0000\u001dLcom/sun/msv/util/StringPair;xq\u0000~\u0000\u0003ppsr\u0000\"com.sun.msv.datatype.xsd.QnameType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000*com.sun.msv.datatype.xsd.BuiltinAtomicType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000%com.sun.msv.datatype.xsd.ConcreteType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000'com.sun.msv.datatype.xsd.XSDatatypeImpl\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\fnamespaceUriq\u0000~\u0000\u001eL\u0000\btypeNameq\u0000~\u0000\u001eL\u0000\nwhiteSpacet\u0000.Lcom/sun/msv/datatype/xsd/WhiteSpaceProcessor;xpt\u0000 http://www.w3.org/2001/XMLSchemat\u0000\u0005QNamesr\u00005com.sun.msv.datatype.xsd.WhiteSpaceProcessor$Collapse\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000,com.sun.msv.datatype.xsd.WhiteSpaceProcessor\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xpsr\u00000com.sun.msv.grammar.Expression$NullSetExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0003ppsr\u0000\u001bcom.sun.msv.util.StringPair\u00d0t\u001ejB\u008f\u008d \u0002\u0000\u0002L\u0000\tlocalNameq\u0000~\u0000\u001eL\u0000\fnamespaceURIq\u0000~\u0000\u001expq\u0000~\u00007q\u0000~\u00006sq\u0000~\u0000\u001dt\u0000\u0004typet\u0000)http://www.w3.org/2001/XMLSchema-instanceq\u0000~\u0000\u001csq\u0000~\u0000\u001dt\u0000\tDT_VERIFYt\u0000\u0000sq\u0000~\u0000\u0007ppsq\u0000~\u0000\tpp\u0000sq\u0000~\u0000\u0007ppsq\u0000~\u0000\u000eq\u0000~\u0000\u0012psq\u0000~\u0000\u0013q\u0000~\u0000\u0012pq\u0000~\u0000\u0016q\u0000~\u0000\u001aq\u0000~\u0000\u001csq\u0000~\u0000\u001dt\u0000 alltrix.afis.query.VERIFYCHANNELq\u0000~\u0000!sq\u0000~\u0000\tpp\u0000sq\u0000~\u0000\u0000ppsq\u0000~\u0000\tpp\u0000sq\u0000~\u0000\u0007ppsq\u0000~\u0000\u000eq\u0000~\u0000\u0012psq\u0000~\u0000\u0013q\u0000~\u0000\u0012pq\u0000~\u0000\u0016q\u0000~\u0000\u001aq\u0000~\u0000\u001csq\u0000~\u0000\u001dt\u0000$alltrix.afis.query.VERIFYCHANNELTypeq\u0000~\u0000!sq\u0000~\u0000\u0007ppsq\u0000~\u0000\u0013q\u0000~\u0000\u0012pq\u0000~\u0000/q\u0000~\u0000?q\u0000~\u0000\u001csq\u0000~\u0000\u001dt\u0000\u000eVERIFY_CHANNELq\u0000~\u0000Dsq\u0000~\u0000\u0013ppsq\u0000~\u0000,ppsr\u0000#com.sun.msv.datatype.xsd.StringType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001Z\u0000\risAlwaysValidxq\u0000~\u00001q\u0000~\u00006t\u0000\u0006stringsr\u00005com.sun.msv.datatype.xsd.WhiteSpaceProcessor$Preserve\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u00009\u0001q\u0000~\u0000<sq\u0000~\u0000=q\u0000~\u0000\\q\u0000~\u00006sq\u0000~\u0000\u001dt\u0000\u0005CIFNoq\u0000~\u0000Dsr\u0000\"com.sun.msv.grammar.ExpressionPool\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\bexpTablet\u0000/Lcom/sun/msv/grammar/ExpressionPool$ClosedHash;xpsr\u0000-com.sun.msv.grammar.ExpressionPool$ClosedHash\u00d7j\u00d0N\u00ef\u00e8\u00ed\u001c\u0003\u0000\u0003I\u0000\u0005countB\u0000\rstreamVersionL\u0000\u0006parentt\u0000$Lcom/sun/msv/grammar/ExpressionPool;xp\u0000\u0000\u0000\u0010\u0001pq\u0000~\u0000*q\u0000~\u0000Tq\u0000~\u0000\bq\u0000~\u0000Eq\u0000~\u0000\rq\u0000~\u0000%q\u0000~\u0000Gq\u0000~\u0000Oq\u0000~\u0000\u0006q\u0000~\u0000\u0005q\u0000~\u0000#q\u0000~\u0000Mq\u0000~\u0000\u0010q\u0000~\u0000&q\u0000~\u0000Hq\u0000~\u0000Px");
        }
        return (DocumentDeclaration)new REDocumentDeclaration(UpdateDTVerifyTypeImpl.schemaFragment);
    }
    
    public class Unmarshaller extends AbstractUnmarshallingEventHandlerImpl
    {
        /*static /* synthetic */ Class class$0;
        /*static /* synthetic */ Class class$1;
        /*static /* synthetic */ Class class$2;
        /*static /* synthetic */ Class class$3;
        
        public Unmarshaller(final UnmarshallingContext context) {
            super(context, "----------");
        }
        
//        protected Unmarshaller(final UpdateDTVerifyTypeImpl updateDTVerifyTypeImpl, final UnmarshallingContext context, final int startState) {
//            this(updateDTVerifyTypeImpl, context);
//            this.state = startState;
//        }
        
        public Object owner() {
            return UpdateDTVerifyTypeImpl.this;
        }
        
        public void enterElement(final String ___uri, final String ___local, final String ___qname, final Attributes __atts) throws SAXException {
        Label_0302:
            while (true) {
                switch (this.state) {
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "CIFNo");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText1(v);
                            continue;
                        }
                        break Label_0302;
                    }
                    case 3: {
                        if ("DT_VERIFY" == ___local && "" == ___uri) {
                            final UpdateDTVerifyTypeImpl this$0 = UpdateDTVerifyTypeImpl.this;
                            Class class$0;
                            if ((class$0 = Unmarshaller.this.class$0) == null) {
                                try {
                                    class$0 = (Unmarshaller.this.class$0 = Class.forName("alltrix.afis.query.impl.DTVERIFYImpl"));
                                }
                                catch (ClassNotFoundException ex) {
                                    throw new NoClassDefFoundError(ex.getMessage());
                                }
                            }
                            this$0._DTVERIFY = (DTVERIFYImpl)this.spawnChildFromEnterElement(class$0, 4, ___uri, ___local, ___qname, __atts);
                            return;
                        }
                        if ("DT_VERIFY" == ___local && "" == ___uri) {
                            this.context.pushAttributes(__atts, true);
                            this.state = 8;
                            return;
                        }
                        break Label_0302;
                    }
                    case 4: {
                        if ("VERIFY_CHANNEL" == ___local && "" == ___uri) {
                            final UpdateDTVerifyTypeImpl this$2 = UpdateDTVerifyTypeImpl.this;
                            Class class$2;
                            if ((class$2 = Unmarshaller.this.class$1) == null) {
                                try {
                                    class$2 = (Unmarshaller.this.class$1 = Class.forName("alltrix.afis.query.impl.VERIFYCHANNELImpl"));
                                }
                                catch (ClassNotFoundException ex2) {
                                    throw new NoClassDefFoundError(ex2.getMessage());
                                }
                            }
                            this$2._VERIFYCHANNEL = (VERIFYCHANNELImpl)this.spawnChildFromEnterElement(class$2, 5, ___uri, ___local, ___qname, __atts);
                            return;
                        }
                        if ("VERIFY_CHANNEL" == ___local && "" == ___uri) {
                            this.context.pushAttributes(__atts, true);
                            this.state = 6;
                            return;
                        }
                        break Label_0302;
                    }
                    case 5: {
                        this.revertToParentFromEnterElement(___uri, ___local, ___qname, __atts);
                        return;
                    }
                    default: {
                        break Label_0302;
                    }
                }
            }
            super.enterElement(___uri, ___local, ___qname, __atts);
        }
        
        private void eatText1(final String value) throws SAXException {
            try {
                UpdateDTVerifyTypeImpl.this._CIFNo = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
        
        public void leaveElement(final String ___uri, final String ___local, final String ___qname) throws SAXException {
        Label_0178:
            while (true) {
                switch (this.state) {
                    case 9: {
                        if ("DT_VERIFY" == ___local && "" == ___uri) {
                            this.context.popAttributes();
                            this.state = 4;
                            return;
                        }
                        break Label_0178;
                    }
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "CIFNo");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText1(v);
                            continue;
                        }
                        break Label_0178;
                    }
                    case 7: {
                        if ("VERIFY_CHANNEL" == ___local && "" == ___uri) {
                            this.context.popAttributes();
                            this.state = 5;
                            return;
                        }
                        break Label_0178;
                    }
                    case 5: {
                        this.revertToParentFromLeaveElement(___uri, ___local, ___qname);
                        return;
                    }
                    default: {
                        break Label_0178;
                    }
                }
            }
            super.leaveElement(___uri, ___local, ___qname);
        }
        
        public void enterAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
            switch (this.state) {
                case 0: {
                    if ("CIFNo" == ___local && "" == ___uri) {
                        this.state = 1;
                        return;
                    }
                    break;
                }
                case 5: {
                    this.revertToParentFromEnterAttribute(___uri, ___local, ___qname);
                    return;
                }
            }
            super.enterAttribute(___uri, ___local, ___qname);
        }
        
        public void leaveAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
        Label_0123:
            while (true) {
                switch (this.state) {
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "CIFNo");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText1(v);
                            continue;
                        }
                        break Label_0123;
                    }
                    case 2: {
                        if ("CIFNo" == ___local && "" == ___uri) {
                            this.state = 3;
                            return;
                        }
                        break Label_0123;
                    }
                    case 5: {
                        this.revertToParentFromLeaveAttribute(___uri, ___local, ___qname);
                        return;
                    }
                    default: {
                        break Label_0123;
                    }
                }
            }
            super.leaveAttribute(___uri, ___local, ___qname);
        }
        
        public void handleText(final String value) throws SAXException {
            while (true) {
                try {
                    switch (this.state) {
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
                        case 6: {
                            final UpdateDTVerifyTypeImpl this$0 = UpdateDTVerifyTypeImpl.this;
                            Class class$2;
                            if ((class$2 = Unmarshaller.this.class$2) == null) {
                                try {
                                    class$2 = (Unmarshaller.this.class$2 = Class.forName("alltrix.afis.query.impl.VERIFYCHANNELTypeImpl"));
                                }
                                catch (ClassNotFoundException ex) {
                                    throw new NoClassDefFoundError(ex.getMessage());
                                }
                            }
                            this$0._VERIFYCHANNEL = (VERIFYCHANNELTypeImpl)this.spawnChildFromText(class$2, 7, value);
                            return;
                        }
                        case 1: {
                            this.state = 2;
                            this.eatText1(value);
                            return;
                        }
                        case 5: {
                            this.revertToParentFromText(value);
                            return;
                        }
                        case 8: {
                            final UpdateDTVerifyTypeImpl this$2 = UpdateDTVerifyTypeImpl.this;
                            Class class$3;
                            if ((class$3 = Unmarshaller.this.class$3) == null) {
                                try {
                                    class$3 = (Unmarshaller.this.class$3 = Class.forName("alltrix.afis.query.impl.DTVERIFYTypeImpl"));
                                }
                                catch (ClassNotFoundException ex2) {
                                    throw new NoClassDefFoundError(ex2.getMessage());
                                }
                            }
                            this$2._DTVERIFY = (DTVERIFYTypeImpl)this.spawnChildFromText(class$3, 9, value);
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
