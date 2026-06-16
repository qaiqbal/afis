// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.query.impl.runtime;

import javax.xml.bind.UnmarshallerHandler;
import javax.xml.bind.ValidationEvent;

import org.xml.sax.SAXException;

public interface SAXUnmarshallerHandler extends UnmarshallerHandler
{
    void handleEvent(final ValidationEvent p0, final boolean p1) throws SAXException;
}
