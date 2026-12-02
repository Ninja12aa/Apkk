package J;

import B0.RunnableC0053p;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements Executor {

    /* renamed from: L, reason: collision with root package name */
    public final Executor f1522L;

    /* renamed from: H, reason: collision with root package name */
    public final ArrayDeque f1521H = new ArrayDeque();

    /* renamed from: M, reason: collision with root package name */
    public final RunnableC0053p f1523M = new RunnableC0053p(4, this);

    /* renamed from: Q, reason: collision with root package name */
    public h f1524Q = h.IDLE;

    /* renamed from: X, reason: collision with root package name */
    public long f1525X = 0;

    public i(Executor executor) {
        executor.getClass();
        this.f1522L = executor;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0067 A[ADDED_TO_REGION] */
    @Override // java.util.concurrent.Executor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void execute(Runnable runnable) {
        h hVar;
        boolean z3;
        runnable.getClass();
        synchronized (this.f1521H) {
            h hVar2 = this.f1524Q;
            if (hVar2 != h.RUNNING && hVar2 != (hVar = h.QUEUED)) {
                long j = this.f1525X;
                D2.b bVar = new D2.b(runnable, 1);
                this.f1521H.add(bVar);
                h hVar3 = h.QUEUING;
                this.f1524Q = hVar3;
                try {
                    this.f1522L.execute(this.f1523M);
                    if (this.f1524Q == hVar3) {
                        synchronized (this.f1521H) {
                            try {
                                if (this.f1525X == j && this.f1524Q == hVar3) {
                                    this.f1524Q = hVar;
                                }
                            } finally {
                            }
                        }
                        return;
                    }
                    return;
                } catch (Error | RuntimeException e5) {
                    synchronized (this.f1521H) {
                        try {
                            h hVar4 = this.f1524Q;
                            if (hVar4 != h.IDLE) {
                                if (hVar4 == h.QUEUING) {
                                }
                                z3 = false;
                                if ((e5 instanceof RejectedExecutionException) || z3) {
                                    throw e5;
                                }
                            }
                            if (this.f1521H.removeLastOccurrence(bVar)) {
                                z3 = true;
                                if (e5 instanceof RejectedExecutionException) {
                                }
                                throw e5;
                            }
                            z3 = false;
                            if (e5 instanceof RejectedExecutionException) {
                            }
                            throw e5;
                        } finally {
                        }
                    }
                    return;
                }
            }
            this.f1521H.add(runnable);
        }
    }
}
