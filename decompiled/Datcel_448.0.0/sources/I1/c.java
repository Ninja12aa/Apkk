package I1;

import a1.I;
import a1.n;
import a1.s;
import java.math.RoundingMode;
import v0.AbstractC1341D;
import v0.C1342E;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    public final s f3214a;

    /* renamed from: b, reason: collision with root package name */
    public final I f3215b;

    /* renamed from: c, reason: collision with root package name */
    public final e f3216c;

    /* renamed from: d, reason: collision with root package name */
    public final C1372o f3217d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3218e;

    /* renamed from: f, reason: collision with root package name */
    public long f3219f;

    /* renamed from: g, reason: collision with root package name */
    public int f3220g;

    /* renamed from: h, reason: collision with root package name */
    public long f3221h;

    public c(s sVar, I i9, e eVar, String str, int i10) {
        this.f3214a = sVar;
        this.f3215b = i9;
        this.f3216c = eVar;
        int i11 = eVar.f3232d;
        int i12 = eVar.f3229a;
        int i13 = (i11 * i12) / 8;
        int i14 = eVar.f3231c;
        if (i14 != i13) {
            throw C1342E.a(null, "Expected block size: " + i13 + "; got: " + i14);
        }
        int i15 = eVar.f3230b;
        int i16 = i15 * i13;
        int i17 = i16 * 8;
        int max = Math.max(i13, i16 / 10);
        this.f3218e = max;
        C1371n c1371n = new C1371n();
        c1371n.l = AbstractC1341D.n("audio/wav");
        c1371n.m = AbstractC1341D.n(str);
        c1371n.f16927h = i17;
        c1371n.f16928i = i17;
        c1371n.f16931n = max;
        c1371n.f16910E = i12;
        c1371n.f16911F = i15;
        c1371n.f16912G = i10;
        this.f3217d = new C1372o(c1371n);
    }

    @Override // I1.b
    public final void a(int i9, long j9) {
        this.f3214a.h(new h(this.f3216c, 1, i9, j9));
        C1372o c1372o = this.f3217d;
        I i10 = this.f3215b;
        i10.c(c1372o);
        i10.getClass();
    }

    @Override // I1.b
    public final void b(long j9) {
        this.f3219f = j9;
        this.f3220g = 0;
        this.f3221h = 0L;
    }

    @Override // I1.b
    public final boolean c(n nVar, long j9) {
        int i9;
        int i10;
        long j10 = j9;
        while (j10 > 0 && (i9 = this.f3220g) < (i10 = this.f3218e)) {
            int a2 = this.f3215b.a(nVar, (int) Math.min(i10 - i9, j10), true);
            if (a2 == -1) {
                j10 = 0;
            } else {
                this.f3220g += a2;
                j10 -= a2;
            }
        }
        e eVar = this.f3216c;
        int i11 = this.f3220g;
        int i12 = eVar.f3231c;
        int i13 = i11 / i12;
        if (i13 > 0) {
            long j11 = this.f3219f;
            long j12 = this.f3221h;
            long j13 = eVar.f3230b;
            String str = AbstractC1527v.f17731a;
            long U8 = j11 + AbstractC1527v.U(j12, 1000000L, j13, RoundingMode.DOWN);
            int i14 = i13 * i12;
            int i15 = this.f3220g - i14;
            this.f3215b.b(U8, 1, i14, i15, null);
            this.f3221h += i13;
            this.f3220g = i15;
        }
        return j10 <= 0;
    }
}
