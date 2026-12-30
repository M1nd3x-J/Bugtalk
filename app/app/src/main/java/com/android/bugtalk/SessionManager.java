package com.android.bugtalk;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME = "bugtalk_prefs";
    private static final String KEY_AUTO_LOGIN = "auto_login";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_USER_PASS = "user_pass";

    private final SharedPreferences prefs;

    public SessionManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void saveLogin(String id, String pass) {
        prefs.edit()
                .putBoolean(KEY_AUTO_LOGIN, true)
                .putString(KEY_USER_ID, id)
                .putString(KEY_USER_PASS, CryptoUtil.encrypt(pass))
                .apply();
    }

    public boolean isAutoLogin() {
        return prefs.getBoolean(KEY_AUTO_LOGIN, false);
    }

    public String getUserId() {
        return prefs.getString(KEY_USER_ID, null);
    }

    public String getUserPass() {
        String saved = prefs.getString(KEY_USER_PASS, null);
        return (saved != null) ? CryptoUtil.decrypt(saved) : null;
    }

    public void clear() {
        prefs.edit().clear().apply();
    }
}
