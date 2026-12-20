package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Z5 extends AbstractRunnableC1692i6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f17860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f17861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1860s6 f17862g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z5(C1860s6 c1860s6, boolean z10, int i10, String str, Object obj, Object obj2, Object obj3) {
        super(c1860s6, false);
        this.f17860e = str;
        this.f17861f = obj;
        Objects.requireNonNull(c1860s6);
        this.f17862g = c1860s6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void a() {
        InterfaceC1758m5 interfaceC1758m5 = this.f17862g.f18342g;
        C3247p.h(interfaceC1758m5);
        interfaceC1758m5.logHealthData(5, this.f17860e, A5.c.U3(this.f17861f), A5.c.U3(null), A5.c.U3(null));
    }
}
