package androidx.work.impl.utils;

import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class WorkTimer {

    /* renamed from: f, reason: collision with root package name */
    private static final String f5220f = androidx.work.i.f("WorkTimer");

    /* renamed from: a, reason: collision with root package name */
    private final ThreadFactory f5221a;

    /* renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f5222b;

    /* renamed from: c, reason: collision with root package name */
    final Map f5223c;

    /* renamed from: d, reason: collision with root package name */
    final Map f5224d;

    /* renamed from: e, reason: collision with root package name */
    final Object f5225e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @RestrictTo
    /* loaded from: classes.dex */
    public interface TimeLimitExceededListener {
        void a(String str);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements ThreadFactory {

        /* renamed from: b, reason: collision with root package name */
        private int f5226b = 0;

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread newThread = Executors.defaultThreadFactory().newThread(runnable);
            newThread.setName("WorkManager-WorkTimer-thread-" + this.f5226b);
            this.f5226b = this.f5226b + 1;
            return newThread;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final WorkTimer f5228b;

        /* renamed from: e, reason: collision with root package name */
        private final String f5229e;

        b(WorkTimer workTimer, String str) {
            this.f5228b = workTimer;
            this.f5229e = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f5228b.f5225e) {
                try {
                    if (((b) this.f5228b.f5223c.remove(this.f5229e)) != null) {
                        TimeLimitExceededListener timeLimitExceededListener = (TimeLimitExceededListener) this.f5228b.f5224d.remove(this.f5229e);
                        if (timeLimitExceededListener != null) {
                            timeLimitExceededListener.a(this.f5229e);
                        }
                    } else {
                        androidx.work.i.c().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f5229e), new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public WorkTimer() {
        a aVar = new a();
        this.f5221a = aVar;
        this.f5223c = new HashMap();
        this.f5224d = new HashMap();
        this.f5225e = new Object();
        this.f5222b = Executors.newSingleThreadScheduledExecutor(aVar);
    }

    public void a() {
        if (!this.f5222b.isShutdown()) {
            this.f5222b.shutdownNow();
        }
    }

    public void b(String str, long j6, TimeLimitExceededListener timeLimitExceededListener) {
        synchronized (this.f5225e) {
            androidx.work.i.c().a(f5220f, String.format("Starting timer for %s", str), new Throwable[0]);
            c(str);
            b bVar = new b(this, str);
            this.f5223c.put(str, bVar);
            this.f5224d.put(str, timeLimitExceededListener);
            this.f5222b.schedule(bVar, j6, TimeUnit.MILLISECONDS);
        }
    }

    public void c(String str) {
        synchronized (this.f5225e) {
            try {
                if (((b) this.f5223c.remove(str)) != null) {
                    androidx.work.i.c().a(f5220f, String.format("Stopping timer for %s", str), new Throwable[0]);
                    this.f5224d.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
