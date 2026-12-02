package com.google.android.gms.internal.auth;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0807n {

    /* renamed from: a, reason: collision with root package name */
    public static volatile AbstractC0812t f6646a = C0811s.f6667H;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f6647b = new Object();

    /* JADX WARN: Can't wrap try/catch for region: R(11:18|(8:20|(1:22)(1:31)|23|(1:25)|27|28|29|30)|32|33|34|35|(1:37)|27|28|29|30) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0077, code lost:
    
        if ("com.google.android.gms".equals(r0.packageName) != false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(Context context, Uri uri) {
        int i6;
        String authority = uri.getAuthority();
        boolean z3 = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            Log.e("PhenotypeClientHelper", String.valueOf(authority).concat(" is an unsupported authority. Only com.google.android.gms.phenotype authority is supported."));
            return false;
        }
        if (f6646a.b()) {
            return ((Boolean) f6646a.a()).booleanValue();
        }
        synchronized (f6647b) {
            try {
                if (f6646a.b()) {
                    return ((Boolean) f6646a.a()).booleanValue();
                }
                if (!"com.google.android.gms".equals(context.getPackageName())) {
                    PackageManager packageManager = context.getPackageManager();
                    if (Build.VERSION.SDK_INT < 29) {
                        i6 = 0;
                    } else {
                        i6 = 268435456;
                    }
                    ProviderInfo resolveContentProvider = packageManager.resolveContentProvider("com.google.android.gms.phenotype", i6);
                    if (resolveContentProvider != null) {
                    }
                    f6646a = new C0813u(Boolean.valueOf(z3));
                    return ((Boolean) f6646a.a()).booleanValue();
                }
                if ((context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0) {
                    z3 = true;
                }
                f6646a = new C0813u(Boolean.valueOf(z3));
                return ((Boolean) f6646a.a()).booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
