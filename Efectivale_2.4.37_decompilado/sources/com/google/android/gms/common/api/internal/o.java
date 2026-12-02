package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class o extends c0 {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ ConnectionResult f7256b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ q f7257c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, zabf zabfVar, ConnectionResult connectionResult) {
        super(zabfVar);
        this.f7257c = qVar;
        this.f7256b = connectionResult;
    }

    @Override // com.google.android.gms.common.api.internal.c0
    public final void a() {
        this.f7257c.f7267f.k(this.f7256b);
    }
}
