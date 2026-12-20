package com.google.firebase.crashlytics.internal.common;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: ExecutorUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class I implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f21517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f21518b;

    /* JADX INFO: compiled from: ExecutorUtils.java */
    public class a extends AbstractRunnableC2436d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f21519a;

        public a(I i10, Runnable runnable) {
            this.f21519a = runnable;
        }

        @Override // com.google.firebase.crashlytics.internal.common.AbstractRunnableC2436d
        public final void a() {
            this.f21519a.run();
        }
    }

    public I(String str, AtomicLong atomicLong) {
        this.f21517a = str;
        this.f21518b = atomicLong;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = Executors.defaultThreadFactory().newThread(new a(this, runnable));
        threadNewThread.setName(this.f21517a + this.f21518b.getAndIncrement());
        return threadNewThread;
    }
}
