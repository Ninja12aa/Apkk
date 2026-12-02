package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.accessibility.p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    boolean I;
    int J;
    int[] K;
    View[] L;
    final SparseIntArray M;
    final SparseIntArray N;
    c O;
    final Rect P;
    private boolean Q;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int e(int i6, int i7) {
            return i6 % i7;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i6) {
            return 1;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final SparseIntArray f3948a = new SparseIntArray();

        /* renamed from: b, reason: collision with root package name */
        final SparseIntArray f3949b = new SparseIntArray();

        /* renamed from: c, reason: collision with root package name */
        private boolean f3950c = false;

        /* renamed from: d, reason: collision with root package name */
        private boolean f3951d = false;

        static int a(SparseIntArray sparseIntArray, int i6) {
            int size = sparseIntArray.size() - 1;
            int i7 = 0;
            while (i7 <= size) {
                int i8 = (i7 + size) >>> 1;
                if (sparseIntArray.keyAt(i8) < i6) {
                    i7 = i8 + 1;
                } else {
                    size = i8 - 1;
                }
            }
            int i9 = i7 - 1;
            if (i9 >= 0 && i9 < sparseIntArray.size()) {
                return sparseIntArray.keyAt(i9);
            }
            return -1;
        }

        int b(int i6, int i7) {
            if (!this.f3951d) {
                return d(i6, i7);
            }
            int i8 = this.f3949b.get(i6, -1);
            if (i8 != -1) {
                return i8;
            }
            int d6 = d(i6, i7);
            this.f3949b.put(i6, d6);
            return d6;
        }

        int c(int i6, int i7) {
            if (!this.f3950c) {
                return e(i6, i7);
            }
            int i8 = this.f3948a.get(i6, -1);
            if (i8 != -1) {
                return i8;
            }
            int e6 = e(i6, i7);
            this.f3948a.put(i6, e6);
            return e6;
        }

        public int d(int i6, int i7) {
            int i8;
            int i9;
            int i10;
            int a7;
            if (this.f3951d && (a7 = a(this.f3949b, i6)) != -1) {
                i8 = this.f3949b.get(a7);
                i9 = a7 + 1;
                i10 = c(a7, i7) + f(a7);
                if (i10 == i7) {
                    i8++;
                    i10 = 0;
                }
            } else {
                i8 = 0;
                i9 = 0;
                i10 = 0;
            }
            int f6 = f(i6);
            while (i9 < i6) {
                int f7 = f(i9);
                i10 += f7;
                if (i10 == i7) {
                    i8++;
                    i10 = 0;
                } else if (i10 > i7) {
                    i8++;
                    i10 = f7;
                }
                i9++;
            }
            if (i10 + f6 > i7) {
                return i8 + 1;
            }
            return i8;
        }

        public abstract int e(int i6, int i7);

        public abstract int f(int i6);

        public void g() {
            this.f3949b.clear();
        }

        public void h() {
            this.f3948a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new a();
        this.P = new Rect();
        e3(RecyclerView.LayoutManager.i0(context, attributeSet, i6, i7).f4066b);
    }

    private void N2(RecyclerView.p pVar, RecyclerView.r rVar, int i6, boolean z6) {
        int i7;
        int i8;
        int i9;
        int i10 = 0;
        if (z6) {
            i9 = 1;
            i8 = i6;
            i7 = 0;
        } else {
            i7 = i6 - 1;
            i8 = -1;
            i9 = -1;
        }
        while (i7 != i8) {
            View view = this.L[i7];
            b bVar = (b) view.getLayoutParams();
            int a32 = a3(pVar, rVar, h0(view));
            bVar.f3947f = a32;
            bVar.f3946e = i10;
            i10 += a32;
            i7 += i9;
        }
    }

    private void O2() {
        int J = J();
        for (int i6 = 0; i6 < J; i6++) {
            b bVar = (b) I(i6).getLayoutParams();
            int a7 = bVar.a();
            this.M.put(a7, bVar.f());
            this.N.put(a7, bVar.e());
        }
    }

    private void P2(int i6) {
        this.K = Q2(this.K, this.J, i6);
    }

    static int[] Q2(int[] iArr, int i6, int i7) {
        int i8;
        if (iArr == null || iArr.length != i6 + 1 || iArr[iArr.length - 1] != i7) {
            iArr = new int[i6 + 1];
        }
        int i9 = 0;
        iArr[0] = 0;
        int i10 = i7 / i6;
        int i11 = i7 % i6;
        int i12 = 0;
        for (int i13 = 1; i13 <= i6; i13++) {
            i9 += i11;
            if (i9 > 0 && i6 - i9 < i11) {
                i8 = i10 + 1;
                i9 -= i6;
            } else {
                i8 = i10;
            }
            i12 += i8;
            iArr[i13] = i12;
        }
        return iArr;
    }

    private void R2() {
        this.M.clear();
        this.N.clear();
    }

    private int S2(RecyclerView.r rVar) {
        int max;
        if (J() != 0 && rVar.b() != 0) {
            T1();
            boolean r22 = r2();
            View Y1 = Y1(!r22, true);
            View X1 = X1(!r22, true);
            if (Y1 != null && X1 != null) {
                int b7 = this.O.b(h0(Y1), this.J);
                int b8 = this.O.b(h0(X1), this.J);
                int min = Math.min(b7, b8);
                int max2 = Math.max(b7, b8);
                int b9 = this.O.b(rVar.b() - 1, this.J) + 1;
                if (this.f3957x) {
                    max = Math.max(0, (b9 - max2) - 1);
                } else {
                    max = Math.max(0, min);
                }
                if (!r22) {
                    return max;
                }
                return Math.round((max * (Math.abs(this.f3954u.d(X1) - this.f3954u.g(Y1)) / ((this.O.b(h0(X1), this.J) - this.O.b(h0(Y1), this.J)) + 1))) + (this.f3954u.m() - this.f3954u.g(Y1)));
            }
        }
        return 0;
    }

    private int T2(RecyclerView.r rVar) {
        if (J() != 0 && rVar.b() != 0) {
            T1();
            View Y1 = Y1(!r2(), true);
            View X1 = X1(!r2(), true);
            if (Y1 != null && X1 != null) {
                if (!r2()) {
                    return this.O.b(rVar.b() - 1, this.J) + 1;
                }
                int d6 = this.f3954u.d(X1) - this.f3954u.g(Y1);
                int b7 = this.O.b(h0(Y1), this.J);
                return (int) ((d6 / ((this.O.b(h0(X1), this.J) - b7) + 1)) * (this.O.b(rVar.b() - 1, this.J) + 1));
            }
        }
        return 0;
    }

    private void U2(RecyclerView.p pVar, RecyclerView.r rVar, LinearLayoutManager.a aVar, int i6) {
        boolean z6;
        if (i6 == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        int Z2 = Z2(pVar, rVar, aVar.f3964b);
        if (z6) {
            while (Z2 > 0) {
                int i7 = aVar.f3964b;
                if (i7 > 0) {
                    int i8 = i7 - 1;
                    aVar.f3964b = i8;
                    Z2 = Z2(pVar, rVar, i8);
                } else {
                    return;
                }
            }
            return;
        }
        int b7 = rVar.b() - 1;
        int i9 = aVar.f3964b;
        while (i9 < b7) {
            int i10 = i9 + 1;
            int Z22 = Z2(pVar, rVar, i10);
            if (Z22 <= Z2) {
                break;
            }
            i9 = i10;
            Z2 = Z22;
        }
        aVar.f3964b = i9;
    }

    private void V2() {
        View[] viewArr = this.L;
        if (viewArr != null && viewArr.length == this.J) {
            return;
        }
        this.L = new View[this.J];
    }

    private int Y2(RecyclerView.p pVar, RecyclerView.r rVar, int i6) {
        if (!rVar.e()) {
            return this.O.b(i6, this.J);
        }
        int f6 = pVar.f(i6);
        if (f6 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i6);
            return 0;
        }
        return this.O.b(f6, this.J);
    }

    private int Z2(RecyclerView.p pVar, RecyclerView.r rVar, int i6) {
        if (!rVar.e()) {
            return this.O.c(i6, this.J);
        }
        int i7 = this.N.get(i6, -1);
        if (i7 != -1) {
            return i7;
        }
        int f6 = pVar.f(i6);
        if (f6 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i6);
            return 0;
        }
        return this.O.c(f6, this.J);
    }

    private int a3(RecyclerView.p pVar, RecyclerView.r rVar, int i6) {
        if (!rVar.e()) {
            return this.O.f(i6);
        }
        int i7 = this.M.get(i6, -1);
        if (i7 != -1) {
            return i7;
        }
        int f6 = pVar.f(i6);
        if (f6 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i6);
            return 1;
        }
        return this.O.f(f6);
    }

    private void b3(float f6, int i6) {
        P2(Math.max(Math.round(f6 * this.J), i6));
    }

    private void c3(View view, int i6, boolean z6) {
        int i7;
        int i8;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f4092b;
        int i9 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i10 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int W2 = W2(bVar.f3946e, bVar.f3947f);
        if (this.f3952s == 1) {
            i8 = RecyclerView.LayoutManager.K(W2, i6, i10, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            i7 = RecyclerView.LayoutManager.K(this.f3954u.n(), X(), i9, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int K = RecyclerView.LayoutManager.K(W2, i6, i9, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int K2 = RecyclerView.LayoutManager.K(this.f3954u.n(), p0(), i10, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            i7 = K;
            i8 = K2;
        }
        d3(view, i8, i7, z6);
    }

    private void d3(View view, int i6, int i7, boolean z6) {
        boolean F1;
        RecyclerView.l lVar = (RecyclerView.l) view.getLayoutParams();
        if (z6) {
            F1 = H1(view, i6, i7, lVar);
        } else {
            F1 = F1(view, i6, i7, lVar);
        }
        if (F1) {
            view.measure(i6, i7);
        }
    }

    private void f3() {
        int W;
        int g02;
        if (p2() == 1) {
            W = o0() - f0();
            g02 = e0();
        } else {
            W = W() - d0();
            g02 = g0();
        }
        P2(W - g02);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void C1(Rect rect, int i6, int i7) {
        int n6;
        int n7;
        if (this.K == null) {
            super.C1(rect, i6, i7);
        }
        int e02 = e0() + f0();
        int g02 = g0() + d0();
        if (this.f3952s == 1) {
            n7 = RecyclerView.LayoutManager.n(i7, rect.height() + g02, b0());
            int[] iArr = this.K;
            n6 = RecyclerView.LayoutManager.n(i6, iArr[iArr.length - 1] + e02, c0());
        } else {
            n6 = RecyclerView.LayoutManager.n(i6, rect.width() + e02, c0());
            int[] iArr2 = this.K;
            n7 = RecyclerView.LayoutManager.n(i7, iArr2[iArr2.length - 1] + g02, b0());
        }
        B1(n6, n7);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.l D() {
        if (this.f3952s == 0) {
            return new b(-2, -1);
        }
        return new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.l E(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void E2(boolean z6) {
        if (!z6) {
            super.E2(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.l F(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new b((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new b(layoutParams);
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d3, code lost:
    
        if (r13 == r4) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00f3, code lost:
    
        if (r13 == r8) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0111  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View J0(View view, int i6, RecyclerView.p pVar, RecyclerView.r rVar) {
        boolean z6;
        int J;
        int i7;
        int i8;
        boolean z7;
        View view2;
        View view3;
        View view4;
        int i9;
        int i10;
        int i11;
        boolean z8;
        RecyclerView.p pVar2 = pVar;
        RecyclerView.r rVar2 = rVar;
        View B = B(view);
        View view5 = null;
        if (B == null) {
            return null;
        }
        b bVar = (b) B.getLayoutParams();
        int i12 = bVar.f3946e;
        int i13 = bVar.f3947f + i12;
        if (super.J0(view, i6, pVar, rVar) == null) {
            return null;
        }
        if (R1(i6) == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6 != this.f3957x) {
            i8 = J() - 1;
            J = -1;
            i7 = -1;
        } else {
            J = J();
            i7 = 1;
            i8 = 0;
        }
        if (this.f3952s == 1 && q2()) {
            z7 = true;
        } else {
            z7 = false;
        }
        int Y2 = Y2(pVar2, rVar2, i8);
        int i14 = -1;
        int i15 = -1;
        int i16 = 0;
        int i17 = 0;
        int i18 = i8;
        View view6 = null;
        while (i18 != J) {
            int Y22 = Y2(pVar2, rVar2, i18);
            View I = I(i18);
            if (I == B) {
                break;
            }
            if (I.hasFocusable() && Y22 != Y2) {
                if (view5 != null) {
                    break;
                }
                view2 = B;
                view3 = view5;
            } else {
                b bVar2 = (b) I.getLayoutParams();
                int i19 = bVar2.f3946e;
                view2 = B;
                int i20 = bVar2.f3947f + i19;
                if (I.hasFocusable() && i19 == i12 && i20 == i13) {
                    return I;
                }
                if ((I.hasFocusable() && view5 == null) || (!I.hasFocusable() && view6 == null)) {
                    view3 = view5;
                } else {
                    view3 = view5;
                    int min = Math.min(i20, i13) - Math.max(i19, i12);
                    if (I.hasFocusable()) {
                        if (min <= i16) {
                            if (min == i16) {
                                if (i19 > i14) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                            }
                        }
                    } else if (view3 == null) {
                        view4 = view6;
                        i9 = i16;
                        boolean z9 = true;
                        if (y0(I, false, true)) {
                            i10 = i17;
                            if (min > i10) {
                                i11 = i15;
                            } else {
                                if (min == i10) {
                                    i11 = i15;
                                    if (i19 <= i11) {
                                        z9 = false;
                                    }
                                } else {
                                    i11 = i15;
                                }
                                i15 = i11;
                                i17 = i10;
                                view6 = view4;
                                i16 = i9;
                                view5 = view3;
                                i18 += i7;
                                pVar2 = pVar;
                                rVar2 = rVar;
                                B = view2;
                            }
                            if (!I.hasFocusable()) {
                                i15 = i11;
                                i17 = i10;
                                i14 = bVar2.f3946e;
                                view6 = view4;
                                view5 = I;
                                i16 = Math.min(i20, i13) - Math.max(i19, i12);
                                i18 += i7;
                                pVar2 = pVar;
                                rVar2 = rVar;
                                B = view2;
                            } else {
                                int i21 = bVar2.f3946e;
                                i17 = Math.min(i20, i13) - Math.max(i19, i12);
                                view6 = I;
                                i15 = i21;
                                i16 = i9;
                                view5 = view3;
                                i18 += i7;
                                pVar2 = pVar;
                                rVar2 = rVar;
                                B = view2;
                            }
                        }
                        i11 = i15;
                        i10 = i17;
                        i15 = i11;
                        i17 = i10;
                        view6 = view4;
                        i16 = i9;
                        view5 = view3;
                        i18 += i7;
                        pVar2 = pVar;
                        rVar2 = rVar;
                        B = view2;
                    }
                }
                view4 = view6;
                i9 = i16;
                i11 = i15;
                i10 = i17;
                if (!I.hasFocusable()) {
                }
            }
            view4 = view6;
            i9 = i16;
            i11 = i15;
            i10 = i17;
            i15 = i11;
            i17 = i10;
            view6 = view4;
            i16 = i9;
            view5 = view3;
            i18 += i7;
            pVar2 = pVar;
            rVar2 = rVar;
            B = view2;
        }
        View view7 = view5;
        View view8 = view6;
        if (view7 != null) {
            return view7;
        }
        return view8;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean L1() {
        if (this.D == null && !this.I) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int N(RecyclerView.p pVar, RecyclerView.r rVar) {
        if (this.f3952s == 1) {
            return this.J;
        }
        if (rVar.b() < 1) {
            return 0;
        }
        return Y2(pVar, rVar, rVar.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void N1(RecyclerView.r rVar, LinearLayoutManager.c cVar, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int i6 = this.J;
        for (int i7 = 0; i7 < this.J && cVar.c(rVar) && i6 > 0; i7++) {
            int i8 = cVar.f3975d;
            layoutPrefetchRegistry.a(i8, Math.max(0, cVar.f3978g));
            i6 -= this.O.f(i8);
            cVar.f3975d += cVar.f3976e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void P0(RecyclerView.p pVar, RecyclerView.r rVar, View view, p pVar2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.O0(view, pVar2);
            return;
        }
        b bVar = (b) layoutParams;
        int Y2 = Y2(pVar, rVar, bVar.a());
        if (this.f3952s == 0) {
            pVar2.e0(p.c.a(bVar.e(), bVar.f(), Y2, 1, false, false));
        } else {
            pVar2.e0(p.c.a(Y2, 1, bVar.e(), bVar.f(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void R0(RecyclerView recyclerView, int i6, int i7) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void S0(RecyclerView recyclerView) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void T0(RecyclerView recyclerView, int i6, int i7, int i8) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void U0(RecyclerView recyclerView, int i6, int i7) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void W0(RecyclerView recyclerView, int i6, int i7, Object obj) {
        this.O.h();
        this.O.g();
    }

    int W2(int i6, int i7) {
        if (this.f3952s == 1 && q2()) {
            int[] iArr = this.K;
            int i8 = this.J;
            return iArr[i8 - i6] - iArr[(i8 - i6) - i7];
        }
        int[] iArr2 = this.K;
        return iArr2[i7 + i6] - iArr2[i6];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void X0(RecyclerView.p pVar, RecyclerView.r rVar) {
        if (rVar.e()) {
            O2();
        }
        super.X0(pVar, rVar);
        R2();
    }

    public int X2() {
        return this.J;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void Y0(RecyclerView.r rVar) {
        super.Y0(rVar);
        this.I = false;
    }

    public void e3(int i6) {
        if (i6 == this.J) {
            return;
        }
        this.I = true;
        if (i6 >= 1) {
            this.J = i6;
            this.O.h();
            t1();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i6);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View h2(RecyclerView.p pVar, RecyclerView.r rVar, int i6, int i7, int i8) {
        int i9;
        T1();
        int m6 = this.f3954u.m();
        int i10 = this.f3954u.i();
        if (i7 > i6) {
            i9 = 1;
        } else {
            i9 = -1;
        }
        View view = null;
        View view2 = null;
        while (i6 != i7) {
            View I = I(i6);
            int h02 = h0(I);
            if (h02 >= 0 && h02 < i8 && Z2(pVar, rVar, h02) == 0) {
                if (((RecyclerView.l) I.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = I;
                    }
                } else {
                    if (this.f3954u.g(I) < i10 && this.f3954u.d(I) >= m6) {
                        return I;
                    }
                    if (view == null) {
                        view = I;
                    }
                }
            }
            i6 += i9;
        }
        if (view != null) {
            return view;
        }
        return view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int k0(RecyclerView.p pVar, RecyclerView.r rVar) {
        if (this.f3952s == 0) {
            return this.J;
        }
        if (rVar.b() < 1) {
            return 0;
        }
        return Y2(pVar, rVar, rVar.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean m(RecyclerView.l lVar) {
        return lVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int r(RecyclerView.r rVar) {
        if (this.Q) {
            return S2(rVar);
        }
        return super.r(rVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int s(RecyclerView.r rVar) {
        if (this.Q) {
            return T2(rVar);
        }
        return super.s(rVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009f, code lost:
    
        r21.f3969b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a1, code lost:
    
        return;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void s2(RecyclerView.p pVar, RecyclerView.r rVar, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        boolean z6;
        int i6;
        boolean z7;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int K;
        int i14;
        View d6;
        int l6 = this.f3954u.l();
        if (l6 != 1073741824) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (J() > 0) {
            i6 = this.K[this.J];
        } else {
            i6 = 0;
        }
        if (z6) {
            f3();
        }
        if (cVar.f3976e == 1) {
            z7 = true;
        } else {
            z7 = false;
        }
        int i15 = this.J;
        if (!z7) {
            i15 = Z2(pVar, rVar, cVar.f3975d) + a3(pVar, rVar, cVar.f3975d);
        }
        int i16 = 0;
        while (i16 < this.J && cVar.c(rVar) && i15 > 0) {
            int i17 = cVar.f3975d;
            int a32 = a3(pVar, rVar, i17);
            if (a32 <= this.J) {
                i15 -= a32;
                if (i15 < 0 || (d6 = cVar.d(pVar)) == null) {
                    break;
                }
                this.L[i16] = d6;
                i16++;
            } else {
                throw new IllegalArgumentException("Item at position " + i17 + " requires " + a32 + " spans but GridLayoutManager has only " + this.J + " spans.");
            }
        }
        N2(pVar, rVar, i16, z7);
        float f6 = 0.0f;
        int i18 = 0;
        for (int i19 = 0; i19 < i16; i19++) {
            View view = this.L[i19];
            if (cVar.f3983l == null) {
                if (z7) {
                    d(view);
                } else {
                    e(view, 0);
                }
            } else if (z7) {
                b(view);
            } else {
                c(view, 0);
            }
            j(view, this.P);
            c3(view, l6, false);
            int e6 = this.f3954u.e(view);
            if (e6 > i18) {
                i18 = e6;
            }
            float f7 = (this.f3954u.f(view) * 1.0f) / ((b) view.getLayoutParams()).f3947f;
            if (f7 > f6) {
                f6 = f7;
            }
        }
        if (z6) {
            b3(f6, i6);
            i18 = 0;
            for (int i20 = 0; i20 < i16; i20++) {
                View view2 = this.L[i20];
                c3(view2, 1073741824, true);
                int e7 = this.f3954u.e(view2);
                if (e7 > i18) {
                    i18 = e7;
                }
            }
        }
        for (int i21 = 0; i21 < i16; i21++) {
            View view3 = this.L[i21];
            if (this.f3954u.e(view3) != i18) {
                b bVar2 = (b) view3.getLayoutParams();
                Rect rect = bVar2.f4092b;
                int i22 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar2).topMargin + ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
                int i23 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar2).leftMargin + ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
                int W2 = W2(bVar2.f3946e, bVar2.f3947f);
                if (this.f3952s == 1) {
                    i14 = RecyclerView.LayoutManager.K(W2, 1073741824, i23, ((ViewGroup.MarginLayoutParams) bVar2).width, false);
                    K = View.MeasureSpec.makeMeasureSpec(i18 - i22, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i18 - i23, 1073741824);
                    K = RecyclerView.LayoutManager.K(W2, 1073741824, i22, ((ViewGroup.MarginLayoutParams) bVar2).height, false);
                    i14 = makeMeasureSpec;
                }
                d3(view3, i14, K, true);
            }
        }
        bVar.f3968a = i18;
        if (this.f3952s == 1) {
            if (cVar.f3977f == -1) {
                i12 = cVar.f3973b;
                i13 = i12 - i18;
            } else {
                i13 = cVar.f3973b;
                i12 = i13 + i18;
            }
            i10 = i13;
            i11 = 0;
            i9 = 0;
        } else {
            if (cVar.f3977f == -1) {
                i8 = cVar.f3973b;
                i7 = i8 - i18;
            } else {
                i7 = cVar.f3973b;
                i8 = i7 + i18;
            }
            i9 = i7;
            i10 = 0;
            i11 = i8;
            i12 = 0;
        }
        for (int i24 = 0; i24 < i16; i24++) {
            View view4 = this.L[i24];
            b bVar3 = (b) view4.getLayoutParams();
            if (this.f3952s == 1) {
                if (q2()) {
                    i11 = e0() + this.K[this.J - bVar3.f3946e];
                    i9 = i11 - this.f3954u.f(view4);
                } else {
                    i9 = this.K[bVar3.f3946e] + e0();
                    i11 = this.f3954u.f(view4) + i9;
                }
            } else {
                i10 = this.K[bVar3.f3946e] + g0();
                i12 = this.f3954u.f(view4) + i10;
            }
            int i25 = i12;
            int i26 = i9;
            int i27 = i11;
            z0(view4, i26, i10, i27, i25);
            i12 = i25;
            i9 = i26;
            i11 = i27;
            if (bVar3.c() || bVar3.b()) {
                bVar.f3970c = true;
            }
            bVar.f3971d = view4.hasFocusable() | bVar.f3971d;
        }
        Arrays.fill(this.L, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int u(RecyclerView.r rVar) {
        if (this.Q) {
            return S2(rVar);
        }
        return super.u(rVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void u2(RecyclerView.p pVar, RecyclerView.r rVar, LinearLayoutManager.a aVar, int i6) {
        super.u2(pVar, rVar, aVar, i6);
        f3();
        if (rVar.b() > 0 && !rVar.e()) {
            U2(pVar, rVar, aVar, i6);
        }
        V2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int v(RecyclerView.r rVar) {
        if (this.Q) {
            return T2(rVar);
        }
        return super.v(rVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int w1(int i6, RecyclerView.p pVar, RecyclerView.r rVar) {
        f3();
        V2();
        return super.w1(i6, pVar, rVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int y1(int i6, RecyclerView.p pVar, RecyclerView.r rVar) {
        f3();
        V2();
        return super.y1(i6, pVar, rVar);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b extends RecyclerView.l {

        /* renamed from: e, reason: collision with root package name */
        int f3946e;

        /* renamed from: f, reason: collision with root package name */
        int f3947f;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3946e = -1;
            this.f3947f = 0;
        }

        public int e() {
            return this.f3946e;
        }

        public int f() {
            return this.f3947f;
        }

        public b(int i6, int i7) {
            super(i6, i7);
            this.f3946e = -1;
            this.f3947f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3946e = -1;
            this.f3947f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3946e = -1;
            this.f3947f = 0;
        }
    }

    public GridLayoutManager(Context context, int i6, int i7, boolean z6) {
        super(context, i7, z6);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new a();
        this.P = new Rect();
        e3(i6);
    }
}
