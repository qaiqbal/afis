// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.query.impl.runtime;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;

import com.sun.msv.grammar.Expression;
import com.sun.msv.grammar.ExpressionPool;
import com.sun.msv.grammar.Grammar;
import com.sun.xml.bind.GrammarImpl;
import com.sun.xml.bind.Messages;
import com.sun.xml.bind.ProxyGroup;

class GrammarInfoFacade implements GrammarInfo
{
    private GrammarInfo[] grammarInfos;
    private Grammar bgm;
    static /* synthetic */ Class class$0;
    static /* synthetic */ Class class$1;
    static /* synthetic */ Class class$2;
    static /* synthetic */ Class class$3;
    static /* synthetic */ Class class$4;
    static /* synthetic */ Class class$5;
    static /* synthetic */ Class class$6;
    
    public GrammarInfoFacade(final GrammarInfo[] items) throws JAXBException {
        this.grammarInfos = null;
        this.bgm = null;
        this.grammarInfos = items;
        this.detectRootElementCollisions(this.getProbePoints());
    }
    
    public UnmarshallingEventHandler createUnmarshaller(final String namespaceUri, final String localName, final UnmarshallingContext context) {
        for (int i = 0; i < this.grammarInfos.length; ++i) {
            final UnmarshallingEventHandler ueh = this.grammarInfos[i].createUnmarshaller(namespaceUri, localName, context);
            if (ueh != null) {
                return ueh;
            }
        }
        return null;
    }
    
    public Class getRootElement(final String namespaceUri, final String localName) {
        for (int i = 0; i < this.grammarInfos.length; ++i) {
            final Class c = this.grammarInfos[i].getRootElement(namespaceUri, localName);
            if (c != null) {
                return c;
            }
        }
        return null;
    }
    
    public boolean recognize(final String nsUri, final String localName) {
        for (int i = 0; i < this.grammarInfos.length; ++i) {
            if (this.grammarInfos[i].recognize(nsUri, localName)) {
                return true;
            }
        }
        return false;
    }
    
    public String[] getProbePoints() {
        final ArrayList probePointList = new ArrayList();
        for (int i = 0; i < this.grammarInfos.length; ++i) {
            final String[] points = this.grammarInfos[i].getProbePoints();
            for (int j = 0; j < points.length; ++j) {
                probePointList.add(points[j]);
            }
        }
        return (String[])probePointList.toArray(new String[probePointList.size()]);
    }
    
    private void detectRootElementCollisions(final String[] points) throws JAXBException {
        for (int i = 0; i < points.length; i += 2) {
            boolean elementFound = false;
            for (int j = this.grammarInfos.length - 1; j >= 0; --j) {
                if (this.grammarInfos[j].recognize(points[i], points[i + 1])) {
                    if (elementFound) {
                        throw new JAXBException(Messages.format("GrammarInfoFacade.CollisionDetected", (Object)points[i], (Object)points[i + 1]));
                    }
                    elementFound = true;
                }
            }
        }
    }
    
    static GrammarInfo createGrammarInfoFacade(final String contextPath, final ClassLoader classLoader) throws JAXBException {
        String version = null;
        final ArrayList gis = new ArrayList();
        final StringTokenizer st = new StringTokenizer(contextPath, ":;");
        while (st.hasMoreTokens()) {
            final String targetPackage = st.nextToken();
            final String objectFactoryName = String.valueOf(targetPackage) + ".ObjectFactory";
            try {
                final JAXBContext c = (JAXBContext)Class.forName(objectFactoryName, true, classLoader).newInstance();
                if (version == null) {
                    version = getVersion(c);
                }
                else if (!version.equals(getVersion(c))) {
                    throw new JAXBException(Messages.format("GrammarInfoFacade.IncompatibleVersion", new Object[] { version, c.getClass().getName(), getVersion(c) }));
                }
                final Object value;
                Object grammarInfo = value = c.getClass().getField("grammarInfo").get(null);
                Class class$0;
                if ((class$0 = GrammarInfoFacade.class$0) == null) {
                    try {
                        class$0 = (GrammarInfoFacade.class$0 = Class.forName("alltrix.afis.query.impl.runtime.GrammarInfo"));
                    }
                    catch (ClassNotFoundException ex) {
                        throw new NoClassDefFoundError(ex.getMessage());
                    }
                }
                final Class[] array = new Class[7];
                final int n = 0;
                Class class$2;
                if ((class$2 = GrammarInfoFacade.class$0) == null) {
                    try {
                        class$2 = (GrammarInfoFacade.class$0 = Class.forName("alltrix.afis.query.impl.runtime.GrammarInfo"));
                    }
                    catch (ClassNotFoundException ex2) {
                        throw new NoClassDefFoundError(ex2.getMessage());
                    }
                }
                array[n] = class$2;
                final int n2 = 1;
                Class class$3;
                if ((class$3 = GrammarInfoFacade.class$1) == null) {
                    try {
                        class$3 = (GrammarInfoFacade.class$1 = Class.forName("alltrix.afis.query.impl.runtime.UnmarshallingContext"));
                    }
                    catch (ClassNotFoundException ex3) {
                        throw new NoClassDefFoundError(ex3.getMessage());
                    }
                }
                array[n2] = class$3;
                final int n3 = 2;
                Class class$4;
                if ((class$4 = GrammarInfoFacade.class$2) == null) {
                    try {
                        class$4 = (GrammarInfoFacade.class$2 = Class.forName("alltrix.afis.query.impl.runtime.UnmarshallingEventHandler"));
                    }
                    catch (ClassNotFoundException ex4) {
                        throw new NoClassDefFoundError(ex4.getMessage());
                    }
                }
                array[n3] = class$4;
                final int n4 = 3;
                Class class$5;
                if ((class$5 = GrammarInfoFacade.class$3) == null) {
                    try {
                        class$5 = (GrammarInfoFacade.class$3 = Class.forName("alltrix.afis.query.impl.runtime.XMLSerializer"));
                    }
                    catch (ClassNotFoundException ex5) {
                        throw new NoClassDefFoundError(ex5.getMessage());
                    }
                }
                array[n4] = class$5;
                final int n5 = 4;
                Class class$6;
                if ((class$6 = GrammarInfoFacade.class$4) == null) {
                    try {
                        class$6 = (GrammarInfoFacade.class$4 = Class.forName("alltrix.afis.query.impl.runtime.XMLSerializable"));
                    }
                    catch (ClassNotFoundException ex6) {
                        throw new NoClassDefFoundError(ex6.getMessage());
                    }
                }
                array[n5] = class$6;
                final int n6 = 5;
                Class class$7;
                if ((class$7 = GrammarInfoFacade.class$5) == null) {
                    try {
                        class$7 = (GrammarInfoFacade.class$5 = Class.forName("alltrix.afis.query.impl.runtime.NamespaceContext2"));
                    }
                    catch (ClassNotFoundException ex7) {
                        throw new NoClassDefFoundError(ex7.getMessage());
                    }
                }
                array[n6] = class$7;
                final int n7 = 6;
                Class class$8;
                if ((class$8 = GrammarInfoFacade.class$6) == null) {
                    try {
                        class$8 = (GrammarInfoFacade.class$6 = Class.forName("alltrix.afis.query.impl.runtime.ValidatableObject"));
                    }
                    catch (ClassNotFoundException ex8) {
                        throw new NoClassDefFoundError(ex8.getMessage());
                    }
                }
                array[n7] = class$8;
                grammarInfo = ProxyGroup.blindWrap(value, class$0, array);
                gis.add(grammarInfo);
            }
            catch (ClassNotFoundException e) {
                throw new NoClassDefFoundError(e.getMessage());
            }
            catch (Exception e2) {
                throw new JAXBException((Throwable)e2);
            }
        }
        if (gis.size() == 1) {
            return (GrammarInfo)gis.get(0);
        }
        return new GrammarInfoFacade((GrammarInfo[])gis.toArray(new GrammarInfo[gis.size()]));
    }
    
    private static String getVersion(final JAXBContext c) throws JAXBException {
        try {
            final Class jaxbBersionClass = (Class)c.getClass().getField("version").get(null);
            return (String)jaxbBersionClass.getField("version").get(null);
        }
        catch (Throwable t) {
            return null;
        }
    }
    
    public Class getDefaultImplementation(final Class javaContentInterface) {
        for (int i = 0; i < this.grammarInfos.length; ++i) {
            final Class c = this.grammarInfos[i].getDefaultImplementation(javaContentInterface);
            if (c != null) {
                return c;
            }
        }
        return null;
    }
    
    public Grammar getGrammar() throws JAXBException {
        if (this.bgm == null) {
            final Grammar[] grammars = new Grammar[this.grammarInfos.length];
            for (int i = 0; i < this.grammarInfos.length; ++i) {
                grammars[i] = this.grammarInfos[i].getGrammar();
            }
            for (int i = 0; i < this.grammarInfos.length; ++i) {
                if (grammars[i] instanceof GrammarImpl) {
                    ((GrammarImpl)grammars[i]).connect(grammars);
                }
            }
            for (int i = 0; i < this.grammarInfos.length; ++i) {
                final Grammar n = grammars[i];
                if (this.bgm == null) {
                    this.bgm = n;
                }
                else {
                    this.bgm = this.union(this.bgm, n);
                }
            }
        }
        return this.bgm;
    }
    
    private Grammar union(final Grammar g1, final Grammar g2) {
        final ExpressionPool pool = g1.getPool();
        final Expression top = pool.createChoice(g1.getTopLevel(), g2.getTopLevel());
        return (Grammar)new Grammar() {
            public ExpressionPool getPool() {
                return pool;
            }
            
            public Expression getTopLevel() {
                return top;
            }
        };
    }
    
    public XMLSerializable castToXMLSerializable(final Object o) {
        XMLSerializable result = null;
        for (int i = 0; i < this.grammarInfos.length; ++i) {
            result = this.grammarInfos[i].castToXMLSerializable(o);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
    
    public ValidatableObject castToValidatableObject(final Object o) {
        ValidatableObject result = null;
        for (int i = 0; i < this.grammarInfos.length; ++i) {
            result = this.grammarInfos[i].castToValidatableObject(o);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
}
