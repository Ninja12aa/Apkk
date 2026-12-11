package r3;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class X implements Executor {

    /* renamed from: X, reason: collision with root package name */
    public static final Q f11643X = new Q(X.class);

    /* renamed from: S, reason: collision with root package name */
    public final Executor f11644S;

    /* renamed from: T, reason: collision with root package name */
    public final ArrayDeque f11645T = new ArrayDeque();

    /* renamed from: U, reason: collision with root package name */
    public int f11646U = 1;

    /* renamed from: V, reason: collision with root package name */
    public long f11647V = 0;

    /* renamed from: W, reason: collision with root package name */
    public final I f11648W = new I(this);

    public X(Executor executor) {
        executor.getClass();
        this.f11644S = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.f11645T) {
            int i5 = this.f11646U;
            if (i5 != 4 && i5 != 3) {
                long j = this.f11647V;
                G.j jVar = new G.j(runnable, 3);
                this.f11645T.add(jVar);
                this.f11646U = 2;
                try {
                    this.f11644S.execute(this.f11648W);
                    if (this.f11646U != 2) {
                        return;
                    }
                    synchronized (this.f11645T) {
                        try {
                            if (this.f11647V == j && this.f11646U == 2) {
                                this.f11646U = 3;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th) {
                    synchronized (this.f11645T) {
                        try {
                            int i6 = this.f11646U;
                            boolean z2 = true;
                            if ((i6 != 1 && i6 != 2) || !this.f11645T.removeLastOccurrence(jVar)) {
                                z2 = false;
                            }
                            if (!(th instanceof RejectedExecutionException) || z2) {
                                throw th;
                            }
                            return;
                        } finally {
                        }
                    }
                }
            }
            this.f11645T.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f11644S + "}";
    }
}
