package vziz.passwordmanager;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.security.MessageDigest;
import java.util.Base64;

public class CryptoUtils {

    // Generate AES Key from Master Password using SHA-256
    private static SecretKeySpec getKey(String masterPassword) throws Exception {
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        byte[] keyBytes = sha.digest(masterPassword.getBytes("UTF-8"));
        return new SecretKeySpec(keyBytes, "AES"); // 256-bit key
    }

    // Encrypt plain text password
    public static String encrypt(String plainText, String masterPassword) throws Exception {
        SecretKeySpec key = getKey(masterPassword);

        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, key);

        byte[] encryptedBytes = cipher.doFinal(plainText.getBytes("UTF-8"));

        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    // Decrypt encrypted password
    public static String decrypt(String cipherText, String masterPassword) throws Exception {
        SecretKeySpec key = getKey(masterPassword);

        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, key);

        byte[] decodedBytes = Base64.getDecoder().decode(cipherText);

        byte[] decryptedBytes = cipher.doFinal(decodedBytes);

        return new String(decryptedBytes, "UTF-8");
    }
}
