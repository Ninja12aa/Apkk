package C2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f684a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f685b;

    /* renamed from: c, reason: collision with root package name */
    public static Boolean f686c;

    /* renamed from: d, reason: collision with root package name */
    public static Boolean f687d;

    /* renamed from: e, reason: collision with root package name */
    public static Boolean f688e;

    public static boolean a() {
        if (Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        return false;
    }

    public static boolean b(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f685b == null) {
            f685b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        f685b.booleanValue();
        if (f686c == null) {
            f686c = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        if (f686c.booleanValue()) {
            if (!a() || Build.VERSION.SDK_INT >= 30) {
                return true;
            }
            return false;
        }
        return false;
    }
}
