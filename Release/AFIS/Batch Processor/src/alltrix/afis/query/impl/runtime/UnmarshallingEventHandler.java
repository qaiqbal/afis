// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.query.impl.runtime;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

public interface UnmarshallingEventHandler
{
    Object owner();
    
    void enterElement(final String p0, final String p1, final String p2, final Attributes p3) throws SAXException;
    
    void leaveElement(final String p0, final String p1, final String p2) throws SAXException;
    
    void text(final String p0) throws SAXException;
    
    void enterAttribute(final String p0, final String p1, final String p2) throws SAXException;
    
    void leaveAttribute(final String p0, final String p1, final String p2) throws SAXException;
    
    void leaveChild(final int p0) throws SAXException;
}
