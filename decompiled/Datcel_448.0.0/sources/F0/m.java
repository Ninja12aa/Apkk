package F0;

import S0.C0252b;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final T0.d f2181a;

    /* renamed from: b, reason: collision with root package name */
    public final G0.m f2182b;

    /* renamed from: c, reason: collision with root package name */
    public final G0.b f2183c;

    /* renamed from: d, reason: collision with root package name */
    public final k f2184d;

    /* renamed from: e, reason: collision with root package name */
    public final long f2185e;

    /* renamed from: f, reason: collision with root package name */
    public final long f2186f;

    public m(long j9, G0.m mVar, G0.b bVar, T0.d dVar, long j10, k kVar) {
        this.f2185e = j9;
        this.f2182b = mVar;
        this.f2183c = bVar;
        this.f2186f = j10;
        this.f2181a = dVar;
        this.f2184d = kVar;
    }

    public final m a(long j9, G0.m mVar) {
        long c3;
        long c9;
        k d4 = this.f2182b.d();
        k d7 = mVar.d();
        if (d4 == null) {
            return new m(j9, mVar, this.f2183c, this.f2181a, this.f2186f, d4);
        }
        if (!d4.q()) {
            return new m(j9, mVar, this.f2183c, this.f2181a, this.f2186f, d7);
        }
        long A8 = d4.A(j9);
        if (A8 == 0) {
            return new m(j9, mVar, this.f2183c, this.f2181a, this.f2186f, d7);
        }
        AbstractC1506a.j(d7);
        long v9 = d4.v();
        long b9 = d4.b(v9);
        long j10 = A8 + v9;
        long j11 = j10 - 1;
        long e9 = d4.e(j11, j9) + d4.b(j11);
        long v10 = d7.v();
        long b10 = d7.b(v10);
        long j12 = this.f2186f;
        if (e9 == b10) {
            c3 = j10 - v10;
        } else {
            if (e9 < b10) {
                throw new C0252b();
            }
            if (b10 < b9) {
                c9 = j12 - (d7.c(b9, j9) - v9);
                return new m(j9, mVar, this.f2183c, this.f2181a, c9, d7);
            }
            c3 = d4.c(b10, j9) - v10;
        }
        c9 = c3 + j12;
        return new m(j9, mVar, this.f2183c, this.f2181a, c9, d7);
    }

    public final long b(long j9) {
        k kVar = this.f2184d;
        AbstractC1506a.j(kVar);
        return kVar.k(this.f2185e, j9) + this.f2186f;
    }

    public final long c(long j9) {
        long b9 = b(j9);
        k kVar = this.f2184d;
        AbstractC1506a.j(kVar);
        return (kVar.D(this.f2185e, j9) + b9) - 1;
    }

    public final long d() {
        k kVar = this.f2184d;
        AbstractC1506a.j(kVar);
        return kVar.A(this.f2185e);
    }

    public final long e(long j9) {
        long f9 = f(j9);
        k kVar = this.f2184d;
        AbstractC1506a.j(kVar);
        return kVar.e(j9 - this.f2186f, this.f2185e) + f9;
    }

    public final long f(long j9) {
        k kVar = this.f2184d;
        AbstractC1506a.j(kVar);
        return kVar.b(j9 - this.f2186f);
    }

    public final boolean g(long j9, long j10) {
        k kVar = this.f2184d;
        AbstractC1506a.j(kVar);
        return kVar.q() || j10 == -9223372036854775807L || e(j9) <= j10;
    }
}
