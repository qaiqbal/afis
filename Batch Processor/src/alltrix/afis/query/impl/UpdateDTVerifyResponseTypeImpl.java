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

import alltrix.afis.query.UpdateDTVerifyResponseType;
import alltrix.afis.query.impl.runtime.AbstractUnmarshallingEventHandlerImpl;
import alltrix.afis.query.impl.runtime.UnmarshallableObject;
import alltrix.afis.query.impl.runtime.UnmarshallingContext;
import alltrix.afis.query.impl.runtime.UnmarshallingEventHandler;
import alltrix.afis.query.impl.runtime.Util;
import alltrix.afis.query.impl.runtime.ValidatableObject;
import alltrix.afis.query.impl.runtime.XMLSerializable;
import alltrix.afis.query.impl.runtime.XMLSerializer;

public class UpdateDTVerifyResponseTypeImpl implements UpdateDTVerifyResponseType, JAXBObject, UnmarshallableObject, XMLSerializable, ValidatableObject
{
    protected String _Status;
    protected String _CIFNo;
    protected String _Reason;
    public static final Class version;
    private static Grammar schemaFragment;
    static /* synthetic */ Class class$0;
    static /* synthetic */ Class class$1;
    
    static {
        Class class$0;
        if ((class$0 = UpdateDTVerifyResponseTypeImpl.class$0) == null) {
            try {
                class$0 = (UpdateDTVerifyResponseTypeImpl.class$0 = Class.forName("alltrix.afis.query.impl.JAXBVersion"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        version = class$0;
    }
    
    private static final Class PRIMARY_INTERFACE_CLASS() {
        Class class$1;
        if ((class$1 = UpdateDTVerifyResponseTypeImpl.class$1) == null) {
            try {
                class$1 = (UpdateDTVerifyResponseTypeImpl.class$1 = Class.forName("alltrix.afis.query.UpdateDTVerifyResponseType"));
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
    
    public String getCIFNo() {
        return this._CIFNo;
    }
    
    public void setCIFNo(final String value) {
        this._CIFNo = value;
    }
    
    public String getReason() {
        return this._Reason;
    }
    
    public void setReason(final String value) {
        this._Reason = value;
    }
    
    public UnmarshallingEventHandler createUnmarshaller(final UnmarshallingContext context) {
        return new Unmarshaller(context);
    }
    
    public void serializeBody(final XMLSerializer context) throws SAXException {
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
        if (this._Reason != null) {
            context.startAttribute("", "Reason");
            try {
                context.text(this._Reason, "Reason");
            }
            catch (Exception e) {
                Util.handlePrintConversionException(this, e, context);
            }
            context.endAttribute();
        }
        context.startAttribute("", "Status");
        try {
            context.text(this._Status, "Status");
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
        if ((class$1 = UpdateDTVerifyResponseTypeImpl.class$1) == null) {
            try {
                class$1 = (UpdateDTVerifyResponseTypeImpl.class$1 = Class.forName("alltrix.afis.query.UpdateDTVerifyResponseType"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        return class$1;
    }
    
    public DocumentDeclaration createRawValidator() {
        if (UpdateDTVerifyResponseTypeImpl.schemaFragment == null) {
            UpdateDTVerifyResponseTypeImpl.schemaFragment = SchemaDeserializer.deserialize("¬\u00ed\u0000\u0005sr\u0000\u001fcom.sun.msv.grammar.SequenceExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000\u001dcom.sun.msv.grammar.BinaryExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\u0004exp1t\u0000 Lcom/sun/msv/grammar/Expression;L\u0000\u0004exp2q\u0000~\u0000\u0002xr\u0000\u001ecom.sun.msv.grammar.Expression\u00f8\u0018\u0082\u00e8N5~O\u0002\u0000\u0002L\u0000\u0013epsilonReducibilityt\u0000\u0013Ljava/lang/Boolean;L\u0000\u000bexpandedExpq\u0000~\u0000\u0002xpppsq\u0000~\u0000\u0000ppsr\u0000 com.sun.msv.grammar.AttributeExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\u0003expq\u0000~\u0000\u0002L\u0000\tnameClasst\u0000\u001fLcom/sun/msv/grammar/NameClass;xq\u0000~\u0000\u0003ppsr\u0000\u001bcom.sun.msv.grammar.DataExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\u0002dtt\u0000\u001fLorg/relaxng/datatype/Datatype;L\u0000\u0006exceptq\u0000~\u0000\u0002L\u0000\u0004namet\u0000\u001dLcom/sun/msv/util/StringPair;xq\u0000~\u0000\u0003ppsr\u0000#com.sun.msv.datatype.xsd.StringType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001Z\u0000\risAlwaysValidxr\u0000*com.sun.msv.datatype.xsd.BuiltinAtomicType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000%com.sun.msv.datatype.xsd.ConcreteType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000'com.sun.msv.datatype.xsd.XSDatatypeImpl\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\fnamespaceUrit\u0000\u0012Ljava/lang/String;L\u0000\btypeNameq\u0000~\u0000\u0012L\u0000\nwhiteSpacet\u0000.Lcom/sun/msv/datatype/xsd/WhiteSpaceProcessor;xpt\u0000 http://www.w3.org/2001/XMLSchemat\u0000\u0006stringsr\u00005com.sun.msv.datatype.xsd.WhiteSpaceProcessor$Preserve\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000,com.sun.msv.datatype.xsd.WhiteSpaceProcessor\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xp\u0001sr\u00000com.sun.msv.grammar.Expression$NullSetExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0003ppsr\u0000\u001bcom.sun.msv.util.StringPair\u00d0t\u001ejB\u008f\u008d \u0002\u0000\u0002L\u0000\tlocalNameq\u0000~\u0000\u0012L\u0000\fnamespaceURIq\u0000~\u0000\u0012xpq\u0000~\u0000\u0016q\u0000~\u0000\u0015sr\u0000#com.sun.msv.grammar.SimpleNameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\tlocalNameq\u0000~\u0000\u0012L\u0000\fnamespaceURIq\u0000~\u0000\u0012xr\u0000\u001dcom.sun.msv.grammar.NameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xpt\u0000\u0005CIFNot\u0000\u0000sr\u0000\u001dcom.sun.msv.grammar.ChoiceExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0001ppsq\u0000~\u0000\u0007sr\u0000\u0011java.lang.Boolean\u00cd r\u0080\u00d5\u009c\u00fa\u00ee\u0002\u0000\u0001Z\u0000\u0005valuexp\u0000pq\u0000~\u0000\rsq\u0000~\u0000\u001et\u0000\u0006Reasonq\u0000~\u0000\"sr\u00000com.sun.msv.grammar.Expression$EpsilonExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0003sq\u0000~\u0000&\u0001psq\u0000~\u0000\u0007ppq\u0000~\u0000\rsq\u0000~\u0000\u001et\u0000\u0006Statusq\u0000~\u0000\"sr\u0000\"com.sun.msv.grammar.ExpressionPool\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\bexpTablet\u0000/Lcom/sun/msv/grammar/ExpressionPool$ClosedHash;xpsr\u0000-com.sun.msv.grammar.ExpressionPool$ClosedHash\u00d7j\u00d0N\u00ef\u00e8\u00ed\u001c\u0003\u0000\u0003I\u0000\u0005countB\u0000\rstreamVersionL\u0000\u0006parentt\u0000$Lcom/sun/msv/grammar/ExpressionPool;xp\u0000\u0000\u0000\u0003\u0001pq\u0000~\u0000\u0005q\u0000~\u0000\u0006q\u0000~\u0000$x");
        }
        return (DocumentDeclaration)new REDocumentDeclaration(UpdateDTVerifyResponseTypeImpl.schemaFragment);
    }
    
    public class Unmarshaller extends AbstractUnmarshallingEventHandlerImpl
    {
        public Unmarshaller(final UnmarshallingContext context) {
            super(context, "----------");
        }
        
//        protected Unmarshaller(final UpdateDTVerifyResponseTypeImpl updateDTVerifyResponseTypeImpl, final UnmarshallingContext context, final int startState) {
//            this(updateDTVerifyResponseTypeImpl, context);
//            this.state = startState;
//        }
        
        public Object owner() {
            return UpdateDTVerifyResponseTypeImpl.this;
        }
        
        public void enterElement(final String ___uri, final String ___local, final String ___qname, final Attributes __atts) throws SAXException {
        Label_0225:
            while (true) {
                switch (this.state) {
                    case 6: {
                        final int attIdx = this.context.getAttribute("", "Status");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 9;
                            this.eatText1(v);
                            continue;
                        }
                        break Label_0225;
                    }
                    case 9: {
                        this.revertToParentFromEnterElement(___uri, ___local, ___qname, __atts);
                        return;
                    }
                    case 3: {
                        final int attIdx = this.context.getAttribute("", "Reason");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 6;
                            this.eatText2(v);
                            continue;
                        }
                        this.state = 6;
                        continue;
                    }
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "CIFNo");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText3(v);
                            continue;
                        }
                        break Label_0225;
                    }
                    default: {
                        break Label_0225;
                    }
                }
            }
            super.enterElement(___uri, ___local, ___qname, __atts);
        }
        
        private void eatText1(final String value) throws SAXException {
            try {
                UpdateDTVerifyResponseTypeImpl.this._Status = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
        
        private void eatText2(final String value) throws SAXException {
            try {
                UpdateDTVerifyResponseTypeImpl.this._Reason = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
        
        private void eatText3(final String value) throws SAXException {
            try {
                UpdateDTVerifyResponseTypeImpl.this._CIFNo = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
        
        public void leaveElement(final String ___uri, final String ___local, final String ___qname) throws SAXException {
        Label_0223:
            while (true) {
                switch (this.state) {
                    case 6: {
                        final int attIdx = this.context.getAttribute("", "Status");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 9;
                            this.eatText1(v);
                            continue;
                        }
                        break Label_0223;
                    }
                    case 9: {
                        this.revertToParentFromLeaveElement(___uri, ___local, ___qname);
                        return;
                    }
                    case 3: {
                        final int attIdx = this.context.getAttribute("", "Reason");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 6;
                            this.eatText2(v);
                            continue;
                        }
                        this.state = 6;
                        continue;
                    }
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "CIFNo");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText3(v);
                            continue;
                        }
                        break Label_0223;
                    }
                    default: {
                        break Label_0223;
                    }
                }
            }
            super.leaveElement(___uri, ___local, ___qname);
        }
        
        public void enterAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
        Label_0135:
            while (true) {
                switch (this.state) {
                    case 6: {
                        if ("Status" == ___local && "" == ___uri) {
                            this.state = 7;
                            return;
                        }
                        break Label_0135;
                    }
                    case 9: {
                        this.revertToParentFromEnterAttribute(___uri, ___local, ___qname);
                        return;
                    }
                    case 3: {
                        if ("Reason" == ___local && "" == ___uri) {
                            this.state = 4;
                            return;
                        }
                        this.state = 6;
                        continue;
                    }
                    case 0: {
                        if ("CIFNo" == ___local && "" == ___uri) {
                            this.state = 1;
                            return;
                        }
                        break Label_0135;
                    }
                    default: {
                        break Label_0135;
                    }
                }
            }
            super.enterAttribute(___uri, ___local, ___qname);
        }
        
        public void leaveAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
        Label_0288:
            while (true) {
                switch (this.state) {
                    case 6: {
                        final int attIdx = this.context.getAttribute("", "Status");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 9;
                            this.eatText1(v);
                            continue;
                        }
                        break Label_0288;
                    }
                    case 8: {
                        if ("Status" == ___local && "" == ___uri) {
                            this.state = 9;
                            return;
                        }
                        break Label_0288;
                    }
                    case 9: {
                        this.revertToParentFromLeaveAttribute(___uri, ___local, ___qname);
                        return;
                    }
                    case 2: {
                        if ("CIFNo" == ___local && "" == ___uri) {
                            this.state = 3;
                            return;
                        }
                        break Label_0288;
                    }
                    case 5: {
                        if ("Reason" == ___local && "" == ___uri) {
                            this.state = 6;
                            return;
                        }
                        break Label_0288;
                    }
                    case 3: {
                        final int attIdx = this.context.getAttribute("", "Reason");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 6;
                            this.eatText2(v);
                            continue;
                        }
                        this.state = 6;
                        continue;
                    }
                    case 0: {
                        final int attIdx = this.context.getAttribute("", "CIFNo");
                        if (attIdx >= 0) {
                            final String v = this.context.eatAttribute(attIdx);
                            this.state = 3;
                            this.eatText3(v);
                            continue;
                        }
                        break Label_0288;
                    }
                    default: {
                        break Label_0288;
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
                            final int attIdx = this.context.getAttribute("", "Status");
                            if (attIdx >= 0) {
                                final String v = this.context.eatAttribute(attIdx);
                                this.state = 9;
                                this.eatText1(v);
                                continue;
                            }
                            break;
                        }
                        case 9: {
                            this.revertToParentFromText(value);
                            return;
                        }
                        case 1: {
                            this.state = 2;
                            this.eatText3(value);
                            return;
                        }
                        case 3: {
                            final int attIdx = this.context.getAttribute("", "Reason");
                            if (attIdx >= 0) {
                                final String v = this.context.eatAttribute(attIdx);
                                this.state = 6;
                                this.eatText2(v);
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
                        case 0: {
                            final int attIdx = this.context.getAttribute("", "CIFNo");
                            if (attIdx >= 0) {
                                final String v = this.context.eatAttribute(attIdx);
                                this.state = 3;
                                this.eatText3(v);
                                continue;
                            }
                            break;
                        }
                        case 4: {
                            this.state = 5;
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
    }
}
