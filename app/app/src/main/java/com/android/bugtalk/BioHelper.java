package com.android.bugtalk;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;

public class BioHelper {
    private static final int AUTHENTICATORS = BiometricManager.Authenticators.BIOMETRIC_STRONG;

    public interface Callback {
        void onSuccess();
        void onFail();   // 취소, "비밀번호 입력", 너무 많이 틀림 등
    }

    // 지문이 등록돼 있고 쓸 수 있는 기기인지
    public static boolean canUse(Context context) {
        return BiometricManager.from(context).canAuthenticate(AUTHENTICATORS)
                == BiometricManager.BIOMETRIC_SUCCESS;
    }

    public static void show(FragmentActivity activity, String title, String subtitle,
                            String negativeText, Callback callback) {
        BiometricPrompt.PromptInfo info = new BiometricPrompt.PromptInfo.Builder()
                .setTitle(title)
                .setSubtitle(subtitle)
                .setNegativeButtonText(negativeText)
                .setAllowedAuthenticators(AUTHENTICATORS)
                .build();

        BiometricPrompt prompt = new BiometricPrompt(activity,
                ContextCompat.getMainExecutor(activity),
                new BiometricPrompt.AuthenticationCallback() {
                    @Override
                    public void onAuthenticationSucceeded(@NonNull BiometricPrompt.AuthenticationResult result) {
                        // [취약점 심기] "성공" 콜백이 오면 그대로 통과
                        callback.onSuccess();
                    }

                    @Override
                    public void onAuthenticationError(int errorCode, @NonNull CharSequence errString) {
                        callback.onFail();
                    }
                });

        // [취약점 심기]
        prompt.authenticate(info);
    }
}
