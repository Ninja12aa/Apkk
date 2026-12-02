package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class o extends IStatusCallback.a {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Object f7659b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.d f7660e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(v vVar, Object obj, com.google.android.gms.tasks.d dVar) {
        this.f7659b = obj;
        this.f7660e = dVar;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void C(Status status) {
        r1.e.b(status, this.f7659b, this.f7660e);
    }
}
