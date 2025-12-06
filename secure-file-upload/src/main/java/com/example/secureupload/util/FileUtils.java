package com.example.secureupload.util;

import org.apache.commons.io.FilenameUtils;

import java.security.MessageDigest;

public class FileUtils {
    public static String sanitizeFilename(String name) {
        if (name == null) return null;
        return FilenameUtils.getName(name).replaceAll("[^a-zA-Z0-9_.-]", "_");
    }

    public static String sha256Hex(byte[] bytes) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hash = digest.digest(bytes);
        StringBuilder sb = new StringBuilder();
        for (byte b : hash) sb.append(String.format("%02x", b));
        return sb.toString();
    }
}
