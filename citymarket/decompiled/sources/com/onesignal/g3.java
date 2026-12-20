package com.onesignal;

import com.onesignal.w3;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
class g3 {

    /* renamed from: a, reason: collision with root package name */
    private final ConcurrentLinkedQueue f25143a = new ConcurrentLinkedQueue();

    /* renamed from: b, reason: collision with root package name */
    private final AtomicLong f25144b = new AtomicLong();

    /* renamed from: c, reason: collision with root package name */
    private ExecutorService f25145c;

    /* renamed from: d, reason: collision with root package name */
    protected final e2 f25146d;

    class a implements ThreadFactory {
        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("OS_PENDING_EXECUTOR_" + thread.getId());
            return thread;
        }
    }

    private static class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private g3 f25148a;

        /* renamed from: b, reason: collision with root package name */
        private Runnable f25149b;

        /* renamed from: c, reason: collision with root package name */
        private long f25150c;

        b(g3 g3Var, Runnable runnable) {
            this.f25148a = g3Var;
            this.f25149b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f25149b.run();
            this.f25148a.d(this.f25150c);
        }

        public String toString() {
            return "PendingTaskRunnable{innerTask=" + this.f25149b + ", taskId=" + this.f25150c + '}';
        }
    }

    g3(e2 e2Var) {
        this.f25146d = e2Var;
    }

    private void b(b bVar) {
        bVar.f25150c = this.f25144b.incrementAndGet();
        ExecutorService executorService = this.f25145c;
        if (executorService == null) {
            this.f25146d.b("Adding a task to the pending queue with ID: " + bVar.f25150c);
            this.f25143a.add(bVar);
            return;
        }
        if (executorService.isShutdown()) {
            return;
        }
        this.f25146d.b("Executor is still running, add to the executor with ID: " + bVar.f25150c);
        try {
            this.f25145c.submit(bVar);
        } catch (RejectedExecutionException e10) {
            this.f25146d.g("Executor is shutdown, running task manually with ID: " + bVar.f25150c);
            bVar.run();
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(long j10) {
        if (this.f25144b.get() == j10) {
            w3.a(w3.w.INFO, "Last Pending Task has ran, shutting down");
            this.f25145c.shutdown();
        }
    }

    void c(Runnable runnable) {
        b(new b(this, runnable));
    }

    boolean e() {
        if (Thread.currentThread().getName().contains("OS_PENDING_EXECUTOR_")) {
            return false;
        }
        if (w3.S0() && this.f25145c == null) {
            return false;
        }
        if (w3.S0() || this.f25145c != null) {
            return !this.f25145c.isShutdown();
        }
        return true;
    }

    void f() {
        w3.a(w3.w.DEBUG, "startPendingTasks with task queue quantity: " + this.f25143a.size());
        if (this.f25143a.isEmpty()) {
            return;
        }
        this.f25145c = Executors.newSingleThreadExecutor(new a());
        while (!this.f25143a.isEmpty()) {
            this.f25145c.submit((Runnable) this.f25143a.poll());
        }
    }
}
