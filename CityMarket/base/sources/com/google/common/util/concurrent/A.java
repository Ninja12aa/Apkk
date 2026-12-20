package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ListeningScheduledExecutorService.java */
/* JADX INFO: loaded from: classes.dex */
public interface A extends ScheduledExecutorService, z {
    @Override // java.util.concurrent.ScheduledExecutorService
    C.b.a schedule(Runnable runnable, long j10, TimeUnit timeUnit);

    @Override // java.util.concurrent.ScheduledExecutorService
    C.b.a schedule(Callable callable, long j10, TimeUnit timeUnit);
}
