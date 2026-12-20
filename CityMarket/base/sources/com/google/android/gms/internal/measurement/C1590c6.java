package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1590c6 extends AbstractRunnableC1692i6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BinderC1707j5 f17934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1860s6 f17935f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1590c6(C1860s6 c1860s6, BinderC1707j5 binderC1707j5) {
        super(c1860s6, true);
        this.f17934e = binderC1707j5;
        Objects.requireNonNull(c1860s6);
        this.f17935f = c1860s6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void a() {
        InterfaceC1758m5 interfaceC1758m5 = this.f17935f.f18342g;
        C3247p.h(interfaceC1758m5);
        interfaceC1758m5.getAppInstanceId(this.f17934e);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void b() {
        this.f17934e.s(null);
    }
}
