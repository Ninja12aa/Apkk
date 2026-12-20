package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.squareup.picasso.p;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
abstract class a {

    /* renamed from: a, reason: collision with root package name */
    final p f25816a;

    /* renamed from: b, reason: collision with root package name */
    final r f25817b;

    /* renamed from: c, reason: collision with root package name */
    final WeakReference f25818c;

    /* renamed from: d, reason: collision with root package name */
    final boolean f25819d;

    /* renamed from: e, reason: collision with root package name */
    final int f25820e;

    /* renamed from: f, reason: collision with root package name */
    final int f25821f;

    /* renamed from: g, reason: collision with root package name */
    final int f25822g;

    /* renamed from: h, reason: collision with root package name */
    final Drawable f25823h;

    /* renamed from: i, reason: collision with root package name */
    final String f25824i;

    /* renamed from: j, reason: collision with root package name */
    final Object f25825j;

    /* renamed from: k, reason: collision with root package name */
    boolean f25826k;

    /* renamed from: l, reason: collision with root package name */
    boolean f25827l;

    /* renamed from: com.squareup.picasso.a$a, reason: collision with other inner class name */
    static class C0182a extends WeakReference {

        /* renamed from: a, reason: collision with root package name */
        final a f25828a;

        C0182a(a aVar, Object obj, ReferenceQueue referenceQueue) {
            super(obj, referenceQueue);
            this.f25828a = aVar;
        }
    }

    a(p pVar, Object obj, r rVar, int i10, int i11, int i12, Drawable drawable, String str, Object obj2, boolean z10) {
        this.f25816a = pVar;
        this.f25817b = rVar;
        this.f25818c = obj == null ? null : new C0182a(this, obj, pVar.f25926j);
        this.f25820e = i10;
        this.f25821f = i11;
        this.f25819d = z10;
        this.f25822g = i12;
        this.f25823h = drawable;
        this.f25824i = str;
        this.f25825j = obj2 == null ? this : obj2;
    }

    void a() {
        this.f25827l = true;
    }

    abstract void b(Bitmap bitmap, p.e eVar);

    abstract void c(Exception exc);

    String d() {
        return this.f25824i;
    }

    int e() {
        return this.f25820e;
    }

    int f() {
        return this.f25821f;
    }

    p g() {
        return this.f25816a;
    }

    p.f h() {
        return this.f25817b.f25975t;
    }

    r i() {
        return this.f25817b;
    }

    Object j() {
        return this.f25825j;
    }

    Object k() {
        WeakReference weakReference = this.f25818c;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    boolean l() {
        return this.f25827l;
    }

    boolean m() {
        return this.f25826k;
    }
}
