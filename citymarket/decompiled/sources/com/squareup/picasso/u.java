package com.squareup.picasso;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.squareup.picasso.p;
import com.squareup.picasso.t;

/* loaded from: classes3.dex */
class u extends t {

    /* renamed from: a, reason: collision with root package name */
    private final Context f26005a;

    u(Context context) {
        this.f26005a = context;
    }

    private static Bitmap j(Resources resources, int i10, r rVar) {
        BitmapFactory.Options d10 = t.d(rVar);
        if (t.g(d10)) {
            BitmapFactory.decodeResource(resources, i10, d10);
            t.b(rVar.f25963h, rVar.f25964i, d10, rVar);
        }
        return BitmapFactory.decodeResource(resources, i10, d10);
    }

    @Override // com.squareup.picasso.t
    public boolean c(r rVar) {
        if (rVar.f25960e != 0) {
            return true;
        }
        return "android.resource".equals(rVar.f25959d.getScheme());
    }

    @Override // com.squareup.picasso.t
    public t.a f(r rVar, int i10) {
        Resources m10 = w.m(this.f26005a, rVar);
        return new t.a(j(m10, w.l(m10, rVar), rVar), p.e.DISK);
    }
}
