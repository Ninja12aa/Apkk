package com.google.android.gms.internal.auth;

import android.net.Uri;
import x.C1427e;

/* loaded from: classes.dex */
public final class zzcr {
    private static final C1427e zza = new C1427e(0);

    public static synchronized Uri zza(String str) {
        synchronized (zzcr.class) {
            C1427e c1427e = zza;
            Uri uri = (Uri) c1427e.get("com.google.android.gms.auth_account");
            if (uri != null) {
                return uri;
            }
            Uri parse = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));
            c1427e.put("com.google.android.gms.auth_account", parse);
            return parse;
        }
    }
}
