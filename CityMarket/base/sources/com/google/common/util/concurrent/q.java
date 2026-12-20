package com.google.common.util.concurrent;

import com.google.common.collect.AbstractC2392p;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ForwardingFuture.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class q<V> extends AbstractC2392p implements Future<V> {
    public boolean cancel(boolean z10) {
        return d().cancel(z10);
    }

    @Override // com.google.common.collect.AbstractC2392p
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public abstract ListenableFuture d();

    @Override // java.util.concurrent.Future
    public final V get() {
        return d().get();
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) {
        return d().get(j10, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return d().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return d().isDone();
    }
}
