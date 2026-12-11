package g3;

import android.os.Bundle;
import h0.C1431b;
import h0.C1434e;
import java.util.Iterator;

/* renamed from: g3.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1417y extends E {

    /* renamed from: T, reason: collision with root package name */
    public final C1434e f9807T;

    /* renamed from: U, reason: collision with root package name */
    public final C1434e f9808U;

    /* renamed from: V, reason: collision with root package name */
    public long f9809V;

    public C1417y(C1396q0 c1396q0) {
        super(c1396q0);
        this.f9808U = new C1434e(0);
        this.f9807T = new C1434e(0);
    }

    public final void D(long j, String str) {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (str == null || str.length() == 0) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9395X.a("Ad unit id must be a non-empty string");
        } else {
            C1390o0 c1390o0 = c1396q0.f9714Y;
            C1396q0.i(c1390o0);
            c1390o0.L(new RunnableC1347a(this, str, j, 0));
        }
    }

    public final void E(long j, String str) {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (str == null || str.length() == 0) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9395X.a("Ad unit id must be a non-empty string");
        } else {
            C1390o0 c1390o0 = c1396q0.f9714Y;
            C1396q0.i(c1390o0);
            c1390o0.L(new RunnableC1347a(this, str, j, 1));
        }
    }

    public final void F(long j) {
        C1361e1 c1361e1 = ((C1396q0) this.f2277S).f9719d0;
        C1396q0.h(c1361e1);
        C1352b1 G5 = c1361e1.G(false);
        C1434e c1434e = this.f9807T;
        Iterator it = ((C1431b) c1434e.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            H(str, j - ((Long) c1434e.get(str)).longValue(), G5);
        }
        if (!c1434e.isEmpty()) {
            G(j - this.f9809V, G5);
        }
        I(j);
    }

    public final void G(long j, C1352b1 c1352b1) {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (c1352b1 == null) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9403f0.a("Not logging ad exposure. No active activity");
        } else {
            if (j < 1000) {
                X x7 = c1396q0.f9713X;
                C1396q0.i(x7);
                x7.f9403f0.b(Long.valueOf(j), "Not logging ad exposure. Less than 1000 ms. exposure");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j);
            T1.y0(c1352b1, bundle, true);
            T0 t02 = c1396q0.f9720e0;
            C1396q0.h(t02);
            t02.J("am", "_xa", bundle);
        }
    }

    public final void H(String str, long j, C1352b1 c1352b1) {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (c1352b1 == null) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9403f0.a("Not logging ad unit exposure. No active activity");
        } else {
            if (j < 1000) {
                X x7 = c1396q0.f9713X;
                C1396q0.i(x7);
                x7.f9403f0.b(Long.valueOf(j), "Not logging ad unit exposure. Less than 1000 ms. exposure");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j);
            T1.y0(c1352b1, bundle, true);
            T0 t02 = c1396q0.f9720e0;
            C1396q0.h(t02);
            t02.J("am", "_xu", bundle);
        }
    }

    public final void I(long j) {
        C1434e c1434e = this.f9807T;
        Iterator it = ((C1431b) c1434e.keySet()).iterator();
        while (it.hasNext()) {
            c1434e.put((String) it.next(), Long.valueOf(j));
        }
        if (c1434e.isEmpty()) {
            return;
        }
        this.f9809V = j;
    }
}
