package com.google.android.gms.internal.measurement;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.jf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1717jf implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.common.util.concurrent.i f18106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Executor f18107b;

    public RunnableC1717jf(com.google.common.util.concurrent.i iVar, Executor executor) {
        iVar.getClass();
        this.f18106a = iVar;
        executor.getClass();
        this.f18107b = executor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18106a = null;
        this.f18107b = null;
    }
}
