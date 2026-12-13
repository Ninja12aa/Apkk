package S0;

import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class d0 implements v1.f {

    /* renamed from: a, reason: collision with root package name */
    public long f6036a;

    /* renamed from: b, reason: collision with root package name */
    public long f6037b;

    /* renamed from: c, reason: collision with root package name */
    public Object f6038c;

    /* renamed from: d, reason: collision with root package name */
    public Object f6039d;

    public d0(int i9, long j9) {
        AbstractC1506a.i(((W0.a) this.f6038c) == null);
        this.f6036a = j9;
        this.f6037b = j9 + i9;
    }

    @Override // v1.f
    public a1.C a() {
        AbstractC1506a.i(this.f6036a != -1);
        return new a1.v((a1.w) this.f6038c, this.f6036a, 0);
    }

    @Override // v1.f
    public long b(a1.n nVar) {
        long j9 = this.f6037b;
        if (j9 < 0) {
            return -1L;
        }
        long j10 = -(j9 + 2);
        this.f6037b = -1L;
        return j10;
    }

    @Override // v1.f
    public void f(long j9) {
        long[] jArr = (long[]) ((R2.C) this.f6039d).f5717b;
        this.f6037b = jArr[AbstractC1527v.e(jArr, j9, true)];
    }

    public d0(String str, byte[] bArr, long j9, long j10) {
        this.f6038c = str;
        this.f6039d = bArr;
        this.f6036a = j9;
        this.f6037b = j10;
    }
}
