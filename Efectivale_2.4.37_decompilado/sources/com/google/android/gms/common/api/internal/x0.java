package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.ListenerHolder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class x0 extends s0 {

    /* renamed from: c, reason: collision with root package name */
    public final ListenerHolder.a f7311c;

    public x0(ListenerHolder.a aVar, com.google.android.gms.tasks.d dVar) {
        super(4, dVar);
        this.f7311c = aVar;
    }

    @Override // r1.o
    public final boolean f(k0 k0Var) {
        android.support.v4.media.session.a.a(k0Var.t().get(this.f7311c));
        return false;
    }

    @Override // r1.o
    public final Feature[] g(k0 k0Var) {
        android.support.v4.media.session.a.a(k0Var.t().get(this.f7311c));
        return null;
    }

    @Override // com.google.android.gms.common.api.internal.s0
    public final void h(k0 k0Var) {
        android.support.v4.media.session.a.a(k0Var.t().remove(this.f7311c));
        this.f7277b.e(Boolean.FALSE);
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final /* bridge */ /* synthetic */ void d(h hVar, boolean z6) {
    }
}
