package org.pbo.pethealthrecord.app.utils;

import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Component;

@Component
public class PasswordUtils {

    // Metode Static untuk Hash Password (Dipakai saat Register)
    public static String hashPassword(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt());
    }

    // Metode Static untuk Cek Password (Dipakai saat Login)
    // Ini yang menyebabkan error di AuthService Anda sebelumnya
    public static boolean checkPassword(String plainPassword, String hashedPassword) {
        if (hashedPassword == null || plainPassword == null) {
            return false;
        }
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }
}