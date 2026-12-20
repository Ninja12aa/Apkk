package p370x5;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import p227o5.C3132i;
import p227o5.C3133j;
import p402z5.c;
import p402z5.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    private g() {
    }

    public static boolean a(@NonNull Context context, int i10) {
        if (b(context, i10, "com.google.android.gms")) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                C3133j c3133jA = C3133j.a(context);
                c3133jA.getClass();
                if (packageInfo == null) {
                    return false;
                }
                if (!C3133j.c(packageInfo, false)) {
                    if (!C3133j.c(packageInfo, true)) {
                        return false;
                    }
                    if (!C3132i.a(c3133jA.f33911a)) {
                        Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                        return false;
                    }
                }
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
                if (Log.isLoggable("UidVerifier", 3)) {
                    Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
                }
            }
        }
        return false;
    }

    public static boolean b(@NonNull Context context, int i10, @NonNull String str) {
        c cVarA = d.a(context);
        cVarA.getClass();
        try {
            AppOpsManager appOpsManager = (AppOpsManager) cVarA.f38254a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i10, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }
}
