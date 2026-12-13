package androidx.recyclerview.widget;

import A0.l;
import B2.v;
import C0.S;
import L5.c;
import N1.C0152m;
import N1.C0155p;
import N1.C0157s;
import N1.I;
import N1.J;
import N1.O;
import N1.U;
import N1.r;
import U.L;
import V.g;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import h.e;
import java.util.Arrays;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: E, reason: collision with root package name */
    public boolean f9177E;

    /* renamed from: F, reason: collision with root package name */
    public int f9178F;

    /* renamed from: G, reason: collision with root package name */
    public int[] f9179G;

    /* renamed from: H, reason: collision with root package name */
    public View[] f9180H;

    /* renamed from: I, reason: collision with root package name */
    public final SparseIntArray f9181I;

    /* renamed from: J, reason: collision with root package name */
    public final SparseIntArray f9182J;

    /* renamed from: K, reason: collision with root package name */
    public final l f9183K;

    /* renamed from: L, reason: collision with root package name */
    public final Rect f9184L;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.f9177E = false;
        this.f9178F = -1;
        this.f9181I = new SparseIntArray();
        this.f9182J = new SparseIntArray();
        this.f9183K = new l(19);
        this.f9184L = new Rect();
        j1(I.G(context, attributeSet, i9, i10).f4430b);
    }

    @Override // N1.I
    public final int H(O o8, U u6) {
        if (this.f9189p == 0) {
            return this.f9178F;
        }
        if (u6.b() < 1) {
            return 0;
        }
        return f1(u6.b() - 1, o8, u6) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View L0(O o8, U u6, int i9, int i10, int i11) {
        E0();
        int k2 = this.f9191r.k();
        int g2 = this.f9191r.g();
        int i12 = i10 > i9 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i9 != i10) {
            View u9 = u(i9);
            int F5 = I.F(u9);
            if (F5 >= 0 && F5 < i11 && g1(F5, o8, u6) == 0) {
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

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e2, code lost:
    
        if (r13 == (r2 > r15)) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0107, code lost:
    
        if (r13 == (r2 > r8)) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0021, code lost:
    
        if (((java.util.ArrayList) r22.f4433a.f16023d).contains(r3) != false) goto L10;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, N1.I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View Q(View view, int i9, O o8, U u6) {
        View A8;
        int v9;
        int i10;
        int i11;
        View view2;
        View view3;
        int i12;
        int i13;
        O o9 = o8;
        U u9 = u6;
        RecyclerView recyclerView = this.f4434b;
        if (recyclerView != null) {
            A8 = recyclerView.A(view);
            if (A8 != null) {
            }
        }
        A8 = null;
        if (A8 != null) {
            C0155p c0155p = (C0155p) A8.getLayoutParams();
            int i14 = c0155p.f4645e;
            int i15 = c0155p.f4646f + i14;
            if (super.Q(view, i9, o8, u6) != null) {
                if ((D0(i9) == 1) != this.f9194u) {
                    i11 = v() - 1;
                    v9 = -1;
                    i10 = -1;
                } else {
                    v9 = v();
                    i10 = 1;
                    i11 = 0;
                }
                boolean z8 = this.f9189p == 1 && Q0();
                int f12 = f1(i11, o9, u9);
                View view4 = null;
                int i16 = -1;
                int i17 = -1;
                int i18 = 0;
                int i19 = i11;
                int i20 = 0;
                View view5 = null;
                while (true) {
                    view2 = view5;
                    if (i19 == v9) {
                        break;
                    }
                    int f13 = f1(i19, o9, u9);
                    View u10 = u(i19);
                    if (u10 == A8) {
                        break;
                    }
                    if (!u10.hasFocusable() || f13 == f12) {
                        C0155p c0155p2 = (C0155p) u10.getLayoutParams();
                        int i21 = c0155p2.f4645e;
                        view3 = A8;
                        int i22 = c0155p2.f4646f + i21;
                        if (u10.hasFocusable() && i21 == i14 && i22 == i15) {
                            return u10;
                        }
                        if (!(u10.hasFocusable() && view4 == null) && (u10.hasFocusable() || view2 != null)) {
                            i12 = v9;
                            int min = Math.min(i22, i15) - Math.max(i21, i14);
                            if (u10.hasFocusable()) {
                                if (min <= i18) {
                                    if (min == i18) {
                                    }
                                    i13 = i18;
                                }
                                i13 = i18;
                            } else {
                                if (view4 == null) {
                                    i13 = i18;
                                    if (!this.f4435c.R(u10) || !this.f4436d.R(u10)) {
                                        if (min <= i20) {
                                            if (min == i20) {
                                            }
                                        }
                                    }
                                }
                                i13 = i18;
                            }
                        } else {
                            i13 = i18;
                            i12 = v9;
                        }
                        if (u10.hasFocusable()) {
                            int i23 = c0155p2.f4645e;
                            i18 = Math.min(i22, i15) - Math.max(i21, i14);
                            view4 = u10;
                            i17 = i23;
                            view5 = view2;
                        } else {
                            int i24 = c0155p2.f4645e;
                            view5 = u10;
                            i16 = i24;
                            i18 = i13;
                            i20 = Math.min(i22, i15) - Math.max(i21, i14);
                        }
                        i19 += i10;
                        o9 = o8;
                        u9 = u6;
                        A8 = view3;
                        v9 = i12;
                    } else {
                        if (view4 != null) {
                            break;
                        }
                        view3 = A8;
                        i13 = i18;
                        i12 = v9;
                    }
                    view5 = view2;
                    i18 = i13;
                    i19 += i10;
                    o9 = o8;
                    u9 = u6;
                    A8 = view3;
                    v9 = i12;
                }
                return view4 != null ? view4 : view2;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008c, code lost:
    
        r22.f4657b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008e, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v39 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R0(O o8, U u6, C0157s c0157s, r rVar) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int w9;
        int i16;
        ?? r82;
        int i17;
        View b9;
        int j9 = this.f9191r.j();
        boolean z8 = j9 != 1073741824;
        int i18 = v() > 0 ? this.f9179G[this.f9178F] : 0;
        if (z8) {
            k1();
        }
        boolean z9 = c0157s.f4664e == 1;
        int i19 = this.f9178F;
        if (!z9) {
            i19 = g1(c0157s.f4663d, o8, u6) + h1(c0157s.f4663d, o8, u6);
        }
        int i20 = 0;
        while (i20 < this.f9178F && (i17 = c0157s.f4663d) >= 0 && i17 < u6.b() && i19 > 0) {
            int i21 = c0157s.f4663d;
            int h1 = h1(i21, o8, u6);
            if (h1 > this.f9178F) {
                throw new IllegalArgumentException(v.m(v.o("Item at position ", i21, " requires ", h1, " spans but GridLayoutManager has only "), this.f9178F, " spans."));
            }
            i19 -= h1;
            if (i19 < 0 || (b9 = c0157s.b(o8)) == null) {
                break;
            }
            this.f9180H[i20] = b9;
            i20++;
        }
        if (z9) {
            i11 = 1;
            i10 = i20;
            i9 = 0;
        } else {
            i9 = i20 - 1;
            i10 = -1;
            i11 = -1;
        }
        int i22 = 0;
        while (i9 != i10) {
            View view = this.f9180H[i9];
            C0155p c0155p = (C0155p) view.getLayoutParams();
            int h12 = h1(I.F(view), o8, u6);
            c0155p.f4646f = h12;
            c0155p.f4645e = i22;
            i22 += h12;
            i9 += i11;
        }
        float f9 = 0.0f;
        int i23 = 0;
        for (int i24 = 0; i24 < i20; i24++) {
            View view2 = this.f9180H[i24];
            if (c0157s.f4670k != null) {
                r82 = 0;
                r82 = 0;
                if (z9) {
                    b(view2, -1, true);
                } else {
                    b(view2, 0, true);
                }
            } else if (z9) {
                r82 = 0;
                b(view2, -1, false);
            } else {
                r82 = 0;
                b(view2, 0, false);
            }
            RecyclerView recyclerView = this.f4434b;
            Rect rect = this.f9184L;
            if (recyclerView == null) {
                rect.set(r82, r82, r82, r82);
            } else {
                rect.set(recyclerView.J(view2));
            }
            i1(view2, j9, r82);
            int c3 = this.f9191r.c(view2);
            if (c3 > i23) {
                i23 = c3;
            }
            float d4 = (this.f9191r.d(view2) * 1.0f) / ((C0155p) view2.getLayoutParams()).f4646f;
            if (d4 > f9) {
                f9 = d4;
            }
        }
        if (z8) {
            c1(Math.max(Math.round(f9 * this.f9178F), i18));
            i23 = 0;
            for (int i25 = 0; i25 < i20; i25++) {
                View view3 = this.f9180H[i25];
                i1(view3, 1073741824, true);
                int c9 = this.f9191r.c(view3);
                if (c9 > i23) {
                    i23 = c9;
                }
            }
        }
        for (int i26 = 0; i26 < i20; i26++) {
            View view4 = this.f9180H[i26];
            if (this.f9191r.c(view4) != i23) {
                C0155p c0155p2 = (C0155p) view4.getLayoutParams();
                Rect rect2 = c0155p2.f4447b;
                int i27 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) c0155p2).topMargin + ((ViewGroup.MarginLayoutParams) c0155p2).bottomMargin;
                int i28 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) c0155p2).leftMargin + ((ViewGroup.MarginLayoutParams) c0155p2).rightMargin;
                int e12 = e1(c0155p2.f4645e, c0155p2.f4646f);
                if (this.f9189p == 1) {
                    i16 = I.w(false, e12, 1073741824, i28, ((ViewGroup.MarginLayoutParams) c0155p2).width);
                    w9 = View.MeasureSpec.makeMeasureSpec(i23 - i27, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i23 - i28, 1073741824);
                    w9 = I.w(false, e12, 1073741824, i27, ((ViewGroup.MarginLayoutParams) c0155p2).height);
                    i16 = makeMeasureSpec;
                }
                if (u0(view4, i16, w9, (J) view4.getLayoutParams())) {
                    view4.measure(i16, w9);
                }
            }
        }
        rVar.f4656a = i23;
        if (this.f9189p == 1) {
            if (c0157s.f4665f == -1) {
                int i29 = c0157s.f4661b;
                i15 = i29 - i23;
                i14 = i29;
            } else {
                i15 = c0157s.f4661b;
                i14 = i15 + i23;
            }
            i13 = 0;
            i12 = 0;
        } else {
            if (c0157s.f4665f == -1) {
                int i30 = c0157s.f4661b;
                i13 = i30 - i23;
                i12 = i30;
            } else {
                int i31 = c0157s.f4661b;
                i12 = i31 + i23;
                i13 = i31;
            }
            i14 = 0;
            i15 = 0;
        }
        for (int i32 = 0; i32 < i20; i32++) {
            View view5 = this.f9180H[i32];
            C0155p c0155p3 = (C0155p) view5.getLayoutParams();
            if (this.f9189p != 1) {
                int E8 = E() + this.f9179G[c0155p3.f4645e];
                i15 = E8;
                i14 = this.f9191r.d(view5) + E8;
            } else if (Q0()) {
                int C8 = C() + this.f9179G[this.f9178F - c0155p3.f4645e];
                i12 = C8;
                i13 = C8 - this.f9191r.d(view5);
            } else {
                i13 = C() + this.f9179G[c0155p3.f4645e];
                i12 = this.f9191r.d(view5) + i13;
            }
            I.L(view5, i13, i15, i12, i14);
            if (c0155p3.f4446a.h() || c0155p3.f4446a.k()) {
                rVar.f4658c = true;
            }
            rVar.f4659d = view5.hasFocusable() | rVar.f4659d;
        }
        Arrays.fill(this.f9180H, (Object) null);
    }

    @Override // N1.I
    public final void S(O o8, U u6, View view, g gVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0155p)) {
            T(view, gVar);
            return;
        }
        C0155p c0155p = (C0155p) layoutParams;
        int f12 = f1(c0155p.f4446a.b(), o8, u6);
        if (this.f9189p == 0) {
            gVar.i(c.O(false, c0155p.f4645e, c0155p.f4646f, f12, 1));
        } else {
            gVar.i(c.O(false, f12, 1, c0155p.f4645e, c0155p.f4646f));
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void S0(O o8, U u6, S s5, int i9) {
        k1();
        if (u6.b() > 0 && !u6.f4478g) {
            boolean z8 = i9 == 1;
            int g12 = g1(s5.f710b, o8, u6);
            if (z8) {
                while (g12 > 0) {
                    int i10 = s5.f710b;
                    if (i10 <= 0) {
                        break;
                    }
                    int i11 = i10 - 1;
                    s5.f710b = i11;
                    g12 = g1(i11, o8, u6);
                }
            } else {
                int b9 = u6.b() - 1;
                int i12 = s5.f710b;
                while (i12 < b9) {
                    int i13 = i12 + 1;
                    int g13 = g1(i13, o8, u6);
                    if (g13 <= g12) {
                        break;
                    }
                    i12 = i13;
                    g12 = g13;
                }
                s5.f710b = i12;
            }
        }
        d1();
    }

    @Override // N1.I
    public final void U(int i9, int i10) {
        l lVar = this.f9183K;
        lVar.Q();
        ((SparseIntArray) lVar.f51c).clear();
    }

    @Override // N1.I
    public final void V() {
        l lVar = this.f9183K;
        lVar.Q();
        ((SparseIntArray) lVar.f51c).clear();
    }

    @Override // N1.I
    public final void W(int i9, int i10) {
        l lVar = this.f9183K;
        lVar.Q();
        ((SparseIntArray) lVar.f51c).clear();
    }

    @Override // N1.I
    public final void X(int i9, int i10) {
        l lVar = this.f9183K;
        lVar.Q();
        ((SparseIntArray) lVar.f51c).clear();
    }

    @Override // N1.I
    public final void Y(int i9, int i10) {
        l lVar = this.f9183K;
        lVar.Q();
        ((SparseIntArray) lVar.f51c).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Y0(boolean z8) {
        if (z8) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.Y0(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, N1.I
    public final void Z(O o8, U u6) {
        boolean z8 = u6.f4478g;
        SparseIntArray sparseIntArray = this.f9182J;
        SparseIntArray sparseIntArray2 = this.f9181I;
        if (z8) {
            int v9 = v();
            for (int i9 = 0; i9 < v9; i9++) {
                C0155p c0155p = (C0155p) u(i9).getLayoutParams();
                int b9 = c0155p.f4446a.b();
                sparseIntArray2.put(b9, c0155p.f4646f);
                sparseIntArray.put(b9, c0155p.f4645e);
            }
        }
        super.Z(o8, u6);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, N1.I
    public final void a0(U u6) {
        super.a0(u6);
        this.f9177E = false;
    }

    public final void c1(int i9) {
        int i10;
        int[] iArr = this.f9179G;
        int i11 = this.f9178F;
        if (iArr == null || iArr.length != i11 + 1 || iArr[iArr.length - 1] != i9) {
            iArr = new int[i11 + 1];
        }
        int i12 = 0;
        iArr[0] = 0;
        int i13 = i9 / i11;
        int i14 = i9 % i11;
        int i15 = 0;
        for (int i16 = 1; i16 <= i11; i16++) {
            i12 += i14;
            if (i12 <= 0 || i11 - i12 >= i14) {
                i10 = i13;
            } else {
                i10 = i13 + 1;
                i12 -= i11;
            }
            i15 += i10;
            iArr[i16] = i15;
        }
        this.f9179G = iArr;
    }

    public final void d1() {
        View[] viewArr = this.f9180H;
        if (viewArr == null || viewArr.length != this.f9178F) {
            this.f9180H = new View[this.f9178F];
        }
    }

    public final int e1(int i9, int i10) {
        if (this.f9189p != 1 || !Q0()) {
            int[] iArr = this.f9179G;
            return iArr[i10 + i9] - iArr[i9];
        }
        int[] iArr2 = this.f9179G;
        int i11 = this.f9178F;
        return iArr2[i11 - i9] - iArr2[(i11 - i9) - i10];
    }

    @Override // N1.I
    public final boolean f(J j9) {
        return j9 instanceof C0155p;
    }

    public final int f1(int i9, O o8, U u6) {
        boolean z8 = u6.f4478g;
        l lVar = this.f9183K;
        if (!z8) {
            int i10 = this.f9178F;
            lVar.getClass();
            return l.O(i9, i10);
        }
        int b9 = o8.b(i9);
        if (b9 != -1) {
            int i11 = this.f9178F;
            lVar.getClass();
            return l.O(b9, i11);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i9);
        return 0;
    }

    public final int g1(int i9, O o8, U u6) {
        boolean z8 = u6.f4478g;
        l lVar = this.f9183K;
        if (!z8) {
            int i10 = this.f9178F;
            lVar.getClass();
            return i9 % i10;
        }
        int i11 = this.f9182J.get(i9, -1);
        if (i11 != -1) {
            return i11;
        }
        int b9 = o8.b(i9);
        if (b9 != -1) {
            int i12 = this.f9178F;
            lVar.getClass();
            return b9 % i12;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i9);
        return 0;
    }

    public final int h1(int i9, O o8, U u6) {
        boolean z8 = u6.f4478g;
        l lVar = this.f9183K;
        if (!z8) {
            lVar.getClass();
            return 1;
        }
        int i10 = this.f9181I.get(i9, -1);
        if (i10 != -1) {
            return i10;
        }
        if (o8.b(i9) != -1) {
            lVar.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i9);
        return 1;
    }

    public final void i1(View view, int i9, boolean z8) {
        int i10;
        int i11;
        C0155p c0155p = (C0155p) view.getLayoutParams();
        Rect rect = c0155p.f4447b;
        int i12 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c0155p).topMargin + ((ViewGroup.MarginLayoutParams) c0155p).bottomMargin;
        int i13 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c0155p).leftMargin + ((ViewGroup.MarginLayoutParams) c0155p).rightMargin;
        int e12 = e1(c0155p.f4645e, c0155p.f4646f);
        if (this.f9189p == 1) {
            i11 = I.w(false, e12, i9, i13, ((ViewGroup.MarginLayoutParams) c0155p).width);
            i10 = I.w(true, this.f9191r.l(), this.m, i12, ((ViewGroup.MarginLayoutParams) c0155p).height);
        } else {
            int w9 = I.w(false, e12, i9, i12, ((ViewGroup.MarginLayoutParams) c0155p).height);
            int w10 = I.w(true, this.f9191r.l(), this.l, i13, ((ViewGroup.MarginLayoutParams) c0155p).width);
            i10 = w9;
            i11 = w10;
        }
        J j9 = (J) view.getLayoutParams();
        if (z8 ? u0(view, i11, i10, j9) : s0(view, i11, i10, j9)) {
            view.measure(i11, i10);
        }
    }

    public final void j1(int i9) {
        if (i9 == this.f9178F) {
            return;
        }
        this.f9177E = true;
        if (i9 < 1) {
            throw new IllegalArgumentException(e.i(i9, "Span count should be at least 1. Provided "));
        }
        this.f9178F = i9;
        this.f9183K.Q();
        j0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, N1.I
    public final int k(U u6) {
        return B0(u6);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, N1.I
    public final int k0(int i9, O o8, U u6) {
        k1();
        d1();
        return super.k0(i9, o8, u6);
    }

    public final void k1() {
        int B8;
        int E8;
        if (this.f9189p == 1) {
            B8 = this.f4444n - D();
            E8 = C();
        } else {
            B8 = this.f4445o - B();
            E8 = E();
        }
        c1(B8 - E8);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, N1.I
    public final int l(U u6) {
        return C0(u6);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, N1.I
    public final int m0(int i9, O o8, U u6) {
        k1();
        d1();
        return super.m0(i9, o8, u6);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, N1.I
    public final int n(U u6) {
        return B0(u6);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, N1.I
    public final int o(U u6) {
        return C0(u6);
    }

    @Override // N1.I
    public final void p0(Rect rect, int i9, int i10) {
        int g2;
        int g9;
        if (this.f9179G == null) {
            super.p0(rect, i9, i10);
        }
        int D8 = D() + C();
        int B8 = B() + E();
        if (this.f9189p == 1) {
            int height = rect.height() + B8;
            RecyclerView recyclerView = this.f4434b;
            WeakHashMap weakHashMap = L.f6624a;
            g9 = I.g(i10, height, recyclerView.getMinimumHeight());
            int[] iArr = this.f9179G;
            g2 = I.g(i9, iArr[iArr.length - 1] + D8, this.f4434b.getMinimumWidth());
        } else {
            int width = rect.width() + D8;
            RecyclerView recyclerView2 = this.f4434b;
            WeakHashMap weakHashMap2 = L.f6624a;
            g2 = I.g(i9, width, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.f9179G;
            g9 = I.g(i10, iArr2[iArr2.length - 1] + B8, this.f4434b.getMinimumHeight());
        }
        this.f4434b.setMeasuredDimension(g2, g9);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, N1.I
    public final J r() {
        return this.f9189p == 0 ? new C0155p(-2, -1) : new C0155p(-1, -2);
    }

    @Override // N1.I
    public final J s(Context context, AttributeSet attributeSet) {
        C0155p c0155p = new C0155p(context, attributeSet);
        c0155p.f4645e = -1;
        c0155p.f4646f = 0;
        return c0155p;
    }

    @Override // N1.I
    public final J t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            C0155p c0155p = new C0155p((ViewGroup.MarginLayoutParams) layoutParams);
            c0155p.f4645e = -1;
            c0155p.f4646f = 0;
            return c0155p;
        }
        C0155p c0155p2 = new C0155p(layoutParams);
        c0155p2.f4645e = -1;
        c0155p2.f4646f = 0;
        return c0155p2;
    }

    @Override // N1.I
    public final int x(O o8, U u6) {
        if (this.f9189p == 1) {
            return this.f9178F;
        }
        if (u6.b() < 1) {
            return 0;
        }
        return f1(u6.b() - 1, o8, u6) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, N1.I
    public final boolean x0() {
        return this.f9199z == null && !this.f9177E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void z0(U u6, C0157s c0157s, C0152m c0152m) {
        int i9;
        int i10 = this.f9178F;
        for (int i11 = 0; i11 < this.f9178F && (i9 = c0157s.f4663d) >= 0 && i9 < u6.b() && i10 > 0; i11++) {
            c0152m.b(c0157s.f4663d, Math.max(0, c0157s.f4666g));
            this.f9183K.getClass();
            i10--;
            c0157s.f4663d += c0157s.f4664e;
        }
    }

    public GridLayoutManager(int i9) {
        super(1);
        this.f9177E = false;
        this.f9178F = -1;
        this.f9181I = new SparseIntArray();
        this.f9182J = new SparseIntArray();
        this.f9183K = new l(19);
        this.f9184L = new Rect();
        j1(i9);
    }
}
