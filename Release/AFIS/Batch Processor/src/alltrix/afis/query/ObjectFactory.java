// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.query;

import java.util.HashMap;

import javax.xml.bind.JAXBException;
import javax.xml.bind.PropertyException;
import javax.xml.namespace.QName;

import alltrix.afis.query.impl.AFISQueryImpl;
import alltrix.afis.query.impl.AFISQueryTypeImpl;
import alltrix.afis.query.impl.DTVERIFYImpl;
import alltrix.afis.query.impl.DTVERIFYTypeImpl;
import alltrix.afis.query.impl.FirstFingerImpl;
import alltrix.afis.query.impl.FirstFingerTypeImpl;
import alltrix.afis.query.impl.LftMinutiaeImpl;
import alltrix.afis.query.impl.LftMinutiaeTypeImpl;
import alltrix.afis.query.impl.RegistrationImpl;
import alltrix.afis.query.impl.RegistrationTypeImpl;
import alltrix.afis.query.impl.RequestImpl;
import alltrix.afis.query.impl.RequestTypeImpl;
import alltrix.afis.query.impl.ResponseImpl;
import alltrix.afis.query.impl.ResponseTypeImpl;
import alltrix.afis.query.impl.RgtMinutiaeImpl;
import alltrix.afis.query.impl.RgtMinutiaeTypeImpl;
import alltrix.afis.query.impl.SecondFingerImpl;
import alltrix.afis.query.impl.SecondFingerTypeImpl;
import alltrix.afis.query.impl.UpdateDTVerifyImpl;
import alltrix.afis.query.impl.UpdateDTVerifyResponseImpl;
import alltrix.afis.query.impl.UpdateDTVerifyResponseTypeImpl;
import alltrix.afis.query.impl.UpdateDTVerifyTypeImpl;
import alltrix.afis.query.impl.VERIFYCHANNELImpl;
import alltrix.afis.query.impl.VERIFYCHANNELTypeImpl;
import alltrix.afis.query.impl.runtime.DefaultJAXBContextImpl;
import alltrix.afis.query.impl.runtime.GrammarInfo;
import alltrix.afis.query.impl.runtime.GrammarInfoImpl;

public class ObjectFactory extends DefaultJAXBContextImpl
{
    private static HashMap defaultImplementations;
    private static HashMap rootTagMap;
    public static final GrammarInfo grammarInfo;
    public static final Class version;
    static /* synthetic */ Class class$0;
    static /* synthetic */ Class class$1;
    static /* synthetic */ Class class$2;
    static /* synthetic */ Class class$3;
    static /* synthetic */ Class class$4;
    static /* synthetic */ Class class$5;
    static /* synthetic */ Class class$6;
    static /* synthetic */ Class class$7;
    static /* synthetic */ Class class$8;
    static /* synthetic */ Class class$9;
    static /* synthetic */ Class class$10;
    static /* synthetic */ Class class$11;
    static /* synthetic */ Class class$12;
    static /* synthetic */ Class class$13;
    static /* synthetic */ Class class$14;
    static /* synthetic */ Class class$15;
    static /* synthetic */ Class class$16;
    static /* synthetic */ Class class$17;
    static /* synthetic */ Class class$18;
    static /* synthetic */ Class class$19;
    static /* synthetic */ Class class$20;
    static /* synthetic */ Class class$21;
    static /* synthetic */ Class class$22;
    static /* synthetic */ Class class$23;
    static /* synthetic */ Class class$24;
    static /* synthetic */ Class class$25;
    
    static {
        ObjectFactory.defaultImplementations = new HashMap(33, 0.75f);
        ObjectFactory.rootTagMap = new HashMap();
        final HashMap rootTagMap = ObjectFactory.rootTagMap;
        final HashMap defaultImplementations = ObjectFactory.defaultImplementations;
        Class class$0;
        if ((class$0 = ObjectFactory.class$0) == null) {
            try {
                class$0 = (ObjectFactory.class$0 = Class.forName("alltrix.afis.query.ObjectFactory"));
            }
            catch (ClassNotFoundException ex) {
                throw new NoClassDefFoundError(ex.getMessage());
            }
        }
        grammarInfo = new GrammarInfoImpl(rootTagMap, defaultImplementations, class$0);
        Class class$2;
        if ((class$2 = ObjectFactory.class$1) == null) {
            try {
                class$2 = (ObjectFactory.class$1 = Class.forName("alltrix.afis.query.impl.JAXBVersion"));
            }
            catch (ClassNotFoundException ex2) {
                throw new NoClassDefFoundError(ex2.getMessage());
            }
        }
        version = class$2;
        final HashMap defaultImplementations2 = ObjectFactory.defaultImplementations;
        Class class$3;
        if ((class$3 = ObjectFactory.class$2) == null) {
            try {
                class$3 = (ObjectFactory.class$2 = Class.forName("alltrix.afis.query.RegistrationType"));
            }
            catch (ClassNotFoundException ex3) {
                throw new NoClassDefFoundError(ex3.getMessage());
            }
        }
        defaultImplementations2.put(class$3, "alltrix.afis.query.impl.RegistrationTypeImpl");
        final HashMap defaultImplementations3 = ObjectFactory.defaultImplementations;
        Class class$4;
        if ((class$4 = ObjectFactory.class$3) == null) {
            try {
                class$4 = (ObjectFactory.class$3 = Class.forName("alltrix.afis.query.VERIFYCHANNEL"));
            }
            catch (ClassNotFoundException ex4) {
                throw new NoClassDefFoundError(ex4.getMessage());
            }
        }
        defaultImplementations3.put(class$4, "alltrix.afis.query.impl.VERIFYCHANNELImpl");
        final HashMap defaultImplementations4 = ObjectFactory.defaultImplementations;
        Class class$5;
        if ((class$5 = ObjectFactory.class$4) == null) {
            try {
                class$5 = (ObjectFactory.class$4 = Class.forName("alltrix.afis.query.UpdateDTVerifyResponse"));
            }
            catch (ClassNotFoundException ex5) {
                throw new NoClassDefFoundError(ex5.getMessage());
            }
        }
        defaultImplementations4.put(class$5, "alltrix.afis.query.impl.UpdateDTVerifyResponseImpl");
        final HashMap defaultImplementations5 = ObjectFactory.defaultImplementations;
        Class class$6;
        if ((class$6 = ObjectFactory.class$5) == null) {
            try {
                class$6 = (ObjectFactory.class$5 = Class.forName("alltrix.afis.query.SecondFingerType"));
            }
            catch (ClassNotFoundException ex6) {
                throw new NoClassDefFoundError(ex6.getMessage());
            }
        }
        defaultImplementations5.put(class$6, "alltrix.afis.query.impl.SecondFingerTypeImpl");
        final HashMap defaultImplementations6 = ObjectFactory.defaultImplementations;
        Class class$7;
        if ((class$7 = ObjectFactory.class$6) == null) {
            try {
                class$7 = (ObjectFactory.class$6 = Class.forName("alltrix.afis.query.Response"));
            }
            catch (ClassNotFoundException ex7) {
                throw new NoClassDefFoundError(ex7.getMessage());
            }
        }
        defaultImplementations6.put(class$7, "alltrix.afis.query.impl.ResponseImpl");
        final HashMap defaultImplementations7 = ObjectFactory.defaultImplementations;
        Class class$8;
        if ((class$8 = ObjectFactory.class$7) == null) {
            try {
                class$8 = (ObjectFactory.class$7 = Class.forName("alltrix.afis.query.RgtMinutiaeType"));
            }
            catch (ClassNotFoundException ex8) {
                throw new NoClassDefFoundError(ex8.getMessage());
            }
        }
        defaultImplementations7.put(class$8, "alltrix.afis.query.impl.RgtMinutiaeTypeImpl");
        final HashMap defaultImplementations8 = ObjectFactory.defaultImplementations;
        Class class$9;
        if ((class$9 = ObjectFactory.class$8) == null) {
            try {
                class$9 = (ObjectFactory.class$8 = Class.forName("alltrix.afis.query.DTVERIFYType"));
            }
            catch (ClassNotFoundException ex9) {
                throw new NoClassDefFoundError(ex9.getMessage());
            }
        }
        defaultImplementations8.put(class$9, "alltrix.afis.query.impl.DTVERIFYTypeImpl");
        final HashMap defaultImplementations9 = ObjectFactory.defaultImplementations;
        Class class$10;
        if ((class$10 = ObjectFactory.class$9) == null) {
            try {
                class$10 = (ObjectFactory.class$9 = Class.forName("alltrix.afis.query.FirstFinger"));
            }
            catch (ClassNotFoundException ex10) {
                throw new NoClassDefFoundError(ex10.getMessage());
            }
        }
        defaultImplementations9.put(class$10, "alltrix.afis.query.impl.FirstFingerImpl");
        final HashMap defaultImplementations10 = ObjectFactory.defaultImplementations;
        Class class$11;
        if ((class$11 = ObjectFactory.class$10) == null) {
            try {
                class$11 = (ObjectFactory.class$10 = Class.forName("alltrix.afis.query.RgtMinutiae"));
            }
            catch (ClassNotFoundException ex11) {
                throw new NoClassDefFoundError(ex11.getMessage());
            }
        }
        defaultImplementations10.put(class$11, "alltrix.afis.query.impl.RgtMinutiaeImpl");
        final HashMap defaultImplementations11 = ObjectFactory.defaultImplementations;
        Class class$12;
        if ((class$12 = ObjectFactory.class$11) == null) {
            try {
                class$12 = (ObjectFactory.class$11 = Class.forName("alltrix.afis.query.SecondFinger"));
            }
            catch (ClassNotFoundException ex12) {
                throw new NoClassDefFoundError(ex12.getMessage());
            }
        }
        defaultImplementations11.put(class$12, "alltrix.afis.query.impl.SecondFingerImpl");
        final HashMap defaultImplementations12 = ObjectFactory.defaultImplementations;
        Class class$13;
        if ((class$13 = ObjectFactory.class$12) == null) {
            try {
                class$13 = (ObjectFactory.class$12 = Class.forName("alltrix.afis.query.AFISQuery"));
            }
            catch (ClassNotFoundException ex13) {
                throw new NoClassDefFoundError(ex13.getMessage());
            }
        }
        defaultImplementations12.put(class$13, "alltrix.afis.query.impl.AFISQueryImpl");
        final HashMap defaultImplementations13 = ObjectFactory.defaultImplementations;
        Class class$14;
        if ((class$14 = ObjectFactory.class$13) == null) {
            try {
                class$14 = (ObjectFactory.class$13 = Class.forName("alltrix.afis.query.AFISQueryType"));
            }
            catch (ClassNotFoundException ex14) {
                throw new NoClassDefFoundError(ex14.getMessage());
            }
        }
        defaultImplementations13.put(class$14, "alltrix.afis.query.impl.AFISQueryTypeImpl");
        final HashMap defaultImplementations14 = ObjectFactory.defaultImplementations;
        Class class$15;
        if ((class$15 = ObjectFactory.class$14) == null) {
            try {
                class$15 = (ObjectFactory.class$14 = Class.forName("alltrix.afis.query.LftMinutiae"));
            }
            catch (ClassNotFoundException ex15) {
                throw new NoClassDefFoundError(ex15.getMessage());
            }
        }
        defaultImplementations14.put(class$15, "alltrix.afis.query.impl.LftMinutiaeImpl");
        final HashMap defaultImplementations15 = ObjectFactory.defaultImplementations;
        Class class$16;
        if ((class$16 = ObjectFactory.class$15) == null) {
            try {
                class$16 = (ObjectFactory.class$15 = Class.forName("alltrix.afis.query.Registration"));
            }
            catch (ClassNotFoundException ex16) {
                throw new NoClassDefFoundError(ex16.getMessage());
            }
        }
        defaultImplementations15.put(class$16, "alltrix.afis.query.impl.RegistrationImpl");
        final HashMap defaultImplementations16 = ObjectFactory.defaultImplementations;
        Class class$17;
        if ((class$17 = ObjectFactory.class$16) == null) {
            try {
                class$17 = (ObjectFactory.class$16 = Class.forName("alltrix.afis.query.UpdateDTVerify"));
            }
            catch (ClassNotFoundException ex17) {
                throw new NoClassDefFoundError(ex17.getMessage());
            }
        }
        defaultImplementations16.put(class$17, "alltrix.afis.query.impl.UpdateDTVerifyImpl");
        final HashMap defaultImplementations17 = ObjectFactory.defaultImplementations;
        Class class$18;
        if ((class$18 = ObjectFactory.class$17) == null) {
            try {
                class$18 = (ObjectFactory.class$17 = Class.forName("alltrix.afis.query.UpdateDTVerifyResponseType"));
            }
            catch (ClassNotFoundException ex18) {
                throw new NoClassDefFoundError(ex18.getMessage());
            }
        }
        defaultImplementations17.put(class$18, "alltrix.afis.query.impl.UpdateDTVerifyResponseTypeImpl");
        final HashMap defaultImplementations18 = ObjectFactory.defaultImplementations;
        Class class$19;
        if ((class$19 = ObjectFactory.class$18) == null) {
            try {
                class$19 = (ObjectFactory.class$18 = Class.forName("alltrix.afis.query.DTVERIFY"));
            }
            catch (ClassNotFoundException ex19) {
                throw new NoClassDefFoundError(ex19.getMessage());
            }
        }
        defaultImplementations18.put(class$19, "alltrix.afis.query.impl.DTVERIFYImpl");
        final HashMap defaultImplementations19 = ObjectFactory.defaultImplementations;
        Class class$20;
        if ((class$20 = ObjectFactory.class$19) == null) {
            try {
                class$20 = (ObjectFactory.class$19 = Class.forName("alltrix.afis.query.FirstFingerType"));
            }
            catch (ClassNotFoundException ex20) {
                throw new NoClassDefFoundError(ex20.getMessage());
            }
        }
        defaultImplementations19.put(class$20, "alltrix.afis.query.impl.FirstFingerTypeImpl");
        final HashMap defaultImplementations20 = ObjectFactory.defaultImplementations;
        Class class$21;
        if ((class$21 = ObjectFactory.class$20) == null) {
            try {
                class$21 = (ObjectFactory.class$20 = Class.forName("alltrix.afis.query.VERIFYCHANNELType"));
            }
            catch (ClassNotFoundException ex21) {
                throw new NoClassDefFoundError(ex21.getMessage());
            }
        }
        defaultImplementations20.put(class$21, "alltrix.afis.query.impl.VERIFYCHANNELTypeImpl");
        final HashMap defaultImplementations21 = ObjectFactory.defaultImplementations;
        Class class$22;
        if ((class$22 = ObjectFactory.class$21) == null) {
            try {
                class$22 = (ObjectFactory.class$21 = Class.forName("alltrix.afis.query.Request"));
            }
            catch (ClassNotFoundException ex22) {
                throw new NoClassDefFoundError(ex22.getMessage());
            }
        }
        defaultImplementations21.put(class$22, "alltrix.afis.query.impl.RequestImpl");
        final HashMap defaultImplementations22 = ObjectFactory.defaultImplementations;
        Class class$23;
        if ((class$23 = ObjectFactory.class$22) == null) {
            try {
                class$23 = (ObjectFactory.class$22 = Class.forName("alltrix.afis.query.RequestType"));
            }
            catch (ClassNotFoundException ex23) {
                throw new NoClassDefFoundError(ex23.getMessage());
            }
        }
        defaultImplementations22.put(class$23, "alltrix.afis.query.impl.RequestTypeImpl");
        final HashMap defaultImplementations23 = ObjectFactory.defaultImplementations;
        Class class$24;
        if ((class$24 = ObjectFactory.class$23) == null) {
            try {
                class$24 = (ObjectFactory.class$23 = Class.forName("alltrix.afis.query.LftMinutiaeType"));
            }
            catch (ClassNotFoundException ex24) {
                throw new NoClassDefFoundError(ex24.getMessage());
            }
        }
        defaultImplementations23.put(class$24, "alltrix.afis.query.impl.LftMinutiaeTypeImpl");
        final HashMap defaultImplementations24 = ObjectFactory.defaultImplementations;
        Class class$25;
        if ((class$25 = ObjectFactory.class$24) == null) {
            try {
                class$25 = (ObjectFactory.class$24 = Class.forName("alltrix.afis.query.ResponseType"));
            }
            catch (ClassNotFoundException ex25) {
                throw new NoClassDefFoundError(ex25.getMessage());
            }
        }
        defaultImplementations24.put(class$25, "alltrix.afis.query.impl.ResponseTypeImpl");
        final HashMap defaultImplementations25 = ObjectFactory.defaultImplementations;
        Class class$26;
        if ((class$26 = ObjectFactory.class$25) == null) {
            try {
                class$26 = (ObjectFactory.class$25 = Class.forName("alltrix.afis.query.UpdateDTVerifyType"));
            }
            catch (ClassNotFoundException ex26) {
                throw new NoClassDefFoundError(ex26.getMessage());
            }
        }
        defaultImplementations25.put(class$26, "alltrix.afis.query.impl.UpdateDTVerifyTypeImpl");
        final HashMap rootTagMap2 = ObjectFactory.rootTagMap;
        final QName key = new QName("", "FirstFinger");
        Class class$27;
        if ((class$27 = ObjectFactory.class$9) == null) {
            try {
                class$27 = (ObjectFactory.class$9 = Class.forName("alltrix.afis.query.FirstFinger"));
            }
            catch (ClassNotFoundException ex27) {
                throw new NoClassDefFoundError(ex27.getMessage());
            }
        }
        rootTagMap2.put(key, class$27);
        final HashMap rootTagMap3 = ObjectFactory.rootTagMap;
        final QName key2 = new QName("", "rgtMinutiae");
        Class class$28;
        if ((class$28 = ObjectFactory.class$10) == null) {
            try {
                class$28 = (ObjectFactory.class$10 = Class.forName("alltrix.afis.query.RgtMinutiae"));
            }
            catch (ClassNotFoundException ex28) {
                throw new NoClassDefFoundError(ex28.getMessage());
            }
        }
        rootTagMap3.put(key2, class$28);
        final HashMap rootTagMap4 = ObjectFactory.rootTagMap;
        final QName key3 = new QName("", "VERIFY_CHANNEL");
        Class class$29;
        if ((class$29 = ObjectFactory.class$3) == null) {
            try {
                class$29 = (ObjectFactory.class$3 = Class.forName("alltrix.afis.query.VERIFYCHANNEL"));
            }
            catch (ClassNotFoundException ex29) {
                throw new NoClassDefFoundError(ex29.getMessage());
            }
        }
        rootTagMap4.put(key3, class$29);
        final HashMap rootTagMap5 = ObjectFactory.rootTagMap;
        final QName key4 = new QName("", "SecondFinger");
        Class class$30;
        if ((class$30 = ObjectFactory.class$11) == null) {
            try {
                class$30 = (ObjectFactory.class$11 = Class.forName("alltrix.afis.query.SecondFinger"));
            }
            catch (ClassNotFoundException ex30) {
                throw new NoClassDefFoundError(ex30.getMessage());
            }
        }
        rootTagMap5.put(key4, class$30);
        final HashMap rootTagMap6 = ObjectFactory.rootTagMap;
        final QName key5 = new QName("", "lftMinutiae");
        Class class$31;
        if ((class$31 = ObjectFactory.class$14) == null) {
            try {
                class$31 = (ObjectFactory.class$14 = Class.forName("alltrix.afis.query.LftMinutiae"));
            }
            catch (ClassNotFoundException ex31) {
                throw new NoClassDefFoundError(ex31.getMessage());
            }
        }
        rootTagMap6.put(key5, class$31);
        final HashMap rootTagMap7 = ObjectFactory.rootTagMap;
        final QName key6 = new QName("", "AFISQuery");
        Class class$32;
        if ((class$32 = ObjectFactory.class$12) == null) {
            try {
                class$32 = (ObjectFactory.class$12 = Class.forName("alltrix.afis.query.AFISQuery"));
            }
            catch (ClassNotFoundException ex32) {
                throw new NoClassDefFoundError(ex32.getMessage());
            }
        }
        rootTagMap7.put(key6, class$32);
        final HashMap rootTagMap8 = ObjectFactory.rootTagMap;
        final QName key7 = new QName("", "Response");
        Class class$33;
        if ((class$33 = ObjectFactory.class$6) == null) {
            try {
                class$33 = (ObjectFactory.class$6 = Class.forName("alltrix.afis.query.Response"));
            }
            catch (ClassNotFoundException ex33) {
                throw new NoClassDefFoundError(ex33.getMessage());
            }
        }
        rootTagMap8.put(key7, class$33);
        final HashMap rootTagMap9 = ObjectFactory.rootTagMap;
        final QName key8 = new QName("", "UpdateDTVerifyResponse");
        Class class$34;
        if ((class$34 = ObjectFactory.class$4) == null) {
            try {
                class$34 = (ObjectFactory.class$4 = Class.forName("alltrix.afis.query.UpdateDTVerifyResponse"));
            }
            catch (ClassNotFoundException ex34) {
                throw new NoClassDefFoundError(ex34.getMessage());
            }
        }
        rootTagMap9.put(key8, class$34);
        final HashMap rootTagMap10 = ObjectFactory.rootTagMap;
        final QName key9 = new QName("", "DT_VERIFY");
        Class class$35;
        if ((class$35 = ObjectFactory.class$18) == null) {
            try {
                class$35 = (ObjectFactory.class$18 = Class.forName("alltrix.afis.query.DTVERIFY"));
            }
            catch (ClassNotFoundException ex35) {
                throw new NoClassDefFoundError(ex35.getMessage());
            }
        }
        rootTagMap10.put(key9, class$35);
        final HashMap rootTagMap11 = ObjectFactory.rootTagMap;
        final QName key10 = new QName("", "UpdateDTVerify");
        Class class$36;
        if ((class$36 = ObjectFactory.class$16) == null) {
            try {
                class$36 = (ObjectFactory.class$16 = Class.forName("alltrix.afis.query.UpdateDTVerify"));
            }
            catch (ClassNotFoundException ex36) {
                throw new NoClassDefFoundError(ex36.getMessage());
            }
        }
        rootTagMap11.put(key10, class$36);
        final HashMap rootTagMap12 = ObjectFactory.rootTagMap;
        final QName key11 = new QName("", "Registration");
        Class class$37;
        if ((class$37 = ObjectFactory.class$15) == null) {
            try {
                class$37 = (ObjectFactory.class$15 = Class.forName("alltrix.afis.query.Registration"));
            }
            catch (ClassNotFoundException ex37) {
                throw new NoClassDefFoundError(ex37.getMessage());
            }
        }
        rootTagMap12.put(key11, class$37);
        final HashMap rootTagMap13 = ObjectFactory.rootTagMap;
        final QName key12 = new QName("", "Request");
        Class class$38;
        if ((class$38 = ObjectFactory.class$21) == null) {
            try {
                class$38 = (ObjectFactory.class$21 = Class.forName("alltrix.afis.query.Request"));
            }
            catch (ClassNotFoundException ex38) {
                throw new NoClassDefFoundError(ex38.getMessage());
            }
        }
        rootTagMap13.put(key12, class$38);
    }
    
    public ObjectFactory() {
        super(ObjectFactory.grammarInfo);
    }
    
    public Object newInstance(final Class javaContentInterface) throws JAXBException {
        return super.newInstance(javaContentInterface);
    }
    
    public Object getProperty(final String name) throws PropertyException {
        return super.getProperty(name);
    }
    
    public void setProperty(final String name, final Object value) throws PropertyException {
        super.setProperty(name, value);
    }
    
    public RegistrationType createRegistrationType() throws JAXBException {
        return new RegistrationTypeImpl();
    }
    
    public VERIFYCHANNEL createVERIFYCHANNEL() throws JAXBException {
        return new VERIFYCHANNELImpl();
    }
    
    public UpdateDTVerifyResponse createUpdateDTVerifyResponse() throws JAXBException {
        return new UpdateDTVerifyResponseImpl();
    }
    
    public SecondFingerType createSecondFingerType() throws JAXBException {
        return new SecondFingerTypeImpl();
    }
    
    public Response createResponse() throws JAXBException {
        return new ResponseImpl();
    }
    
    public RgtMinutiaeType createRgtMinutiaeType() throws JAXBException {
        return new RgtMinutiaeTypeImpl();
    }
    
    public DTVERIFYType createDTVERIFYType() throws JAXBException {
        return new DTVERIFYTypeImpl();
    }
    
    public FirstFinger createFirstFinger() throws JAXBException {
        return new FirstFingerImpl();
    }
    
    public RgtMinutiae createRgtMinutiae() throws JAXBException {
        return new RgtMinutiaeImpl();
    }
    
    public SecondFinger createSecondFinger() throws JAXBException {
        return new SecondFingerImpl();
    }
    
    public AFISQuery createAFISQuery() throws JAXBException {
        return new AFISQueryImpl();
    }
    
    public AFISQueryType createAFISQueryType() throws JAXBException {
        return new AFISQueryTypeImpl();
    }
    
    public LftMinutiae createLftMinutiae() throws JAXBException {
        return new LftMinutiaeImpl();
    }
    
    public Registration createRegistration() throws JAXBException {
        return new RegistrationImpl();
    }
    
    public UpdateDTVerify createUpdateDTVerify() throws JAXBException {
        return new UpdateDTVerifyImpl();
    }
    
    public UpdateDTVerifyResponseType createUpdateDTVerifyResponseType() throws JAXBException {
        return new UpdateDTVerifyResponseTypeImpl();
    }
    
    public DTVERIFY createDTVERIFY() throws JAXBException {
        return new DTVERIFYImpl();
    }
    
    public FirstFingerType createFirstFingerType() throws JAXBException {
        return new FirstFingerTypeImpl();
    }
    
    public VERIFYCHANNELType createVERIFYCHANNELType() throws JAXBException {
        return new VERIFYCHANNELTypeImpl();
    }
    
    public Request createRequest() throws JAXBException {
        return new RequestImpl();
    }
    
    public RequestType createRequestType() throws JAXBException {
        return new RequestTypeImpl();
    }
    
    public LftMinutiaeType createLftMinutiaeType() throws JAXBException {
        return new LftMinutiaeTypeImpl();
    }
    
    public ResponseType createResponseType() throws JAXBException {
        return new ResponseTypeImpl();
    }
    
    public UpdateDTVerifyType createUpdateDTVerifyType() throws JAXBException {
        return new UpdateDTVerifyTypeImpl();
    }
}
