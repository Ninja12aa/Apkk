package V8;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes3.dex */
public class f {
    public static String a(String str) {
        Context context = b.f8551a;
        if (context == null) {
            return "";
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (PackageManager.NameNotFoundException e10) {
            e.b("f", "getVersion NameNotFoundException : " + e10.getMessage());
            return "";
        } catch (Exception e11) {
            e.b("f", "getVersion: " + e11.getMessage());
            return "";
        } catch (Throwable unused) {
            e.b("f", "throwable");
            return "";
        }
    }
}
