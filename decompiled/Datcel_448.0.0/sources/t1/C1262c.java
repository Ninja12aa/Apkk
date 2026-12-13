package t1;

import a1.B;
import a1.D;
import android.util.Pair;
import y0.AbstractC1527v;

/* renamed from: t1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1262c implements InterfaceC1265f {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f16140a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f16141b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16142c;

    public C1262c(long[] jArr, long[] jArr2, long j9) {
        this.f16140a = jArr;
        this.f16141b = jArr2;
        this.f16142c = j9 == -9223372036854775807L ? AbstractC1527v.M(jArr2[jArr2.length - 1]) : j9;
    }

    public static Pair a(long[] jArr, long[] jArr2, long j9) {
        int e9 = AbstractC1527v.e(jArr, j9, true);
        long j10 = jArr[e9];
        long j11 = jArr2[e9];
        int i9 = e9 + 1;
        if (i9 == jArr.length) {
            return Pair.create(Long.valueOf(j10), Long.valueOf(j11));
        }
        return Pair.create(Long.valueOf(j9), Long.valueOf(((long) ((jArr[i9] == j10 ? 0.0d : (j9 - j10) / (r6 - j10)) * (jArr2[i9] - j11))) + j11));
    }

    @Override // t1.InterfaceC1265f
    public final long b(long j9) {
        return AbstractC1527v.M(((Long) a(this.f16140a, this.f16141b, j9).second).longValue());
    }

    @Override // t1.InterfaceC1265f
    public final long c() {
        return -1L;
    }

    @Override // t1.InterfaceC1265f
    public final long f() {
        return 0L;
    }

    @Override // a1.C
    public final boolean g() {
        return true;
    }

    @Override // a1.C
    public final B h(long j9) {
        Pair a2 = a(this.f16141b, this.f16140a, AbstractC1527v.Y(AbstractC1527v.j(j9, 0L, this.f16142c)));
        D d4 = new D(AbstractC1527v.M(((Long) a2.first).longValue()), ((Long) a2.second).longValue());
        return new B(d4, d4);
    }

    @Override // t1.InterfaceC1265f
    public final int j() {
        return -2147483647;
    }

    @Override // a1.C
    public final long k() {
        return this.f16142c;
    }
}
