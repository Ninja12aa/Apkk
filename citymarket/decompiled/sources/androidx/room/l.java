package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
class l implements Executor {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f4570a;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayDeque f4571b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    private Runnable f4572c;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f4573a;

        a(Runnable runnable) {
            this.f4573a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f4573a.run();
            } finally {
                l.this.a();
            }
        }
    }

    l(Executor executor) {
        this.f4570a = executor;
    }

    synchronized void a() {
        Runnable runnable = (Runnable) this.f4571b.poll();
        this.f4572c = runnable;
        if (runnable != null) {
            this.f4570a.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        this.f4571b.offer(new a(runnable));
        if (this.f4572c == null) {
            a();
        }
    }
}
