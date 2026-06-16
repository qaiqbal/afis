// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.util;

import org.apache.commons.codec.binary.Base64;

public class Encoder
{
    public static byte[] encode(final byte[] data) {
        byte[] result = null;
        result = Base64.encodeBase64Chunked(data);
        return result;
    }
    
    public static byte[] decode(final byte[] data) {
        byte[] result = null;
        result = Base64.decodeBase64(data);
        return result;
    }
}
