package t;

import android.hardware.biometrics.BiometricPrompt;

/* loaded from: classes.dex */
public abstract class l {
    public static void a(BiometricPrompt.Builder builder, boolean z8) {
        builder.setConfirmationRequired(z8);
    }

    public static void b(BiometricPrompt.Builder builder, boolean z8) {
        builder.setDeviceCredentialAllowed(z8);
    }
}
