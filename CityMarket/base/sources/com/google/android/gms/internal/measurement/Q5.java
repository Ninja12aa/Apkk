package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Q5 extends AbstractBinderC1842r5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f17648e;

    public Q5(R5 r10, Runnable runnable) {
        this.f17648e = runnable;
        Objects.requireNonNull(r10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1859s5
    public final void zze() {
        this.f17648e.run();
    }
}
