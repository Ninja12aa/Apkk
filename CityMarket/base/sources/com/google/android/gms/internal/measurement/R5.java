package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class R5 extends AbstractRunnableC1692i6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f17666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1860s6 f17667f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R5(C1860s6 c1860s6, Runnable runnable) {
        super(c1860s6, true);
        this.f17666e = runnable;
        Objects.requireNonNull(c1860s6);
        this.f17667f = c1860s6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void a() {
        InterfaceC1758m5 interfaceC1758m5 = this.f17667f.f18342g;
        C3247p.h(interfaceC1758m5);
        interfaceC1758m5.retrieveAndUploadBatches(new Q5(this, this.f17666e));
    }
}
