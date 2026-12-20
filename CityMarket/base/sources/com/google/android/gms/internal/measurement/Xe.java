package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Xe implements InterfaceC1767me {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ye f17826a;

    public /* synthetic */ Xe(Ye ye2, byte[] bArr) {
        Objects.requireNonNull(ye2);
        this.f17826a = ye2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1767me
    public final com.google.common.util.concurrent.g.b a(final bg bgVar, final Executor executor) {
        return com.google.common.util.concurrent.t.e(com.google.common.util.concurrent.t.f(com.google.common.util.concurrent.t.d(this.f17826a.f17845e.a()), dg.b(new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.We
            @Override // com.google.common.util.concurrent.j
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return ((Ne) this.f17800a.f17826a.f17843c).a(bgVar, executor);
            }
        }), com.google.common.util.concurrent.C.a()), new com.google.common.base.h(null), com.google.common.util.concurrent.C.a());
    }
}
