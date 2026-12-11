package g3;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class K0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9192S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ long f9193T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ T0 f9194U;

    public K0(T0 t02, long j, int i5) {
        this.f9192S = i5;
        switch (i5) {
            case 1:
                this.f9193T = j;
                Objects.requireNonNull(t02);
                this.f9194U = t02;
                break;
            default:
                this.f9193T = j;
                Objects.requireNonNull(t02);
                this.f9194U = t02;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9192S) {
            case 0:
                C1396q0 c1396q0 = (C1396q0) this.f9194U.f2277S;
                C1366g0 c1366g0 = c1396q0.f9712W;
                C1396q0.g(c1366g0);
                C1363f0 c1363f0 = c1366g0.f9566c0;
                long j = this.f9193T;
                c1363f0.b(j);
                X x6 = c1396q0.f9713X;
                C1396q0.i(x6);
                x6.f9402e0.b(Long.valueOf(j), "Session timeout duration set");
                break;
            default:
                T0 t02 = this.f9194U;
                t02.C();
                t02.D();
                C1396q0 c1396q02 = (C1396q0) t02.f2277S;
                X x7 = c1396q02.f9713X;
                C1396q0.i(x7);
                x7.f9402e0.a("Resetting analytics data (FE)");
                C1414w1 c1414w1 = c1396q02.f9715Z;
                C1396q0.h(c1414w1);
                c1414w1.C();
                C1411v1 c1411v1 = c1414w1.f9800X;
                c1411v1.f9792c.c();
                ((C1396q0) c1411v1.f9793d.f2277S).f9718c0.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                c1411v1.f9790a = elapsedRealtime;
                c1411v1.f9791b = elapsedRealtime;
                c1396q02.q().H();
                boolean z2 = !c1396q02.a();
                C1366g0 c1366g02 = c1396q02.f9712W;
                C1396q0.g(c1366g02);
                c1366g02.f9561X.b(this.f9193T);
                C1396q0 c1396q03 = (C1396q0) c1366g02.f2277S;
                C1366g0 c1366g03 = c1396q03.f9712W;
                C1396q0.g(c1366g03);
                if (!TextUtils.isEmpty(c1366g03.f9576n0.e())) {
                    c1366g02.f9576n0.f(null);
                }
                c1366g02.f9571h0.b(0L);
                c1366g02.f9572i0.b(0L);
                if (!c1396q03.f9711V.Q()) {
                    c1366g02.K(z2);
                }
                c1366g02.f9577o0.f(null);
                c1366g02.p0.b(0L);
                c1366g02.q0.y(null);
                C1391o1 m6 = c1396q02.m();
                m6.C();
                m6.D();
                V1 S5 = m6.S(false);
                m6.O();
                ((C1396q0) m6.f2277S).l().G();
                m6.Q(new RunnableC1376j1(m6, S5, 0));
                C1396q0.h(c1414w1);
                c1414w1.f9799W.g();
                t02.f9324j0 = z2;
                c1396q02.m().G(new AtomicReference());
                break;
        }
    }
}
