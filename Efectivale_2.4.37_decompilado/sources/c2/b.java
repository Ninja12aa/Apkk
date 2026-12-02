package c2;

import a2.m;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    protected final Context f5702a;

    public b(Context context) {
        this.f5702a = context;
    }

    public int a(String str) {
        return this.f5702a.checkCallingOrSelfPermission(str);
    }

    public int b(String str, String str2) {
        return this.f5702a.getPackageManager().checkPermission(str, str2);
    }

    public ApplicationInfo c(String str, int i6) {
        return this.f5702a.getPackageManager().getApplicationInfo(str, i6);
    }

    public CharSequence d(String str) {
        Context context = this.f5702a;
        return context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0));
    }

    public PackageInfo e(String str, int i6) {
        return this.f5702a.getPackageManager().getPackageInfo(str, i6);
    }

    public boolean f() {
        String nameForUid;
        if (Binder.getCallingUid() == Process.myUid()) {
            return a.a(this.f5702a);
        }
        if (m.h() && (nameForUid = this.f5702a.getPackageManager().getNameForUid(Binder.getCallingUid())) != null) {
            return this.f5702a.getPackageManager().isInstantApp(nameForUid);
        }
        return false;
    }

    public final boolean g(int i6, String str) {
        if (m.d()) {
            try {
                AppOpsManager appOpsManager = (AppOpsManager) this.f5702a.getSystemService("appops");
                if (appOpsManager != null) {
                    appOpsManager.checkPackage(i6, str);
                    return true;
                }
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            } catch (SecurityException unused) {
                return false;
            }
        }
        String[] packagesForUid = this.f5702a.getPackageManager().getPackagesForUid(i6);
        if (str != null && packagesForUid != null) {
            for (String str2 : packagesForUid) {
                if (str.equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
