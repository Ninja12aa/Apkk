package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1810p6 extends AbstractRunnableC1692i6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B5 f18226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BinderC1707j5 f18227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1843r6 f18228g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1810p6(C1843r6 c1843r6, B5 b10, BinderC1707j5 binderC1707j5) {
        super(c1843r6.f18302a, true);
        this.f18226e = b10;
        this.f18227f = binderC1707j5;
        Objects.requireNonNull(c1843r6);
        this.f18228g = c1843r6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void a() {
        InterfaceC1758m5 interfaceC1758m5 = this.f18228g.f18302a.f18342g;
        C3247p.h(interfaceC1758m5);
        interfaceC1758m5.onActivitySaveInstanceStateByScionActivityInfo(this.f18226e, this.f18227f, this.f18063b);
    }
}
