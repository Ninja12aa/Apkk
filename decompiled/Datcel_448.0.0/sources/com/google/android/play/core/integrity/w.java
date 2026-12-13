package com.google.android.play.core.integrity;

import android.content.Context;

/* loaded from: classes.dex */
final class w implements aw {

    /* renamed from: a, reason: collision with root package name */
    private final w f10738a = this;

    /* renamed from: b, reason: collision with root package name */
    private final v4.i f10739b;

    /* renamed from: c, reason: collision with root package name */
    private final v4.i f10740c;

    /* renamed from: d, reason: collision with root package name */
    private final v4.i f10741d;

    /* renamed from: e, reason: collision with root package name */
    private final v4.i f10742e;

    /* renamed from: f, reason: collision with root package name */
    private final v4.i f10743f;

    /* renamed from: g, reason: collision with root package name */
    private final v4.i f10744g;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            throw new NullPointerException("instance cannot be null");
        }
        u3.k kVar = new u3.k(context, (byte) 0);
        this.f10739b = kVar;
        bcVar = bb.f10675a;
        v4.g b9 = v4.g.b(bcVar);
        this.f10740c = b9;
        oVar = n.f10729a;
        au auVar = new au(kVar, oVar);
        this.f10741d = auVar;
        oVar2 = n.f10729a;
        v4.g b10 = v4.g.b(new bp(kVar, b9, auVar, oVar2));
        this.f10742e = b10;
        v4.g b11 = v4.g.b(new bu(b10));
        this.f10743f = b11;
        this.f10744g = v4.g.b(new ba(b10, b11));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f10744g.a();
    }
}
