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
import com.sun.xml.bind.RIElement;
import com.sun.xml.bind.validator.SchemaDeserializer;

import alltrix.afis.query.VERIFYCHANNEL;
import alltrix.afis.query.impl.runtime.AbstractUnmarshallingEventHandlerImpl;
import alltrix.afis.query.impl.runtime.UnmarshallableObject;
import alltrix.afis.query.impl.runtime.UnmarshallingContext;
import alltrix.afis.query.impl.runtime.UnmarshallingEventHandler;
import alltrix.afis.query.impl.runtime.ValidatableObject;
import alltrix.afis.query.impl.runtime.XMLSerializable;
import alltrix.afis.query.impl.runtime.XMLSerializer;

public class VERIFYCHANNELImpl extends VERIFYCHANNELTypeImpl implements VERIFYCHANNEL, RIElement, JAXBObject, UnmarshallableObject, XMLSerializable, ValidatableObject
{
    public static final Class version;
    private static Grammar schemaFragment;
    static /* synthetic */ Class class$0;
    static /* synthetic */ Class class$1;
    
    static {
        Class class$0;
        if ((class$0 = VERIFYCHANNELImpl.class$0) == null) {
            try {
                class$0 = (VERIFYCHANNELImpl.class$0 = Class.forName("alltrix.afis.query.impl.JAXBVersion"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        version = class$0;
    }
    
    private static final Class PRIMARY_INTERFACE_CLASS() {
        Class class$1;
        if ((class$1 = VERIFYCHANNELImpl.class$1) == null) {
            try {
                class$1 = (VERIFYCHANNELImpl.class$1 = Class.forName("alltrix.afis.query.VERIFYCHANNEL"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        return class$1;
    }
    
    public String ____jaxb_ri____getNamespaceURI() {
        return "";
    }
    
    public String ____jaxb_ri____getLocalName() {
        return "VERIFY_CHANNEL";
    }
    
    public UnmarshallingEventHandler createUnmarshaller(final UnmarshallingContext context) {
        return new Unmarshaller(context);
    }
    
    public void serializeBody(final XMLSerializer context) throws SAXException {
        context.startElement("", "VERIFY_CHANNEL");
        super.serializeURIs(context);
        context.endNamespaceDecls();
        super.serializeAttributes(context);
        context.endAttributes();
        super.serializeBody(context);
        context.endElement();
    }
    
    public void serializeAttributes(final XMLSerializer context) throws SAXException {
    }
    
    public void serializeURIs(final XMLSerializer context) throws SAXException {
    }
    
    public Class getPrimaryInterface() {
        Class class$1;
        if ((class$1 = VERIFYCHANNELImpl.class$1) == null) {
            try {
                class$1 = (VERIFYCHANNELImpl.class$1 = Class.forName("alltrix.afis.query.VERIFYCHANNEL"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        return class$1;
    }
    
    public DocumentDeclaration createRawValidator() {
        if (VERIFYCHANNELImpl.schemaFragment == null) {
            VERIFYCHANNELImpl.schemaFragment = SchemaDeserializer.deserialize("¬\u00ed\u0000\u0005sr\u0000'com.sun.msv.grammar.trex.ElementPattern\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\tnameClasst\u0000\u001fLcom/sun/msv/grammar/NameClass;xr\u0000\u001ecom.sun.msv.grammar.ElementExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002Z\u0000\u001aignoreUndeclaredAttributesL\u0000\fcontentModelt\u0000 Lcom/sun/msv/grammar/Expression;xr\u0000\u001ecom.sun.msv.grammar.Expression\u00f8\u0018\u0082\u00e8N5~O\u0002\u0000\u0002L\u0000\u0013epsilonReducibilityt\u0000\u0013Ljava/lang/Boolean;L\u0000\u000bexpandedExpq\u0000~\u0000\u0003xppp\u0000sr\u0000\u001fcom.sun.msv.grammar.SequenceExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000\u001dcom.sun.msv.grammar.BinaryExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\u0004exp1q\u0000~\u0000\u0003L\u0000\u0004exp2q\u0000~\u0000\u0003xq\u0000~\u0000\u0004ppsr\u0000\u001bcom.sun.msv.grammar.DataExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\u0002dtt\u0000\u001fLorg/relaxng/datatype/Datatype;L\u0000\u0006exceptq\u0000~\u0000\u0003L\u0000\u0004namet\u0000\u001dLcom/sun/msv/util/StringPair;xq\u0000~\u0000\u0004ppsr\u0000#com.sun.msv.datatype.xsd.StringType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001Z\u0000\risAlwaysValidxr\u0000*com.sun.msv.datatype.xsd.BuiltinAtomicType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000%com.sun.msv.datatype.xsd.ConcreteType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000'com.sun.msv.datatype.xsd.XSDatatypeImpl\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\fnamespaceUrit\u0000\u0012Ljava/lang/String;L\u0000\btypeNameq\u0000~\u0000\u0012L\u0000\nwhiteSpacet\u0000.Lcom/sun/msv/datatype/xsd/WhiteSpaceProcessor;xpt\u0000 http://www.w3.org/2001/XMLSchemat\u0000\u0006stringsr\u00005com.sun.msv.datatype.xsd.WhiteSpaceProcessor$Preserve\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000,com.sun.msv.datatype.xsd.WhiteSpaceProcessor\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xp\u0001sr\u00000com.sun.msv.grammar.Expression$NullSetExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0004ppsr\u0000\u001bcom.sun.msv.util.StringPair\u00d0t\u001ejB\u008f\u008d \u0002\u0000\u0002L\u0000\tlocalNameq\u0000~\u0000\u0012L\u0000\fnamespaceURIq\u0000~\u0000\u0012xpq\u0000~\u0000\u0016q\u0000~\u0000\u0015sr\u0000\u001dcom.sun.msv.grammar.ChoiceExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\bppsr\u0000 com.sun.msv.grammar.AttributeExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\u0003expq\u0000~\u0000\u0003L\u0000\tnameClassq\u0000~\u0000\u0001xq\u0000~\u0000\u0004sr\u0000\u0011java.lang.Boolean\u00cd r\u0080\u00d5\u009c\u00fa\u00ee\u0002\u0000\u0001Z\u0000\u0005valuexp\u0000psq\u0000~\u0000\nppsr\u0000\"com.sun.msv.datatype.xsd.QnameType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u000fq\u0000~\u0000\u0015t\u0000\u0005QNamesr\u00005com.sun.msv.datatype.xsd.WhiteSpaceProcessor$Collapse\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0018q\u0000~\u0000\u001bsq\u0000~\u0000\u001cq\u0000~\u0000'q\u0000~\u0000\u0015sr\u0000#com.sun.msv.grammar.SimpleNameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\tlocalNameq\u0000~\u0000\u0012L\u0000\fnamespaceURIq\u0000~\u0000\u0012xr\u0000\u001dcom.sun.msv.grammar.NameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xpt\u0000\u0004typet\u0000)http://www.w3.org/2001/XMLSchema-instancesr\u00000com.sun.msv.grammar.Expression$EpsilonExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0004sq\u0000~\u0000\"\u0001psq\u0000~\u0000+t\u0000\u000eVERIFY_CHANNELt\u0000\u0000sr\u0000\"com.sun.msv.grammar.ExpressionPool\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\bexpTablet\u0000/Lcom/sun/msv/grammar/ExpressionPool$ClosedHash;xpsr\u0000-com.sun.msv.grammar.ExpressionPool$ClosedHash\u00d7j\u00d0N\u00ef\u00e8\u00ed\u001c\u0003\u0000\u0003I\u0000\u0005countB\u0000\rstreamVersionL\u0000\u0006parentt\u0000$Lcom/sun/msv/grammar/ExpressionPool;xp\u0000\u0000\u0000\u0002\u0001pq\u0000~\u0000\u001fq\u0000~\u0000\tx");
        }
        return (DocumentDeclaration)new REDocumentDeclaration(VERIFYCHANNELImpl.schemaFragment);
    }
    
    public class Unmarshaller extends AbstractUnmarshallingEventHandlerImpl
    {
        public Unmarshaller(final UnmarshallingContext context) {
            super(context, "----");
        }
        
//        protected Unmarshaller(final VERIFYCHANNELImpl verifychannelImpl, final UnmarshallingContext context, final int startState) {
//            this(verifychannelImpl, context);
//            this.state = startState;
//        }
        
        public Object owner() {
            return VERIFYCHANNELImpl.this;
        }
        
        public void enterElement(final String ___uri, final String ___local, final String ___qname, final Attributes __atts) throws SAXException {
            switch (this.state) {
                case 3: {
                    this.revertToParentFromEnterElement(___uri, ___local, ___qname, __atts);
                    return;
                }
                case 0: {
                    if ("VERIFY_CHANNEL" == ___local && "" == ___uri) {
                        this.context.pushAttributes(__atts, true);
                        this.state = 1;
                        return;
                    }
                    break;
                }
            }
            super.enterElement(___uri, ___local, ___qname, __atts);
        }
        
        public void leaveElement(final String ___uri, final String ___local, final String ___qname) throws SAXException {
            switch (this.state) {
                case 2: {
                    if ("VERIFY_CHANNEL" == ___local && "" == ___uri) {
                        this.context.popAttributes();
                        this.state = 3;
                        return;
                    }
                    break;
                }
                case 3: {
                    this.revertToParentFromLeaveElement(___uri, ___local, ___qname);
                    return;
                }
            }
            super.leaveElement(___uri, ___local, ___qname);
        }
        
        public void enterAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
            switch (this.state) {
                case 3: {
                    this.revertToParentFromEnterAttribute(___uri, ___local, ___qname);
                }
                default: {
                    super.enterAttribute(___uri, ___local, ___qname);
                }
            }
        }
        
        public void leaveAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
            switch (this.state) {
                case 3: {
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
                    case 3: {
                        this.revertToParentFromText(value);
                    }
                    case 1: {
                        final VERIFYCHANNELImpl this$0 = VERIFYCHANNELImpl.this;
                        this$0.getClass();
                        this.spawnHandlerFromText(this$0.new Unmarshaller(this.context), 2, value);
                    }
                }
            }
            catch (RuntimeException e) {
                this.handleUnexpectedTextException(value, e);
            }
        }
    }
}
