package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import h0.C1434e;
import u.AbstractC1781v;

/* renamed from: com.google.android.gms.internal.measurement.q5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0935q5 {

    /* renamed from: a, reason: collision with root package name */
    public static final C1434e f7515a = new C1434e(0);

    public static synchronized Uri a() {
        synchronized (AbstractC0935q5.class) {
            C1434e c1434e = f7515a;
            Uri uri = (Uri) c1434e.get("com.google.android.gms.measurement");
            if (uri != null) {
                return uri;
            }
            Uri parse = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
            c1434e.put("com.google.android.gms.measurement", parse);
            return parse;
        }
    }

    public static String b(Context context, String str) {
        if (str.contains("#")) {
            throw new IllegalArgumentException("The passed in package cannot already have a subpackage: ".concat(str));
        }
        String packageName = context.getPackageName();
        return AbstractC1781v.f(new StringBuilder(str.length() + 1 + String.valueOf(packageName).length()), str, "#", packageName);
    }
}
