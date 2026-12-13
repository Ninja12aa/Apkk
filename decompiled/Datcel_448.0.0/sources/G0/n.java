package G0;

import java.math.RoundingMode;
import java.util.List;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public abstract class n extends s {

    /* renamed from: d, reason: collision with root package name */
    public final long f2356d;

    /* renamed from: e, reason: collision with root package name */
    public final long f2357e;

    /* renamed from: f, reason: collision with root package name */
    public final List f2358f;

    /* renamed from: g, reason: collision with root package name */
    public final long f2359g;

    /* renamed from: h, reason: collision with root package name */
    public final long f2360h;

    /* renamed from: i, reason: collision with root package name */
    public final long f2361i;

    public n(j jVar, long j9, long j10, long j11, long j12, List list, long j13, long j14, long j15) {
        super(jVar, j9, j10);
        this.f2356d = j11;
        this.f2357e = j12;
        this.f2358f = list;
        this.f2361i = j13;
        this.f2359g = j14;
        this.f2360h = j15;
    }

    public final long b(long j9, long j10) {
        long d4 = d(j9);
        return d4 != -1 ? d4 : (int) (f((j10 - this.f2360h) + this.f2361i, j9) - c(j9, j10));
    }

    public final long c(long j9, long j10) {
        long d4 = d(j9);
        long j11 = this.f2356d;
        if (d4 == -1) {
            long j12 = this.f2359g;
            if (j12 != -9223372036854775807L) {
                return Math.max(j11, f((j10 - this.f2360h) - j12, j9));
            }
        }
        return j11;
    }

    public abstract long d(long j9);

    public final long e(long j9, long j10) {
        long j11 = this.f2370b;
        long j12 = this.f2356d;
        List list = this.f2358f;
        if (list != null) {
            return (((q) list.get((int) (j9 - j12))).f2366b * 1000000) / j11;
        }
        long d4 = d(j10);
        return (d4 == -1 || j9 != (j12 + d4) - 1) ? (this.f2357e * 1000000) / j11 : j10 - g(j9);
    }

    public final long f(long j9, long j10) {
        long d4 = d(j10);
        long j11 = this.f2356d;
        if (d4 != 0) {
            if (this.f2358f != null) {
                long j12 = (d4 + j11) - 1;
                long j13 = j11;
                while (j13 <= j12) {
                    long j14 = ((j12 - j13) / 2) + j13;
                    long g2 = g(j14);
                    if (g2 < j9) {
                        j13 = j14 + 1;
                    } else {
                        if (g2 <= j9) {
                            return j14;
                        }
                        j12 = j14 - 1;
                    }
                }
                return j13 == j11 ? j13 : j12;
            }
            long j15 = (j9 / ((this.f2357e * 1000000) / this.f2370b)) + j11;
            if (j15 >= j11) {
                return d4 == -1 ? j15 : Math.min(j15, (j11 + d4) - 1);
            }
        }
        return j11;
    }

    public final long g(long j9) {
        long j10 = this.f2356d;
        List list = this.f2358f;
        long j11 = list != null ? ((q) list.get((int) (j9 - j10))).f2365a - this.f2371c : (j9 - j10) * this.f2357e;
        String str = AbstractC1527v.f17731a;
        return AbstractC1527v.U(j11, 1000000L, this.f2370b, RoundingMode.DOWN);
    }

    public abstract j h(k kVar, long j9);

    public boolean i() {
        return this.f2358f != null;
    }
}
