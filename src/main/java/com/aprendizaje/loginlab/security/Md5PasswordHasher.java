package com.aprendizaje.loginlab.security;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Objects;

public class Md5PasswordHasher implements PasswordHasher {

    @Override
    public String hash(char[] password) {
        if (password == null) {

            throw new IllegalArgumentException("La contraseña no puede ser nula");

        }

        byte[] passwordByte = toUtf8Bytes(password);
        byte[] digestBytes = null;
        MessageDigest digest;

        try {
            digest = MessageDigest.getInstance("MD5");
            digestBytes = digest.digest(passwordByte);
            return toHexLowerCase(digestBytes);

        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Algoritmo MD5 no disponible en este entorno", e);
        } finally {
            Arrays.fill(passwordByte, (byte) 0);
            if (digestBytes != null) {
                Arrays.fill(digestBytes, (byte) 0);
            }
        }

    }




    @Override
    public boolean verify(char[] password, String expectedHash) {
        
        if (password == null || expectedHash == null || expectedHash.isBlank()) {
            return false;
        }

        String computedHex = hash(password);

        return MessageDigest.isEqual(
            computedHex.getBytes(StandardCharsets.UTF_8),
            expectedHash.trim().toLowerCase(Locale.ROOT).getBytes(StandardCharsets.UTF_8));

        
    }

    private byte[] toUtf8Bytes(char[] chars) {
        CharBuffer charBuffer = CharBuffer.wrap(chars);
        ByteBuffer byteBuffer = StandardCharsets.UTF_8.encode(charBuffer);
        byte[] bytes = new byte[byteBuffer.remaining()];
        byteBuffer.get(bytes);

        if (byteBuffer.hasArray()) {

            Arrays.fill(byteBuffer.array(), (byte) 0);
        }

        return bytes;

    }

    private String toHexLowerCase(byte[] bytes) {
        HexFormat hex = HexFormat.of();
        Objects.requireNonNull(bytes, "El arreglo de byte no puede ser nulo");
        return hex.formatHex(bytes);

    }

}
