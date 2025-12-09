// Lokasi: src/main/java/org/pbo.pethealthrecord.app.configs/AuthContext.java

package org.pbo.pethealthrecord.app.configs;

import java.util.UUID;

public class AuthContext {
    
    // Perbaikan: Menggunakan ThreadLocal untuk isolasi per permintaan
    private static final ThreadLocal<UUID> currentUserId = new ThreadLocal<>();

    public static void setUserId(UUID userId) {
        currentUserId.set(userId);
    }

    public static UUID getUserId() {
        UUID id = currentUserId.get();
        if (id == null) {
             throw new IllegalStateException("User ID tidak tersedia di AuthContext.");
        }
        return id;
    }

    public static void clear() {
        currentUserId.remove();
    }
    
    public static boolean isAuthenticated() {
        return currentUserId.get() != null;
    }
}