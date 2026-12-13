package F0;

import java.util.List;
import v0.AbstractC1352O;
import v0.C1350M;
import v0.C1351N;
import v0.C1359b;
import v0.C1377t;
import v0.C1381x;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class g extends AbstractC1352O {

    /* renamed from: b, reason: collision with root package name */
    public final long f2131b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2132c;

    /* renamed from: d, reason: collision with root package name */
    public final long f2133d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2134e;

    /* renamed from: f, reason: collision with root package name */
    public final long f2135f;

    /* renamed from: g, reason: collision with root package name */
    public final long f2136g;

    /* renamed from: h, reason: collision with root package name */
    public final long f2137h;

    /* renamed from: i, reason: collision with root package name */
    public final G0.c f2138i;

    /* renamed from: j, reason: collision with root package name */
    public final C1381x f2139j;

    /* renamed from: k, reason: collision with root package name */
    public final C1377t f2140k;

    public g(long j9, long j10, long j11, int i9, long j12, long j13, long j14, G0.c cVar, C1381x c1381x, C1377t c1377t) {
        AbstractC1506a.i(cVar.f2306d == (c1377t != null));
        this.f2131b = j9;
        this.f2132c = j10;
        this.f2133d = j11;
        this.f2134e = i9;
        this.f2135f = j12;
        this.f2136g = j13;
        this.f2137h = j14;
        this.f2138i = cVar;
        this.f2139j = c1381x;
        this.f2140k = c1377t;
    }

    @Override // v0.AbstractC1352O
    public final int b(Object obj) {
        int intValue;
        if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.f2134e) >= 0 && intValue < h()) {
            return intValue;
        }
        return -1;
    }

    @Override // v0.AbstractC1352O
    public final C1350M f(int i9, C1350M c1350m, boolean z8) {
        AbstractC1506a.f(i9, h());
        G0.c cVar = this.f2138i;
        String str = z8 ? cVar.b(i9).f2335a : null;
        Integer valueOf = z8 ? Integer.valueOf(this.f2134e + i9) : null;
        long d4 = cVar.d(i9);
        long M8 = AbstractC1527v.M(cVar.b(i9).f2336b - cVar.b(0).f2336b) - this.f2135f;
        c1350m.getClass();
        c1350m.h(str, valueOf, 0, d4, M8, C1359b.f16869c, false);
        return c1350m;
    }

    @Override // v0.AbstractC1352O
    public final int h() {
        return this.f2138i.m.size();
    }

    @Override // v0.AbstractC1352O
    public final Object l(int i9) {
        AbstractC1506a.f(i9, h());
        return Integer.valueOf(this.f2134e + i9);
    }

    @Override // v0.AbstractC1352O
    public final C1351N m(int i9, C1351N c1351n, long j9) {
        boolean z8;
        long j10;
        long j11;
        k d4;
        long j12;
        AbstractC1506a.f(i9, 1);
        G0.c cVar = this.f2138i;
        boolean z9 = cVar.f2306d && cVar.f2307e != -9223372036854775807L && cVar.f2304b == -9223372036854775807L;
        long j13 = this.f2137h;
        if (z9) {
            long j14 = 0;
            if (j9 > 0) {
                j13 += j9;
                if (j13 > this.f2136g) {
                    z8 = true;
                    j12 = -9223372036854775807L;
                    j10 = -9223372036854775807L;
                    Object obj = C1351N.f16787q;
                    c1351n.b(this.f2139j, cVar, this.f2131b, this.f2132c, this.f2133d, true, (cVar.f2306d || cVar.f2307e == j10 || cVar.f2304b != j10) ? false : z8, this.f2140k, j12, this.f2136g, h() - 1, this.f2135f);
                    return c1351n;
                }
            }
            long j15 = this.f2135f + j13;
            long d7 = cVar.d(0);
            int i10 = 0;
            while (i10 < cVar.m.size() - 1 && j15 >= d7) {
                j15 -= d7;
                i10++;
                d7 = cVar.d(i10);
            }
            G0.h b9 = cVar.b(i10);
            List list = b9.f2337c;
            z8 = true;
            int size = list.size();
            j10 = -9223372036854775807L;
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    j11 = j14;
                    i11 = -1;
                    break;
                }
                j11 = j14;
                if (((G0.a) list.get(i11)).f2294b == 2) {
                    break;
                }
                i11++;
                j14 = j11;
            }
            if (i11 != -1 && (d4 = ((G0.m) ((G0.a) b9.f2337c.get(i11)).f2295c.get(0)).d()) != null && d4.A(d7) != j11) {
                j13 = (d4.b(d4.c(j15, d7)) + j13) - j15;
            }
        } else {
            z8 = true;
            j10 = -9223372036854775807L;
        }
        j12 = j13;
        Object obj2 = C1351N.f16787q;
        if (cVar.f2306d) {
        }
        c1351n.b(this.f2139j, cVar, this.f2131b, this.f2132c, this.f2133d, true, (cVar.f2306d || cVar.f2307e == j10 || cVar.f2304b != j10) ? false : z8, this.f2140k, j12, this.f2136g, h() - 1, this.f2135f);
        return c1351n;
    }

    @Override // v0.AbstractC1352O
    public final int o() {
        return 1;
    }
}
