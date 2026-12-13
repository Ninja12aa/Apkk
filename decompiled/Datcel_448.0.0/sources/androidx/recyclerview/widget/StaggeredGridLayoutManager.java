package androidx.recyclerview.widget;

import A0.l;
import C6.c;
import N1.AbstractC0161w;
import N1.C0152m;
import N1.C0156q;
import N1.C0159u;
import N1.H;
import N1.I;
import N1.J;
import N1.O;
import N1.T;
import N1.U;
import N1.b0;
import N1.c0;
import N1.d0;
import N1.e0;
import N1.f0;
import U.L;
import V.g;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.common.api.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;
import r2.AbstractC1195i;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends I implements T {

    /* renamed from: B, reason: collision with root package name */
    public final l f9269B;

    /* renamed from: C, reason: collision with root package name */
    public final int f9270C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f9271D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f9272E;

    /* renamed from: F, reason: collision with root package name */
    public e0 f9273F;

    /* renamed from: G, reason: collision with root package name */
    public final Rect f9274G;

    /* renamed from: H, reason: collision with root package name */
    public final b0 f9275H;

    /* renamed from: I, reason: collision with root package name */
    public final boolean f9276I;

    /* renamed from: J, reason: collision with root package name */
    public int[] f9277J;

    /* renamed from: K, reason: collision with root package name */
    public final c f9278K;

    /* renamed from: p, reason: collision with root package name */
    public final int f9279p;

    /* renamed from: q, reason: collision with root package name */
    public final f0[] f9280q;

    /* renamed from: r, reason: collision with root package name */
    public final AbstractC0161w f9281r;

    /* renamed from: s, reason: collision with root package name */
    public final AbstractC0161w f9282s;

    /* renamed from: t, reason: collision with root package name */
    public final int f9283t;

    /* renamed from: u, reason: collision with root package name */
    public int f9284u;

    /* renamed from: v, reason: collision with root package name */
    public final C0156q f9285v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f9286w;

    /* renamed from: y, reason: collision with root package name */
    public final BitSet f9288y;

    /* renamed from: x, reason: collision with root package name */
    public boolean f9287x = false;

    /* renamed from: z, reason: collision with root package name */
    public int f9289z = -1;

    /* renamed from: A, reason: collision with root package name */
    public int f9268A = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i9, int i10) {
        this.f9279p = -1;
        this.f9286w = false;
        l lVar = new l(20, false);
        this.f9269B = lVar;
        this.f9270C = 2;
        this.f9274G = new Rect();
        this.f9275H = new b0(this);
        this.f9276I = true;
        this.f9278K = new c(this, 3);
        H G8 = I.G(context, attributeSet, i9, i10);
        int i11 = G8.f4429a;
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        c(null);
        if (i11 != this.f9283t) {
            this.f9283t = i11;
            AbstractC0161w abstractC0161w = this.f9281r;
            this.f9281r = this.f9282s;
            this.f9282s = abstractC0161w;
            j0();
        }
        int i12 = G8.f4430b;
        c(null);
        if (i12 != this.f9279p) {
            int[] iArr = (int[]) lVar.f50b;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            lVar.f51c = null;
            j0();
            this.f9279p = i12;
            this.f9288y = new BitSet(this.f9279p);
            this.f9280q = new f0[this.f9279p];
            for (int i13 = 0; i13 < this.f9279p; i13++) {
                this.f9280q[i13] = new f0(this, i13);
            }
            j0();
        }
        boolean z8 = G8.f4431c;
        c(null);
        e0 e0Var = this.f9273F;
        if (e0Var != null && e0Var.f4555u != z8) {
            e0Var.f4555u = z8;
        }
        this.f9286w = z8;
        j0();
        C0156q c0156q = new C0156q();
        c0156q.f4647a = true;
        c0156q.f4652f = 0;
        c0156q.f4653g = 0;
        this.f9285v = c0156q;
        this.f9281r = AbstractC0161w.a(this, this.f9283t);
        this.f9282s = AbstractC0161w.a(this, 1 - this.f9283t);
    }

    public static int a1(int i9, int i10, int i11) {
        int mode;
        return (!(i10 == 0 && i11 == 0) && ((mode = View.MeasureSpec.getMode(i9)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i9) - i10) - i11), mode) : i9;
    }

    public final int A0(U u6) {
        if (v() == 0) {
            return 0;
        }
        AbstractC0161w abstractC0161w = this.f9281r;
        boolean z8 = !this.f9276I;
        return AbstractC1195i.g(u6, abstractC0161w, E0(z8), D0(z8), this, this.f9276I, this.f9287x);
    }

    public final int B0(U u6) {
        if (v() == 0) {
            return 0;
        }
        AbstractC0161w abstractC0161w = this.f9281r;
        boolean z8 = !this.f9276I;
        return AbstractC1195i.h(u6, abstractC0161w, E0(z8), D0(z8), this, this.f9276I);
    }

    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    public final int C0(O o8, C0156q c0156q, U u6) {
        f0 f0Var;
        ?? r62;
        int i9;
        int h9;
        int c3;
        int k2;
        int c9;
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        int i14 = 1;
        this.f9288y.set(0, this.f9279p, true);
        C0156q c0156q2 = this.f9285v;
        int i15 = c0156q2.f4655i ? c0156q.f4651e == 1 ? f.API_PRIORITY_OTHER : Integer.MIN_VALUE : c0156q.f4651e == 1 ? c0156q.f4653g + c0156q.f4648b : c0156q.f4652f - c0156q.f4648b;
        int i16 = c0156q.f4651e;
        for (int i17 = 0; i17 < this.f9279p; i17++) {
            if (!this.f9280q[i17].f4564a.isEmpty()) {
                Z0(this.f9280q[i17], i16, i15);
            }
        }
        int g2 = this.f9287x ? this.f9281r.g() : this.f9281r.k();
        boolean z8 = false;
        while (true) {
            int i18 = c0156q.f4649c;
            if (((i18 < 0 || i18 >= u6.b()) ? i13 : i14) == 0 || (!c0156q2.f4655i && this.f9288y.isEmpty())) {
                break;
            }
            View view = o8.i(c0156q.f4649c, Long.MAX_VALUE).f4492a;
            c0156q.f4649c += c0156q.f4650d;
            c0 c0Var = (c0) view.getLayoutParams();
            int b9 = c0Var.f4446a.b();
            l lVar = this.f9269B;
            int[] iArr = (int[]) lVar.f50b;
            int i19 = (iArr == null || b9 >= iArr.length) ? -1 : iArr[b9];
            if (i19 == -1) {
                if (Q0(c0156q.f4651e)) {
                    i12 = this.f9279p - i14;
                    i11 = -1;
                    i10 = -1;
                } else {
                    i10 = i14;
                    i11 = this.f9279p;
                    i12 = i13;
                }
                f0 f0Var2 = null;
                if (c0156q.f4651e == i14) {
                    int k8 = this.f9281r.k();
                    int i20 = f.API_PRIORITY_OTHER;
                    while (i12 != i11) {
                        f0 f0Var3 = this.f9280q[i12];
                        int f9 = f0Var3.f(k8);
                        if (f9 < i20) {
                            i20 = f9;
                            f0Var2 = f0Var3;
                        }
                        i12 += i10;
                    }
                } else {
                    int g9 = this.f9281r.g();
                    int i21 = Integer.MIN_VALUE;
                    while (i12 != i11) {
                        f0 f0Var4 = this.f9280q[i12];
                        int h10 = f0Var4.h(g9);
                        if (h10 > i21) {
                            f0Var2 = f0Var4;
                            i21 = h10;
                        }
                        i12 += i10;
                    }
                }
                f0Var = f0Var2;
                lVar.K(b9);
                ((int[]) lVar.f50b)[b9] = f0Var.f4568e;
            } else {
                f0Var = this.f9280q[i19];
            }
            c0Var.f4532e = f0Var;
            if (c0156q.f4651e == 1) {
                r62 = 0;
                b(view, -1, false);
            } else {
                r62 = 0;
                b(view, 0, false);
            }
            if (this.f9283t == 1) {
                i9 = 1;
                O0(view, I.w(r62, this.f9284u, this.l, r62, ((ViewGroup.MarginLayoutParams) c0Var).width), I.w(true, this.f4445o, this.m, B() + E(), ((ViewGroup.MarginLayoutParams) c0Var).height));
            } else {
                i9 = 1;
                O0(view, I.w(true, this.f4444n, this.l, D() + C(), ((ViewGroup.MarginLayoutParams) c0Var).width), I.w(false, this.f9284u, this.m, 0, ((ViewGroup.MarginLayoutParams) c0Var).height));
            }
            if (c0156q.f4651e == i9) {
                c3 = f0Var.f(g2);
                h9 = this.f9281r.c(view) + c3;
            } else {
                h9 = f0Var.h(g2);
                c3 = h9 - this.f9281r.c(view);
            }
            if (c0156q.f4651e == 1) {
                f0 f0Var5 = c0Var.f4532e;
                f0Var5.getClass();
                c0 c0Var2 = (c0) view.getLayoutParams();
                c0Var2.f4532e = f0Var5;
                ArrayList arrayList = f0Var5.f4564a;
                arrayList.add(view);
                f0Var5.f4566c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    f0Var5.f4565b = Integer.MIN_VALUE;
                }
                if (c0Var2.f4446a.h() || c0Var2.f4446a.k()) {
                    f0Var5.f4567d = f0Var5.f4569f.f9281r.c(view) + f0Var5.f4567d;
                }
            } else {
                f0 f0Var6 = c0Var.f4532e;
                f0Var6.getClass();
                c0 c0Var3 = (c0) view.getLayoutParams();
                c0Var3.f4532e = f0Var6;
                ArrayList arrayList2 = f0Var6.f4564a;
                arrayList2.add(0, view);
                f0Var6.f4565b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    f0Var6.f4566c = Integer.MIN_VALUE;
                }
                if (c0Var3.f4446a.h() || c0Var3.f4446a.k()) {
                    f0Var6.f4567d = f0Var6.f4569f.f9281r.c(view) + f0Var6.f4567d;
                }
            }
            if (N0() && this.f9283t == 1) {
                c9 = this.f9282s.g() - (((this.f9279p - 1) - f0Var.f4568e) * this.f9284u);
                k2 = c9 - this.f9282s.c(view);
            } else {
                k2 = this.f9282s.k() + (f0Var.f4568e * this.f9284u);
                c9 = this.f9282s.c(view) + k2;
            }
            if (this.f9283t == 1) {
                I.L(view, k2, c3, c9, h9);
            } else {
                I.L(view, c3, k2, h9, c9);
            }
            Z0(f0Var, c0156q2.f4651e, i15);
            S0(o8, c0156q2);
            if (c0156q2.f4654h && view.hasFocusable()) {
                this.f9288y.set(f0Var.f4568e, false);
            }
            i14 = 1;
            z8 = true;
            i13 = 0;
        }
        if (!z8) {
            S0(o8, c0156q2);
        }
        int k9 = c0156q2.f4651e == -1 ? this.f9281r.k() - K0(this.f9281r.k()) : J0(this.f9281r.g()) - this.f9281r.g();
        if (k9 > 0) {
            return Math.min(c0156q.f4648b, k9);
        }
        return 0;
    }

    public final View D0(boolean z8) {
        int k2 = this.f9281r.k();
        int g2 = this.f9281r.g();
        View view = null;
        for (int v9 = v() - 1; v9 >= 0; v9--) {
            View u6 = u(v9);
            int e9 = this.f9281r.e(u6);
            int b9 = this.f9281r.b(u6);
            if (b9 > k2 && e9 < g2) {
                if (b9 <= g2 || !z8) {
                    return u6;
                }
                if (view == null) {
                    view = u6;
                }
            }
        }
        return view;
    }

    public final View E0(boolean z8) {
        int k2 = this.f9281r.k();
        int g2 = this.f9281r.g();
        int v9 = v();
        View view = null;
        for (int i9 = 0; i9 < v9; i9++) {
            View u6 = u(i9);
            int e9 = this.f9281r.e(u6);
            if (this.f9281r.b(u6) > k2 && e9 < g2) {
                if (e9 >= k2 || !z8) {
                    return u6;
                }
                if (view == null) {
                    view = u6;
                }
            }
        }
        return view;
    }

    public final void F0(O o8, U u6, boolean z8) {
        int g2;
        int J02 = J0(Integer.MIN_VALUE);
        if (J02 != Integer.MIN_VALUE && (g2 = this.f9281r.g() - J02) > 0) {
            int i9 = g2 - (-W0(-g2, o8, u6));
            if (!z8 || i9 <= 0) {
                return;
            }
            this.f9281r.o(i9);
        }
    }

    public final void G0(O o8, U u6, boolean z8) {
        int k2;
        int K02 = K0(f.API_PRIORITY_OTHER);
        if (K02 != Integer.MAX_VALUE && (k2 = K02 - this.f9281r.k()) > 0) {
            int W02 = k2 - W0(k2, o8, u6);
            if (!z8 || W02 <= 0) {
                return;
            }
            this.f9281r.o(-W02);
        }
    }

    @Override // N1.I
    public final int H(O o8, U u6) {
        return this.f9283t == 0 ? this.f9279p : super.H(o8, u6);
    }

    public final int H0() {
        if (v() == 0) {
            return 0;
        }
        return I.F(u(0));
    }

    public final int I0() {
        int v9 = v();
        if (v9 == 0) {
            return 0;
        }
        return I.F(u(v9 - 1));
    }

    @Override // N1.I
    public final boolean J() {
        return this.f9270C != 0;
    }

    public final int J0(int i9) {
        int f9 = this.f9280q[0].f(i9);
        for (int i10 = 1; i10 < this.f9279p; i10++) {
            int f10 = this.f9280q[i10].f(i9);
            if (f10 > f9) {
                f9 = f10;
            }
        }
        return f9;
    }

    public final int K0(int i9) {
        int h9 = this.f9280q[0].h(i9);
        for (int i10 = 1; i10 < this.f9279p; i10++) {
            int h10 = this.f9280q[i10].h(i9);
            if (h10 < h9) {
                h9 = h10;
            }
        }
        return h9;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(int i9, int i10, int i11) {
        int i12;
        int i13;
        l lVar;
        int[] iArr;
        ArrayList arrayList;
        d0 d0Var;
        int i14;
        int I02 = this.f9287x ? I0() : H0();
        if (i11 != 8) {
            i12 = i9 + i10;
        } else {
            if (i9 >= i10) {
                i12 = i9 + 1;
                i13 = i10;
                lVar = this.f9269B;
                iArr = (int[]) lVar.f50b;
                if (iArr != null && i13 < iArr.length) {
                    arrayList = (ArrayList) lVar.f51c;
                    if (arrayList != null) {
                        if (arrayList != null) {
                            for (int size = arrayList.size() - 1; size >= 0; size--) {
                                d0Var = (d0) ((ArrayList) lVar.f51c).get(size);
                                if (d0Var.f4539a == i13) {
                                    break;
                                }
                            }
                        }
                        d0Var = null;
                        if (d0Var != null) {
                            ((ArrayList) lVar.f51c).remove(d0Var);
                        }
                        int size2 = ((ArrayList) lVar.f51c).size();
                        int i15 = 0;
                        while (true) {
                            if (i15 >= size2) {
                                i15 = -1;
                                break;
                            } else if (((d0) ((ArrayList) lVar.f51c).get(i15)).f4539a >= i13) {
                                break;
                            } else {
                                i15++;
                            }
                        }
                        if (i15 != -1) {
                            d0 d0Var2 = (d0) ((ArrayList) lVar.f51c).get(i15);
                            ((ArrayList) lVar.f51c).remove(i15);
                            i14 = d0Var2.f4539a;
                            if (i14 == -1) {
                                int[] iArr2 = (int[]) lVar.f50b;
                                Arrays.fill(iArr2, i13, iArr2.length, -1);
                                int length = ((int[]) lVar.f50b).length;
                            } else {
                                Arrays.fill((int[]) lVar.f50b, i13, i14 + 1, -1);
                            }
                        }
                    }
                    i14 = -1;
                    if (i14 == -1) {
                    }
                }
                if (i11 != 1) {
                    lVar.S(i9, i10);
                } else if (i11 == 2) {
                    lVar.T(i9, i10);
                } else if (i11 == 8) {
                    lVar.T(i9, 1);
                    lVar.S(i10, 1);
                }
                if (i12 > I02) {
                    return;
                }
                if (i13 <= (this.f9287x ? H0() : I0())) {
                    j0();
                    return;
                }
                return;
            }
            i12 = i10 + 1;
        }
        i13 = i9;
        lVar = this.f9269B;
        iArr = (int[]) lVar.f50b;
        if (iArr != null) {
            arrayList = (ArrayList) lVar.f51c;
            if (arrayList != null) {
            }
            i14 = -1;
            if (i14 == -1) {
            }
        }
        if (i11 != 1) {
        }
        if (i12 > I02) {
        }
    }

    @Override // N1.I
    public final void M(int i9) {
        super.M(i9);
        for (int i10 = 0; i10 < this.f9279p; i10++) {
            f0 f0Var = this.f9280q[i10];
            int i11 = f0Var.f4565b;
            if (i11 != Integer.MIN_VALUE) {
                f0Var.f4565b = i11 + i9;
            }
            int i12 = f0Var.f4566c;
            if (i12 != Integer.MIN_VALUE) {
                f0Var.f4566c = i12 + i9;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x002c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View M0() {
        int v9 = v();
        int i9 = v9 - 1;
        BitSet bitSet = new BitSet(this.f9279p);
        bitSet.set(0, this.f9279p, true);
        char c3 = (this.f9283t == 1 && N0()) ? (char) 1 : (char) 65535;
        if (this.f9287x) {
            v9 = -1;
        } else {
            i9 = 0;
        }
        int i10 = i9 < v9 ? 1 : -1;
        while (i9 != v9) {
            View u6 = u(i9);
            c0 c0Var = (c0) u6.getLayoutParams();
            if (bitSet.get(c0Var.f4532e.f4568e)) {
                f0 f0Var = c0Var.f4532e;
                if (this.f9287x) {
                    int i11 = f0Var.f4566c;
                    if (i11 == Integer.MIN_VALUE) {
                        f0Var.a();
                        i11 = f0Var.f4566c;
                    }
                    if (i11 < this.f9281r.g()) {
                        ArrayList arrayList = f0Var.f4564a;
                        ((c0) ((View) arrayList.get(arrayList.size() - 1)).getLayoutParams()).getClass();
                        return u6;
                    }
                } else {
                    int i12 = f0Var.f4565b;
                    if (i12 == Integer.MIN_VALUE) {
                        View view = (View) f0Var.f4564a.get(0);
                        c0 c0Var2 = (c0) view.getLayoutParams();
                        f0Var.f4565b = f0Var.f4569f.f9281r.e(view);
                        c0Var2.getClass();
                        i12 = f0Var.f4565b;
                    }
                    if (i12 > this.f9281r.k()) {
                        ((c0) ((View) f0Var.f4564a.get(0)).getLayoutParams()).getClass();
                        return u6;
                    }
                }
                bitSet.clear(c0Var.f4532e.f4568e);
            }
            i9 += i10;
            if (i9 != v9) {
                View u9 = u(i9);
                if (this.f9287x) {
                    int b9 = this.f9281r.b(u6);
                    int b10 = this.f9281r.b(u9);
                    if (b9 < b10) {
                        return u6;
                    }
                    if (b9 == b10) {
                        if ((c0Var.f4532e.f4568e - ((c0) u9.getLayoutParams()).f4532e.f4568e >= 0) == (c3 >= 0)) {
                            return u6;
                        }
                    } else {
                        continue;
                    }
                } else {
                    int e9 = this.f9281r.e(u6);
                    int e10 = this.f9281r.e(u9);
                    if (e9 > e10) {
                        return u6;
                    }
                    if (e9 == e10) {
                        if ((c0Var.f4532e.f4568e - ((c0) u9.getLayoutParams()).f4532e.f4568e >= 0) == (c3 >= 0)) {
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    @Override // N1.I
    public final void N(int i9) {
        super.N(i9);
        for (int i10 = 0; i10 < this.f9279p; i10++) {
            f0 f0Var = this.f9280q[i10];
            int i11 = f0Var.f4565b;
            if (i11 != Integer.MIN_VALUE) {
                f0Var.f4565b = i11 + i9;
            }
            int i12 = f0Var.f4566c;
            if (i12 != Integer.MIN_VALUE) {
                f0Var.f4566c = i12 + i9;
            }
        }
    }

    public final boolean N0() {
        return A() == 1;
    }

    public final void O0(View view, int i9, int i10) {
        RecyclerView recyclerView = this.f4434b;
        Rect rect = this.f9274G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.J(view));
        }
        c0 c0Var = (c0) view.getLayoutParams();
        int a12 = a1(i9, ((ViewGroup.MarginLayoutParams) c0Var).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) c0Var).rightMargin + rect.right);
        int a13 = a1(i10, ((ViewGroup.MarginLayoutParams) c0Var).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) c0Var).bottomMargin + rect.bottom);
        if (s0(view, a12, a13, c0Var)) {
            view.measure(a12, a13);
        }
    }

    @Override // N1.I
    public final void P(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f4434b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f9278K);
        }
        for (int i9 = 0; i9 < this.f9279p; i9++) {
            this.f9280q[i9].b();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01aa, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01a6, code lost:
    
        if ((r12 < H0()) != r16.f9287x) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x041c, code lost:
    
        if (y0() != false) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0198, code lost:
    
        if (r16.f9287x != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01a8, code lost:
    
        r12 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P0(O o8, U u6, boolean z8) {
        e0 e0Var;
        int i9;
        int i10;
        boolean z9;
        e0 e0Var2 = this.f9273F;
        b0 b0Var = this.f9275H;
        if (!(e0Var2 == null && this.f9289z == -1) && u6.b() == 0) {
            e0(o8);
            b0Var.a();
            return;
        }
        boolean z10 = true;
        boolean z11 = (b0Var.f4524e && this.f9289z == -1 && this.f9273F == null) ? false : true;
        l lVar = this.f9269B;
        StaggeredGridLayoutManager staggeredGridLayoutManager = b0Var.f4526g;
        if (z11) {
            b0Var.a();
            e0 e0Var3 = this.f9273F;
            if (e0Var3 != null) {
                int i11 = e0Var3.f4550c;
                if (i11 > 0) {
                    if (i11 == this.f9279p) {
                        for (int i12 = 0; i12 < this.f9279p; i12++) {
                            this.f9280q[i12].b();
                            e0 e0Var4 = this.f9273F;
                            int i13 = e0Var4.f4551d[i12];
                            if (i13 != Integer.MIN_VALUE) {
                                i13 += e0Var4.f4556v ? this.f9281r.g() : this.f9281r.k();
                            }
                            f0 f0Var = this.f9280q[i12];
                            f0Var.f4565b = i13;
                            f0Var.f4566c = i13;
                        }
                    } else {
                        e0Var3.f4551d = null;
                        e0Var3.f4550c = 0;
                        e0Var3.f4552e = 0;
                        e0Var3.f4553f = null;
                        e0Var3.f4554t = null;
                        e0Var3.f4548a = e0Var3.f4549b;
                    }
                }
                e0 e0Var5 = this.f9273F;
                this.f9272E = e0Var5.f4557w;
                boolean z12 = e0Var5.f4555u;
                c(null);
                e0 e0Var6 = this.f9273F;
                if (e0Var6 != null && e0Var6.f4555u != z12) {
                    e0Var6.f4555u = z12;
                }
                this.f9286w = z12;
                j0();
                V0();
                e0 e0Var7 = this.f9273F;
                int i14 = e0Var7.f4548a;
                if (i14 != -1) {
                    this.f9289z = i14;
                    b0Var.f4522c = e0Var7.f4556v;
                } else {
                    b0Var.f4522c = this.f9287x;
                }
                if (e0Var7.f4552e > 1) {
                    lVar.f50b = e0Var7.f4553f;
                    lVar.f51c = e0Var7.f4554t;
                }
            } else {
                V0();
                b0Var.f4522c = this.f9287x;
            }
            if (!u6.f4478g && (i10 = this.f9289z) != -1) {
                if (i10 < 0 || i10 >= u6.b()) {
                    this.f9289z = -1;
                    this.f9268A = Integer.MIN_VALUE;
                } else {
                    e0 e0Var8 = this.f9273F;
                    if (e0Var8 == null || e0Var8.f4548a == -1 || e0Var8.f4550c < 1) {
                        View q4 = q(this.f9289z);
                        if (q4 != null) {
                            b0Var.f4520a = this.f9287x ? I0() : H0();
                            if (this.f9268A != Integer.MIN_VALUE) {
                                if (b0Var.f4522c) {
                                    b0Var.f4521b = (this.f9281r.g() - this.f9268A) - this.f9281r.b(q4);
                                } else {
                                    b0Var.f4521b = (this.f9281r.k() + this.f9268A) - this.f9281r.e(q4);
                                }
                            } else if (this.f9281r.c(q4) > this.f9281r.l()) {
                                b0Var.f4521b = b0Var.f4522c ? this.f9281r.g() : this.f9281r.k();
                            } else {
                                int e9 = this.f9281r.e(q4) - this.f9281r.k();
                                if (e9 < 0) {
                                    b0Var.f4521b = -e9;
                                } else {
                                    int g2 = this.f9281r.g() - this.f9281r.b(q4);
                                    if (g2 < 0) {
                                        b0Var.f4521b = g2;
                                    } else {
                                        b0Var.f4521b = Integer.MIN_VALUE;
                                    }
                                }
                            }
                        } else {
                            int i15 = this.f9289z;
                            b0Var.f4520a = i15;
                            int i16 = this.f9268A;
                            if (i16 == Integer.MIN_VALUE) {
                                if (v() == 0) {
                                }
                                b0Var.f4522c = z9;
                                b0Var.f4521b = z9 ? staggeredGridLayoutManager.f9281r.g() : staggeredGridLayoutManager.f9281r.k();
                            } else if (b0Var.f4522c) {
                                b0Var.f4521b = staggeredGridLayoutManager.f9281r.g() - i16;
                            } else {
                                b0Var.f4521b = staggeredGridLayoutManager.f9281r.k() + i16;
                            }
                            b0Var.f4523d = true;
                        }
                    } else {
                        b0Var.f4521b = Integer.MIN_VALUE;
                        b0Var.f4520a = this.f9289z;
                    }
                    b0Var.f4524e = true;
                }
            }
            if (this.f9271D) {
                int b9 = u6.b();
                for (int v9 = v() - 1; v9 >= 0; v9--) {
                    i9 = I.F(u(v9));
                    if (i9 >= 0 && i9 < b9) {
                        break;
                    }
                }
                i9 = 0;
                b0Var.f4520a = i9;
                b0Var.f4521b = Integer.MIN_VALUE;
                b0Var.f4524e = true;
            } else {
                int b10 = u6.b();
                int v10 = v();
                for (int i17 = 0; i17 < v10; i17++) {
                    int F5 = I.F(u(i17));
                    if (F5 >= 0 && F5 < b10) {
                        i9 = F5;
                        break;
                    }
                }
                i9 = 0;
                b0Var.f4520a = i9;
                b0Var.f4521b = Integer.MIN_VALUE;
                b0Var.f4524e = true;
            }
        }
        if (this.f9273F == null && this.f9289z == -1 && (b0Var.f4522c != this.f9271D || N0() != this.f9272E)) {
            int[] iArr = (int[]) lVar.f50b;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            lVar.f51c = null;
            b0Var.f4523d = true;
        }
        if (v() > 0 && ((e0Var = this.f9273F) == null || e0Var.f4550c < 1)) {
            if (b0Var.f4523d) {
                for (int i18 = 0; i18 < this.f9279p; i18++) {
                    this.f9280q[i18].b();
                    int i19 = b0Var.f4521b;
                    if (i19 != Integer.MIN_VALUE) {
                        f0 f0Var2 = this.f9280q[i18];
                        f0Var2.f4565b = i19;
                        f0Var2.f4566c = i19;
                    }
                }
            } else if (z11 || b0Var.f4525f == null) {
                for (int i20 = 0; i20 < this.f9279p; i20++) {
                    f0 f0Var3 = this.f9280q[i20];
                    boolean z13 = this.f9287x;
                    int i21 = b0Var.f4521b;
                    int f9 = z13 ? f0Var3.f(Integer.MIN_VALUE) : f0Var3.h(Integer.MIN_VALUE);
                    f0Var3.b();
                    if (f9 != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = f0Var3.f4569f;
                        if ((!z13 || f9 >= staggeredGridLayoutManager2.f9281r.g()) && (z13 || f9 <= staggeredGridLayoutManager2.f9281r.k())) {
                            if (i21 != Integer.MIN_VALUE) {
                                f9 += i21;
                            }
                            f0Var3.f4566c = f9;
                            f0Var3.f4565b = f9;
                        }
                    }
                }
                f0[] f0VarArr = this.f9280q;
                int length = f0VarArr.length;
                int[] iArr2 = b0Var.f4525f;
                if (iArr2 == null || iArr2.length < length) {
                    b0Var.f4525f = new int[staggeredGridLayoutManager.f9280q.length];
                }
                for (int i22 = 0; i22 < length; i22++) {
                    b0Var.f4525f[i22] = f0VarArr[i22].h(Integer.MIN_VALUE);
                }
            } else {
                for (int i23 = 0; i23 < this.f9279p; i23++) {
                    f0 f0Var4 = this.f9280q[i23];
                    f0Var4.b();
                    int i24 = b0Var.f4525f[i23];
                    f0Var4.f4565b = i24;
                    f0Var4.f4566c = i24;
                }
            }
        }
        p(o8);
        C0156q c0156q = this.f9285v;
        c0156q.f4647a = false;
        int l = this.f9282s.l();
        this.f9284u = l / this.f9279p;
        View.MeasureSpec.makeMeasureSpec(l, this.f9282s.i());
        Y0(b0Var.f4520a, u6);
        if (b0Var.f4522c) {
            X0(-1);
            C0(o8, c0156q, u6);
            X0(1);
            c0156q.f4649c = b0Var.f4520a + c0156q.f4650d;
            C0(o8, c0156q, u6);
        } else {
            X0(1);
            C0(o8, c0156q, u6);
            X0(-1);
            c0156q.f4649c = b0Var.f4520a + c0156q.f4650d;
            C0(o8, c0156q, u6);
        }
        if (this.f9282s.i() != 1073741824) {
            int v11 = v();
            float f10 = 0.0f;
            for (int i25 = 0; i25 < v11; i25++) {
                View u9 = u(i25);
                float c3 = this.f9282s.c(u9);
                if (c3 >= f10) {
                    ((c0) u9.getLayoutParams()).getClass();
                    f10 = Math.max(f10, c3);
                }
            }
            int i26 = this.f9284u;
            int round = Math.round(f10 * this.f9279p);
            if (this.f9282s.i() == Integer.MIN_VALUE) {
                round = Math.min(round, this.f9282s.l());
            }
            this.f9284u = round / this.f9279p;
            View.MeasureSpec.makeMeasureSpec(round, this.f9282s.i());
            if (this.f9284u != i26) {
                for (int i27 = 0; i27 < v11; i27++) {
                    View u10 = u(i27);
                    c0 c0Var = (c0) u10.getLayoutParams();
                    c0Var.getClass();
                    if (N0() && this.f9283t == 1) {
                        int i28 = -((this.f9279p - 1) - c0Var.f4532e.f4568e);
                        u10.offsetLeftAndRight((this.f9284u * i28) - (i28 * i26));
                    } else {
                        int i29 = c0Var.f4532e.f4568e;
                        int i30 = this.f9284u * i29;
                        int i31 = i29 * i26;
                        if (this.f9283t == 1) {
                            u10.offsetLeftAndRight(i30 - i31);
                        } else {
                            u10.offsetTopAndBottom(i30 - i31);
                        }
                    }
                }
            }
        }
        if (v() > 0) {
            if (this.f9287x) {
                F0(o8, u6, true);
                G0(o8, u6, false);
            } else {
                G0(o8, u6, true);
                F0(o8, u6, false);
            }
        }
        if (z8 && !u6.f4478g && this.f9270C != 0 && v() > 0 && M0() != null) {
            RecyclerView recyclerView = this.f4434b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.f9278K);
            }
        }
        z10 = false;
        if (u6.f4478g) {
            b0Var.a();
        }
        this.f9271D = b0Var.f4522c;
        this.f9272E = N0();
        if (z10) {
            b0Var.a();
            P0(o8, u6, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0051, code lost:
    
        if (r8.f9283t == 1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0057, code lost:
    
        if (r8.f9283t == 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0063, code lost:
    
        if (N0() == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x006f, code lost:
    
        if (N0() == false) goto L37;
     */
    @Override // N1.I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View Q(View view, int i9, O o8, U u6) {
        View view2;
        int i10;
        if (v() != 0) {
            RecyclerView recyclerView = this.f4434b;
            if (recyclerView == null || (view2 = recyclerView.A(view)) == null || ((ArrayList) this.f4433a.f16023d).contains(view2)) {
                view2 = null;
            }
            if (view2 != null) {
                V0();
                if (i9 == 1) {
                    if (this.f9283t != 1) {
                    }
                    i10 = -1;
                } else if (i9 == 2) {
                    if (this.f9283t != 1) {
                    }
                    i10 = 1;
                } else if (i9 != 17) {
                    if (i9 != 33) {
                        if (i9 == 66) {
                        }
                    }
                    i10 = Integer.MIN_VALUE;
                }
                if (i10 != Integer.MIN_VALUE) {
                    c0 c0Var = (c0) view2.getLayoutParams();
                    c0Var.getClass();
                    f0 f0Var = c0Var.f4532e;
                    int I02 = i10 == 1 ? I0() : H0();
                    Y0(I02, u6);
                    X0(i10);
                    C0156q c0156q = this.f9285v;
                    c0156q.f4649c = c0156q.f4650d + I02;
                    c0156q.f4648b = (int) (this.f9281r.l() * 0.33333334f);
                    c0156q.f4654h = true;
                    c0156q.f4647a = false;
                    C0(o8, c0156q, u6);
                    this.f9271D = this.f9287x;
                    View g2 = f0Var.g(I02, i10);
                    if (g2 != null && g2 != view2) {
                        return g2;
                    }
                    if (Q0(i10)) {
                        for (int i11 = this.f9279p - 1; i11 >= 0; i11--) {
                            View g9 = this.f9280q[i11].g(I02, i10);
                            if (g9 != null && g9 != view2) {
                                return g9;
                            }
                        }
                    } else {
                        for (int i12 = 0; i12 < this.f9279p; i12++) {
                            View g10 = this.f9280q[i12].g(I02, i10);
                            if (g10 != null && g10 != view2) {
                                return g10;
                            }
                        }
                    }
                    boolean z8 = (this.f9286w ^ true) == (i10 == -1);
                    View q4 = q(z8 ? f0Var.c() : f0Var.d());
                    if (q4 != null && q4 != view2) {
                        return q4;
                    }
                    if (Q0(i10)) {
                        for (int i13 = this.f9279p - 1; i13 >= 0; i13--) {
                            if (i13 != f0Var.f4568e) {
                                View q5 = q(z8 ? this.f9280q[i13].c() : this.f9280q[i13].d());
                                if (q5 != null && q5 != view2) {
                                    return q5;
                                }
                            }
                        }
                    } else {
                        for (int i14 = 0; i14 < this.f9279p; i14++) {
                            View q9 = q(z8 ? this.f9280q[i14].c() : this.f9280q[i14].d());
                            if (q9 != null && q9 != view2) {
                                return q9;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public final boolean Q0(int i9) {
        if (this.f9283t == 0) {
            return (i9 == -1) != this.f9287x;
        }
        return ((i9 == -1) == this.f9287x) == N0();
    }

    @Override // N1.I
    public final void R(AccessibilityEvent accessibilityEvent) {
        super.R(accessibilityEvent);
        if (v() > 0) {
            View E02 = E0(false);
            View D02 = D0(false);
            if (E02 == null || D02 == null) {
                return;
            }
            int F5 = I.F(E02);
            int F8 = I.F(D02);
            if (F5 < F8) {
                accessibilityEvent.setFromIndex(F5);
                accessibilityEvent.setToIndex(F8);
            } else {
                accessibilityEvent.setFromIndex(F8);
                accessibilityEvent.setToIndex(F5);
            }
        }
    }

    public final void R0(int i9, U u6) {
        int H02;
        int i10;
        if (i9 > 0) {
            H02 = I0();
            i10 = 1;
        } else {
            H02 = H0();
            i10 = -1;
        }
        C0156q c0156q = this.f9285v;
        c0156q.f4647a = true;
        Y0(H02, u6);
        X0(i10);
        c0156q.f4649c = H02 + c0156q.f4650d;
        c0156q.f4648b = Math.abs(i9);
    }

    @Override // N1.I
    public final void S(O o8, U u6, View view, g gVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c0)) {
            T(view, gVar);
            return;
        }
        c0 c0Var = (c0) layoutParams;
        if (this.f9283t == 0) {
            f0 f0Var = c0Var.f4532e;
            gVar.i(L5.c.O(false, f0Var == null ? -1 : f0Var.f4568e, 1, -1, -1));
        } else {
            f0 f0Var2 = c0Var.f4532e;
            gVar.i(L5.c.O(false, -1, -1, f0Var2 == null ? -1 : f0Var2.f4568e, 1));
        }
    }

    public final void S0(O o8, C0156q c0156q) {
        if (!c0156q.f4647a || c0156q.f4655i) {
            return;
        }
        if (c0156q.f4648b == 0) {
            if (c0156q.f4651e == -1) {
                T0(o8, c0156q.f4653g);
                return;
            } else {
                U0(o8, c0156q.f4652f);
                return;
            }
        }
        int i9 = 1;
        if (c0156q.f4651e == -1) {
            int i10 = c0156q.f4652f;
            int h9 = this.f9280q[0].h(i10);
            while (i9 < this.f9279p) {
                int h10 = this.f9280q[i9].h(i10);
                if (h10 > h9) {
                    h9 = h10;
                }
                i9++;
            }
            int i11 = i10 - h9;
            T0(o8, i11 < 0 ? c0156q.f4653g : c0156q.f4653g - Math.min(i11, c0156q.f4648b));
            return;
        }
        int i12 = c0156q.f4653g;
        int f9 = this.f9280q[0].f(i12);
        while (i9 < this.f9279p) {
            int f10 = this.f9280q[i9].f(i12);
            if (f10 < f9) {
                f9 = f10;
            }
            i9++;
        }
        int i13 = f9 - c0156q.f4653g;
        U0(o8, i13 < 0 ? c0156q.f4652f : Math.min(i13, c0156q.f4648b) + c0156q.f4652f);
    }

    public final void T0(O o8, int i9) {
        for (int v9 = v() - 1; v9 >= 0; v9--) {
            View u6 = u(v9);
            if (this.f9281r.e(u6) < i9 || this.f9281r.n(u6) < i9) {
                return;
            }
            c0 c0Var = (c0) u6.getLayoutParams();
            c0Var.getClass();
            if (c0Var.f4532e.f4564a.size() == 1) {
                return;
            }
            f0 f0Var = c0Var.f4532e;
            ArrayList arrayList = f0Var.f4564a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            c0 c0Var2 = (c0) view.getLayoutParams();
            c0Var2.f4532e = null;
            if (c0Var2.f4446a.h() || c0Var2.f4446a.k()) {
                f0Var.f4567d -= f0Var.f4569f.f9281r.c(view);
            }
            if (size == 1) {
                f0Var.f4565b = Integer.MIN_VALUE;
            }
            f0Var.f4566c = Integer.MIN_VALUE;
            g0(u6, o8);
        }
    }

    @Override // N1.I
    public final void U(int i9, int i10) {
        L0(i9, i10, 1);
    }

    public final void U0(O o8, int i9) {
        while (v() > 0) {
            View u6 = u(0);
            if (this.f9281r.b(u6) > i9 || this.f9281r.m(u6) > i9) {
                return;
            }
            c0 c0Var = (c0) u6.getLayoutParams();
            c0Var.getClass();
            if (c0Var.f4532e.f4564a.size() == 1) {
                return;
            }
            f0 f0Var = c0Var.f4532e;
            ArrayList arrayList = f0Var.f4564a;
            View view = (View) arrayList.remove(0);
            c0 c0Var2 = (c0) view.getLayoutParams();
            c0Var2.f4532e = null;
            if (arrayList.size() == 0) {
                f0Var.f4566c = Integer.MIN_VALUE;
            }
            if (c0Var2.f4446a.h() || c0Var2.f4446a.k()) {
                f0Var.f4567d -= f0Var.f4569f.f9281r.c(view);
            }
            f0Var.f4565b = Integer.MIN_VALUE;
            g0(u6, o8);
        }
    }

    @Override // N1.I
    public final void V() {
        l lVar = this.f9269B;
        int[] iArr = (int[]) lVar.f50b;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        lVar.f51c = null;
        j0();
    }

    public final void V0() {
        if (this.f9283t == 1 || !N0()) {
            this.f9287x = this.f9286w;
        } else {
            this.f9287x = !this.f9286w;
        }
    }

    @Override // N1.I
    public final void W(int i9, int i10) {
        L0(i9, i10, 8);
    }

    public final int W0(int i9, O o8, U u6) {
        if (v() == 0 || i9 == 0) {
            return 0;
        }
        R0(i9, u6);
        C0156q c0156q = this.f9285v;
        int C02 = C0(o8, c0156q, u6);
        if (c0156q.f4648b >= C02) {
            i9 = i9 < 0 ? -C02 : C02;
        }
        this.f9281r.o(-i9);
        this.f9271D = this.f9287x;
        c0156q.f4648b = 0;
        S0(o8, c0156q);
        return i9;
    }

    @Override // N1.I
    public final void X(int i9, int i10) {
        L0(i9, i10, 2);
    }

    public final void X0(int i9) {
        C0156q c0156q = this.f9285v;
        c0156q.f4651e = i9;
        c0156q.f4650d = this.f9287x != (i9 == -1) ? -1 : 1;
    }

    @Override // N1.I
    public final void Y(int i9, int i10) {
        L0(i9, i10, 4);
    }

    public final void Y0(int i9, U u6) {
        int i10;
        int i11;
        int i12;
        C0156q c0156q = this.f9285v;
        boolean z8 = false;
        c0156q.f4648b = 0;
        c0156q.f4649c = i9;
        C0159u c0159u = this.f4437e;
        if (!(c0159u != null && c0159u.f4678e) || (i12 = u6.f4472a) == -1) {
            i10 = 0;
            i11 = 0;
        } else {
            if (this.f9287x == (i12 < i9)) {
                i10 = this.f9281r.l();
                i11 = 0;
            } else {
                i11 = this.f9281r.l();
                i10 = 0;
            }
        }
        RecyclerView recyclerView = this.f4434b;
        if (recyclerView == null || !recyclerView.f9254t) {
            c0156q.f4653g = this.f9281r.f() + i10;
            c0156q.f4652f = -i11;
        } else {
            c0156q.f4652f = this.f9281r.k() - i11;
            c0156q.f4653g = this.f9281r.g() + i10;
        }
        c0156q.f4654h = false;
        c0156q.f4647a = true;
        if (this.f9281r.i() == 0 && this.f9281r.f() == 0) {
            z8 = true;
        }
        c0156q.f4655i = z8;
    }

    @Override // N1.I
    public final void Z(O o8, U u6) {
        P0(o8, u6, true);
    }

    public final void Z0(f0 f0Var, int i9, int i10) {
        int i11 = f0Var.f4567d;
        int i12 = f0Var.f4568e;
        if (i9 != -1) {
            int i13 = f0Var.f4566c;
            if (i13 == Integer.MIN_VALUE) {
                f0Var.a();
                i13 = f0Var.f4566c;
            }
            if (i13 - i11 >= i10) {
                this.f9288y.set(i12, false);
                return;
            }
            return;
        }
        int i14 = f0Var.f4565b;
        if (i14 == Integer.MIN_VALUE) {
            View view = (View) f0Var.f4564a.get(0);
            c0 c0Var = (c0) view.getLayoutParams();
            f0Var.f4565b = f0Var.f4569f.f9281r.e(view);
            c0Var.getClass();
            i14 = f0Var.f4565b;
        }
        if (i14 + i11 <= i10) {
            this.f9288y.set(i12, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0019, code lost:
    
        if ((r4 < H0()) != r3.f9287x) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r3.f9287x != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000c, code lost:
    
        r1 = 1;
     */
    @Override // N1.T
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PointF a(int i9) {
        int i10 = -1;
        if (v() == 0) {
        }
        PointF pointF = new PointF();
        if (i10 == 0) {
            return null;
        }
        if (this.f9283t == 0) {
            pointF.x = i10;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = i10;
        return pointF;
    }

    @Override // N1.I
    public final void a0(U u6) {
        this.f9289z = -1;
        this.f9268A = Integer.MIN_VALUE;
        this.f9273F = null;
        this.f9275H.a();
    }

    @Override // N1.I
    public final void b0(Parcelable parcelable) {
        if (parcelable instanceof e0) {
            this.f9273F = (e0) parcelable;
            j0();
        }
    }

    @Override // N1.I
    public final void c(String str) {
        if (this.f9273F == null) {
            super.c(str);
        }
    }

    @Override // N1.I
    public final Parcelable c0() {
        int h9;
        int k2;
        int[] iArr;
        e0 e0Var = this.f9273F;
        if (e0Var != null) {
            e0 e0Var2 = new e0();
            e0Var2.f4550c = e0Var.f4550c;
            e0Var2.f4548a = e0Var.f4548a;
            e0Var2.f4549b = e0Var.f4549b;
            e0Var2.f4551d = e0Var.f4551d;
            e0Var2.f4552e = e0Var.f4552e;
            e0Var2.f4553f = e0Var.f4553f;
            e0Var2.f4555u = e0Var.f4555u;
            e0Var2.f4556v = e0Var.f4556v;
            e0Var2.f4557w = e0Var.f4557w;
            e0Var2.f4554t = e0Var.f4554t;
            return e0Var2;
        }
        e0 e0Var3 = new e0();
        e0Var3.f4555u = this.f9286w;
        e0Var3.f4556v = this.f9271D;
        e0Var3.f4557w = this.f9272E;
        l lVar = this.f9269B;
        if (lVar == null || (iArr = (int[]) lVar.f50b) == null) {
            e0Var3.f4552e = 0;
        } else {
            e0Var3.f4553f = iArr;
            e0Var3.f4552e = iArr.length;
            e0Var3.f4554t = (ArrayList) lVar.f51c;
        }
        if (v() <= 0) {
            e0Var3.f4548a = -1;
            e0Var3.f4549b = -1;
            e0Var3.f4550c = 0;
            return e0Var3;
        }
        e0Var3.f4548a = this.f9271D ? I0() : H0();
        View D02 = this.f9287x ? D0(true) : E0(true);
        e0Var3.f4549b = D02 != null ? I.F(D02) : -1;
        int i9 = this.f9279p;
        e0Var3.f4550c = i9;
        e0Var3.f4551d = new int[i9];
        for (int i10 = 0; i10 < this.f9279p; i10++) {
            if (this.f9271D) {
                h9 = this.f9280q[i10].f(Integer.MIN_VALUE);
                if (h9 != Integer.MIN_VALUE) {
                    k2 = this.f9281r.g();
                    h9 -= k2;
                    e0Var3.f4551d[i10] = h9;
                } else {
                    e0Var3.f4551d[i10] = h9;
                }
            } else {
                h9 = this.f9280q[i10].h(Integer.MIN_VALUE);
                if (h9 != Integer.MIN_VALUE) {
                    k2 = this.f9281r.k();
                    h9 -= k2;
                    e0Var3.f4551d[i10] = h9;
                } else {
                    e0Var3.f4551d[i10] = h9;
                }
            }
        }
        return e0Var3;
    }

    @Override // N1.I
    public final boolean d() {
        return this.f9283t == 0;
    }

    @Override // N1.I
    public final void d0(int i9) {
        if (i9 == 0) {
            y0();
        }
    }

    @Override // N1.I
    public final boolean e() {
        return this.f9283t == 1;
    }

    @Override // N1.I
    public final boolean f(J j9) {
        return j9 instanceof c0;
    }

    @Override // N1.I
    public final void h(int i9, int i10, U u6, C0152m c0152m) {
        C0156q c0156q;
        int f9;
        int i11;
        if (this.f9283t != 0) {
            i9 = i10;
        }
        if (v() == 0 || i9 == 0) {
            return;
        }
        R0(i9, u6);
        int[] iArr = this.f9277J;
        if (iArr == null || iArr.length < this.f9279p) {
            this.f9277J = new int[this.f9279p];
        }
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int i14 = this.f9279p;
            c0156q = this.f9285v;
            if (i12 >= i14) {
                break;
            }
            if (c0156q.f4650d == -1) {
                f9 = c0156q.f4652f;
                i11 = this.f9280q[i12].h(f9);
            } else {
                f9 = this.f9280q[i12].f(c0156q.f4653g);
                i11 = c0156q.f4653g;
            }
            int i15 = f9 - i11;
            if (i15 >= 0) {
                this.f9277J[i13] = i15;
                i13++;
            }
            i12++;
        }
        Arrays.sort(this.f9277J, 0, i13);
        for (int i16 = 0; i16 < i13; i16++) {
            int i17 = c0156q.f4649c;
            if (i17 < 0 || i17 >= u6.b()) {
                return;
            }
            c0152m.b(c0156q.f4649c, this.f9277J[i16]);
            c0156q.f4649c += c0156q.f4650d;
        }
    }

    @Override // N1.I
    public final int j(U u6) {
        return z0(u6);
    }

    @Override // N1.I
    public final int k(U u6) {
        return A0(u6);
    }

    @Override // N1.I
    public final int k0(int i9, O o8, U u6) {
        return W0(i9, o8, u6);
    }

    @Override // N1.I
    public final int l(U u6) {
        return B0(u6);
    }

    @Override // N1.I
    public final void l0(int i9) {
        e0 e0Var = this.f9273F;
        if (e0Var != null && e0Var.f4548a != i9) {
            e0Var.f4551d = null;
            e0Var.f4550c = 0;
            e0Var.f4548a = -1;
            e0Var.f4549b = -1;
        }
        this.f9289z = i9;
        this.f9268A = Integer.MIN_VALUE;
        j0();
    }

    @Override // N1.I
    public final int m(U u6) {
        return z0(u6);
    }

    @Override // N1.I
    public final int m0(int i9, O o8, U u6) {
        return W0(i9, o8, u6);
    }

    @Override // N1.I
    public final int n(U u6) {
        return A0(u6);
    }

    @Override // N1.I
    public final int o(U u6) {
        return B0(u6);
    }

    @Override // N1.I
    public final void p0(Rect rect, int i9, int i10) {
        int g2;
        int g9;
        int i11 = this.f9279p;
        int D8 = D() + C();
        int B8 = B() + E();
        if (this.f9283t == 1) {
            int height = rect.height() + B8;
            RecyclerView recyclerView = this.f4434b;
            WeakHashMap weakHashMap = L.f6624a;
            g9 = I.g(i10, height, recyclerView.getMinimumHeight());
            g2 = I.g(i9, (this.f9284u * i11) + D8, this.f4434b.getMinimumWidth());
        } else {
            int width = rect.width() + D8;
            RecyclerView recyclerView2 = this.f4434b;
            WeakHashMap weakHashMap2 = L.f6624a;
            g2 = I.g(i9, width, recyclerView2.getMinimumWidth());
            g9 = I.g(i10, (this.f9284u * i11) + B8, this.f4434b.getMinimumHeight());
        }
        this.f4434b.setMeasuredDimension(g2, g9);
    }

    @Override // N1.I
    public final J r() {
        return this.f9283t == 0 ? new c0(-2, -1) : new c0(-1, -2);
    }

    @Override // N1.I
    public final J s(Context context, AttributeSet attributeSet) {
        return new c0(context, attributeSet);
    }

    @Override // N1.I
    public final J t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c0((ViewGroup.MarginLayoutParams) layoutParams) : new c0(layoutParams);
    }

    @Override // N1.I
    public final void v0(RecyclerView recyclerView, int i9) {
        C0159u c0159u = new C0159u(recyclerView.getContext());
        c0159u.f4674a = i9;
        w0(c0159u);
    }

    @Override // N1.I
    public final int x(O o8, U u6) {
        return this.f9283t == 1 ? this.f9279p : super.x(o8, u6);
    }

    @Override // N1.I
    public final boolean x0() {
        return this.f9273F == null;
    }

    public final boolean y0() {
        int H02;
        if (v() != 0 && this.f9270C != 0 && this.f4439g) {
            if (this.f9287x) {
                H02 = I0();
                H0();
            } else {
                H02 = H0();
                I0();
            }
            l lVar = this.f9269B;
            if (H02 == 0 && M0() != null) {
                int[] iArr = (int[]) lVar.f50b;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                lVar.f51c = null;
                this.f4438f = true;
                j0();
                return true;
            }
        }
        return false;
    }

    public final int z0(U u6) {
        if (v() == 0) {
            return 0;
        }
        AbstractC0161w abstractC0161w = this.f9281r;
        boolean z8 = !this.f9276I;
        return AbstractC1195i.f(u6, abstractC0161w, E0(z8), D0(z8), this, this.f9276I);
    }
}
