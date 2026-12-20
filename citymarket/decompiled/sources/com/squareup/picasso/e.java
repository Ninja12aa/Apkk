package com.squareup.picasso;

import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.picasso.p;
import com.squareup.picasso.t;
import java.io.InputStream;

/* loaded from: classes3.dex */
class e extends t {

    /* renamed from: a, reason: collision with root package name */
    final Context f25859a;

    e(Context context) {
        this.f25859a = context;
    }

    @Override // com.squareup.picasso.t
    public boolean c(r rVar) {
        return FirebaseAnalytics.Param.CONTENT.equals(rVar.f25959d.getScheme());
    }

    @Override // com.squareup.picasso.t
    public t.a f(r rVar, int i10) {
        return new t.a(kb.q.k(j(rVar)), p.e.DISK);
    }

    InputStream j(r rVar) {
        return this.f25859a.getContentResolver().openInputStream(rVar.f25959d);
    }
}
