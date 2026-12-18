package androidx.core.app;

import android.os.Build;

/* loaded from: classes.dex */
public abstract class PendingIntentCompat {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int addMutabilityFlags(boolean z, int i) {
        int i2;
        if (!z) {
            i2 = 67108864;
        } else {
            if (Build.VERSION.SDK_INT < 31) {
                return i;
            }
            i2 = 33554432;
        }
        return i2 | i;
    }
}
