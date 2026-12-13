package t;

import android.hardware.biometrics.BiometricPrompt;

/* loaded from: classes.dex */
public abstract class m {
    public static void a(BiometricPrompt.Builder builder, int i9) {
        builder.setAllowedAuthenticators(i9);
    }
}
