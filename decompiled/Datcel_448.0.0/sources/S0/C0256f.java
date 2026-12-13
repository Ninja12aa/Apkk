package S0;

import v0.AbstractC1352O;
import v0.C1350M;
import v0.C1351N;
import v0.C1359b;
import y0.AbstractC1527v;

/* renamed from: S0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0256f extends AbstractC0275z {

    /* renamed from: c, reason: collision with root package name */
    public final long f6052c;

    /* renamed from: d, reason: collision with root package name */
    public final long f6053d;

    /* renamed from: e, reason: collision with root package name */
    public final long f6054e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f6055f;

    public C0256f(AbstractC1352O abstractC1352O, long j9, long j10) {
        super(abstractC1352O);
        if (j10 != Long.MIN_VALUE && j10 < j9) {
            throw new C0257g(2, j9, j10);
        }
        boolean z8 = false;
        if (abstractC1352O.h() != 1) {
            throw new C0257g(0);
        }
        C1351N m = abstractC1352O.m(0, new C1351N(), 0L);
        long max = Math.max(0L, j9);
        if (!m.f16799k && max != 0 && !m.f16796h) {
            throw new C0257g(1);
        }
        long max2 = j10 == Long.MIN_VALUE ? m.m : Math.max(0L, j10);
        long j11 = m.m;
        if (j11 != -9223372036854775807L) {
            max2 = max2 > j11 ? j11 : max2;
            if (max > max2) {
                max = max2;
            }
        }
        this.f6052c = max;
        this.f6053d = max2;
        this.f6054e = max2 != -9223372036854775807L ? max2 - max : -9223372036854775807L;
        if (m.f16797i && (max2 == -9223372036854775807L || (j11 != -9223372036854775807L && max2 == j11))) {
            z8 = true;
        }
        this.f6055f = z8;
    }

    @Override // S0.AbstractC0275z, v0.AbstractC1352O
    public final C1350M f(int i9, C1350M c1350m, boolean z8) {
        this.f6200b.f(0, c1350m, z8);
        long j9 = c1350m.f16784e - this.f6052c;
        long j10 = this.f6054e;
        c1350m.h(c1350m.f16780a, c1350m.f16781b, 0, j10 != -9223372036854775807L ? j10 - j9 : -9223372036854775807L, j9, C1359b.f16869c, false);
        return c1350m;
    }

    @Override // S0.AbstractC0275z, v0.AbstractC1352O
    public final C1351N m(int i9, C1351N c1351n, long j9) {
        this.f6200b.m(0, c1351n, 0L);
        long j10 = c1351n.f16802p;
        long j11 = this.f6052c;
        c1351n.f16802p = j10 + j11;
        c1351n.m = this.f6054e;
        c1351n.f16797i = this.f6055f;
        long j12 = c1351n.l;
        if (j12 != -9223372036854775807L) {
            long max = Math.max(j12, j11);
            c1351n.l = max;
            long j13 = this.f6053d;
            if (j13 != -9223372036854775807L) {
                max = Math.min(max, j13);
            }
            c1351n.l = max - j11;
        }
        long Y3 = AbstractC1527v.Y(j11);
        long j14 = c1351n.f16793e;
        if (j14 != -9223372036854775807L) {
            c1351n.f16793e = j14 + Y3;
        }
        long j15 = c1351n.f16794f;
        if (j15 != -9223372036854775807L) {
            c1351n.f16794f = j15 + Y3;
        }
        return c1351n;
    }
}
