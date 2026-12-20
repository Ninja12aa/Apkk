package p370x5;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f37342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f37343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f37344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Boolean f37345d;

    private c() {
    }

    @TargetApi(26)
    public static boolean a(@NonNull Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f37342a == null) {
            f37342a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        f37342a.booleanValue();
        if (f37343b == null) {
            f37343b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f37343b.booleanValue() && Build.VERSION.SDK_INT >= 30;
    }
}
