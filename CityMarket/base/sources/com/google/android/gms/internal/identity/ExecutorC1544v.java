package com.google.android.gms.internal.identity;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC1544v implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ExecutorC1544v f17259a = new ExecutorC1544v();

    private /* synthetic */ ExecutorC1544v() {
    }

    @Override // java.util.concurrent.Executor
    public final /* synthetic */ void execute(Runnable runnable) {
        runnable.run();
    }
}
