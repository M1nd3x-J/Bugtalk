package com.android.bugtalk;

import android.content.Context;
import android.content.SharedPreferences;

public class BioStore {
    private static final String PREF_NAME = "bugtalk_bio";
    private static final String KEY_ENABLED = "enabled";
    private static final String KEY_ID = "user_id";
    private static final String KEY_PASS = "user_pass";

    private final SharedPreferences prefs;

    public BioStore(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    // [취약점 심기]
    public void enable(String id, String pass) {
        prefs.edit()
                .putBoolean(KEY_ENABLED, true)
                .putString(KEY_ID, id)
                .putString(KEY_PASS, CryptoUtil.encrypt(pass))
                .apply();
    }

    public boolean isEnabled() {
        return prefs.getBoolean(KEY_ENABLED, false);
    }

    // 내 정보에서 스위치를 보여 줄 때: 지금 로그인한 계정으로 켜 뒀는지
    public boolean isEnabledFor(String id) {
        return isEnabled() && id != null && id.equals(getUserId());
    }

    public String getUserId() {
        return prefs.getString(KEY_ID, null);
    }

    public String getUserPass() {
        String saved = prefs.getString(KEY_PASS, null);
        return (saved != null) ? CryptoUtil.decrypt(saved) : null;
    }

    public void clear() {
        prefs.edit().clear().apply();
    }
}
