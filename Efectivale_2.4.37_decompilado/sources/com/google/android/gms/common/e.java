package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e {

    /* renamed from: c, reason: collision with root package name */
    private static e f7347c;

    /* renamed from: a, reason: collision with root package name */
    private final Context f7348a;

    /* renamed from: b, reason: collision with root package name */
    private volatile String f7349b;

    public e(Context context) {
        this.f7348a = context.getApplicationContext();
    }

    public static e a(Context context) {
        t1.e.m(context);
        synchronized (e.class) {
            try {
                if (f7347c == null) {
                    r.d(context);
                    f7347c = new e(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f7347c;
    }

    static final n d(PackageInfo packageInfo, n... nVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            o oVar = new o(packageInfo.signatures[0].toByteArray());
            for (int i6 = 0; i6 < nVarArr.length; i6++) {
                if (nVarArr[i6].equals(oVar)) {
                    return nVarArr[i6];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0047 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean e(PackageInfo packageInfo, boolean z6) {
        PackageInfo packageInfo2;
        n d6;
        if (z6) {
            if (packageInfo != null) {
                if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                    ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                    if (applicationInfo == null || (applicationInfo.flags & 129) == 0) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                }
            } else {
                packageInfo2 = null;
                if (packageInfo != null && packageInfo2.signatures != null) {
                    if (!z6) {
                        d6 = d(packageInfo2, q.f7518a);
                    } else {
                        d6 = d(packageInfo2, q.f7518a[0]);
                    }
                    if (d6 == null) {
                        return true;
                    }
                }
                return false;
            }
        }
        packageInfo2 = packageInfo;
        if (packageInfo != null) {
            if (!z6) {
            }
            if (d6 == null) {
            }
        }
        return false;
    }

    private final w f(String str, boolean z6, boolean z7) {
        w c7;
        ApplicationInfo applicationInfo;
        if (str == null) {
            return w.c("null pkg");
        }
        if (!str.equals(this.f7349b)) {
            if (r.e()) {
                c7 = r.b(str, d.f(this.f7348a), false, false);
            } else {
                try {
                    PackageInfo packageInfo = this.f7348a.getPackageManager().getPackageInfo(str, 64);
                    boolean f6 = d.f(this.f7348a);
                    if (packageInfo == null) {
                        c7 = w.c("null pkg");
                    } else {
                        Signature[] signatureArr = packageInfo.signatures;
                        if (signatureArr != null && signatureArr.length == 1) {
                            o oVar = new o(packageInfo.signatures[0].toByteArray());
                            String str2 = packageInfo.packageName;
                            w a7 = r.a(str2, oVar, f6, false);
                            if (a7.f7581a && (applicationInfo = packageInfo.applicationInfo) != null && (applicationInfo.flags & 2) != 0 && r.a(str2, oVar, false, true).f7581a) {
                                c7 = w.c("debuggable release cert app rejected");
                            } else {
                                c7 = a7;
                            }
                        } else {
                            c7 = w.c("single cert required");
                        }
                    }
                } catch (PackageManager.NameNotFoundException e6) {
                    return w.d("no pkg ".concat(str), e6);
                }
            }
            if (c7.f7581a) {
                this.f7349b = str;
            }
            return c7;
        }
        return w.b();
    }

    public boolean b(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (e(packageInfo, false)) {
            return true;
        }
        if (e(packageInfo, true)) {
            if (d.f(this.f7348a)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    public boolean c(int i6) {
        w c7;
        int length;
        String[] packagesForUid = this.f7348a.getPackageManager().getPackagesForUid(i6);
        if (packagesForUid != null && (length = packagesForUid.length) != 0) {
            c7 = null;
            int i7 = 0;
            while (true) {
                if (i7 < length) {
                    c7 = f(packagesForUid[i7], false, false);
                    if (c7.f7581a) {
                        break;
                    }
                    i7++;
                } else {
                    t1.e.m(c7);
                    break;
                }
            }
        } else {
            c7 = w.c("no pkgs");
        }
        c7.e();
        return c7.f7581a;
    }
}
