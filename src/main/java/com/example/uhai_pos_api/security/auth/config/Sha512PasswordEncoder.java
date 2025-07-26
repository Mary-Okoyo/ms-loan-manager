//package com.example.uhai_pos_api.security.auth.config;
//
//
//import org.springframework.security.crypto.password.PasswordEncoder;
//import java.security.MessageDigest;
//import java.security.NoSuchAlgorithmException;
//
//public class Sha512PasswordEncoder implements PasswordEncoder {
//
//    @Override
//    public String encode(CharSequence rawPassword) {
//        return hashWithSHA512(rawPassword.toString());
//    }
//
//    @Override
//    public boolean matches(CharSequence rawPassword, String encodedPassword) {
//        return hashWithSHA512(rawPassword.toString()).equals(encodedPassword);
//    }
//
//    private String hashWithSHA512(String input) {
//        try {
//            MessageDigest md = MessageDigest.getInstance("SHA-512");
//            byte[] bytes = md.digest(input.getBytes());
//            StringBuilder sb = new StringBuilder();
//            for (byte b : bytes) {
//                sb.append(String.format("%02x", b));
//            }
//            return sb.toString();
//        } catch (NoSuchAlgorithmException e) {
//            throw new RuntimeException("SHA-512 algorithm not available", e);
//        }
//    }
//
//}
