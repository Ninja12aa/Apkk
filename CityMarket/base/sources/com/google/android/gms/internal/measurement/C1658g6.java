package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1658g6 extends AbstractRunnableC1692i6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BinderC1708j6 f18022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1860s6 f18023f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1658g6(C1860s6 c1860s6, BinderC1708j6 binderC1708j6) {
        super(c1860s6, true);
        this.f18022e = binderC1708j6;
        Objects.requireNonNull(c1860s6);
        this.f18023f = c1860s6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void a() {
        InterfaceC1758m5 interfaceC1758m5 = this.f18023f.f18342g;
        C3247p.h(interfaceC1758m5);
        interfaceC1758m5.registerOnMeasurementEventListener(this.f18022e);
    }
}
