package p317u;

import android.app.KeyguardManager;
import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: KeyguardUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class A {
    private A() {
    }

    public static KeyguardManager a(@NonNull Context context) {
        return (KeyguardManager) context.getSystemService(KeyguardManager.class);
    }

    public static boolean b(@NonNull KeyguardManager keyguardManager) {
        return keyguardManager.isDeviceSecure();
    }
}
