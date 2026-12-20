package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Process;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.pa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1814pa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f18230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p080f0.a f18231b = new p080f0.a();

    public static boolean a() {
        if (f18230a == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                f18230a = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object objInvoke = Process.class.getMethod("isIsolated", null).invoke(Process.class, null);
                    objInvoke.getClass();
                    f18230a = (Boolean) objInvoke;
                } catch (ReflectiveOperationException unused) {
                    f18230a = Boolean.FALSE;
                }
            }
        }
        return f18230a.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized Uri b() {
        p080f0.a aVar = f18231b;
        Uri uri = (Uri) aVar.get("com.google.android.gms.measurement");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
        aVar.put("com.google.android.gms.measurement", uri2);
        return uri2;
    }

    public static String c(Context context, String str) {
        if (str.contains("#")) {
            throw new IllegalArgumentException("The passed in package cannot already have a subpackage: ".concat(str));
        }
        String packageName = context.getPackageName();
        StringBuilder sb2 = new StringBuilder(str.length() + 1 + String.valueOf(packageName).length());
        sb2.append(str);
        sb2.append('#');
        sb2.append(packageName);
        return sb2.toString();
    }
}
