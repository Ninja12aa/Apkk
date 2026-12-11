package com.google.android.gms.internal.measurement;

import B.C0028p;
import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.measurement.s5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0952s5 {
    public static final Object j = new Object();

    /* renamed from: k, reason: collision with root package name */
    public static final AtomicReference f7547k = new AtomicReference();

    /* renamed from: l, reason: collision with root package name */
    public static volatile C0952s5 f7548l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final m3.j f7549m = X2.G4.a(C0833g0.f7335X);

    /* renamed from: a, reason: collision with root package name */
    public final B.B0 f7550a = new B.B0(24);

    /* renamed from: b, reason: collision with root package name */
    public final Context f7551b;

    /* renamed from: c, reason: collision with root package name */
    public final m3.j f7552c;

    /* renamed from: d, reason: collision with root package name */
    public final m3.j f7553d;

    /* renamed from: e, reason: collision with root package name */
    public final m3.j f7554e;

    /* renamed from: f, reason: collision with root package name */
    public final m3.j f7555f;

    /* renamed from: g, reason: collision with root package name */
    public final Q6 f7556g;

    /* renamed from: h, reason: collision with root package name */
    public final m3.j f7557h;

    /* renamed from: i, reason: collision with root package name */
    public final E6 f7558i;

    public C0952s5(Context context, m3.j jVar, m3.j jVar2, C0943r5 c0943r5, m3.j jVar3, C0943r5 c0943r52) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        jVar.getClass();
        jVar2.getClass();
        c0943r5.getClass();
        jVar3.getClass();
        c0943r52.getClass();
        m3.j a3 = X2.G4.a(jVar);
        m3.j a6 = X2.G4.a(jVar2);
        m3.j a7 = X2.G4.a(new P2(12, c0943r5));
        m3.j a8 = X2.G4.a(jVar3);
        m3.j a9 = X2.G4.a(c0943r52);
        this.f7551b = applicationContext;
        this.f7552c = a3;
        this.f7553d = a6;
        this.f7554e = a7;
        this.f7555f = a8;
        this.f7556g = new Q6(applicationContext, a3, a8, a6);
        this.f7557h = a9;
        this.f7558i = new E6(applicationContext, a3, a7, a6);
    }

    public static void b() {
        synchronized (AbstractC0868j5.f7398c) {
        }
        if (f7547k.get() == null && AbstractC0868j5.f7399d == null) {
            AbstractC0868j5.f7399d = new C0028p(4);
        }
    }

    public final r3.S a() {
        return (r3.S) this.f7552c.get();
    }
}
