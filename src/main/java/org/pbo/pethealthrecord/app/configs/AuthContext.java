package org.pbo.pethealthrecord.app.configs;

import org.pbo.pethealthrecord.app.entities.User;

public class AuthContext {
    private static final ThreadLocal<User> currentUser = new ThreadLocal<>();

    public static void setCurrentUser(User user) {
        currentUser.set(user);
    }

    public static User getCurrentUser() {
        return currentUser.get();
    }

    public static void clear() {
        currentUser.remove();
    }
}