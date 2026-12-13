package C0;

import android.util.Pair;
import v0.AbstractC1352O;
import v0.C1350M;
import v0.C1351N;

/* renamed from: C0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0006a extends AbstractC1352O {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f788d = 0;

    /* renamed from: b, reason: collision with root package name */
    public final int f789b;

    /* renamed from: c, reason: collision with root package name */
    public final S0.m0 f790c;

    public AbstractC0006a(S0.m0 m0Var) {
        this.f790c = m0Var;
        this.f789b = m0Var.f6114b.length;
    }

    @Override // v0.AbstractC1352O
    public final int a(boolean z8) {
        if (this.f789b != 0) {
            int i9 = 0;
            if (z8) {
                int[] iArr = this.f790c.f6114b;
                i9 = iArr.length > 0 ? iArr[0] : -1;
            }
            while (y(i9).p()) {
                i9 = w(i9, z8);
                if (i9 == -1) {
                }
            }
            return y(i9).a(z8) + v(i9);
        }
        return -1;
    }

    @Override // v0.AbstractC1352O
    public final int b(Object obj) {
        int b9;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int q4 = q(obj2);
        if (q4 == -1 || (b9 = y(q4).b(obj3)) == -1) {
            return -1;
        }
        return u(q4) + b9;
    }

    @Override // v0.AbstractC1352O
    public final int c(boolean z8) {
        int i9;
        int i10 = this.f789b;
        if (i10 != 0) {
            if (z8) {
                int[] iArr = this.f790c.f6114b;
                i9 = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
            } else {
                i9 = i10 - 1;
            }
            while (y(i9).p()) {
                i9 = x(i9, z8);
                if (i9 == -1) {
                }
            }
            return y(i9).c(z8) + v(i9);
        }
        return -1;
    }

    @Override // v0.AbstractC1352O
    public final int e(int i9, int i10, boolean z8) {
        int s5 = s(i9);
        int v9 = v(s5);
        int e9 = y(s5).e(i9 - v9, i10 == 2 ? 0 : i10, z8);
        if (e9 != -1) {
            return v9 + e9;
        }
        int w9 = w(s5, z8);
        while (w9 != -1 && y(w9).p()) {
            w9 = w(w9, z8);
        }
        if (w9 != -1) {
            return y(w9).a(z8) + v(w9);
        }
        if (i10 == 2) {
            return a(z8);
        }
        return -1;
    }

    @Override // v0.AbstractC1352O
    public final C1350M f(int i9, C1350M c1350m, boolean z8) {
        int r9 = r(i9);
        int v9 = v(r9);
        y(r9).f(i9 - u(r9), c1350m, z8);
        c1350m.f16782c += v9;
        if (z8) {
            Object t5 = t(r9);
            Object obj = c1350m.f16781b;
            obj.getClass();
            c1350m.f16781b = Pair.create(t5, obj);
        }
        return c1350m;
    }

    @Override // v0.AbstractC1352O
    public final C1350M g(Object obj, C1350M c1350m) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int q4 = q(obj2);
        int v9 = v(q4);
        y(q4).g(obj3, c1350m);
        c1350m.f16782c += v9;
        c1350m.f16781b = obj;
        return c1350m;
    }

    @Override // v0.AbstractC1352O
    public final int k(int i9, int i10, boolean z8) {
        int s5 = s(i9);
        int v9 = v(s5);
        int k2 = y(s5).k(i9 - v9, i10 == 2 ? 0 : i10, z8);
        if (k2 != -1) {
            return v9 + k2;
        }
        int x8 = x(s5, z8);
        while (x8 != -1 && y(x8).p()) {
            x8 = x(x8, z8);
        }
        if (x8 != -1) {
            return y(x8).c(z8) + v(x8);
        }
        if (i10 == 2) {
            return c(z8);
        }
        return -1;
    }

    @Override // v0.AbstractC1352O
    public final Object l(int i9) {
        int r9 = r(i9);
        return Pair.create(t(r9), y(r9).l(i9 - u(r9)));
    }

    @Override // v0.AbstractC1352O
    public final C1351N m(int i9, C1351N c1351n, long j9) {
        int s5 = s(i9);
        int v9 = v(s5);
        int u6 = u(s5);
        y(s5).m(i9 - v9, c1351n, j9);
        Object t5 = t(s5);
        if (!C1351N.f16787q.equals(c1351n.f16789a)) {
            t5 = Pair.create(t5, c1351n.f16789a);
        }
        c1351n.f16789a = t5;
        c1351n.f16800n += u6;
        c1351n.f16801o += u6;
        return c1351n;
    }

    public abstract int q(Object obj);

    public abstract int r(int i9);

    public abstract int s(int i9);

    public abstract Object t(int i9);

    public abstract int u(int i9);

    public abstract int v(int i9);

    public final int w(int i9, boolean z8) {
        if (!z8) {
            if (i9 < this.f789b - 1) {
                return i9 + 1;
            }
            return -1;
        }
        S0.m0 m0Var = this.f790c;
        int i10 = m0Var.f6115c[i9] + 1;
        int[] iArr = m0Var.f6114b;
        if (i10 < iArr.length) {
            return iArr[i10];
        }
        return -1;
    }

    public final int x(int i9, boolean z8) {
        if (!z8) {
            if (i9 > 0) {
                return i9 - 1;
            }
            return -1;
        }
        S0.m0 m0Var = this.f790c;
        int i10 = m0Var.f6115c[i9] - 1;
        if (i10 >= 0) {
            return m0Var.f6114b[i10];
        }
        return -1;
    }

    public abstract AbstractC1352O y(int i9);
}
