package i1;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class k implements Executor {

    /* renamed from: b, reason: collision with root package name */
    private final Executor f28896b;

    /* renamed from: d, reason: collision with root package name */
    private volatile Runnable f28898d;

    /* renamed from: a, reason: collision with root package name */
    private final ArrayDeque f28895a = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    private final Object f28897c = new Object();

    static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final k f28899a;

        /* renamed from: b, reason: collision with root package name */
        final Runnable f28900b;

        a(k kVar, Runnable runnable) {
            this.f28899a = kVar;
            this.f28900b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f28900b.run();
            } finally {
                this.f28899a.b();
            }
        }
    }

    public k(Executor executor) {
        this.f28896b = executor;
    }

    public boolean a() {
        boolean z10;
        synchronized (this.f28897c) {
            z10 = !this.f28895a.isEmpty();
        }
        return z10;
    }

    void b() {
        synchronized (this.f28897c) {
            try {
                Runnable runnable = (Runnable) this.f28895a.poll();
                this.f28898d = runnable;
                if (runnable != null) {
                    this.f28896b.execute(this.f28898d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f28897c) {
            try {
                this.f28895a.add(new a(this, runnable));
                if (this.f28898d == null) {
                    b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
