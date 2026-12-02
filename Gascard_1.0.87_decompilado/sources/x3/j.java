package x3;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j implements Executor {

    /* renamed from: Y, reason: collision with root package name */
    public static final Logger f14068Y = Logger.getLogger(j.class.getName());

    /* renamed from: H, reason: collision with root package name */
    public final Executor f14069H;

    /* renamed from: L, reason: collision with root package name */
    public final ArrayDeque f14070L = new ArrayDeque();

    /* renamed from: M, reason: collision with root package name */
    public i f14071M = i.IDLE;

    /* renamed from: Q, reason: collision with root package name */
    public long f14072Q = 0;

    /* renamed from: X, reason: collision with root package name */
    public final K.h f14073X = new K.h(this);

    public j(Executor executor) {
        v.g(executor);
        this.f14069H = executor;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0067 A[ADDED_TO_REGION] */
    @Override // java.util.concurrent.Executor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void execute(Runnable runnable) {
        i iVar;
        boolean z3;
        v.g(runnable);
        synchronized (this.f14070L) {
            i iVar2 = this.f14071M;
            if (iVar2 != i.RUNNING && iVar2 != (iVar = i.QUEUED)) {
                long j = this.f14072Q;
                D2.b bVar = new D2.b(runnable, 3);
                this.f14070L.add(bVar);
                i iVar3 = i.QUEUING;
                this.f14071M = iVar3;
                try {
                    this.f14069H.execute(this.f14073X);
                    if (this.f14071M == iVar3) {
                        synchronized (this.f14070L) {
                            try {
                                if (this.f14072Q == j && this.f14071M == iVar3) {
                                    this.f14071M = iVar;
                                }
                            } finally {
                            }
                        }
                        return;
                    }
                    return;
                } catch (Error | RuntimeException e5) {
                    synchronized (this.f14070L) {
                        try {
                            i iVar4 = this.f14071M;
                            if (iVar4 != i.IDLE) {
                                if (iVar4 == i.QUEUING) {
                                }
                                z3 = false;
                                if ((e5 instanceof RejectedExecutionException) || z3) {
                                    throw e5;
                                }
                            }
                            if (this.f14070L.removeLastOccurrence(bVar)) {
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
            this.f14070L.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f14069H + "}";
    }
}
