package G0;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;
import v0.C1372o;
import z4.AbstractC1555a;

/* loaded from: classes.dex */
public final class p extends n {

    /* renamed from: j, reason: collision with root package name */
    public final s3.k f2363j;

    /* renamed from: k, reason: collision with root package name */
    public final s3.k f2364k;
    public final long l;

    public p(j jVar, long j9, long j10, long j11, long j12, long j13, List list, long j14, s3.k kVar, s3.k kVar2, long j15, long j16) {
        super(jVar, j9, j10, j11, j13, list, j14, j15, j16);
        this.f2363j = kVar;
        this.f2364k = kVar2;
        this.l = j12;
    }

    @Override // G0.s
    public final j a(m mVar) {
        s3.k kVar = this.f2363j;
        if (kVar == null) {
            return this.f2369a;
        }
        C1372o c1372o = mVar.f2351a;
        return new j(0L, -1L, kVar.q(c1372o.f16959a, 0L, 0L, c1372o.f16968j));
    }

    @Override // G0.n
    public final long d(long j9) {
        if (this.f2358f != null) {
            return r0.size();
        }
        long j10 = this.l;
        if (j10 != -1) {
            return (j10 - this.f2356d) + 1;
        }
        if (j9 == -9223372036854775807L) {
            return -1L;
        }
        BigInteger multiply = BigInteger.valueOf(j9).multiply(BigInteger.valueOf(this.f2370b));
        BigInteger multiply2 = BigInteger.valueOf(this.f2357e).multiply(BigInteger.valueOf(1000000L));
        RoundingMode roundingMode = RoundingMode.CEILING;
        int i9 = AbstractC1555a.f18045a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // G0.n
    public final j h(k kVar, long j9) {
        long j10 = this.f2356d;
        List list = this.f2358f;
        long j11 = list != null ? ((q) list.get((int) (j9 - j10))).f2365a : (j9 - j10) * this.f2357e;
        C1372o c1372o = kVar.f2351a;
        return new j(0L, -1L, this.f2364k.q(c1372o.f16959a, j9, j11, c1372o.f16968j));
    }
}
