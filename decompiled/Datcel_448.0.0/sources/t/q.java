package t;

import android.hardware.biometrics.BiometricManager;

/* loaded from: classes.dex */
public abstract class q {
    public static int a(BiometricManager biometricManager, int i9) {
        return biometricManager.canAuthenticate(i9);
    }
}
