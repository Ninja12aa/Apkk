package com.bumptech.glide.load.engine.executor;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class GlideExecutor implements ExecutorService, AutoCloseable {

    /* renamed from: e, reason: collision with root package name */
    private static final long f6227e = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: f, reason: collision with root package name */
    private static volatile int f6228f;

    /* renamed from: b, reason: collision with root package name */
    private final ExecutorService f6229b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final boolean f6234a;

        /* renamed from: b, reason: collision with root package name */
        private int f6235b;

        /* renamed from: c, reason: collision with root package name */
        private int f6236c;

        /* renamed from: d, reason: collision with root package name */
        private ThreadFactory f6237d = new c();

        /* renamed from: e, reason: collision with root package name */
        private UncaughtThrowableStrategy f6238e = UncaughtThrowableStrategy.f6233d;

        /* renamed from: f, reason: collision with root package name */
        private String f6239f;

        /* renamed from: g, reason: collision with root package name */
        private long f6240g;

        b(boolean z6) {
            this.f6234a = z6;
        }

        public GlideExecutor a() {
            if (!TextUtils.isEmpty(this.f6239f)) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f6235b, this.f6236c, this.f6240g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new d(this.f6237d, this.f6239f, this.f6238e, this.f6234a));
                if (this.f6240g != 0) {
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                }
                return new GlideExecutor(threadPoolExecutor);
            }
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f6239f);
        }

        public b b(String str) {
            this.f6239f = str;
            return this;
        }

        public b c(int i6) {
            this.f6235b = i6;
            this.f6236c = i6;
            return this;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class c implements ThreadFactory {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a extends Thread {
            a(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        private c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new a(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class d implements ThreadFactory {

        /* renamed from: b, reason: collision with root package name */
        private final ThreadFactory f6242b;

        /* renamed from: e, reason: collision with root package name */
        private final String f6243e;

        /* renamed from: f, reason: collision with root package name */
        final UncaughtThrowableStrategy f6244f;

        /* renamed from: g, reason: collision with root package name */
        final boolean f6245g;

        /* renamed from: h, reason: collision with root package name */
        private final AtomicInteger f6246h = new AtomicInteger();

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Runnable f6247b;

            a(Runnable runnable) {
                this.f6247b = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f6245g) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f6247b.run();
                } catch (Throwable th) {
                    d.this.f6244f.a(th);
                }
            }
        }

        d(ThreadFactory threadFactory, String str, UncaughtThrowableStrategy uncaughtThrowableStrategy, boolean z6) {
            this.f6242b = threadFactory;
            this.f6243e = str;
            this.f6244f = uncaughtThrowableStrategy;
            this.f6245g = z6;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread newThread = this.f6242b.newThread(new a(runnable));
            newThread.setName("glide-" + this.f6243e + "-thread-" + this.f6246h.getAndIncrement());
            return newThread;
        }
    }

    GlideExecutor(ExecutorService executorService) {
        this.f6229b = executorService;
    }

    public static b B() {
        return new b(true).c(1).b("disk-cache");
    }

    public static GlideExecutor R() {
        return B().a();
    }

    public static b T() {
        return new b(false).c(j()).b("source");
    }

    public static GlideExecutor W() {
        return T().a();
    }

    public static GlideExecutor b0() {
        return new GlideExecutor(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f6227e, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(), "source-unlimited", UncaughtThrowableStrategy.f6233d, false)));
    }

    static int c() {
        if (j() >= 4) {
            return 2;
        }
        return 1;
    }

    public static int j() {
        if (f6228f == 0) {
            f6228f = Math.min(4, com.bumptech.glide.load.engine.executor.a.a());
        }
        return f6228f;
    }

    public static b m() {
        return new b(true).c(c()).b("animation");
    }

    public static GlideExecutor y() {
        return m().a();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j6, TimeUnit timeUnit) {
        return this.f6229b.awaitTermination(j6, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        p0.a.a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f6229b.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return this.f6229b.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        return this.f6229b.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f6229b.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f6229b.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f6229b.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        return this.f6229b.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return this.f6229b.submit(runnable);
    }

    public String toString() {
        return this.f6229b.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j6, TimeUnit timeUnit) {
        return this.f6229b.invokeAll(collection, j6, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j6, TimeUnit timeUnit) {
        return this.f6229b.invokeAny(collection, j6, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return this.f6229b.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return this.f6229b.submit(callable);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface UncaughtThrowableStrategy {

        /* renamed from: a, reason: collision with root package name */
        public static final UncaughtThrowableStrategy f6230a = new a();

        /* renamed from: b, reason: collision with root package name */
        public static final UncaughtThrowableStrategy f6231b;

        /* renamed from: c, reason: collision with root package name */
        public static final UncaughtThrowableStrategy f6232c;

        /* renamed from: d, reason: collision with root package name */
        public static final UncaughtThrowableStrategy f6233d;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class b implements UncaughtThrowableStrategy {
            b() {
            }

            @Override // com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy
            public void a(Throwable th) {
                if (th != null && Log.isLoggable("GlideExecutor", 6)) {
                    Log.e("GlideExecutor", "Request threw uncaught throwable", th);
                }
            }
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class c implements UncaughtThrowableStrategy {
            c() {
            }

            @Override // com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy
            public void a(Throwable th) {
                if (th == null) {
                } else {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        static {
            b bVar = new b();
            f6231b = bVar;
            f6232c = new c();
            f6233d = bVar;
        }

        void a(Throwable th);

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements UncaughtThrowableStrategy {
            a() {
            }

            @Override // com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy
            public void a(Throwable th) {
            }
        }
    }
}
