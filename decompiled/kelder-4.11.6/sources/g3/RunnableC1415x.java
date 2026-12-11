package g3;

import java.util.Objects;

/* renamed from: g3.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1415x implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9802S = 1;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ long f9803T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ E f9804U;

    public RunnableC1415x(C1417y c1417y, long j) {
        this.f9803T = j;
        Objects.requireNonNull(c1417y);
        this.f9804U = c1417y;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9802S) {
            case 0:
                ((C1417y) this.f9804U).I(this.f9803T);
                break;
            default:
                C1361e1 c1361e1 = (C1361e1) this.f9804U;
                C1417y c1417y = ((C1396q0) c1361e1.f2277S).f9721f0;
                C1396q0.e(c1417y);
                c1417y.F(this.f9803T);
                c1361e1.f9533W = null;
                break;
        }
    }

    public RunnableC1415x(C1361e1 c1361e1, long j) {
        this.f9803T = j;
        Objects.requireNonNull(c1361e1);
        this.f9804U = c1361e1;
    }
}
