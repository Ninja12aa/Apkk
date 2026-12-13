package I1;

import a1.B;
import a1.C;
import a1.D;
import java.math.RoundingMode;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class h implements C {

    /* renamed from: a, reason: collision with root package name */
    public final e f3238a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3239b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3240c;

    /* renamed from: d, reason: collision with root package name */
    public final long f3241d;

    /* renamed from: e, reason: collision with root package name */
    public final long f3242e;

    public h(e eVar, int i9, long j9, long j10) {
        this.f3238a = eVar;
        this.f3239b = i9;
        this.f3240c = j9;
        long j11 = (j10 - j9) / eVar.f3231c;
        this.f3241d = j11;
        this.f3242e = a(j11);
    }

    public final long a(long j9) {
        long j10 = j9 * this.f3239b;
        long j11 = this.f3238a.f3230b;
        String str = AbstractC1527v.f17731a;
        return AbstractC1527v.U(j10, 1000000L, j11, RoundingMode.DOWN);
    }

    @Override // a1.C
    public final boolean g() {
        return true;
    }

    @Override // a1.C
    public final B h(long j9) {
        e eVar = this.f3238a;
        long j10 = this.f3241d;
        long j11 = AbstractC1527v.j((eVar.f3230b * j9) / (this.f3239b * 1000000), 0L, j10 - 1);
        long j12 = this.f3240c;
        long a2 = a(j11);
        D d4 = new D(a2, (eVar.f3231c * j11) + j12);
        if (a2 >= j9 || j11 == j10 - 1) {
            return new B(d4, d4);
        }
        long j13 = j11 + 1;
        return new B(d4, new D(a(j13), (eVar.f3231c * j13) + j12));
    }

    @Override // a1.C
    public final long k() {
        return this.f3242e;
    }
}
