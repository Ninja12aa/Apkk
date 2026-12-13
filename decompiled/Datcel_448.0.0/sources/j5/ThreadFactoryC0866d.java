package j5;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: j5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ThreadFactoryC0866d implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13388a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13389b;

    public ThreadFactoryC0866d(p2.b bVar) {
        this.f13388a = 0;
        this.f13389b = bVar;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f13388a) {
            case 0:
                ((p2.b) this.f13389b).getClass();
                Thread newThread = Executors.defaultThreadFactory().newThread(runnable);
                newThread.setName("FirebaseDatabaseWorker");
                newThread.setDaemon(true);
                newThread.setUncaughtExceptionHandler(new C0865c(this));
                return newThread;
            default:
                Thread thread = new Thread(runnable);
                thread.setName("arch_disk_io_" + ((AtomicInteger) this.f13389b).getAndIncrement());
                return thread;
        }
    }

    public ThreadFactoryC0866d() {
        this.f13388a = 1;
        this.f13389b = new AtomicInteger(0);
    }
}
