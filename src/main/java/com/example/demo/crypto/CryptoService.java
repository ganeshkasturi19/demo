package com.example.demo.crypto;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.SecureRandom;
import java.util.Base64;

@Component
public class CryptoService {
    private static final String ALGO = "AES";
    private static final String TRANSFORMATION = "AES/GCM/NoPadding";
    private static final int GCM_TAG_BITS = 128; // 16 bytes
    private static final int IV_BYTES = 12; // 96-bit IV for GCM

    private final SecretKey key;
    private final SecureRandom secureRandom = new SecureRandom();

    public CryptoService(@Value("${app.crypto.key}") String base64Key) {
        byte[] keyBytes = Base64.getDecoder().decode(base64Key);
        // If key is not the expected length, derive/generate a 256-bit key for dev convenience.
        if (keyBytes.length != 16 && keyBytes.length != 24 && keyBytes.length != 32) {
            try {
                KeyGenerator kg = KeyGenerator.getInstance(ALGO);
                kg.init(256);
                this.key = kg.generateKey();
            } catch (Exception e) {
                throw new IllegalStateException("Cannot initialize crypto key", e);
            }
        } else {
            this.key = new SecretKeySpec(keyBytes, ALGO);
        }
    }

    public String encrypt(String plaintext) {
        if (plaintext == null) return null;
        try {
            byte[] iv = new byte[IV_BYTES];
            secureRandom.nextBytes(iv);
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(Cipher.ENCRYPT_MODE, key, new GCMParameterSpec(GCM_TAG_BITS, iv));
            byte[] cipherText = cipher.doFinal(plaintext.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            byte[] ivPlusCipher = new byte[iv.length + cipherText.length];
            System.arraycopy(iv, 0, ivPlusCipher, 0, iv.length);
            System.arraycopy(cipherText, 0, ivPlusCipher, iv.length, cipherText.length);
            return Base64.getEncoder().encodeToString(ivPlusCipher);
        } catch (Exception e) {
            throw new IllegalStateException("Encryption failed", e);
        }
    }

    public String decrypt(String base64) {
        if (base64 == null) return null;
        try {
            byte[] ivPlusCipher = Base64.getDecoder().decode(base64);
            byte[] iv = new byte[IV_BYTES];
            byte[] cipherBytes = new byte[ivPlusCipher.length - IV_BYTES];
            System.arraycopy(ivPlusCipher, 0, iv, 0, IV_BYTES);
            System.arraycopy(ivPlusCipher, IV_BYTES, cipherBytes, 0, cipherBytes.length);
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(Cipher.DECRYPT_MODE, key, new GCMParameterSpec(GCM_TAG_BITS, iv));
            byte[] plain = cipher.doFinal(cipherBytes);
            return new String(plain, java.nio.charset.StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new IllegalStateException("Decryption failed", e);
        }
    }
}