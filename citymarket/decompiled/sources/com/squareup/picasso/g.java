package com.squareup.picasso;

import android.content.Context;
import android.net.Uri;
import com.squareup.picasso.p;
import com.squareup.picasso.t;

/* loaded from: classes3.dex */
class g extends e {
    g(Context context) {
        super(context);
    }

    static int k(Uri uri) {
        return new e0.a(uri.getPath()).f("Orientation", 1);
    }

    @Override // com.squareup.picasso.e, com.squareup.picasso.t
    public boolean c(r rVar) {
        return "file".equals(rVar.f25959d.getScheme());
    }

    @Override // com.squareup.picasso.e, com.squareup.picasso.t
    public t.a f(r rVar, int i10) {
        return new t.a(null, kb.q.k(j(rVar)), p.e.DISK, k(rVar.f25959d));
    }
}
