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

import alltrix.afis.query.SecondFinger;
import alltrix.afis.query.impl.runtime.AbstractUnmarshallingEventHandlerImpl;
import alltrix.afis.query.impl.runtime.UnmarshallableObject;
import alltrix.afis.query.impl.runtime.UnmarshallingContext;
import alltrix.afis.query.impl.runtime.UnmarshallingEventHandler;
import alltrix.afis.query.impl.runtime.ValidatableObject;
import alltrix.afis.query.impl.runtime.XMLSerializable;
import alltrix.afis.query.impl.runtime.XMLSerializer;

public class SecondFingerImpl extends SecondFingerTypeImpl implements SecondFinger, RIElement, JAXBObject, UnmarshallableObject, XMLSerializable, ValidatableObject
{
    public static final Class version;
    private static Grammar schemaFragment;
    static /* synthetic */ Class class$0;
    static /* synthetic */ Class class$1;
    
    static {
        Class class$0;
        if ((class$0 = SecondFingerImpl.class$0) == null) {
            try {
                class$0 = (SecondFingerImpl.class$0 = Class.forName("alltrix.afis.query.impl.JAXBVersion"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        version = class$0;
    }
    
    private static final Class PRIMARY_INTERFACE_CLASS() {
        Class class$1;
        if ((class$1 = SecondFingerImpl.class$1) == null) {
            try {
                class$1 = (SecondFingerImpl.class$1 = Class.forName("alltrix.afis.query.SecondFinger"));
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
        return "SecondFinger";
    }
    
    public UnmarshallingEventHandler createUnmarshaller(final UnmarshallingContext context) {
        return new Unmarshaller(context);
    }
    
    public void serializeBody(final XMLSerializer context) throws SAXException {
        context.startElement("", "SecondFinger");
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
        if ((class$1 = SecondFingerImpl.class$1) == null) {
            try {
                class$1 = (SecondFingerImpl.class$1 = Class.forName("alltrix.afis.query.SecondFinger"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        return class$1;
    }
    
    public DocumentDeclaration createRawValidator() {
        if (SecondFingerImpl.schemaFragment == null) {
            SecondFingerImpl.schemaFragment = SchemaDeserializer.deserialize("¬\u00ed\u0000\u0005sr\u0000'com.sun.msv.grammar.trex.ElementPattern\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\tnameClasst\u0000\u001fLcom/sun/msv/grammar/NameClass;xr\u0000\u001ecom.sun.msv.grammar.ElementExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002Z\u0000\u001aignoreUndeclaredAttributesL\u0000\fcontentModelt\u0000 Lcom/sun/msv/grammar/Expression;xr\u0000\u001ecom.sun.msv.grammar.Expression\u00f8\u0018\u0082\u00e8N5~O\u0002\u0000\u0002L\u0000\u0013epsilonReducibilityt\u0000\u0013Ljava/lang/Boolean;L\u0000\u000bexpandedExpq\u0000~\u0000\u0003xppp\u0000sr\u0000\u001fcom.sun.msv.grammar.SequenceExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000\u001dcom.sun.msv.grammar.BinaryExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\u0004exp1q\u0000~\u0000\u0003L\u0000\u0004exp2q\u0000~\u0000\u0003xq\u0000~\u0000\u0004ppsq\u0000~\u0000\u0007ppsq\u0000~\u0000\u0007ppsr\u0000\u001bcom.sun.msv.grammar.DataExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\u0002dtt\u0000\u001fLorg/relaxng/datatype/Datatype;L\u0000\u0006exceptq\u0000~\u0000\u0003L\u0000\u0004namet\u0000\u001dLcom/sun/msv/util/StringPair;xq\u0000~\u0000\u0004ppsr\u0000#com.sun.msv.datatype.xsd.StringType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001Z\u0000\risAlwaysValidxr\u0000*com.sun.msv.datatype.xsd.BuiltinAtomicType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000%com.sun.msv.datatype.xsd.ConcreteType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000'com.sun.msv.datatype.xsd.XSDatatypeImpl\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0003L\u0000\fnamespaceUrit\u0000\u0012Ljava/lang/String;L\u0000\btypeNameq\u0000~\u0000\u0014L\u0000\nwhiteSpacet\u0000.Lcom/sun/msv/datatype/xsd/WhiteSpaceProcessor;xpt\u0000 http://www.w3.org/2001/XMLSchemat\u0000\u0006stringsr\u00005com.sun.msv.datatype.xsd.WhiteSpaceProcessor$Preserve\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xr\u0000,com.sun.msv.datatype.xsd.WhiteSpaceProcessor\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xp\u0001sr\u00000com.sun.msv.grammar.Expression$NullSetExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0004ppsr\u0000\u001bcom.sun.msv.util.StringPair\u00d0t\u001ejB\u008f\u008d \u0002\u0000\u0002L\u0000\tlocalNameq\u0000~\u0000\u0014L\u0000\fnamespaceURIq\u0000~\u0000\u0014xpq\u0000~\u0000\u0018q\u0000~\u0000\u0017sr\u0000 com.sun.msv.grammar.AttributeExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\u0003expq\u0000~\u0000\u0003L\u0000\tnameClassq\u0000~\u0000\u0001xq\u0000~\u0000\u0004ppq\u0000~\u0000\u000fsr\u0000#com.sun.msv.grammar.SimpleNameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0002L\u0000\tlocalNameq\u0000~\u0000\u0014L\u0000\fnamespaceURIq\u0000~\u0000\u0014xr\u0000\u001dcom.sun.msv.grammar.NameClass\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xpt\u0000\tIndicatort\u0000\u0000sq\u0000~\u0000 ppq\u0000~\u0000\u000fsq\u0000~\u0000\"t\u0000\bencodingq\u0000~\u0000&sr\u0000\u001dcom.sun.msv.grammar.ChoiceExp\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\bppsq\u0000~\u0000 sr\u0000\u0011java.lang.Boolean\u00cd r\u0080\u00d5\u009c\u00fa\u00ee\u0002\u0000\u0001Z\u0000\u0005valuexp\u0000psq\u0000~\u0000\fppsr\u0000\"com.sun.msv.datatype.xsd.QnameType\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0011q\u0000~\u0000\u0017t\u0000\u0005QNamesr\u00005com.sun.msv.datatype.xsd.WhiteSpaceProcessor$Collapse\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u001aq\u0000~\u0000\u001dsq\u0000~\u0000\u001eq\u0000~\u00002q\u0000~\u0000\u0017sq\u0000~\u0000\"t\u0000\u0004typet\u0000)http://www.w3.org/2001/XMLSchema-instancesr\u00000com.sun.msv.grammar.Expression$EpsilonExpression\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000xq\u0000~\u0000\u0004sq\u0000~\u0000-\u0001psq\u0000~\u0000\"t\u0000\fSecondFingerq\u0000~\u0000&sr\u0000\"com.sun.msv.grammar.ExpressionPool\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0001L\u0000\bexpTablet\u0000/Lcom/sun/msv/grammar/ExpressionPool$ClosedHash;xpsr\u0000-com.sun.msv.grammar.ExpressionPool$ClosedHash\u00d7j\u00d0N\u00ef\u00e8\u00ed\u001c\u0003\u0000\u0003I\u0000\u0005countB\u0000\rstreamVersionL\u0000\u0006parentt\u0000$Lcom/sun/msv/grammar/ExpressionPool;xp\u0000\u0000\u0000\u0004\u0001pq\u0000~\u0000+q\u0000~\u0000\tq\u0000~\u0000\nq\u0000~\u0000\u000bx");
        }
        return (DocumentDeclaration)new REDocumentDeclaration(SecondFingerImpl.schemaFragment);
    }
    
    public class Unmarshaller extends AbstractUnmarshallingEventHandlerImpl
    {
        public Unmarshaller(final UnmarshallingContext context) {
            super(context, "----");
        }
        
//        protected Unmarshaller(final SecondFingerImpl secondFingerImpl, final UnmarshallingContext context, final int startState) {
//            this(secondFingerImpl, context);
//            this.state = startState;
//        }
        
        public Object owner() {
            return SecondFingerImpl.this;
        }
        
        public void enterElement(final String ___uri, final String ___local, final String ___qname, final Attributes __atts) throws SAXException {
            switch (this.state) {
                case 1: {
                    final int attIdx = this.context.getAttribute("", "Indicator");
                    if (attIdx >= 0) {
                        this.context.consumeAttribute(attIdx);
                        this.context.getCurrentHandler().enterElement(___uri, ___local, ___qname, __atts);
                        return;
                    }
                    break;
                }
                case 0: {
                    if ("SecondFinger" == ___local && "" == ___uri) {
                        this.context.pushAttributes(__atts, true);
                        this.state = 1;
                        return;
                    }
                    break;
                }
                case 3: {
                    this.revertToParentFromEnterElement(___uri, ___local, ___qname, __atts);
                    return;
                }
            }
            super.enterElement(___uri, ___local, ___qname, __atts);
        }
        
        public void leaveElement(final String ___uri, final String ___local, final String ___qname) throws SAXException {
            switch (this.state) {
                case 1: {
                    final int attIdx = this.context.getAttribute("", "Indicator");
                    if (attIdx >= 0) {
                        this.context.consumeAttribute(attIdx);
                        this.context.getCurrentHandler().leaveElement(___uri, ___local, ___qname);
                        return;
                    }
                    break;
                }
                case 3: {
                    this.revertToParentFromLeaveElement(___uri, ___local, ___qname);
                    return;
                }
                case 2: {
                    if ("SecondFinger" == ___local && "" == ___uri) {
                        this.context.popAttributes();
                        this.state = 3;
                        return;
                    }
                    break;
                }
            }
            super.leaveElement(___uri, ___local, ___qname);
        }
        
        public void enterAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
            switch (this.state) {
                case 1: {
                    if ("Indicator" == ___local && "" == ___uri) {
                        this.spawnHandlerFromEnterAttribute(new SecondFingerTypeImpl.Unmarshaller(this.context), 2, ___uri, ___local, ___qname);
                        return;
                    }
                    break;
                }
                case 3: {
                    this.revertToParentFromEnterAttribute(___uri, ___local, ___qname);
                    return;
                }
            }
            super.enterAttribute(___uri, ___local, ___qname);
        }
        
        public void leaveAttribute(final String ___uri, final String ___local, final String ___qname) throws SAXException {
            switch (this.state) {
                case 1: {
                    final int attIdx = this.context.getAttribute("", "Indicator");
                    if (attIdx >= 0) {
                        this.context.consumeAttribute(attIdx);
                        this.context.getCurrentHandler().leaveAttribute(___uri, ___local, ___qname);
                        return;
                    }
                    break;
                }
                case 3: {
                    this.revertToParentFromLeaveAttribute(___uri, ___local, ___qname);
                    return;
                }
            }
            super.leaveAttribute(___uri, ___local, ___qname);
        }
        
        public void handleText(final String value) throws SAXException {
            try {
                switch (this.state) {
                    case 1: {
                        final int attIdx = this.context.getAttribute("", "Indicator");
                        if (attIdx >= 0) {
                            this.context.consumeAttribute(attIdx);
                            this.context.getCurrentHandler().text(value);
                            return;
                        }
                        break;
                    }
                    case 3: {
                        this.revertToParentFromText(value);
                    }
                }
            }
            catch (RuntimeException e) {
                this.handleUnexpectedTextException(value, e);
            }
        }
    }
}
