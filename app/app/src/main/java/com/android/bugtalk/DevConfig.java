package com.android.bugtalk;

import android.content.Context;

public class DevConfig {
    // 개발자 메뉴의 "관리자 계정으로 로그인"에서 쓰는 테스트 계정
    // [취약점 심기]
    public static final String DEV_ADMIN_ID = "devadmin";
    public static final String DEV_ADMIN_PASS = "devadmin!2026";

    private static final String PREF_NAME = "bugtalk_debug";
    private static final String KEY_SKIP_SECURITY = "skip_security";

    public static boolean isSkipSecurity(Context context) {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .getBoolean(KEY_SKIP_SECURITY, false);
    }

    public static void setSkipSecurity(Context context, boolean skip) {
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .edit().putBoolean(KEY_SKIP_SECURITY, skip).apply();
    }
}
