package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: MoreExecutors.java */
/* JADX INFO: loaded from: classes.dex */
public class B implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Executor f20980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC2403b f20981b;

    public B(Executor executor, AbstractC2403b abstractC2403b) {
        this.f20980a = executor;
        this.f20981b = abstractC2403b;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        try {
            this.f20980a.execute(runnable);
        } catch (RejectedExecutionException e10) {
            this.f20981b.o(e10);
        }
    }
}
