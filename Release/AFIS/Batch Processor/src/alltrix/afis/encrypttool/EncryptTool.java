package alltrix.afis.encrypttool;

import org.jasypt.util.text.BasicTextEncryptor;

public class EncryptTool {
    public static void main(String[] args) {
        BasicTextEncryptor textEncryptor = new BasicTextEncryptor();
        textEncryptor.setPassword("MySecretEncryptionKey"); // Your encryption master key
        String encryptedPassword = textEncryptor.encrypt(args[0]);
        System.out.println(encryptedPassword);
    }
}
