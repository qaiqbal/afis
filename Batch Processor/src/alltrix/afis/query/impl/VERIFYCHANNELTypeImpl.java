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

import alltrix.afis.query.VERIFYCHANNELType;
import alltrix.afis.query.impl.runtime.AbstractUnmarshallingEventHandlerImpl;
import alltrix.afis.query.impl.runtime.UnmarshallableObject;
import alltrix.afis.query.impl.runtime.UnmarshallingContext;
import alltrix.afis.query.impl.runtime.UnmarshallingEventHandler;
import alltrix.afis.query.impl.runtime.Util;
import alltrix.afis.query.impl.runtime.ValidatableObject;
import alltrix.afis.query.impl.runtime.XMLSerializable;
import alltrix.afis.query.impl.runtime.XMLSerializer;

public class VERIFYCHANNELTypeImpl implements VERIFYCHANNELType, JAXBObject, UnmarshallableObject, XMLSerializable, ValidatableObject
{
    protected String _Value;
    public static final Class version;
    private static Grammar schemaFragment;
    static /* synthetic */ Class class$0;
    static /* synthetic */ Class class$1;
    
    static {
        Class class$0;
        if ((class$0 = VERIFYCHANNELTypeImpl.class$0) == null) {
            try {
                class$0 = (VERIFYCHANNELTypeImpl.class$0 = Class.forName("alltrix.afis.query.impl.JAXBVersion"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        version = class$0;
    }
    
    private static final Class PRIMARY_INTERFACE_CLASS() {
        Class class$1;
        if ((class$1 = VERIFYCHANNELTypeImpl.class$1) == null) {
            try {
                class$1 = (VERIFYCHANNELTypeImpl.class$1 = Class.forName("alltrix.afis.query.VERIFYCHANNELType"));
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
    }
    
    public void serializeURIs(final XMLSerializer context) throws SAXException {
    }
    
    public Class getPrimaryInterface() {
        Class class$1;
        if ((class$1 = VERIFYCHANNELTypeImpl.class$1) == null) {
            try {
                class$1 = (VERIFYCHANNELTypeImpl.class$1 = Class.forName("alltrix.afis.query.VERIFYCHANNELType"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        return class$1;
    }
    
    public DocumentDeclaration createRawValidator() {
        if (VERIFYCHANNELTypeImpl.schemaFragment == null) {
            VERIFYCHANNELTypeImpl.schemaFragment = SchemaDeserializer.deserialize("¬\u00ed\u0000\u0005sr\u0000\u001bcom.sun.msv.grammar.DataExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\u0002dtt\u0000\u001fLorg/relaxng/datatype/Datatype;L\u0000\u0006exceptt\u0000 Lcom/sun/msv/grammar/Expression;L\u0000\u0004namet\u0000\u001dLcom/sun/msv/util/StringPair;xr\u0000\u001ecom.sun.msv.grammar.Expression\u00f8\u0018\u0082\u00e8N5~O\u0002\u0000\u0002L\u0000\u0013epsilonReducibilityt\u0000\u0013Ljava/lang/Boolean;L\u0000\u000bexpandedExpq\u0000~\u0000\u0002xpppsr\u0000#com.sun.msv.datatype.xsd.StringType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001Z\u0000\risAlwaysValidxr\u0000*com.sun.msv.datatype.xsd.BuiltinAtomicType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000%com.sun.msv.datatype.xsd.ConcreteType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000'com.sun.msv.datatype.xsd.XSDatatypeImpl\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\fnamespaceUrit\u0000\u0012Ljava/lang/String;L\u0000\btypeNameq\u0000~\u0000\u000bL\u0000\nwhiteSpacet\u0000.Lcom/sun/msv/datatype/xsd/WhiteSpaceProcessor;xpt\u0000 http://www.w3.org/2001/XMLSchemat\u0000\u0006stringsr\u00005com.sun.msv.datatype.xsd.WhiteSpaceProcessor$Preserve\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000,com.sun.msv.datatype.xsd.WhiteSpaceProcessor\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xp\u0001sr\u00000com.sun.msv.grammar.Expression$NullSetExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0004ppsr\u0000\u001bcom.sun.msv.util.StringPair\u00d0t\u001ejB\u008f\u008d \u0002\u0000\u0002L\u0000\tlocalNameq\u0000~\u0000\u000bL\u0000\fnamespaceURIq\u0000~\u0000\u000bxpq\u0000~\u0000\u000fq\u0000~\u0000\u000esr\u0000\"com.sun.msv.grammar.ExpressionPool\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\bexpTablet\u0000/Lcom/sun/msv/grammar/ExpressionPool$ClosedHash;xpsr\u0000-com.sun.msv.grammar.ExpressionPool$ClosedHash\u00d7j\u00d0N\u00ef\u00e8\u00ed\u001c\u0003\u0000\u0003I\u0000\u0005countB\u0000\rstreamVersionL\u0000\u0006parentt\u0000$Lcom/sun/msv/grammar/ExpressionPool;xp\u0000\u0000\u0000\u0000\u0001px");
        }
        return (DocumentDeclaration)new REDocumentDeclaration(VERIFYCHANNELTypeImpl.schemaFragment);
    }
    
    public class Unmarshaller extends AbstractUnmarshallingEventHandlerImpl
    {
        public Unmarshaller(final UnmarshallingContext context) {
            super(context, "--");
        }
        
//        protected Unmarshaller(final VERIFYCHANNELTypeImpl verifychannelTypeImpl, final UnmarshallingContext context, final int startState) {
//            this(verifychannelTypeImpl, context);
//            this.state = startState;
//        }
        
        public Object owner() {
            return VERIFYCHANNELTypeImpl.this;
        }
        
        public void enterElement(final String ___uri, final String ___local, final String ___qname, final Attributes __atts) throws SAXException {
            switch (this.state) {
                case 1: {
                    this.revertToParentFromEnterElement(___uri, ___local, ___qname, __atts);
                }
                default: {
                    super.enterElement(___uri, ___local, ___qname, __atts);
                }
            }
        }
        
        public void leaveElement(final String ___uri, final String ___local, final String ___qname) throws SAXException {
            switch (this.state) {
                case 1: {
                    this.revertToParentFromLeaveElement(___uri, ___local, ___qname);
                }
                default: {
                    super.leaveElement(___uri, ___local, ___qname);
                }
            }
        }
        
        public void enterAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
            switch (this.state) {
                case 1: {
                    this.revertToParentFromEnterAttribute(___uri, ___local, ___qname);
                }
                default: {
                    super.enterAttribute(___uri, ___local, ___qname);
                }
            }
        }
        
        public void leaveAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
            switch (this.state) {
                case 1: {
                    this.revertToParentFromLeaveAttribute(___uri, ___local, ___qname);
                }
                default: {
                    super.leaveAttribute(___uri, ___local, ___qname);
                }
            }
        }
        
        public void handleText(final String value) throws SAXException {
            try {
                switch (this.state) {
                    case 1: {
                        this.revertToParentFromText(value);
                    }
                    case 0: {
                        this.state = 1;
                        this.eatText1(value);
                    }
                }
            }
            catch (RuntimeException e) {
                this.handleUnexpectedTextException(value, e);
            }
        }
        
        private void eatText1(final String value) throws SAXException {
            try {
                VERIFYCHANNELTypeImpl.this._Value = value;
            }
            catch (Exception e) {
                this.handleParseConversionException(e);
            }
        }
    }
}
