package w1;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class g implements ThreadFactory {

    /* renamed from: d, reason: collision with root package name */
    private static final AtomicInteger f35369d = new AtomicInteger(1);

    /* renamed from: a, reason: collision with root package name */
    private final ThreadGroup f35370a;

    /* renamed from: b, reason: collision with root package name */
    private final AtomicInteger f35371b = new AtomicInteger(1);

    /* renamed from: c, reason: collision with root package name */
    private final String f35372c;

    public g() {
        SecurityManager securityManager = System.getSecurityManager();
        this.f35370a = securityManager == null ? Thread.currentThread().getThreadGroup() : securityManager.getThreadGroup();
        this.f35372c = "lottie-" + f35369d.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f35370a, runnable, this.f35372c + this.f35371b.getAndIncrement(), 0L);
        thread.setDaemon(false);
        thread.setPriority(10);
        return thread;
    }
}
