package org.pbo.pethealthrecord.app.utils;

public class PasswordUtils {
    
    // Mengecek apakah password input sama dengan yang di database
    public static boolean checkPassword(String plainPassword, String storedPassword) {
        if (plainPassword == null || storedPassword == null) return false;
        return plainPassword.equals(storedPassword);
    }
}