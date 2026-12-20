package z4;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import n5.p;

/* loaded from: classes.dex */
class c {

    /* renamed from: a, reason: collision with root package name */
    private static final int f36722a;

    /* renamed from: b, reason: collision with root package name */
    private static final int f36723b;

    /* renamed from: c, reason: collision with root package name */
    private static final int f36724c;

    /* renamed from: d, reason: collision with root package name */
    private static final ThreadFactory f36725d;

    /* renamed from: e, reason: collision with root package name */
    private static final BlockingQueue f36726e;

    /* renamed from: f, reason: collision with root package name */
    private static final Executor f36727f;

    class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private final AtomicInteger f36728a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "EntityService Task #" + this.f36728a.getAndIncrement());
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f36722a = availableProcessors;
        int i10 = availableProcessors + 1;
        f36723b = i10;
        int i11 = (availableProcessors * 2) + 1;
        f36724c = i11;
        a aVar = new a();
        f36725d = aVar;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        f36726e = linkedBlockingQueue;
        f36727f = new ThreadPoolExecutor(i10, i11, 1L, TimeUnit.SECONDS, linkedBlockingQueue, aVar);
    }

    c() {
    }

    public void a(d dVar) {
        p.g(f36727f, dVar);
    }
}
