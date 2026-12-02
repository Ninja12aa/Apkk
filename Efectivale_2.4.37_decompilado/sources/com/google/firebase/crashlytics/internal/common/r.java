package com.google.firebase.crashlytics.internal.common;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements ThreadFactory {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f10508b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ AtomicLong f10509e;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: com.google.firebase.crashlytics.internal.common.r$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0101a extends c {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Runnable f10510b;

            C0101a(Runnable runnable) {
                this.f10510b = runnable;
            }

            @Override // com.google.firebase.crashlytics.internal.common.c
            public void a() {
                this.f10510b.run();
            }
        }

        a(String str, AtomicLong atomicLong) {
            this.f10508b = str;
            this.f10509e = atomicLong;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread newThread = Executors.defaultThreadFactory().newThread(new C0101a(runnable));
            newThread.setName(this.f10508b + this.f10509e.getAndIncrement());
            return newThread;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b extends c {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f10512b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ ExecutorService f10513e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f10514f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ TimeUnit f10515g;

        b(String str, ExecutorService executorService, long j6, TimeUnit timeUnit) {
            this.f10512b = str;
            this.f10513e = executorService;
            this.f10514f = j6;
            this.f10515g = timeUnit;
        }

        @Override // com.google.firebase.crashlytics.internal.common.c
        public void a() {
            try {
                n3.e.f().b("Executing shutdown hook for " + this.f10512b);
                this.f10513e.shutdown();
                if (!this.f10513e.awaitTermination(this.f10514f, this.f10515g)) {
                    n3.e.f().b(this.f10512b + " did not shut down in the allocated time. Requesting immediate shutdown.");
                    this.f10513e.shutdownNow();
                }
            } catch (InterruptedException unused) {
                n3.e.f().b(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.f10512b));
                this.f10513e.shutdownNow();
            }
        }
    }

    private static void a(String str, ExecutorService executorService) {
        b(str, executorService, 2L, TimeUnit.SECONDS);
    }

    private static void b(String str, ExecutorService executorService, long j6, TimeUnit timeUnit) {
        Runtime.getRuntime().addShutdownHook(new Thread(new b(str, executorService, j6, timeUnit), "Crashlytics Shutdown Hook for " + str));
    }

    public static ExecutorService c(String str) {
        ExecutorService e6 = e(d(str), new ThreadPoolExecutor.DiscardPolicy());
        a(str, e6);
        return e6;
    }

    public static ThreadFactory d(String str) {
        return new a(str, new AtomicLong(1L));
    }

    private static ExecutorService e(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler));
    }
}
