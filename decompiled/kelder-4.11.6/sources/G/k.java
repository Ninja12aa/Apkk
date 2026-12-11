package G;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class k implements Executor {

    /* renamed from: T, reason: collision with root package name */
    public final Executor f1685T;

    /* renamed from: S, reason: collision with root package name */
    public final ArrayDeque f1684S = new ArrayDeque();

    /* renamed from: U, reason: collision with root package name */
    public final A3.a f1686U = new A3.a(6, this);

    /* renamed from: V, reason: collision with root package name */
    public int f1687V = 1;

    /* renamed from: W, reason: collision with root package name */
    public long f1688W = 0;

    public k(Executor executor) {
        executor.getClass();
        this.f1685T = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.f1684S) {
            int i5 = this.f1687V;
            if (i5 != 4 && i5 != 3) {
                long j = this.f1688W;
                j jVar = new j(runnable, 0);
                this.f1684S.add(jVar);
                this.f1687V = 2;
                try {
                    this.f1685T.execute(this.f1686U);
                    if (this.f1687V != 2) {
                        return;
                    }
                    synchronized (this.f1684S) {
                        try {
                            if (this.f1688W == j && this.f1687V == 2) {
                                this.f1687V = 3;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Error | RuntimeException e6) {
                    synchronized (this.f1684S) {
                        try {
                            int i6 = this.f1687V;
                            boolean z2 = true;
                            if ((i6 != 1 && i6 != 2) || !this.f1684S.removeLastOccurrence(jVar)) {
                                z2 = false;
                            }
                            if (!(e6 instanceof RejectedExecutionException) || z2) {
                                throw e6;
                            }
                        } finally {
                        }
                    }
                    return;
                }
            }
            this.f1684S.add(runnable);
        }
    }
}
