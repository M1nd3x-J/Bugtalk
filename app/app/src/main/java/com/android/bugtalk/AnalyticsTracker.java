package com.android.bugtalk;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;

import androidx.annotation.NonNull;

import com.google.gson.Gson;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class AnalyticsTracker {
    private static final String TAG = "Analytics";
    // 통계 서버가 우리 앱인지 확인하는 키
    // [취약점 심기]
    private static final String ANALYTICS_KEY = "bt_analytics_7f3a91c2e8d54b06";
    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");
    private static final Gson gson = new Gson();

    public static void track(Context context, String event) {
        Map<String, Object> data = new HashMap<>();
        data.put("event", event);
        data.put("time", System.currentTimeMillis());
        data.put("app_version", BuildConfig.VERSION_NAME);
        data.put("model", Build.MODEL);
        data.put("os", Build.VERSION.RELEASE);

        // [취약점 심기]
        data.put("device_id", Settings.Secure.getString(
                context.getContentResolver(), Settings.Secure.ANDROID_ID));
        data.put("username", CurrentUser.username);
        data.put("email", CurrentUser.email);
        data.put("phone", CurrentUser.phone);

        String json = gson.toJson(data);   // Map → JSON 글자
        Log.d(TAG, json);

        Request request = new Request.Builder()
                .url(ApiClient.BASE_URL + "/api/analytics")
                .header("X-Analytics-Key", ANALYTICS_KEY)
                .post(RequestBody.create(json, JSON))
                .build();

        // 결과를 화면에 보여 줄 필요가 없어서 응답은 닫기만 해요
        ApiClient.getClient().newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.w(TAG, "send failed", e);
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) {
                response.close();
            }
        });
    }
}
