package g3;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* renamed from: g3.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1384m0 extends FutureTask implements Comparable {

    /* renamed from: S, reason: collision with root package name */
    public final long f9652S;

    /* renamed from: T, reason: collision with root package name */
    public final boolean f9653T;

    /* renamed from: U, reason: collision with root package name */
    public final String f9654U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ C1390o0 f9655V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1384m0(C1390o0 c1390o0, Runnable runnable, boolean z2, String str) {
        super(runnable, null);
        Objects.requireNonNull(c1390o0);
        this.f9655V = c1390o0;
        long andIncrement = C1390o0.f9675c0.getAndIncrement();
        this.f9652S = andIncrement;
        this.f9654U = str;
        this.f9653T = z2;
        if (andIncrement == Long.MAX_VALUE) {
            X x6 = ((C1396q0) c1390o0.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9395X.a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C1384m0 c1384m0 = (C1384m0) obj;
        boolean z2 = c1384m0.f9653T;
        boolean z6 = this.f9653T;
        if (z6 != z2) {
            return !z6 ? 1 : -1;
        }
        long j = this.f9652S;
        long j6 = c1384m0.f9652S;
        if (j < j6) {
            return -1;
        }
        if (j > j6) {
            return 1;
        }
        X x6 = ((C1396q0) this.f9655V.f2277S).f9713X;
        C1396q0.i(x6);
        x6.f9396Y.b(Long.valueOf(j), "Two tasks share the same index. index");
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        X x6 = ((C1396q0) this.f9655V.f2277S).f9713X;
        C1396q0.i(x6);
        x6.f9395X.b(th, this.f9654U);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1384m0(C1390o0 c1390o0, Callable callable, boolean z2) {
        super(callable);
        Objects.requireNonNull(c1390o0);
        this.f9655V = c1390o0;
        long andIncrement = C1390o0.f9675c0.getAndIncrement();
        this.f9652S = andIncrement;
        this.f9654U = "Task exception on worker thread";
        this.f9653T = z2;
        if (andIncrement == Long.MAX_VALUE) {
            X x6 = ((C1396q0) c1390o0.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9395X.a("Tasks index overflow");
        }
    }
}
