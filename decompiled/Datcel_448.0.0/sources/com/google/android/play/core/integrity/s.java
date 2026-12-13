package com.google.android.play.core.integrity;

import android.content.Context;

/* loaded from: classes.dex */
final class s {

    /* renamed from: a, reason: collision with root package name */
    private final s f10731a = this;

    /* renamed from: b, reason: collision with root package name */
    private final v4.i f10732b;

    /* renamed from: c, reason: collision with root package name */
    private final v4.i f10733c;

    /* renamed from: d, reason: collision with root package name */
    private final v4.i f10734d;

    /* renamed from: e, reason: collision with root package name */
    private final v4.i f10735e;

    /* renamed from: f, reason: collision with root package name */
    private final v4.i f10736f;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            throw new NullPointerException("instance cannot be null");
        }
        u3.k kVar = new u3.k(context, (byte) 0);
        this.f10732b = kVar;
        adVar = ac.f10622a;
        v4.g b9 = v4.g.b(adVar);
        this.f10733c = b9;
        mVar = l.f10724a;
        au auVar = new au(kVar, mVar);
        this.f10734d = auVar;
        mVar2 = l.f10724a;
        v4.g b10 = v4.g.b(new al(kVar, b9, auVar, mVar2));
        this.f10735e = b10;
        this.f10736f = v4.g.b(new ab(b10));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.f10736f.a();
    }
}
