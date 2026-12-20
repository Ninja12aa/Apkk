package com.squareup.picasso;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.squareup.picasso.p;
import com.squareup.picasso.t;

/* loaded from: classes3.dex */
class b extends t {

    /* renamed from: d, reason: collision with root package name */
    private static final int f25829d = 22;

    /* renamed from: a, reason: collision with root package name */
    private final Context f25830a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f25831b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private AssetManager f25832c;

    b(Context context) {
        this.f25830a = context;
    }

    static String j(r rVar) {
        return rVar.f25959d.toString().substring(f25829d);
    }

    @Override // com.squareup.picasso.t
    public boolean c(r rVar) {
        Uri uri = rVar.f25959d;
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    @Override // com.squareup.picasso.t
    public t.a f(r rVar, int i10) {
        if (this.f25832c == null) {
            synchronized (this.f25831b) {
                try {
                    if (this.f25832c == null) {
                        this.f25832c = this.f25830a.getAssets();
                    }
                } finally {
                }
            }
        }
        return new t.a(kb.q.k(this.f25832c.open(j(rVar))), p.e.DISK);
    }
}
