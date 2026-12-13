package k;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* renamed from: k.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC0901k implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final Object f13567a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f13568b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    public final ExecutorC0902l f13569c;

    /* renamed from: d, reason: collision with root package name */
    public Runnable f13570d;

    public ExecutorC0901k(ExecutorC0902l executorC0902l) {
        this.f13569c = executorC0902l;
    }

    public final void a() {
        synchronized (this.f13567a) {
            try {
                Runnable runnable = (Runnable) this.f13568b.poll();
                this.f13570d = runnable;
                if (runnable != null) {
                    this.f13569c.execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f13567a) {
            try {
                this.f13568b.add(new Z4.d(19, this, runnable));
                if (this.f13570d == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
