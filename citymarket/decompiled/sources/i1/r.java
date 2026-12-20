package i1;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class r {

    /* renamed from: f, reason: collision with root package name */
    private static final String f28937f = androidx.work.l.f("WorkTimer");

    /* renamed from: a, reason: collision with root package name */
    private final ThreadFactory f28938a;

    /* renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f28939b;

    /* renamed from: c, reason: collision with root package name */
    final Map f28940c;

    /* renamed from: d, reason: collision with root package name */
    final Map f28941d;

    /* renamed from: e, reason: collision with root package name */
    final Object f28942e;

    class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private int f28943a = 0;

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread newThread = Executors.defaultThreadFactory().newThread(runnable);
            newThread.setName("WorkManager-WorkTimer-thread-" + this.f28943a);
            this.f28943a = this.f28943a + 1;
            return newThread;
        }
    }

    public interface b {
        void a(String str);
    }

    public static class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final r f28945a;

        /* renamed from: b, reason: collision with root package name */
        private final String f28946b;

        c(r rVar, String str) {
            this.f28945a = rVar;
            this.f28946b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f28945a.f28942e) {
                try {
                    if (((c) this.f28945a.f28940c.remove(this.f28946b)) != null) {
                        b bVar = (b) this.f28945a.f28941d.remove(this.f28946b);
                        if (bVar != null) {
                            bVar.a(this.f28946b);
                        }
                    } else {
                        androidx.work.l.c().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f28946b), new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public r() {
        a aVar = new a();
        this.f28938a = aVar;
        this.f28940c = new HashMap();
        this.f28941d = new HashMap();
        this.f28942e = new Object();
        this.f28939b = Executors.newSingleThreadScheduledExecutor(aVar);
    }

    public void a() {
        if (this.f28939b.isShutdown()) {
            return;
        }
        this.f28939b.shutdownNow();
    }

    public void b(String str, long j10, b bVar) {
        synchronized (this.f28942e) {
            androidx.work.l.c().a(f28937f, String.format("Starting timer for %s", str), new Throwable[0]);
            c(str);
            c cVar = new c(this, str);
            this.f28940c.put(str, cVar);
            this.f28941d.put(str, bVar);
            this.f28939b.schedule(cVar, j10, TimeUnit.MILLISECONDS);
        }
    }

    public void c(String str) {
        synchronized (this.f28942e) {
            try {
                if (((c) this.f28940c.remove(str)) != null) {
                    androidx.work.l.c().a(f28937f, String.format("Stopping timer for %s", str), new Throwable[0]);
                    this.f28941d.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
