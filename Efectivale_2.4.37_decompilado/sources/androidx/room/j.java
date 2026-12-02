package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class j implements Executor {

    /* renamed from: b, reason: collision with root package name */
    private final Executor f4437b;

    /* renamed from: e, reason: collision with root package name */
    private final ArrayDeque f4438e = new ArrayDeque();

    /* renamed from: f, reason: collision with root package name */
    private Runnable f4439f;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f4440b;

        a(Runnable runnable) {
            this.f4440b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f4440b.run();
            } finally {
                j.this.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(Executor executor) {
        this.f4437b = executor;
    }

    synchronized void a() {
        Runnable runnable = (Runnable) this.f4438e.poll();
        this.f4439f = runnable;
        if (runnable != null) {
            this.f4437b.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        this.f4438e.offer(new a(runnable));
        if (this.f4439f == null) {
            a();
        }
    }
}
