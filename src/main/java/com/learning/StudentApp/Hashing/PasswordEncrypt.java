package com.learning.StudentApp.Hashing;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class PasswordEncrypt {

    public static void main(String[] args) {
        String password = "Password123";
        String userEnteredPassword = "Password123";
        byte[] salt = generateSalt();
        try {
            String hashedPassword = hash(password,salt);
            String hashedUserEnteredPassword = hash(userEnteredPassword,salt);
            System.out.println(hashedPassword);
            System.out.println(hashedUserEnteredPassword);

            if(hashedPassword.equals(hashedUserEnteredPassword))
                System.out.println("Password Matched");
            else
                System.out.println("Password MisMatched");
        }catch (NoSuchAlgorithmException e){
            System.err.println(e.getMessage());
        }
    }

    private static byte[] generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        return salt;
    }

    private static String hash(String password, byte[] salt) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(salt);
        byte[] hashedPassword = md.digest(password.getBytes());
        return Base64.getEncoder().encodeToString(hashedPassword);
    }
}
