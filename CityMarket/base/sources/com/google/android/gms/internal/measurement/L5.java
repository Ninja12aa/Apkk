package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class L5 extends AbstractRunnableC1692i6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1860s6 f17543e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L5(C1860s6 c1860s6) {
        super(c1860s6, true);
        Objects.requireNonNull(c1860s6);
        this.f17543e = c1860s6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void a() {
        C1860s6 c1860s6 = this.f17543e;
        if (c1860s6.f18343h >= 170) {
            InterfaceC1758m5 interfaceC1758m5 = c1860s6.f18342g;
            C3247p.h(interfaceC1758m5);
            interfaceC1758m5.resetAnalyticsDataWithElapsedTime(this.f18062a, this.f18063b);
        } else {
            InterfaceC1758m5 interfaceC1758m6 = c1860s6.f18342g;
            C3247p.h(interfaceC1758m6);
            interfaceC1758m6.resetAnalyticsData(this.f18062a);
        }
    }
}
