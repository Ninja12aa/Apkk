package I8;

import com.medallia.digital.mobilesdk.C2527f4;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: I8.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0636d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0636d f3031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0636d f3032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0636d f3033d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f3034a = new ThreadPoolExecutor(0, 1, C2527f4.b.f24736b, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(5000), new b());

    /* JADX INFO: renamed from: I8.d$a */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f3035a;

        public a(Runnable runnable) {
            this.f3035a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Runnable runnable = this.f3035a;
            if (runnable != null) {
                try {
                    runnable.run();
                } catch (Exception unused) {
                    W.e("hmsSdk", "InnerTask : Exception has happened,From internal operations!");
                }
            }
        }
    }

    /* JADX INFO: renamed from: I8.d$b */
    public static class b implements ThreadFactory {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final AtomicInteger f3036d = new AtomicInteger(1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ThreadGroup f3037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicInteger f3038b = new AtomicInteger(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f3039c;

        public b() {
            SecurityManager securityManager = System.getSecurityManager();
            this.f3037a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.f3039c = "FormalHASDK-base-" + f3036d.getAndIncrement();
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(this.f3037a, runnable, this.f3039c + this.f3038b.getAndIncrement(), 0L);
        }
    }

    static {
        new C0636d();
        new C0636d();
        f3031b = new C0636d();
        f3032c = new C0636d();
        f3033d = new C0636d();
    }

    private C0636d() {
    }

    public final void a(r rVar) {
        try {
            this.f3034a.execute(new a(rVar));
        } catch (RejectedExecutionException unused) {
            W.e("hmsSdk", "addToQueue() Exception has happened!Form rejected execution");
        }
    }
}
