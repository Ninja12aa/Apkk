package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1776n6 extends AbstractRunnableC1692i6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B5 f18176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1843r6 f18177f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1776n6(C1843r6 c1843r6, B5 b10) {
        super(c1843r6.f18302a, true);
        this.f18176e = b10;
        Objects.requireNonNull(c1843r6);
        this.f18177f = c1843r6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void a() {
        InterfaceC1758m5 interfaceC1758m5 = this.f18177f.f18302a.f18342g;
        C3247p.h(interfaceC1758m5);
        interfaceC1758m5.onActivityPausedByScionActivityInfo(this.f18176e, this.f18063b);
    }
}
