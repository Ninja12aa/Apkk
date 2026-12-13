package E;

import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class e extends ViewGroup.MarginLayoutParams {

    /* renamed from: A, reason: collision with root package name */
    public float f1615A;

    /* renamed from: B, reason: collision with root package name */
    public String f1616B;

    /* renamed from: C, reason: collision with root package name */
    public int f1617C;

    /* renamed from: D, reason: collision with root package name */
    public float f1618D;

    /* renamed from: E, reason: collision with root package name */
    public float f1619E;

    /* renamed from: F, reason: collision with root package name */
    public int f1620F;

    /* renamed from: G, reason: collision with root package name */
    public int f1621G;

    /* renamed from: H, reason: collision with root package name */
    public int f1622H;

    /* renamed from: I, reason: collision with root package name */
    public int f1623I;

    /* renamed from: J, reason: collision with root package name */
    public int f1624J;

    /* renamed from: K, reason: collision with root package name */
    public int f1625K;

    /* renamed from: L, reason: collision with root package name */
    public int f1626L;

    /* renamed from: M, reason: collision with root package name */
    public int f1627M;

    /* renamed from: N, reason: collision with root package name */
    public float f1628N;

    /* renamed from: O, reason: collision with root package name */
    public float f1629O;
    public int P;

    /* renamed from: Q, reason: collision with root package name */
    public int f1630Q;

    /* renamed from: R, reason: collision with root package name */
    public int f1631R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f1632S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f1633T;

    /* renamed from: U, reason: collision with root package name */
    public String f1634U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f1635V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f1636W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f1637X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f1638Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f1639Z;

    /* renamed from: a, reason: collision with root package name */
    public int f1640a;

    /* renamed from: a0, reason: collision with root package name */
    public int f1641a0;

    /* renamed from: b, reason: collision with root package name */
    public int f1642b;

    /* renamed from: b0, reason: collision with root package name */
    public int f1643b0;

    /* renamed from: c, reason: collision with root package name */
    public float f1644c;

    /* renamed from: c0, reason: collision with root package name */
    public int f1645c0;

    /* renamed from: d, reason: collision with root package name */
    public int f1646d;
    public int d0;

    /* renamed from: e, reason: collision with root package name */
    public int f1647e;

    /* renamed from: e0, reason: collision with root package name */
    public int f1648e0;

    /* renamed from: f, reason: collision with root package name */
    public int f1649f;

    /* renamed from: f0, reason: collision with root package name */
    public int f1650f0;

    /* renamed from: g, reason: collision with root package name */
    public int f1651g;

    /* renamed from: g0, reason: collision with root package name */
    public float f1652g0;

    /* renamed from: h, reason: collision with root package name */
    public int f1653h;

    /* renamed from: h0, reason: collision with root package name */
    public int f1654h0;

    /* renamed from: i, reason: collision with root package name */
    public int f1655i;

    /* renamed from: i0, reason: collision with root package name */
    public int f1656i0;

    /* renamed from: j, reason: collision with root package name */
    public int f1657j;

    /* renamed from: j0, reason: collision with root package name */
    public float f1658j0;

    /* renamed from: k, reason: collision with root package name */
    public int f1659k;

    /* renamed from: k0, reason: collision with root package name */
    public C.d f1660k0;
    public int l;
    public int m;

    /* renamed from: n, reason: collision with root package name */
    public int f1661n;

    /* renamed from: o, reason: collision with root package name */
    public float f1662o;

    /* renamed from: p, reason: collision with root package name */
    public int f1663p;

    /* renamed from: q, reason: collision with root package name */
    public int f1664q;

    /* renamed from: r, reason: collision with root package name */
    public int f1665r;

    /* renamed from: s, reason: collision with root package name */
    public int f1666s;

    /* renamed from: t, reason: collision with root package name */
    public int f1667t;

    /* renamed from: u, reason: collision with root package name */
    public int f1668u;

    /* renamed from: v, reason: collision with root package name */
    public int f1669v;

    /* renamed from: w, reason: collision with root package name */
    public int f1670w;

    /* renamed from: x, reason: collision with root package name */
    public int f1671x;

    /* renamed from: y, reason: collision with root package name */
    public int f1672y;

    /* renamed from: z, reason: collision with root package name */
    public float f1673z;

    public final void a() {
        this.f1638Y = false;
        this.f1635V = true;
        this.f1636W = true;
        int i9 = ((ViewGroup.MarginLayoutParams) this).width;
        if (i9 == -2 && this.f1632S) {
            this.f1635V = false;
            if (this.f1622H == 0) {
                this.f1622H = 1;
            }
        }
        int i10 = ((ViewGroup.MarginLayoutParams) this).height;
        if (i10 == -2 && this.f1633T) {
            this.f1636W = false;
            if (this.f1623I == 0) {
                this.f1623I = 1;
            }
        }
        if (i9 == 0 || i9 == -1) {
            this.f1635V = false;
            if (i9 == 0 && this.f1622H == 1) {
                ((ViewGroup.MarginLayoutParams) this).width = -2;
                this.f1632S = true;
            }
        }
        if (i10 == 0 || i10 == -1) {
            this.f1636W = false;
            if (i10 == 0 && this.f1623I == 1) {
                ((ViewGroup.MarginLayoutParams) this).height = -2;
                this.f1633T = true;
            }
        }
        if (this.f1644c == -1.0f && this.f1640a == -1 && this.f1642b == -1) {
            return;
        }
        this.f1638Y = true;
        this.f1635V = true;
        this.f1636W = true;
        if (!(this.f1660k0 instanceof C.h)) {
            this.f1660k0 = new C.h();
        }
        ((C.h) this.f1660k0).B(this.f1631R);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void resolveLayoutDirection(int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
        int i15 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
        super.resolveLayoutDirection(i9);
        boolean z8 = false;
        boolean z9 = 1 == getLayoutDirection();
        this.f1645c0 = -1;
        this.d0 = -1;
        this.f1641a0 = -1;
        this.f1643b0 = -1;
        this.f1648e0 = this.f1667t;
        this.f1650f0 = this.f1669v;
        float f9 = this.f1673z;
        this.f1652g0 = f9;
        int i16 = this.f1640a;
        this.f1654h0 = i16;
        int i17 = this.f1642b;
        this.f1656i0 = i17;
        float f10 = this.f1644c;
        this.f1658j0 = f10;
        if (z9) {
            int i18 = this.f1663p;
            if (i18 != -1) {
                this.f1645c0 = i18;
            } else {
                int i19 = this.f1664q;
                if (i19 != -1) {
                    this.d0 = i19;
                }
                i10 = this.f1665r;
                if (i10 != -1) {
                    this.f1643b0 = i10;
                    z8 = true;
                }
                i11 = this.f1666s;
                if (i11 != -1) {
                    this.f1641a0 = i11;
                    z8 = true;
                }
                i12 = this.f1671x;
                if (i12 != -1) {
                    this.f1650f0 = i12;
                }
                i13 = this.f1672y;
                if (i13 != -1) {
                    this.f1648e0 = i13;
                }
                if (z8) {
                    this.f1652g0 = 1.0f - f9;
                }
                if (this.f1638Y && this.f1631R == 1) {
                    if (f10 == -1.0f) {
                        this.f1658j0 = 1.0f - f10;
                        this.f1654h0 = -1;
                        this.f1656i0 = -1;
                    } else if (i16 != -1) {
                        this.f1656i0 = i16;
                        this.f1654h0 = -1;
                        this.f1658j0 = -1.0f;
                    } else if (i17 != -1) {
                        this.f1654h0 = i17;
                        this.f1656i0 = -1;
                        this.f1658j0 = -1.0f;
                    }
                }
            }
            z8 = true;
            i10 = this.f1665r;
            if (i10 != -1) {
            }
            i11 = this.f1666s;
            if (i11 != -1) {
            }
            i12 = this.f1671x;
            if (i12 != -1) {
            }
            i13 = this.f1672y;
            if (i13 != -1) {
            }
            if (z8) {
            }
            if (this.f1638Y) {
                if (f10 == -1.0f) {
                }
            }
        } else {
            int i20 = this.f1663p;
            if (i20 != -1) {
                this.f1643b0 = i20;
            }
            int i21 = this.f1664q;
            if (i21 != -1) {
                this.f1641a0 = i21;
            }
            int i22 = this.f1665r;
            if (i22 != -1) {
                this.f1645c0 = i22;
            }
            int i23 = this.f1666s;
            if (i23 != -1) {
                this.d0 = i23;
            }
            int i24 = this.f1671x;
            if (i24 != -1) {
                this.f1648e0 = i24;
            }
            int i25 = this.f1672y;
            if (i25 != -1) {
                this.f1650f0 = i25;
            }
        }
        if (this.f1665r == -1 && this.f1666s == -1 && this.f1664q == -1 && this.f1663p == -1) {
            int i26 = this.f1649f;
            if (i26 != -1) {
                this.f1645c0 = i26;
                if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i15 > 0) {
                    ((ViewGroup.MarginLayoutParams) this).rightMargin = i15;
                }
            } else {
                int i27 = this.f1651g;
                if (i27 != -1) {
                    this.d0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i15 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i15;
                    }
                }
            }
            int i28 = this.f1646d;
            if (i28 != -1) {
                this.f1641a0 = i28;
                if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i14 <= 0) {
                    return;
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i14;
                return;
            }
            int i29 = this.f1647e;
            if (i29 != -1) {
                this.f1643b0 = i29;
                if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i14 <= 0) {
                    return;
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i14;
            }
        }
    }
}
