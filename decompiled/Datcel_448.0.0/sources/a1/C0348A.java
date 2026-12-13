package a1;

import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: a1.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0348A implements C {

    /* renamed from: a, reason: collision with root package name */
    public final L0.w f8252a;

    /* renamed from: b, reason: collision with root package name */
    public final L0.w f8253b;

    /* renamed from: c, reason: collision with root package name */
    public long f8254c;

    public C0348A(long[] jArr, long[] jArr2, long j9) {
        AbstractC1506a.c(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            this.f8252a = new L0.w(length, 13);
            this.f8253b = new L0.w(length, 13);
        } else {
            int i9 = length + 1;
            L0.w wVar = new L0.w(i9, 13);
            this.f8252a = wVar;
            L0.w wVar2 = new L0.w(i9, 13);
            this.f8253b = wVar2;
            wVar.c(0L);
            wVar2.c(0L);
        }
        this.f8252a.d(jArr);
        this.f8253b.d(jArr2);
        this.f8254c = j9;
    }

    public final void a(long j9, long j10) {
        L0.w wVar = this.f8253b;
        int i9 = wVar.f4273a;
        L0.w wVar2 = this.f8252a;
        if (i9 == 0 && j9 > 0) {
            wVar2.c(0L);
            wVar.c(0L);
        }
        wVar2.c(j10);
        wVar.c(j9);
    }

    @Override // a1.C
    public final boolean g() {
        return this.f8253b.f4273a > 0;
    }

    @Override // a1.C
    public final B h(long j9) {
        L0.w wVar = this.f8253b;
        if (wVar.f4273a == 0) {
            D d4 = D.f8257c;
            return new B(d4, d4);
        }
        int b9 = AbstractC1527v.b(wVar, j9);
        long i9 = wVar.i(b9);
        L0.w wVar2 = this.f8252a;
        D d7 = new D(i9, wVar2.i(b9));
        if (i9 == j9 || b9 == wVar.f4273a - 1) {
            return new B(d7, d7);
        }
        int i10 = b9 + 1;
        return new B(d7, new D(wVar.i(i10), wVar2.i(i10)));
    }

    @Override // a1.C
    public final long k() {
        return this.f8254c;
    }
}
