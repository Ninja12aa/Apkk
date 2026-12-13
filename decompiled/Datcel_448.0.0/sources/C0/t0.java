package C0;

import v0.AbstractC1352O;
import v0.C1372o;
import y0.C1523r;

/* loaded from: classes.dex */
public interface t0 extends p0 {
    void B(int i9, D0.o oVar, C1523r c1523r);

    Z C();

    u0 E();

    void a();

    boolean b();

    void c(long j9, long j10);

    void d();

    boolean f();

    int g();

    String getName();

    int getState();

    boolean i();

    default long k(long j9, long j10) {
        if (getState() == 1) {
            return (f() || b()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    void l(AbstractC1352O abstractC1352O);

    void n(v0 v0Var, C1372o[] c1372oArr, S0.j0 j0Var, boolean z8, boolean z9, long j9, long j10, S0.J j11);

    S0.j0 r();

    void start();

    void stop();

    void t();

    void u(C1372o[] c1372oArr, S0.j0 j0Var, long j9, long j10, S0.J j11);

    void v();

    long w();

    void x(long j9);

    boolean y();

    default void release() {
    }

    default void s() {
    }

    default void G(float f9, float f10) {
    }
}
