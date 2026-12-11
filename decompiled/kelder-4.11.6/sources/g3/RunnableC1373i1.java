package g3;

import java.util.Objects;

/* renamed from: g3.i1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1373i1 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9596S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ V1 f9597T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ boolean f9598U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ C1391o1 f9599V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ G2.a f9600W;

    public /* synthetic */ RunnableC1373i1(C1391o1 c1391o1, V1 v1, boolean z2, G2.a aVar, int i5) {
        this.f9596S = i5;
        this.f9597T = v1;
        this.f9598U = z2;
        this.f9600W = aVar;
        this.f9599V = c1391o1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9596S) {
            case 0:
                C1391o1 c1391o1 = this.f9599V;
                J j = c1391o1.f9685V;
                if (j != null) {
                    c1391o1.U(j, this.f9598U ? null : (Q1) this.f9600W, this.f9597T);
                    c1391o1.P();
                    break;
                } else {
                    X x6 = ((C1396q0) c1391o1.f2277S).f9713X;
                    C1396q0.i(x6);
                    x6.f9395X.a("Discarding data. Failed to set user property");
                    break;
                }
            case 1:
                C1391o1 c1391o12 = this.f9599V;
                J j6 = c1391o12.f9685V;
                if (j6 != null) {
                    c1391o12.U(j6, this.f9598U ? null : (C1406u) this.f9600W, this.f9597T);
                    c1391o12.P();
                    break;
                } else {
                    X x7 = ((C1396q0) c1391o12.f2277S).f9713X;
                    C1396q0.i(x7);
                    x7.f9395X.a("Discarding data. Failed to send event to service");
                    break;
                }
            default:
                C1391o1 c1391o13 = this.f9599V;
                J j7 = c1391o13.f9685V;
                if (j7 != null) {
                    c1391o13.U(j7, this.f9598U ? null : (C1359e) this.f9600W, this.f9597T);
                    c1391o13.P();
                    break;
                } else {
                    X x8 = ((C1396q0) c1391o13.f2277S).f9713X;
                    C1396q0.i(x8);
                    x8.f9395X.a("Discarding data. Failed to send conditional user property to service");
                    break;
                }
        }
    }

    public RunnableC1373i1(C1391o1 c1391o1, V1 v1, boolean z2, C1359e c1359e) {
        this.f9596S = 2;
        this.f9597T = v1;
        this.f9598U = z2;
        this.f9600W = c1359e;
        Objects.requireNonNull(c1391o1);
        this.f9599V = c1391o1;
    }
}
