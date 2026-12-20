package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1668h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1651g f18033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC1685i f18034b;

    public RunnableC1668h(AbstractC1685i abstractC1685i, InterfaceC1651g interfaceC1651g) {
        this.f18033a = interfaceC1651g;
        Objects.requireNonNull(abstractC1685i);
        this.f18034b = abstractC1685i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18034b.f18055a.remove(this.f18033a);
    }
}
