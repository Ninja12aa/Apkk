package H1;

import y0.AbstractC1527v;
import y0.C1521p;
import y0.C1526u;

/* loaded from: classes.dex */
public final class D implements I {

    /* renamed from: a, reason: collision with root package name */
    public final C f2511a;

    /* renamed from: b, reason: collision with root package name */
    public final C1521p f2512b = new C1521p(32);

    /* renamed from: c, reason: collision with root package name */
    public int f2513c;

    /* renamed from: d, reason: collision with root package name */
    public int f2514d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2515e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2516f;

    public D(C c3) {
        this.f2511a = c3;
    }

    @Override // H1.I
    public final void a() {
        this.f2516f = true;
    }

    @Override // H1.I
    public final void b(C1526u c1526u, a1.s sVar, H h9) {
        this.f2511a.b(c1526u, sVar, h9);
        this.f2516f = true;
    }

    @Override // H1.I
    public final void c(int i9, C1521p c1521p) {
        boolean z8 = (i9 & 1) != 0;
        int x8 = z8 ? c1521p.f17718b + c1521p.x() : -1;
        if (this.f2516f) {
            if (!z8) {
                return;
            }
            this.f2516f = false;
            c1521p.J(x8);
            this.f2514d = 0;
        }
        while (c1521p.a() > 0) {
            int i10 = this.f2514d;
            C1521p c1521p2 = this.f2512b;
            if (i10 < 3) {
                if (i10 == 0) {
                    int x9 = c1521p.x();
                    c1521p.J(c1521p.f17718b - 1);
                    if (x9 == 255) {
                        this.f2516f = true;
                        return;
                    }
                }
                int min = Math.min(c1521p.a(), 3 - this.f2514d);
                c1521p.i(c1521p2.f17717a, this.f2514d, min);
                int i11 = this.f2514d + min;
                this.f2514d = i11;
                if (i11 == 3) {
                    c1521p2.J(0);
                    c1521p2.I(3);
                    c1521p2.K(1);
                    int x10 = c1521p2.x();
                    int x11 = c1521p2.x();
                    this.f2515e = (x10 & 128) != 0;
                    int i12 = (((x10 & 15) << 8) | x11) + 3;
                    this.f2513c = i12;
                    byte[] bArr = c1521p2.f17717a;
                    if (bArr.length < i12) {
                        c1521p2.c(Math.min(4098, Math.max(i12, bArr.length * 2)));
                    }
                }
            } else {
                int min2 = Math.min(c1521p.a(), this.f2513c - this.f2514d);
                c1521p.i(c1521p2.f17717a, this.f2514d, min2);
                int i13 = this.f2514d + min2;
                this.f2514d = i13;
                int i14 = this.f2513c;
                if (i13 != i14) {
                    continue;
                } else {
                    if (!this.f2515e) {
                        c1521p2.I(i14);
                    } else {
                        if (AbstractC1527v.m(0, c1521p2.f17717a, i14, -1) != 0) {
                            this.f2516f = true;
                            return;
                        }
                        c1521p2.I(this.f2513c - 4);
                    }
                    c1521p2.J(0);
                    this.f2511a.c(c1521p2);
                    this.f2514d = 0;
                }
            }
        }
    }
}
