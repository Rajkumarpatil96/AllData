package com.example.secureupload.util;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.SecureRandom;

public class AesUtil {
    private static final String ALGO = "AES/GCM/NoPadding";
    private static final int IV_SIZE = 12; // 96 bits for GCM
    private static final int TAG_BIT_LENGTH = 128;

    public static byte[] encrypt(byte[] keyBytes, byte[] plain) throws Exception {
        SecretKeySpec key = new SecretKeySpec(keyBytes, "AES");
        byte[] iv = new byte[IV_SIZE];
        new SecureRandom().nextBytes(iv);

        Cipher cipher = Cipher.getInstance(ALGO);
        GCMParameterSpec spec = new GCMParameterSpec(TAG_BIT_LENGTH, iv);
        cipher.init(Cipher.ENCRYPT_MODE, key, spec);
        byte[] encrypted = cipher.doFinal(plain);

        // prefix IV to ciphertext
        byte[] out = new byte[iv.length + encrypted.length];
        System.arraycopy(iv, 0, out, 0, iv.length);
        System.arraycopy(encrypted, 0, out, iv.length, encrypted.length);
        return out;
    }

    public static byte[] decrypt(byte[] keyBytes, byte[] cipherWithIv) throws Exception {
        SecretKeySpec key = new SecretKeySpec(keyBytes, "AES");
        byte[] iv = new byte[IV_SIZE];
        System.arraycopy(cipherWithIv, 0, iv, 0, IV_SIZE);
        byte[] cipherBytes = new byte[cipherWithIv.length - IV_SIZE];
        System.arraycopy(cipherWithIv, IV_SIZE, cipherBytes, 0, cipherBytes.length);

        Cipher cipher = Cipher.getInstance(ALGO);
        GCMParameterSpec spec = new GCMParameterSpec(TAG_BIT_LENGTH, iv);
        cipher.init(Cipher.DECRYPT_MODE, key, spec);
        return cipher.doFinal(cipherBytes);
    }
}
