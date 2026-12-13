package androidx.recyclerview.widget;

import C0.S;
import N1.AbstractC0161w;
import N1.C0152m;
import N1.C0157s;
import N1.C0158t;
import N1.C0159u;
import N1.H;
import N1.I;
import N1.J;
import N1.O;
import N1.T;
import N1.U;
import N1.X;
import N1.r;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import h.e;
import java.util.ArrayList;
import java.util.List;
import r2.AbstractC1195i;

/* loaded from: classes.dex */
public class LinearLayoutManager extends I implements T {

    /* renamed from: A, reason: collision with root package name */
    public final S f9185A;

    /* renamed from: B, reason: collision with root package name */
    public final r f9186B;

    /* renamed from: C, reason: collision with root package name */
    public final int f9187C;

    /* renamed from: D, reason: collision with root package name */
    public final int[] f9188D;

    /* renamed from: p, reason: collision with root package name */
    public int f9189p;

    /* renamed from: q, reason: collision with root package name */
    public C0157s f9190q;

    /* renamed from: r, reason: collision with root package name */
    public AbstractC0161w f9191r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f9192s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f9193t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f9194u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f9195v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f9196w;

    /* renamed from: x, reason: collision with root package name */
    public int f9197x;

    /* renamed from: y, reason: collision with root package name */
    public int f9198y;

    /* renamed from: z, reason: collision with root package name */
    public C0158t f9199z;

    public LinearLayoutManager(int i9) {
        this.f9189p = 1;
        this.f9193t = false;
        this.f9194u = false;
        this.f9195v = false;
        this.f9196w = true;
        this.f9197x = -1;
        this.f9198y = Integer.MIN_VALUE;
        this.f9199z = null;
        this.f9185A = new S();
        this.f9186B = new r();
        this.f9187C = 2;
        this.f9188D = new int[2];
        X0(i9);
        c(null);
        if (this.f9193t) {
            this.f9193t = false;
            j0();
        }
    }

    public final int A0(U u6) {
        if (v() == 0) {
            return 0;
        }
        E0();
        AbstractC0161w abstractC0161w = this.f9191r;
        boolean z8 = !this.f9196w;
        return AbstractC1195i.f(u6, abstractC0161w, H0(z8), G0(z8), this, this.f9196w);
    }

    public final int B0(U u6) {
        if (v() == 0) {
            return 0;
        }
        E0();
        AbstractC0161w abstractC0161w = this.f9191r;
        boolean z8 = !this.f9196w;
        return AbstractC1195i.g(u6, abstractC0161w, H0(z8), G0(z8), this, this.f9196w, this.f9194u);
    }

    public final int C0(U u6) {
        if (v() == 0) {
            return 0;
        }
        E0();
        AbstractC0161w abstractC0161w = this.f9191r;
        boolean z8 = !this.f9196w;
        return AbstractC1195i.h(u6, abstractC0161w, H0(z8), G0(z8), this, this.f9196w);
    }

    public final int D0(int i9) {
        return i9 != 1 ? i9 != 2 ? i9 != 17 ? i9 != 33 ? i9 != 66 ? (i9 == 130 && this.f9189p == 1) ? 1 : Integer.MIN_VALUE : this.f9189p == 0 ? 1 : Integer.MIN_VALUE : this.f9189p == 1 ? -1 : Integer.MIN_VALUE : this.f9189p == 0 ? -1 : Integer.MIN_VALUE : (this.f9189p != 1 && Q0()) ? -1 : 1 : (this.f9189p != 1 && Q0()) ? 1 : -1;
    }

    public final void E0() {
        if (this.f9190q == null) {
            C0157s c0157s = new C0157s();
            c0157s.f4660a = true;
            c0157s.f4667h = 0;
            c0157s.f4668i = 0;
            c0157s.f4670k = null;
            this.f9190q = c0157s;
        }
    }

    public final int F0(O o8, C0157s c0157s, U u6, boolean z8) {
        int i9;
        int i10 = c0157s.f4662c;
        int i11 = c0157s.f4666g;
        if (i11 != Integer.MIN_VALUE) {
            if (i10 < 0) {
                c0157s.f4666g = i11 + i10;
            }
            T0(o8, c0157s);
        }
        int i12 = c0157s.f4662c + c0157s.f4667h;
        while (true) {
            if ((!c0157s.l && i12 <= 0) || (i9 = c0157s.f4663d) < 0 || i9 >= u6.b()) {
                break;
            }
            r rVar = this.f9186B;
            rVar.f4656a = 0;
            rVar.f4657b = false;
            rVar.f4658c = false;
            rVar.f4659d = false;
            R0(o8, u6, c0157s, rVar);
            if (!rVar.f4657b) {
                int i13 = c0157s.f4661b;
                int i14 = rVar.f4656a;
                c0157s.f4661b = (c0157s.f4665f * i14) + i13;
                if (!rVar.f4658c || c0157s.f4670k != null || !u6.f4478g) {
                    c0157s.f4662c -= i14;
                    i12 -= i14;
                }
                int i15 = c0157s.f4666g;
                if (i15 != Integer.MIN_VALUE) {
                    int i16 = i15 + i14;
                    c0157s.f4666g = i16;
                    int i17 = c0157s.f4662c;
                    if (i17 < 0) {
                        c0157s.f4666g = i16 + i17;
                    }
                    T0(o8, c0157s);
                }
                if (z8 && rVar.f4659d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i10 - c0157s.f4662c;
    }

    public final View G0(boolean z8) {
        return this.f9194u ? K0(0, v(), z8) : K0(v() - 1, -1, z8);
    }

    public final View H0(boolean z8) {
        return this.f9194u ? K0(v() - 1, -1, z8) : K0(0, v(), z8);
    }

    public final int I0() {
        View K02 = K0(v() - 1, -1, false);
        if (K02 == null) {
            return -1;
        }
        return I.F(K02);
    }

    @Override // N1.I
    public final boolean J() {
        return true;
    }

    public final View J0(int i9, int i10) {
        int i11;
        int i12;
        E0();
        if (i10 <= i9 && i10 >= i9) {
            return u(i9);
        }
        if (this.f9191r.e(u(i9)) < this.f9191r.k()) {
            i11 = 16644;
            i12 = 16388;
        } else {
            i11 = 4161;
            i12 = 4097;
        }
        return this.f9189p == 0 ? this.f4435c.L(i9, i10, i11, i12) : this.f4436d.L(i9, i10, i11, i12);
    }

    public final View K0(int i9, int i10, boolean z8) {
        E0();
        int i11 = z8 ? 24579 : 320;
        return this.f9189p == 0 ? this.f4435c.L(i9, i10, i11, 320) : this.f4436d.L(i9, i10, i11, 320);
    }

    public View L0(O o8, U u6, int i9, int i10, int i11) {
        E0();
        int k2 = this.f9191r.k();
        int g2 = this.f9191r.g();
        int i12 = i10 > i9 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i9 != i10) {
            View u9 = u(i9);
            int F5 = I.F(u9);
            if (F5 >= 0 && F5 < i11) {
                if (((J) u9.getLayoutParams()).f4446a.h()) {
                    if (view2 == null) {
                        view2 = u9;
                    }
                } else {
                    if (this.f9191r.e(u9) < g2 && this.f9191r.b(u9) >= k2) {
                        return u9;
                    }
                    if (view == null) {
                        view = u9;
                    }
                }
            }
            i9 += i12;
        }
        return view != null ? view : view2;
    }

    public final int M0(int i9, O o8, U u6, boolean z8) {
        int g2;
        int g9 = this.f9191r.g() - i9;
        if (g9 <= 0) {
            return 0;
        }
        int i10 = -W0(-g9, o8, u6);
        int i11 = i9 + i10;
        if (!z8 || (g2 = this.f9191r.g() - i11) <= 0) {
            return i10;
        }
        this.f9191r.o(g2);
        return g2 + i10;
    }

    public final int N0(int i9, O o8, U u6, boolean z8) {
        int k2;
        int k8 = i9 - this.f9191r.k();
        if (k8 <= 0) {
            return 0;
        }
        int i10 = -W0(k8, o8, u6);
        int i11 = i9 + i10;
        if (!z8 || (k2 = i11 - this.f9191r.k()) <= 0) {
            return i10;
        }
        this.f9191r.o(-k2);
        return i10 - k2;
    }

    public final View O0() {
        return u(this.f9194u ? 0 : v() - 1);
    }

    public final View P0() {
        return u(this.f9194u ? v() - 1 : 0);
    }

    @Override // N1.I
    public View Q(View view, int i9, O o8, U u6) {
        int D02;
        V0();
        if (v() != 0 && (D02 = D0(i9)) != Integer.MIN_VALUE) {
            E0();
            Z0(D02, (int) (this.f9191r.l() * 0.33333334f), false, u6);
            C0157s c0157s = this.f9190q;
            c0157s.f4666g = Integer.MIN_VALUE;
            c0157s.f4660a = false;
            F0(o8, c0157s, u6, true);
            View J02 = D02 == -1 ? this.f9194u ? J0(v() - 1, -1) : J0(0, v()) : this.f9194u ? J0(0, v()) : J0(v() - 1, -1);
            View P02 = D02 == -1 ? P0() : O0();
            if (!P02.hasFocusable()) {
                return J02;
            }
            if (J02 != null) {
                return P02;
            }
        }
        return null;
    }

    public final boolean Q0() {
        return A() == 1;
    }

    @Override // N1.I
    public final void R(AccessibilityEvent accessibilityEvent) {
        super.R(accessibilityEvent);
        if (v() > 0) {
            View K02 = K0(0, v(), false);
            accessibilityEvent.setFromIndex(K02 == null ? -1 : I.F(K02));
            accessibilityEvent.setToIndex(I0());
        }
    }

    public void R0(O o8, U u6, C0157s c0157s, r rVar) {
        int i9;
        int i10;
        int i11;
        int i12;
        View b9 = c0157s.b(o8);
        if (b9 == null) {
            rVar.f4657b = true;
            return;
        }
        J j9 = (J) b9.getLayoutParams();
        if (c0157s.f4670k == null) {
            if (this.f9194u == (c0157s.f4665f == -1)) {
                b(b9, -1, false);
            } else {
                b(b9, 0, false);
            }
        } else {
            if (this.f9194u == (c0157s.f4665f == -1)) {
                b(b9, -1, true);
            } else {
                b(b9, 0, true);
            }
        }
        J j10 = (J) b9.getLayoutParams();
        Rect J8 = this.f4434b.J(b9);
        int i13 = J8.left + J8.right;
        int i14 = J8.top + J8.bottom;
        int w9 = I.w(d(), this.f4444n, this.l, D() + C() + ((ViewGroup.MarginLayoutParams) j10).leftMargin + ((ViewGroup.MarginLayoutParams) j10).rightMargin + i13, ((ViewGroup.MarginLayoutParams) j10).width);
        int w10 = I.w(e(), this.f4445o, this.m, B() + E() + ((ViewGroup.MarginLayoutParams) j10).topMargin + ((ViewGroup.MarginLayoutParams) j10).bottomMargin + i14, ((ViewGroup.MarginLayoutParams) j10).height);
        if (s0(b9, w9, w10, j10)) {
            b9.measure(w9, w10);
        }
        rVar.f4656a = this.f9191r.c(b9);
        if (this.f9189p == 1) {
            if (Q0()) {
                i12 = this.f4444n - D();
                i9 = i12 - this.f9191r.d(b9);
            } else {
                i9 = C();
                i12 = this.f9191r.d(b9) + i9;
            }
            if (c0157s.f4665f == -1) {
                i10 = c0157s.f4661b;
                i11 = i10 - rVar.f4656a;
            } else {
                i11 = c0157s.f4661b;
                i10 = rVar.f4656a + i11;
            }
        } else {
            int E8 = E();
            int d4 = this.f9191r.d(b9) + E8;
            if (c0157s.f4665f == -1) {
                int i15 = c0157s.f4661b;
                int i16 = i15 - rVar.f4656a;
                i12 = i15;
                i10 = d4;
                i9 = i16;
                i11 = E8;
            } else {
                int i17 = c0157s.f4661b;
                int i18 = rVar.f4656a + i17;
                i9 = i17;
                i10 = d4;
                i11 = E8;
                i12 = i18;
            }
        }
        I.L(b9, i9, i11, i12, i10);
        if (j9.f4446a.h() || j9.f4446a.k()) {
            rVar.f4658c = true;
        }
        rVar.f4659d = b9.hasFocusable();
    }

    public final void T0(O o8, C0157s c0157s) {
        if (!c0157s.f4660a || c0157s.l) {
            return;
        }
        int i9 = c0157s.f4666g;
        int i10 = c0157s.f4668i;
        if (c0157s.f4665f == -1) {
            int v9 = v();
            if (i9 < 0) {
                return;
            }
            int f9 = (this.f9191r.f() - i9) + i10;
            if (this.f9194u) {
                for (int i11 = 0; i11 < v9; i11++) {
                    View u6 = u(i11);
                    if (this.f9191r.e(u6) < f9 || this.f9191r.n(u6) < f9) {
                        U0(o8, 0, i11);
                        return;
                    }
                }
                return;
            }
            int i12 = v9 - 1;
            for (int i13 = i12; i13 >= 0; i13--) {
                View u9 = u(i13);
                if (this.f9191r.e(u9) < f9 || this.f9191r.n(u9) < f9) {
                    U0(o8, i12, i13);
                    return;
                }
            }
            return;
        }
        if (i9 < 0) {
            return;
        }
        int i14 = i9 - i10;
        int v10 = v();
        if (!this.f9194u) {
            for (int i15 = 0; i15 < v10; i15++) {
                View u10 = u(i15);
                if (this.f9191r.b(u10) > i14 || this.f9191r.m(u10) > i14) {
                    U0(o8, 0, i15);
                    return;
                }
            }
            return;
        }
        int i16 = v10 - 1;
        for (int i17 = i16; i17 >= 0; i17--) {
            View u11 = u(i17);
            if (this.f9191r.b(u11) > i14 || this.f9191r.m(u11) > i14) {
                U0(o8, i16, i17);
                return;
            }
        }
    }

    public final void U0(O o8, int i9, int i10) {
        if (i9 == i10) {
            return;
        }
        if (i10 <= i9) {
            while (i9 > i10) {
                View u6 = u(i9);
                h0(i9);
                o8.f(u6);
                i9--;
            }
            return;
        }
        for (int i11 = i10 - 1; i11 >= i9; i11--) {
            View u9 = u(i11);
            h0(i11);
            o8.f(u9);
        }
    }

    public final void V0() {
        if (this.f9189p == 1 || !Q0()) {
            this.f9194u = this.f9193t;
        } else {
            this.f9194u = !this.f9193t;
        }
    }

    public final int W0(int i9, O o8, U u6) {
        if (v() != 0 && i9 != 0) {
            E0();
            this.f9190q.f4660a = true;
            int i10 = i9 > 0 ? 1 : -1;
            int abs = Math.abs(i9);
            Z0(i10, abs, true, u6);
            C0157s c0157s = this.f9190q;
            int F02 = F0(o8, c0157s, u6, false) + c0157s.f4666g;
            if (F02 >= 0) {
                if (abs > F02) {
                    i9 = i10 * F02;
                }
                this.f9191r.o(-i9);
                this.f9190q.f4669j = i9;
                return i9;
            }
        }
        return 0;
    }

    public final void X0(int i9) {
        if (i9 != 0 && i9 != 1) {
            throw new IllegalArgumentException(e.i(i9, "invalid orientation:"));
        }
        c(null);
        if (i9 != this.f9189p || this.f9191r == null) {
            AbstractC0161w a2 = AbstractC0161w.a(this, i9);
            this.f9191r = a2;
            this.f9185A.f714f = a2;
            this.f9189p = i9;
            j0();
        }
    }

    public void Y0(boolean z8) {
        c(null);
        if (this.f9195v == z8) {
            return;
        }
        this.f9195v = z8;
        j0();
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0243  */
    @Override // N1.I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Z(O o8, U u6) {
        View view;
        View view2;
        O o9;
        View L02;
        int i9;
        int e9;
        int i10;
        int i11;
        List list;
        int i12;
        int i13;
        int M02;
        int i14;
        View q4;
        int e10;
        int i15;
        int i16;
        LinearLayoutManager linearLayoutManager = this;
        U u9 = u6;
        int i17 = -1;
        if (!(linearLayoutManager.f9199z == null && linearLayoutManager.f9197x == -1) && u9.b() == 0) {
            e0(o8);
            return;
        }
        C0158t c0158t = linearLayoutManager.f9199z;
        if (c0158t != null && (i16 = c0158t.f4671a) >= 0) {
            linearLayoutManager.f9197x = i16;
        }
        linearLayoutManager.E0();
        linearLayoutManager.f9190q.f4660a = false;
        linearLayoutManager.V0();
        RecyclerView recyclerView = linearLayoutManager.f4434b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) linearLayoutManager.f4433a.f16023d).contains(view)) {
            view = null;
        }
        S s5 = linearLayoutManager.f9185A;
        if (s5.f712d && linearLayoutManager.f9197x == -1 && linearLayoutManager.f9199z == null) {
            if (view != null && (linearLayoutManager.f9191r.e(view) >= linearLayoutManager.f9191r.g() || linearLayoutManager.f9191r.b(view) <= linearLayoutManager.f9191r.k())) {
                s5.d(view, I.F(view));
            }
            o9 = o8;
        } else {
            s5.g();
            s5.f711c = linearLayoutManager.f9194u ^ linearLayoutManager.f9195v;
            if (!u9.f4478g && (i9 = linearLayoutManager.f9197x) != -1) {
                if (i9 < 0 || i9 >= u9.b()) {
                    linearLayoutManager.f9197x = -1;
                    linearLayoutManager.f9198y = Integer.MIN_VALUE;
                } else {
                    int i18 = linearLayoutManager.f9197x;
                    s5.f710b = i18;
                    C0158t c0158t2 = linearLayoutManager.f9199z;
                    if (c0158t2 != null && c0158t2.f4671a >= 0) {
                        boolean z8 = c0158t2.f4673c;
                        s5.f711c = z8;
                        if (z8) {
                            s5.f713e = linearLayoutManager.f9191r.g() - linearLayoutManager.f9199z.f4672b;
                        } else {
                            s5.f713e = linearLayoutManager.f9191r.k() + linearLayoutManager.f9199z.f4672b;
                        }
                    } else if (linearLayoutManager.f9198y == Integer.MIN_VALUE) {
                        View q5 = linearLayoutManager.q(i18);
                        if (q5 == null) {
                            if (linearLayoutManager.v() > 0) {
                                s5.f711c = (linearLayoutManager.f9197x < I.F(linearLayoutManager.u(0))) == linearLayoutManager.f9194u;
                            }
                            s5.b();
                        } else if (linearLayoutManager.f9191r.c(q5) > linearLayoutManager.f9191r.l()) {
                            s5.b();
                        } else if (linearLayoutManager.f9191r.e(q5) - linearLayoutManager.f9191r.k() < 0) {
                            s5.f713e = linearLayoutManager.f9191r.k();
                            s5.f711c = false;
                        } else if (linearLayoutManager.f9191r.g() - linearLayoutManager.f9191r.b(q5) < 0) {
                            s5.f713e = linearLayoutManager.f9191r.g();
                            s5.f711c = true;
                        } else {
                            if (s5.f711c) {
                                int b9 = linearLayoutManager.f9191r.b(q5);
                                AbstractC0161w abstractC0161w = linearLayoutManager.f9191r;
                                e9 = (Integer.MIN_VALUE == abstractC0161w.f4689a ? 0 : abstractC0161w.l() - abstractC0161w.f4689a) + b9;
                            } else {
                                e9 = linearLayoutManager.f9191r.e(q5);
                            }
                            s5.f713e = e9;
                        }
                    } else {
                        boolean z9 = linearLayoutManager.f9194u;
                        s5.f711c = z9;
                        if (z9) {
                            s5.f713e = linearLayoutManager.f9191r.g() - linearLayoutManager.f9198y;
                        } else {
                            s5.f713e = linearLayoutManager.f9191r.k() + linearLayoutManager.f9198y;
                        }
                    }
                    o9 = o8;
                    s5.f712d = true;
                }
            }
            if (linearLayoutManager.v() != 0) {
                RecyclerView recyclerView2 = linearLayoutManager.f4434b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) linearLayoutManager.f4433a.f16023d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    J j9 = (J) view2.getLayoutParams();
                    if (!j9.f4446a.h() && j9.f4446a.b() >= 0 && j9.f4446a.b() < u9.b()) {
                        s5.d(view2, I.F(view2));
                        o9 = o8;
                        s5.f712d = true;
                    }
                }
                if (linearLayoutManager.f9192s == linearLayoutManager.f9195v) {
                    if (s5.f711c) {
                        if (linearLayoutManager.f9194u) {
                            L02 = linearLayoutManager.L0(o8, u9, 0, linearLayoutManager.v(), u9.b());
                        } else {
                            linearLayoutManager = this;
                            L02 = linearLayoutManager.L0(o8, u6, v() - 1, -1, u6.b());
                            o9 = o8;
                            u9 = u6;
                            if (L02 != null) {
                                s5.c(L02, I.F(L02));
                                if (!u9.f4478g && linearLayoutManager.x0() && (linearLayoutManager.f9191r.e(L02) >= linearLayoutManager.f9191r.g() || linearLayoutManager.f9191r.b(L02) < linearLayoutManager.f9191r.k())) {
                                    s5.f713e = s5.f711c ? linearLayoutManager.f9191r.g() : linearLayoutManager.f9191r.k();
                                }
                                s5.f712d = true;
                            }
                            s5.b();
                            s5.f710b = !linearLayoutManager.f9195v ? u9.b() - 1 : 0;
                            s5.f712d = true;
                        }
                    } else if (linearLayoutManager.f9194u) {
                        L02 = linearLayoutManager.L0(o8, u6, linearLayoutManager.v() - 1, -1, u6.b());
                    } else {
                        linearLayoutManager = this;
                        o9 = o8;
                        u9 = u6;
                        L02 = linearLayoutManager.L0(o9, u9, 0, v(), u6.b());
                        if (L02 != null) {
                        }
                        s5.b();
                        s5.f710b = !linearLayoutManager.f9195v ? u9.b() - 1 : 0;
                        s5.f712d = true;
                    }
                    linearLayoutManager = this;
                    o9 = o8;
                    u9 = u6;
                    if (L02 != null) {
                    }
                    s5.b();
                    s5.f710b = !linearLayoutManager.f9195v ? u9.b() - 1 : 0;
                    s5.f712d = true;
                }
            }
            o9 = o8;
            s5.b();
            s5.f710b = !linearLayoutManager.f9195v ? u9.b() - 1 : 0;
            s5.f712d = true;
        }
        C0157s c0157s = linearLayoutManager.f9190q;
        c0157s.f4665f = c0157s.f4669j >= 0 ? 1 : -1;
        int[] iArr = linearLayoutManager.f9188D;
        iArr[0] = 0;
        iArr[1] = 0;
        linearLayoutManager.y0(u9, iArr);
        int k2 = linearLayoutManager.f9191r.k() + Math.max(0, iArr[0]);
        int h9 = linearLayoutManager.f9191r.h() + Math.max(0, iArr[1]);
        if (u9.f4478g && (i14 = linearLayoutManager.f9197x) != -1 && linearLayoutManager.f9198y != Integer.MIN_VALUE && (q4 = linearLayoutManager.q(i14)) != null) {
            if (linearLayoutManager.f9194u) {
                i15 = linearLayoutManager.f9191r.g() - linearLayoutManager.f9191r.b(q4);
                e10 = linearLayoutManager.f9198y;
            } else {
                e10 = linearLayoutManager.f9191r.e(q4) - linearLayoutManager.f9191r.k();
                i15 = linearLayoutManager.f9198y;
            }
            int i19 = i15 - e10;
            if (i19 > 0) {
                k2 += i19;
            } else {
                h9 -= i19;
            }
        }
        if (!s5.f711c ? !linearLayoutManager.f9194u : linearLayoutManager.f9194u) {
            i17 = 1;
        }
        linearLayoutManager.S0(o9, u9, s5, i17);
        p(o8);
        linearLayoutManager.f9190q.l = linearLayoutManager.f9191r.i() == 0 && linearLayoutManager.f9191r.f() == 0;
        linearLayoutManager.f9190q.getClass();
        linearLayoutManager.f9190q.f4668i = 0;
        if (s5.f711c) {
            linearLayoutManager.b1(s5.f710b, s5.f713e);
            C0157s c0157s2 = linearLayoutManager.f9190q;
            c0157s2.f4667h = k2;
            linearLayoutManager.F0(o9, c0157s2, u9, false);
            C0157s c0157s3 = linearLayoutManager.f9190q;
            i11 = c0157s3.f4661b;
            int i20 = c0157s3.f4663d;
            int i21 = c0157s3.f4662c;
            if (i21 > 0) {
                h9 += i21;
            }
            linearLayoutManager.a1(s5.f710b, s5.f713e);
            C0157s c0157s4 = linearLayoutManager.f9190q;
            c0157s4.f4667h = h9;
            c0157s4.f4663d += c0157s4.f4664e;
            linearLayoutManager.F0(o9, c0157s4, u9, false);
            C0157s c0157s5 = linearLayoutManager.f9190q;
            i10 = c0157s5.f4661b;
            int i22 = c0157s5.f4662c;
            if (i22 > 0) {
                linearLayoutManager.b1(i20, i11);
                C0157s c0157s6 = linearLayoutManager.f9190q;
                c0157s6.f4667h = i22;
                linearLayoutManager.F0(o9, c0157s6, u9, false);
                i11 = linearLayoutManager.f9190q.f4661b;
            }
        } else {
            linearLayoutManager.a1(s5.f710b, s5.f713e);
            C0157s c0157s7 = linearLayoutManager.f9190q;
            c0157s7.f4667h = h9;
            linearLayoutManager.F0(o9, c0157s7, u9, false);
            C0157s c0157s8 = linearLayoutManager.f9190q;
            i10 = c0157s8.f4661b;
            int i23 = c0157s8.f4663d;
            int i24 = c0157s8.f4662c;
            if (i24 > 0) {
                k2 += i24;
            }
            linearLayoutManager.b1(s5.f710b, s5.f713e);
            C0157s c0157s9 = linearLayoutManager.f9190q;
            c0157s9.f4667h = k2;
            c0157s9.f4663d += c0157s9.f4664e;
            linearLayoutManager.F0(o9, c0157s9, u9, false);
            C0157s c0157s10 = linearLayoutManager.f9190q;
            i11 = c0157s10.f4661b;
            int i25 = c0157s10.f4662c;
            if (i25 > 0) {
                linearLayoutManager.a1(i23, i10);
                C0157s c0157s11 = linearLayoutManager.f9190q;
                c0157s11.f4667h = i25;
                linearLayoutManager.F0(o9, c0157s11, u9, false);
                i10 = linearLayoutManager.f9190q.f4661b;
            }
        }
        if (linearLayoutManager.v() > 0) {
            if (linearLayoutManager.f9194u ^ linearLayoutManager.f9195v) {
                int M03 = linearLayoutManager.M0(i10, o9, u9, true);
                i12 = i11 + M03;
                i13 = i10 + M03;
                M02 = linearLayoutManager.N0(i12, o9, u9, false);
            } else {
                int N02 = linearLayoutManager.N0(i11, o9, u9, true);
                i12 = i11 + N02;
                i13 = i10 + N02;
                M02 = linearLayoutManager.M0(i13, o9, u9, false);
            }
            i11 = i12 + M02;
            i10 = i13 + M02;
        }
        if (u9.f4482k && linearLayoutManager.v() != 0 && !u9.f4478g && linearLayoutManager.x0()) {
            List list2 = o9.f4459d;
            int size = list2.size();
            int F5 = I.F(linearLayoutManager.u(0));
            int i26 = 0;
            int i27 = 0;
            for (int i28 = 0; i28 < size; i28++) {
                X x8 = (X) list2.get(i28);
                if (!x8.h()) {
                    boolean z10 = x8.b() < F5;
                    boolean z11 = linearLayoutManager.f9194u;
                    View view3 = x8.f4492a;
                    if (z10 != z11) {
                        i26 += linearLayoutManager.f9191r.c(view3);
                    } else {
                        i27 += linearLayoutManager.f9191r.c(view3);
                    }
                }
            }
            linearLayoutManager.f9190q.f4670k = list2;
            if (i26 > 0) {
                linearLayoutManager.b1(I.F(linearLayoutManager.P0()), i11);
                C0157s c0157s12 = linearLayoutManager.f9190q;
                c0157s12.f4667h = i26;
                c0157s12.f4662c = 0;
                c0157s12.a(null);
                linearLayoutManager.F0(o9, linearLayoutManager.f9190q, u9, false);
            }
            if (i27 > 0) {
                linearLayoutManager.a1(I.F(linearLayoutManager.O0()), i10);
                C0157s c0157s13 = linearLayoutManager.f9190q;
                c0157s13.f4667h = i27;
                c0157s13.f4662c = 0;
                list = null;
                c0157s13.a(null);
                linearLayoutManager.F0(o9, linearLayoutManager.f9190q, u9, false);
            } else {
                list = null;
            }
            linearLayoutManager.f9190q.f4670k = list;
        }
        if (u9.f4478g) {
            s5.g();
        } else {
            AbstractC0161w abstractC0161w2 = linearLayoutManager.f9191r;
            abstractC0161w2.f4689a = abstractC0161w2.l();
        }
        linearLayoutManager.f9192s = linearLayoutManager.f9195v;
    }

    public final void Z0(int i9, int i10, boolean z8, U u6) {
        int k2;
        this.f9190q.l = this.f9191r.i() == 0 && this.f9191r.f() == 0;
        this.f9190q.f4665f = i9;
        int[] iArr = this.f9188D;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(u6, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z9 = i9 == 1;
        C0157s c0157s = this.f9190q;
        int i11 = z9 ? max2 : max;
        c0157s.f4667h = i11;
        if (!z9) {
            max = max2;
        }
        c0157s.f4668i = max;
        if (z9) {
            c0157s.f4667h = this.f9191r.h() + i11;
            View O02 = O0();
            C0157s c0157s2 = this.f9190q;
            c0157s2.f4664e = this.f9194u ? -1 : 1;
            int F5 = I.F(O02);
            C0157s c0157s3 = this.f9190q;
            c0157s2.f4663d = F5 + c0157s3.f4664e;
            c0157s3.f4661b = this.f9191r.b(O02);
            k2 = this.f9191r.b(O02) - this.f9191r.g();
        } else {
            View P02 = P0();
            C0157s c0157s4 = this.f9190q;
            c0157s4.f4667h = this.f9191r.k() + c0157s4.f4667h;
            C0157s c0157s5 = this.f9190q;
            c0157s5.f4664e = this.f9194u ? 1 : -1;
            int F8 = I.F(P02);
            C0157s c0157s6 = this.f9190q;
            c0157s5.f4663d = F8 + c0157s6.f4664e;
            c0157s6.f4661b = this.f9191r.e(P02);
            k2 = (-this.f9191r.e(P02)) + this.f9191r.k();
        }
        C0157s c0157s7 = this.f9190q;
        c0157s7.f4662c = i10;
        if (z8) {
            c0157s7.f4662c = i10 - k2;
        }
        c0157s7.f4666g = k2;
    }

    @Override // N1.T
    public final PointF a(int i9) {
        if (v() == 0) {
            return null;
        }
        int i10 = (i9 < I.F(u(0))) != this.f9194u ? -1 : 1;
        return this.f9189p == 0 ? new PointF(i10, 0.0f) : new PointF(0.0f, i10);
    }

    @Override // N1.I
    public void a0(U u6) {
        this.f9199z = null;
        this.f9197x = -1;
        this.f9198y = Integer.MIN_VALUE;
        this.f9185A.g();
    }

    public final void a1(int i9, int i10) {
        this.f9190q.f4662c = this.f9191r.g() - i10;
        C0157s c0157s = this.f9190q;
        c0157s.f4664e = this.f9194u ? -1 : 1;
        c0157s.f4663d = i9;
        c0157s.f4665f = 1;
        c0157s.f4661b = i10;
        c0157s.f4666g = Integer.MIN_VALUE;
    }

    @Override // N1.I
    public final void b0(Parcelable parcelable) {
        if (parcelable instanceof C0158t) {
            this.f9199z = (C0158t) parcelable;
            j0();
        }
    }

    public final void b1(int i9, int i10) {
        this.f9190q.f4662c = i10 - this.f9191r.k();
        C0157s c0157s = this.f9190q;
        c0157s.f4663d = i9;
        c0157s.f4664e = this.f9194u ? 1 : -1;
        c0157s.f4665f = -1;
        c0157s.f4661b = i10;
        c0157s.f4666g = Integer.MIN_VALUE;
    }

    @Override // N1.I
    public final void c(String str) {
        if (this.f9199z == null) {
            super.c(str);
        }
    }

    @Override // N1.I
    public final Parcelable c0() {
        C0158t c0158t = this.f9199z;
        if (c0158t != null) {
            C0158t c0158t2 = new C0158t();
            c0158t2.f4671a = c0158t.f4671a;
            c0158t2.f4672b = c0158t.f4672b;
            c0158t2.f4673c = c0158t.f4673c;
            return c0158t2;
        }
        C0158t c0158t3 = new C0158t();
        if (v() <= 0) {
            c0158t3.f4671a = -1;
            return c0158t3;
        }
        E0();
        boolean z8 = this.f9192s ^ this.f9194u;
        c0158t3.f4673c = z8;
        if (z8) {
            View O02 = O0();
            c0158t3.f4672b = this.f9191r.g() - this.f9191r.b(O02);
            c0158t3.f4671a = I.F(O02);
            return c0158t3;
        }
        View P02 = P0();
        c0158t3.f4671a = I.F(P02);
        c0158t3.f4672b = this.f9191r.e(P02) - this.f9191r.k();
        return c0158t3;
    }

    @Override // N1.I
    public final boolean d() {
        return this.f9189p == 0;
    }

    @Override // N1.I
    public final boolean e() {
        return this.f9189p == 1;
    }

    @Override // N1.I
    public final void h(int i9, int i10, U u6, C0152m c0152m) {
        if (this.f9189p != 0) {
            i9 = i10;
        }
        if (v() == 0 || i9 == 0) {
            return;
        }
        E0();
        Z0(i9 > 0 ? 1 : -1, Math.abs(i9), true, u6);
        z0(u6, this.f9190q, c0152m);
    }

    @Override // N1.I
    public final void i(int i9, C0152m c0152m) {
        boolean z8;
        int i10;
        C0158t c0158t = this.f9199z;
        if (c0158t == null || (i10 = c0158t.f4671a) < 0) {
            V0();
            z8 = this.f9194u;
            i10 = this.f9197x;
            if (i10 == -1) {
                i10 = z8 ? i9 - 1 : 0;
            }
        } else {
            z8 = c0158t.f4673c;
        }
        int i11 = z8 ? -1 : 1;
        for (int i12 = 0; i12 < this.f9187C && i10 >= 0 && i10 < i9; i12++) {
            c0152m.b(i10, 0);
            i10 += i11;
        }
    }

    @Override // N1.I
    public final int j(U u6) {
        return A0(u6);
    }

    @Override // N1.I
    public int k(U u6) {
        return B0(u6);
    }

    @Override // N1.I
    public int k0(int i9, O o8, U u6) {
        if (this.f9189p == 1) {
            return 0;
        }
        return W0(i9, o8, u6);
    }

    @Override // N1.I
    public int l(U u6) {
        return C0(u6);
    }

    @Override // N1.I
    public final void l0(int i9) {
        this.f9197x = i9;
        this.f9198y = Integer.MIN_VALUE;
        C0158t c0158t = this.f9199z;
        if (c0158t != null) {
            c0158t.f4671a = -1;
        }
        j0();
    }

    @Override // N1.I
    public final int m(U u6) {
        return A0(u6);
    }

    @Override // N1.I
    public int m0(int i9, O o8, U u6) {
        if (this.f9189p == 0) {
            return 0;
        }
        return W0(i9, o8, u6);
    }

    @Override // N1.I
    public int n(U u6) {
        return B0(u6);
    }

    @Override // N1.I
    public int o(U u6) {
        return C0(u6);
    }

    @Override // N1.I
    public final View q(int i9) {
        int v9 = v();
        if (v9 == 0) {
            return null;
        }
        int F5 = i9 - I.F(u(0));
        if (F5 >= 0 && F5 < v9) {
            View u6 = u(F5);
            if (I.F(u6) == i9) {
                return u6;
            }
        }
        return super.q(i9);
    }

    @Override // N1.I
    public J r() {
        return new J(-2, -2);
    }

    @Override // N1.I
    public final boolean t0() {
        if (this.m != 1073741824 && this.l != 1073741824) {
            int v9 = v();
            for (int i9 = 0; i9 < v9; i9++) {
                ViewGroup.LayoutParams layoutParams = u(i9).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // N1.I
    public void v0(RecyclerView recyclerView, int i9) {
        C0159u c0159u = new C0159u(recyclerView.getContext());
        c0159u.f4674a = i9;
        w0(c0159u);
    }

    @Override // N1.I
    public boolean x0() {
        return this.f9199z == null && this.f9192s == this.f9195v;
    }

    public void y0(U u6, int[] iArr) {
        int i9;
        int l = u6.f4472a != -1 ? this.f9191r.l() : 0;
        if (this.f9190q.f4665f == -1) {
            i9 = 0;
        } else {
            i9 = l;
            l = 0;
        }
        iArr[0] = l;
        iArr[1] = i9;
    }

    public void z0(U u6, C0157s c0157s, C0152m c0152m) {
        int i9 = c0157s.f4663d;
        if (i9 < 0 || i9 >= u6.b()) {
            return;
        }
        c0152m.b(i9, Math.max(0, c0157s.f4666g));
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i9, int i10) {
        this.f9189p = 1;
        this.f9193t = false;
        this.f9194u = false;
        this.f9195v = false;
        this.f9196w = true;
        this.f9197x = -1;
        this.f9198y = Integer.MIN_VALUE;
        this.f9199z = null;
        this.f9185A = new S();
        this.f9186B = new r();
        this.f9187C = 2;
        this.f9188D = new int[2];
        H G8 = I.G(context, attributeSet, i9, i10);
        X0(G8.f4429a);
        boolean z8 = G8.f4431c;
        c(null);
        if (z8 != this.f9193t) {
            this.f9193t = z8;
            j0();
        }
        Y0(G8.f4432d);
    }

    @Override // N1.I
    public final void P(RecyclerView recyclerView) {
    }

    public void S0(O o8, U u6, S s5, int i9) {
    }
}
