package o4;

import M1.C0153z;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1502c {

    /* renamed from: a, reason: collision with root package name */
    public static final C0153z f12196a = new C0153z("CommonUtils", "");

    public static String a(Context context) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException e5) {
            String concat = "Exception thrown when trying to get app version ".concat(e5.toString());
            C0153z c0153z = f12196a;
            if (Log.isLoggable(c0153z.f2105a, 6)) {
                Log.e("CommonUtils", c0153z.c(concat));
                return "";
            }
            return "";
        }
    }
}
