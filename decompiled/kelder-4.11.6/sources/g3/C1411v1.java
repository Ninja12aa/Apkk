package g3;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.Objects;

/* renamed from: g3.v1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1411v1 {

    /* renamed from: a, reason: collision with root package name */
    public long f9790a;

    /* renamed from: b, reason: collision with root package name */
    public long f9791b;

    /* renamed from: c, reason: collision with root package name */
    public final C1408u1 f9792c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1414w1 f9793d;

    public C1411v1(C1414w1 c1414w1) {
        Objects.requireNonNull(c1414w1);
        this.f9793d = c1414w1;
        C1396q0 c1396q0 = (C1396q0) c1414w1.f2277S;
        this.f9792c = new C1408u1(this, c1396q0);
        c1396q0.f9718c0.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f9790a = elapsedRealtime;
        this.f9791b = elapsedRealtime;
    }

    public final boolean a(long j, boolean z2, boolean z6) {
        C1414w1 c1414w1 = this.f9793d;
        c1414w1.C();
        c1414w1.D();
        C1396q0 c1396q0 = (C1396q0) c1414w1.f2277S;
        if (c1396q0.a()) {
            C1366g0 c1366g0 = c1396q0.f9712W;
            C1396q0.g(c1366g0);
            c1396q0.f9718c0.getClass();
            c1366g0.f9571h0.b(System.currentTimeMillis());
        }
        long j6 = j - this.f9790a;
        X x6 = c1396q0.f9713X;
        if (!z2 && j6 < 1000) {
            C1396q0.i(x6);
            x6.f9403f0.b(Long.valueOf(j6), "Screen exposed for less than 1000 ms. Event not sent. time");
            return false;
        }
        if (!z6) {
            j6 = j - this.f9791b;
            this.f9791b = j;
        }
        C1396q0.i(x6);
        x6.f9403f0.b(Long.valueOf(j6), "Recording user engagement, ms");
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j6);
        boolean z7 = !c1396q0.f9711V.R();
        C1361e1 c1361e1 = c1396q0.f9719d0;
        C1396q0.h(c1361e1);
        T1.y0(c1361e1.G(z7), bundle, true);
        if (!z6) {
            T0 t02 = c1396q0.f9720e0;
            C1396q0.h(t02);
            t02.J("auto", "_e", bundle);
        }
        this.f9790a = j;
        C1408u1 c1408u1 = this.f9792c;
        c1408u1.c();
        c1408u1.b(((Long) G.p0.a(null)).longValue());
        return true;
    }
}
