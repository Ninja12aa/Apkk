package H1;

import a1.K;
import u7.AbstractC1330t;
import y0.AbstractC1506a;
import y0.C1521p;
import y0.C1526u;

/* loaded from: classes.dex */
public final class x implements I {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0051i f2792a;

    /* renamed from: b, reason: collision with root package name */
    public final K f2793b = new K(new byte[10], 10);

    /* renamed from: c, reason: collision with root package name */
    public int f2794c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f2795d;

    /* renamed from: e, reason: collision with root package name */
    public C1526u f2796e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2797f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2798g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f2799h;

    /* renamed from: i, reason: collision with root package name */
    public int f2800i;

    /* renamed from: j, reason: collision with root package name */
    public int f2801j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f2802k;
    public long l;

    public x(InterfaceC0051i interfaceC0051i) {
        this.f2792a = interfaceC0051i;
    }

    @Override // H1.I
    public final void a() {
        this.f2794c = 0;
        this.f2795d = 0;
        this.f2799h = false;
        this.f2792a.a();
    }

    @Override // H1.I
    public final void b(C1526u c1526u, a1.s sVar, H h9) {
        this.f2796e = c1526u;
        this.f2792a.d(sVar, h9);
    }

    @Override // H1.I
    public final void c(int i9, C1521p c1521p) {
        AbstractC1506a.j(this.f2796e);
        int i10 = i9 & 1;
        InterfaceC0051i interfaceC0051i = this.f2792a;
        int i11 = -1;
        int i12 = 2;
        if (i10 != 0) {
            int i13 = this.f2794c;
            if (i13 != 0 && i13 != 1) {
                if (i13 == 2) {
                    AbstractC1506a.A("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i13 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f2801j != -1) {
                        AbstractC1506a.A("PesReader", "Unexpected start indicator: expected " + this.f2801j + " more bytes");
                    }
                    interfaceC0051i.e(c1521p.f17719c == 0);
                }
            }
            this.f2794c = 1;
            this.f2795d = 0;
        }
        int i14 = i9;
        while (c1521p.a() > 0) {
            int i15 = this.f2794c;
            if (i15 != 0) {
                K k2 = this.f2793b;
                if (i15 != 1) {
                    if (i15 == i12) {
                        if (d(c1521p, k2.f8279b, Math.min(10, this.f2800i)) && d(c1521p, null, this.f2800i)) {
                            k2.q(0);
                            this.l = -9223372036854775807L;
                            if (this.f2797f) {
                                k2.t(4);
                                k2.t(1);
                                k2.t(1);
                                long i16 = (k2.i(15) << 15) | (k2.i(3) << 30) | k2.i(15);
                                k2.t(1);
                                if (!this.f2799h && this.f2798g) {
                                    k2.t(4);
                                    k2.t(1);
                                    k2.t(1);
                                    k2.t(1);
                                    this.f2796e.b((k2.i(3) << 30) | (k2.i(15) << 15) | k2.i(15));
                                    this.f2799h = true;
                                }
                                this.l = this.f2796e.b(i16);
                            }
                            i14 |= this.f2802k ? 4 : 0;
                            interfaceC0051i.f(i14, this.l);
                            this.f2794c = 3;
                            this.f2795d = 0;
                        }
                    } else {
                        if (i15 != 3) {
                            throw new IllegalStateException();
                        }
                        int a2 = c1521p.a();
                        int i17 = this.f2801j;
                        int i18 = i17 == i11 ? 0 : a2 - i17;
                        if (i18 > 0) {
                            a2 -= i18;
                            c1521p.I(c1521p.f17718b + a2);
                        }
                        interfaceC0051i.c(c1521p);
                        int i19 = this.f2801j;
                        if (i19 != i11) {
                            int i20 = i19 - a2;
                            this.f2801j = i20;
                            if (i20 == 0) {
                                interfaceC0051i.e(false);
                                this.f2794c = 1;
                                this.f2795d = 0;
                            }
                        }
                    }
                } else if (d(c1521p, k2.f8279b, 9)) {
                    this.f2794c = e() ? 2 : 0;
                    this.f2795d = 0;
                }
            } else {
                c1521p.K(c1521p.a());
            }
            i11 = -1;
            i12 = 2;
        }
    }

    public final boolean d(C1521p c1521p, byte[] bArr, int i9) {
        int min = Math.min(c1521p.a(), i9 - this.f2795d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            c1521p.K(min);
        } else {
            c1521p.i(bArr, this.f2795d, min);
        }
        int i10 = this.f2795d + min;
        this.f2795d = i10;
        return i10 == i9;
    }

    public final boolean e() {
        K k2 = this.f2793b;
        k2.q(0);
        int i9 = k2.i(24);
        if (i9 != 1) {
            AbstractC1330t.i("Unexpected start code prefix: ", i9, "PesReader");
            this.f2801j = -1;
            return false;
        }
        k2.t(8);
        int i10 = k2.i(16);
        k2.t(5);
        this.f2802k = k2.h();
        k2.t(2);
        this.f2797f = k2.h();
        this.f2798g = k2.h();
        k2.t(6);
        int i11 = k2.i(8);
        this.f2800i = i11;
        if (i10 == 0) {
            this.f2801j = -1;
        } else {
            int i12 = (i10 - 3) - i11;
            this.f2801j = i12;
            if (i12 < 0) {
                AbstractC1506a.A("PesReader", "Found negative packet payload size: " + this.f2801j);
                this.f2801j = -1;
            }
        }
        return true;
    }
}
