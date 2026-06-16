// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.query.impl.runtime;

import com.sun.msv.verifier.DocumentDeclaration;

public interface ValidatableObject extends XMLSerializable
{
    DocumentDeclaration createRawValidator();
    
    Class getPrimaryInterface();
}
