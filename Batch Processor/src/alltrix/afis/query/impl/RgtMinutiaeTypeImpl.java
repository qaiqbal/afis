// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.query.impl;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

import com.sun.msv.grammar.Grammar;
import com.sun.msv.verifier.DocumentDeclaration;
import com.sun.msv.verifier.regexp.REDocumentDeclaration;
import com.sun.xml.bind.JAXBObject;
import com.sun.xml.bind.validator.SchemaDeserializer;

import alltrix.afis.query.RgtMinutiaeType;
import alltrix.afis.query.impl.runtime.AbstractUnmarshallingEventHandlerImpl;
import alltrix.afis.query.impl.runtime.UnmarshallableObject;
import alltrix.afis.query.impl.runtime.UnmarshallingContext;
import alltrix.afis.query.impl.runtime.UnmarshallingEventHandler;
import alltrix.afis.query.impl.runtime.Util;
import alltrix.afis.query.impl.runtime.ValidatableObject;
import alltrix.afis.query.impl.runtime.XMLSerializable;
import alltrix.afis.query.impl.runtime.XMLSerializer;

public class RgtMinutiaeTypeImpl implements RgtMinutiaeType, JAXBObject, UnmarshallableObject, XMLSerializable, ValidatableObject
{
    protected String _Value;
    protected String _Indicator;
    protected String _Encoding;
    public static final Class version;
    private static Grammar schemaFragment;
    static /* synthetic */ Class class$0;
    static /* synthetic */ Class class$1;
    
    static {
        Class class$0;
        if ((class$0 = RgtMinutiaeTypeImpl.class$0) == null) {
            try {
                class$0 = (RgtMinutiaeTypeImpl.class$0 = Class.forName("alltrix.afis.query.impl.JAXBVersion"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        version = class$0;
    }
    
    private static final Class PRIMARY_INTERFACE_CLASS() {
        Class class$1;
        if ((class$1 = RgtMinutiaeTypeImpl.class$1) == null) {
            try {
                class$1 = (RgtMinutiaeTypeImpl.class$1 = Class.forName("alltrix.afis.query.RgtMinutiaeType"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        return class$1;
    }
    
    public String getValue() {
        return this._Value;
    }
    
    public void setValue(final String value) {
        this._Value = value;
    }
    
    public String getIndicator() {
        return this._Indicator;
    }
    
    public void setIndicator(final String value) {
        this._Indicator = value;
    }
    
    public String getEncoding() {
        return this._Encoding;
    }
    
    public void setEncoding(final String value) {
        this._Encoding = value;
    }
    
    public UnmarshallingEventHandler createUnmarshaller(final UnmarshallingContext context) {
        return new Unmarshaller(context);
    }
    
    public void serializeBody(final XMLSerializer context) throws SAXException {
        try {
            context.text(this._Value, "Value");
        }
        catch (Exception e) {
            Util.handlePrintConversionException(this, e, context);
        }
    }
    
    public void serializeAttributes(final XMLSerializer context) throws SAXException {
        context.startAttribute("", "encoding");
        try {
            context.text(this._Encoding, "Encoding");
        }
        catch (Exception e) {
            Util.handlePrintConversionException(this, e, context);
        }
        context.endAttribute();
        context.startAttribute("", "indicator");
        try {
            context.text(this._Indicator, "Indicator");
        }
        catch (Exception e) {
            Util.handlePrintConversionException(this, e, context);
        }
        context.endAttribute();
    }
    
    public void serializeURIs(final XMLSerializer context) throws SAXException {
    }
    
    public Class getPrimaryInterface() {
        Class class$1;
        if ((class$1 = RgtMinutiaeTypeImpl.class$1) == null) {
            try {
                class$1 = (RgtMinutiaeTypeImpl.class$1 = Class.forName("alltrix.afis.query.RgtMinutiaeType"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        return class$1;
    }
    
    public DocumentDeclaration createRawValidator() {
        if (RgtMinutiaeTypeImpl.schemaFragment == null) {
            RgtMinutiaeTypeImpl.schemaFragment = SchemaDeserializer.deserialize("¬\u00ed\u0000\u0005sr\u0000\u001fcom.sun.msv.grammar.SequenceExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000\u001dcom.sun.msv.grammar.BinaryExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\u0004exp1t\u0000 Lcom/sun/msv/grammar/Expression;L\u0000\u0004exp2q\u0000~\u0000\u0002xr\u0000\u001ecom.sun.msv.grammar.Expression\u00f8\u0018\u0082\u00e8N5~O\u0002\u0000\u0002L\u0000\u0013epsilonReducibilityt\u0000\u0013Ljava/lang/Boolean;L\u0000\u000bexpandedExpq\u0000~\u0000\u0002xpppsq\u0000~\u0000\u0000ppsr\u0000\u001bcom.sun.msv.grammar.DataExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\u0002dtt\u0000\u001fLorg/relaxng/datatype/Datatype;L\u0000\u0006exceptq\u0000~\u0000\u0002L\u0000\u0004namet\u0000\u001dLcom/sun/msv/util/StringPair;xq\u0000~\u0000\u0003ppsr\u0000#com.sun.msv.datatype.xsd.StringType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001Z\u0000\risAlwaysValidxr\u0000*com.sun.msv.datatype.xsd.BuiltinAtomicType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000%com.sun.msv.datatype.xsd.ConcreteType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000'com.sun.msv.datatype.xsd.XSDatatypeImpl\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\fnamespaceUrit\u0000\u0012Ljava/lang/String;L\u0000\btypeNameq\u0000~\u0000\u000fL\u0000\nwhiteSpacet\u0000.Lcom/sun/msv/datatype/xsd/WhiteSpaceProcessor;xpt\u0000 http://www.w3.org/2001/XMLSchemat\u0000\u0006stringsr\u00005com.sun.msv.datatype.xsd.WhiteSpaceProcessor$Preserve\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000,com.sun.msv.datatype.xsd.WhiteSpaceProcessor\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xp\u0001sr\u00000com.sun.msv.grammar.Expression$NullSetExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0003ppsr\u0000\u001bcom.sun.msv.util.StringPair\u00d0t\u001ejB\u008f\u008d \u0002\u0000\u0002L\u0000\tlocalNameq\u0000~\u0000\u000fL\u0000\fnamespaceURIq\u0000~\u0000\u000fxpq\u0000~\u0000\u0013q\u0000~\u0000\u0012sr\u0000 com.sun.msv.grammar.AttributeExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\u0003expq\u0000~\u0000\u0002L\u0000\tnameClasst\u0000\u001fLcom/sun/msv/grammar/NameClass;xq\u0000~\u0000\u0003ppq\u0000~\u0000\nsr\u0000#com.sun.msv.grammar.SimpleNameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\tlocalNameq\u0000~\u0000\u000fL\u0000\fnamespaceURIq\u0000~\u0000\u000fxr\u0000\u001dcom.sun.msv.grammar.NameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xpt\u0000\bencodingt\u0000\u0000sq\u0000~\u0000\u001bppq\u0000~\u0000\nsq\u0000~\u0000\u001et\u0000\tindicatorq\u0000~\u0000\"sr\u0000\"com.sun.msv.grammar.ExpressionPool\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\bexpTablet\u0000/Lcom/sun/msv/grammar/ExpressionPool$ClosedHash;xpsr\u0000-com.sun.msv.grammar.ExpressionPool$ClosedHash\u00d7j\u00d0N\u00ef\u00e8\u00ed\u001c\u0003\u0000\u0003I\u0000\u0005countB\u0000\rstreamVersionL\u0000\u0006parentt\u0000$Lcom/sun/msv/grammar/ExpressionPool;xp\u0000\u0000\u0000\u0002\u0001pq\u0000~\u0000\u0005q\u0000~\u0000\u0006x");
        }
        return (DocumentDeclaration)new REDocumentDeclaration(RgtMinutiaeTypeImpl.schemaFragment);
    }
    
    public class Unmarshaller extends AbstractUnmarshallingEventHandlerImpl
    {
        public Unmarshaller(final UnmarshallingContext context) {
            super(context, "--------");
        }
        
//        protected Unmarshaller(final RgtMinutiaeTypeImpl rgtMinutiaeTypeImpl, final UnmarshallingContext context, final int startState) {
//            this(rgtMinutiaeTypeImpl, context);
//            this.state = startState;
//        }
        
        public Object owner() {
            return RgtMinutiaeTypeImpl.this;
        }
        
        public void enterElement(final String ___uri, final String ___local, final String ___qname, final Attributes __atts) throws SAXException {
        Label_0148:
            while (true) {
                switch (this.state) {
                    case 7: {
                        this.revertToParentFromEnterElement(___uri, ___local, ___qname, __atts);
                        return;
                    }
                    case 3: {
                        final int attIdx = this.context.getAttribute("", "indicator");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 6;
                            this.eatText1(v);
                            continue;
                        }
                        break Label_0148;
                    }
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "encoding");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText2(v);
                            continue;
                        }
                        break Label_0148;
                    }
                    default: {
                        break Label_0148;
                    }
                }
            }
            super.enterElement(___uri, ___local, ___qname, __atts);
        }
        
        private void eatText1(final String value) throws SAXException {
            try {
                RgtMinutiaeTypeImpl.this._Indicator = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
        
        private void eatText2(final String value) throws SAXException {
            try {
                RgtMinutiaeTypeImpl.this._Encoding = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
        
        public void leaveElement(final String ___uri, final String ___local, final String ___qname) throws SAXException {
        Label_0146:
            while (true) {
                switch (this.state) {
                    case 7: {
                        this.revertToParentFromLeaveElement(___uri, ___local, ___qname);
                        return;
                    }
                    case 3: {
                        final int attIdx = this.context.getAttribute("", "indicator");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 6;
                            this.eatText1(v);
                            continue;
                        }
                        break Label_0146;
                    }
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "encoding");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText2(v);
                            continue;
                        }
                        break Label_0146;
                    }
                    default: {
                        break Label_0146;
                    }
                }
            }
            super.leaveElement(___uri, ___local, ___qname);
        }
        
        public void enterAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
            switch (this.state) {
                case 7: {
                    this.revertToParentFromEnterAttribute(___uri, ___local, ___qname);
                    return;
                }
                case 3: {
                    if ("indicator" == ___local && "" == ___uri) {
                        this.state = 4;
                        return;
                    }
                    break;
                }
                case 0: {
                    if ("encoding" == ___local && "" == ___uri) {
                        this.state = 1;
                        return;
                    }
                    break;
                }
            }
            super.enterAttribute(___uri, ___local, ___qname);
        }
        
        public void leaveAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
        Label_0201:
            while (true) {
                switch (this.state) {
                    case 5: {
                        if ("indicator" == ___local && "" == ___uri) {
                            this.state = 6;
                            return;
                        }
                        break Label_0201;
                    }
                    case 7: {
                        this.revertToParentFromLeaveAttribute(___uri, ___local, ___qname);
                        return;
                    }
                    case 3: {
                        final int attIdx = this.context.getAttribute("", "indicator");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 6;
                            this.eatText1(v);
                            continue;
                        }
                        break Label_0201;
                    }
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "encoding");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText2(v);
                            continue;
                        }
                        break Label_0201;
                    }
                    case 2: {
                        if ("encoding" == ___local && "" == ___uri) {
                            this.state = 3;
                            return;
                        }
                        break Label_0201;
                    }
                    default: {
                        break Label_0201;
                    }
                }
            }
            super.leaveAttribute(___uri, ___local, ___qname);
        }
        
        public void handleText(final String value) throws SAXException {
            while (true) {
                try {
                    switch (this.state) {
                        case 4: {
                            this.state = 5;
                            this.eatText1(value);
                            return;
                        }
                        case 7: {
                            this.revertToParentFromText(value);
                            return;
                        }
                        case 6: {
                            this.state = 7;
                            this.eatText3(value);
                            return;
                        }
                        case 3: {
                            final int attIdx = this.context.getAttribute("", "indicator");
                            if (attIdx >= 0) {
                                final String v = this.context.eatAttribute(attIdx);
                                this.state = 6;
                                this.eatText1(v);
                                continue;
                            }
                            break;
                        }
                        case 0: {
                            final int attIdx = this.context.getAttribute("", "encoding");
                            if (attIdx >= 0) {
                                final String v = this.context.eatAttribute(attIdx);
                                this.state = 3;
                                this.eatText2(v);
                                continue;
                            }
                            break;
                        }
                        case 1: {
                            this.state = 2;
                            this.eatText2(value);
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
        
        private void eatText3(final String value) throws SAXException {
            try {
                RgtMinutiaeTypeImpl.this._Value = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
    }
}
