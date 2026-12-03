
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class EncryptionDemo {

    static String secretKey = "1234567890123456";

    // Encrypt text
    public static String encrypt(String text) throws Exception {
        SecretKeySpec key = new SecretKeySpec(
            secretKey.getBytes(), "AES");

        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, key);

        byte[] encrypted = cipher.doFinal(text.getBytes());

        return Base64.getEncoder().encodeToString(encrypted);
    }

    // Decrypt text
    public static String decrypt(String encryptedText)
            throws Exception {

        SecretKeySpec key = new SecretKeySpec(
            secretKey.getBytes(), "AES");

        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, key);

        byte[] decoded = Base64.getDecoder()
                .decode(encryptedText);

        byte[] decrypted = cipher.doFinal(decoded);

        return new String(decrypted);
    }

    public static void main(String[] args) {
        try {
            String message = "Hello Java Programming";

            String encrypted = encrypt(message);
            String decrypted = decrypt(encrypted);

            System.out.println("Original Text: " + message);
            System.out.println("Encrypted Text: " + encrypted);
            System.out.println("Decrypted Text: " + decrypted);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
