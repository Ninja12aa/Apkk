package t1;

import a1.B;
import a1.D;
import y0.AbstractC1527v;

/* renamed from: t1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1266g implements InterfaceC1265f {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f16163a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f16164b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16165c;

    /* renamed from: d, reason: collision with root package name */
    public final long f16166d;

    /* renamed from: e, reason: collision with root package name */
    public final long f16167e;

    /* renamed from: f, reason: collision with root package name */
    public final int f16168f;

    public C1266g(long[] jArr, long[] jArr2, long j9, long j10, long j11, int i9) {
        this.f16163a = jArr;
        this.f16164b = jArr2;
        this.f16165c = j9;
        this.f16166d = j10;
        this.f16167e = j11;
        this.f16168f = i9;
    }

    @Override // t1.InterfaceC1265f
    public final long b(long j9) {
        return this.f16163a[AbstractC1527v.e(this.f16164b, j9, true)];
    }

    @Override // t1.InterfaceC1265f
    public final long c() {
        return this.f16167e;
    }

    @Override // t1.InterfaceC1265f
    public final long f() {
        return this.f16166d;
    }

    @Override // a1.C
    public final boolean g() {
        return true;
    }

    @Override // a1.C
    public final B h(long j9) {
        long[] jArr = this.f16163a;
        int e9 = AbstractC1527v.e(jArr, j9, true);
        long j10 = jArr[e9];
        long[] jArr2 = this.f16164b;
        D d4 = new D(j10, jArr2[e9]);
        if (j10 >= j9 || e9 == jArr.length - 1) {
            return new B(d4, d4);
        }
        int i9 = e9 + 1;
        return new B(d4, new D(jArr[i9], jArr2[i9]));
    }

    @Override // t1.InterfaceC1265f
    public final int j() {
        return this.f16168f;
    }

    @Override // a1.C
    public final long k() {
        return this.f16165c;
    }
}
