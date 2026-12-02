package com.google.android.gms.internal.auth;

import android.net.Uri;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0808o {

    /* renamed from: a, reason: collision with root package name */
    public static final Y.f f6653a = new Y.k(0);

    public static synchronized Uri a() {
        synchronized (AbstractC0808o.class) {
            Y.f fVar = f6653a;
            Uri uri = (Uri) fVar.get("com.google.android.gms.auth_account");
            if (uri == null) {
                Uri parse = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));
                fVar.put("com.google.android.gms.auth_account", parse);
                return parse;
            }
            return uri;
        }
    }
}
