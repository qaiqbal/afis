// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

class StreamGobbler extends Thread
{
    InputStream is;
    DiskUtil du;
    
    StreamGobbler(final InputStream is, final DiskUtil du) {
        this.is = is;
        this.du = du;
    }
    
    public void run() {
        try {
            final InputStreamReader isr = new InputStreamReader(this.is);
            final BufferedReader br = new BufferedReader(isr);
            String line = null;
            while ((line = br.readLine()) != null) {
                final int index = line.indexOf("bytes free");
                if (index > 0) {
                    this.du.setSize(this.parse(line));
                }
            }
        }
        catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }
    
    String parse(final String ll) {
        final int index1 = ll.indexOf("Dir(s)");
        return ll.substring(index1 + 7, ll.length());
    }
}
