package c1;

import a1.B;
import a1.D;
import a1.I;
import java.math.RoundingMode;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final d f9732a;

    /* renamed from: b, reason: collision with root package name */
    public final I f9733b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9734c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9735d;

    /* renamed from: e, reason: collision with root package name */
    public final long f9736e;

    /* renamed from: f, reason: collision with root package name */
    public int f9737f;

    /* renamed from: g, reason: collision with root package name */
    public int f9738g;

    /* renamed from: h, reason: collision with root package name */
    public int f9739h;

    /* renamed from: i, reason: collision with root package name */
    public int f9740i;

    /* renamed from: j, reason: collision with root package name */
    public int f9741j;

    /* renamed from: k, reason: collision with root package name */
    public int f9742k;
    public long l;
    public long[] m;

    /* renamed from: n, reason: collision with root package name */
    public int[] f9743n;

    public e(int i9, d dVar, I i10) {
        this.f9732a = dVar;
        int a2 = dVar.a();
        boolean z8 = true;
        if (a2 != 1 && a2 != 2) {
            z8 = false;
        }
        AbstractC1506a.c(z8);
        int i11 = (((i9 % 10) + 48) << 8) | ((i9 / 10) + 48);
        this.f9734c = (a2 == 2 ? 1667497984 : 1651965952) | i11;
        int i12 = dVar.f9729d;
        long j9 = dVar.f9727b * 1000000;
        long j10 = dVar.f9728c;
        String str = AbstractC1527v.f17731a;
        this.f9736e = AbstractC1527v.U(i12, j9, j10, RoundingMode.DOWN);
        this.f9733b = i10;
        this.f9735d = a2 == 2 ? i11 | 1650720768 : -1;
        this.l = -1L;
        this.m = new long[512];
        this.f9743n = new int[512];
        this.f9737f = i12;
    }

    public final D a(int i9) {
        return new D(((this.f9736e * 1) / this.f9737f) * this.f9743n[i9], this.m[i9]);
    }

    public final B b(long j9) {
        if (this.f9742k == 0) {
            D d4 = new D(0L, this.l);
            return new B(d4, d4);
        }
        int i9 = (int) (j9 / ((this.f9736e * 1) / this.f9737f));
        int d7 = AbstractC1527v.d(this.f9743n, i9, true, true);
        if (this.f9743n[d7] == i9) {
            D a2 = a(d7);
            return new B(a2, a2);
        }
        D a4 = a(d7);
        int i10 = d7 + 1;
        return i10 < this.m.length ? new B(a4, a(i10)) : new B(a4, a4);
    }
}
