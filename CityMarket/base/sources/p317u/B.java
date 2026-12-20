package p317u;

import android.content.pm.PackageManager;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: PackageUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class B {
    private B() {
    }

    public static boolean a(@NonNull PackageManager packageManager) {
        return packageManager.hasSystemFeature("android.hardware.fingerprint");
    }
}
