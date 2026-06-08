package com.example.todolist;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

public class SharedPreferencesManager {
    private static final String PREFS_NAME = "user_preferences";
    private static final String KEY_CURRENT_EMAIL = "current_email";
    private static final String KEY_NAME_PREFIX = "user_name_";
    private static final String KEY_PASSWORD_PREFIX = "user_password_";

    private final SharedPreferences preferences;

    public SharedPreferencesManager(Context context) {
        preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public boolean registerUser(String name, String email, String password) {
        String normalizedEmail = normalizeEmail(email);
        if (userExists(normalizedEmail)) {
            return false;
        }

        String key = userKey(normalizedEmail);
        preferences.edit()
                .putString(KEY_NAME_PREFIX + key, name.trim())
                .putString(KEY_PASSWORD_PREFIX + key, hashPassword(password))
                .putString(KEY_CURRENT_EMAIL, normalizedEmail)
                .apply();
        return true;
    }

    public boolean login(String email, String password) {
        String normalizedEmail = normalizeEmail(email);
        String savedPassword = preferences.getString(
                KEY_PASSWORD_PREFIX + userKey(normalizedEmail), null);

        if (savedPassword == null || !savedPassword.equals(hashPassword(password))) {
            return false;
        }

        preferences.edit().putString(KEY_CURRENT_EMAIL, normalizedEmail).apply();
        return true;
    }

    public boolean isCurrentPasswordValid(String password) {
        String email = preferences.getString(KEY_CURRENT_EMAIL, null);
        if (email == null) {
            return false;
        }

        String savedPassword = preferences.getString(KEY_PASSWORD_PREFIX + userKey(email), null);
        return savedPassword != null && savedPassword.equals(hashPassword(password));
    }

    public boolean changeCurrentUserPassword(String currentPassword, String newPassword) {
        String email = preferences.getString(KEY_CURRENT_EMAIL, null);
        if (email == null || !isCurrentPasswordValid(currentPassword)) {
            return false;
        }

        preferences.edit()
                .putString(KEY_PASSWORD_PREFIX + userKey(email), hashPassword(newPassword))
                .apply();
        return true;
    }

    public boolean userExists(String email) {
        return preferences.contains(KEY_NAME_PREFIX + userKey(normalizeEmail(email)));
    }

    public boolean isLoggedIn() {
        return getCurrentUser() != null;
    }

    public User getCurrentUser() {
        String email = preferences.getString(KEY_CURRENT_EMAIL, null);
        if (email == null) {
            return null;
        }

        String name = preferences.getString(KEY_NAME_PREFIX + userKey(email), null);
        return name == null ? null : new User(name, email);
    }

    public void logout() {
        preferences.edit().remove(KEY_CURRENT_EMAIL).apply();
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

    private String userKey(String email) {
        return Base64.encodeToString(
                email.getBytes(StandardCharsets.UTF_8),
                Base64.URL_SAFE | Base64.NO_WRAP);
    }

    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            return Base64.encodeToString(hash, Base64.NO_WRAP);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is not available", e);
        }
    }
}
