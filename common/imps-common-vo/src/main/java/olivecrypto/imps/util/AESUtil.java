package olivecrypto.imps.util;


import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

import lombok.extern.slf4j.Slf4j;
 @Slf4j
public class AESUtil {
 
	public static String ciphers="AES/CBC/PKCS5Padding";
	public static String pbk="PBKDF2WithHmacSHA1";
	
	@SuppressWarnings("java:S5542") 
	public static String encryptAES128(final String plainText, final String password) {
        try {
            byte[] saltBytes = new byte[8];
            SecureRandom random = new SecureRandom();
            random.nextBytes(saltBytes);
 
            Cipher cipher = Cipher.getInstance(ciphers);
            byte[] ivBytes = new byte[cipher.getBlockSize()];
            random.nextBytes(ivBytes);
 
            SecretKeyFactory factory = SecretKeyFactory.getInstance(pbk);
            KeySpec spec = new PBEKeySpec(password.toCharArray(), saltBytes, 50, 128);
            SecretKey tmp = factory.generateSecret(spec);
            SecretKey secret = new SecretKeySpec(tmp.getEncoded(), "AES");
 
            cipher.init(Cipher.ENCRYPT_MODE, secret, new IvParameterSpec(ivBytes));
            byte[] encryptedTextBytes = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
 
            ByteBuffer buffer = ByteBuffer.allocate(saltBytes.length + ivBytes.length + encryptedTextBytes.length);
            buffer.put(saltBytes);
            buffer.put(ivBytes);
            buffer.put(encryptedTextBytes);
 
            return Base64.getEncoder().encodeToString(buffer.array());
 
        } catch (Exception e) {
            log.error("Encryption error: {}", e);
            return null;
        }
    }
 
	@SuppressWarnings("java:S5542")
    public static String decryptAES128(final String encryptedText, final String password) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            byte[] decodedBytes = Base64.getDecoder().decode(encryptedText);
            ByteBuffer buffer = ByteBuffer.wrap(decodedBytes);
 
            byte[] saltBytes = new byte[8];
            buffer.get(saltBytes);
 
            byte[] ivBytes = new byte[cipher.getBlockSize()];
            buffer.get(ivBytes);
 
            byte[] encryptedTextBytes = new byte[buffer.remaining()];
            buffer.get(encryptedTextBytes);
 
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            KeySpec spec = new PBEKeySpec(password.toCharArray(), saltBytes, 50, 128);
            SecretKey tmp = factory.generateSecret(spec);
            SecretKey secret = new SecretKeySpec(tmp.getEncoded(), "AES");
 
            cipher.init(Cipher.DECRYPT_MODE, secret, new IvParameterSpec(ivBytes));
            byte[] decryptedTextBytes = cipher.doFinal(encryptedTextBytes);
 
            return new String(decryptedTextBytes, StandardCharsets.UTF_8);
 
        } catch (Exception e) {
            log.error("Decryption error: {}", e);
            return null;
        }
    }

}
