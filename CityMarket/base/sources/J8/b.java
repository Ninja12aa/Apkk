package J8;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: AsyncThreadFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadGroup f3830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3831b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3832c;

    public b(String str) {
        SecurityManager securityManager = System.getSecurityManager();
        this.f3830a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        this.f3832c = androidx.camera.camera2.pipe.internal.j.l(str, "-pool-");
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        synchronized (this) {
            this.f3831b++;
        }
        Thread thread = new Thread(this.f3830a, runnable, this.f3832c + this.f3831b, 0L);
        thread.setUncaughtExceptionHandler(null);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        return thread;
    }
}
