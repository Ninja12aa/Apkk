package androidx.recyclerview.widget;

import E0.L;
import E0.V;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f15458E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f15459F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int[] f15460G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public View[] f15461H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final SparseIntArray f15462I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final SparseIntArray f15463J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final a f15464K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final Rect f15465L;

    public static final class a extends c {
    }

    public static class b extends RecyclerView.n {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15466e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f15467f;

        public b(int i10, int i11) {
            super(i10, i11);
            this.f15466e = -1;
            this.f15467f = 0;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f15466e = -1;
            this.f15467f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f15466e = -1;
            this.f15467f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f15466e = -1;
            this.f15467f = 0;
        }

        public b(RecyclerView.n nVar) {
            super(nVar);
            this.f15466e = -1;
            this.f15467f = 0;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseIntArray f15468a = new SparseIntArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparseIntArray f15469b = new SparseIntArray();

        public final int a(int i10, int i11) {
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < i10; i14++) {
                i12++;
                if (i12 == i11) {
                    i13++;
                    i12 = 0;
                } else if (i12 > i11) {
                    i13++;
                    i12 = 1;
                }
            }
            return i12 + 1 > i11 ? i13 + 1 : i13;
        }

        public final void b() {
            this.f15468a.clear();
        }
    }

    public GridLayoutManager(Context context, int i10) {
        super(context);
        this.f15458E = false;
        this.f15459F = -1;
        this.f15462I = new SparseIntArray();
        this.f15463J = new SparseIntArray();
        this.f15464K = new a();
        this.f15465L = new Rect();
        k1(i10);
    }

    public GridLayoutManager(Context context, int i10, int i11, boolean z10) {
        super(context, i11, z10);
        this.f15458E = false;
        this.f15459F = -1;
        this.f15462I = new SparseIntArray();
        this.f15463J = new SparseIntArray();
        this.f15464K = new a();
        this.f15465L = new Rect();
        k1(i10);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f15458E = false;
        this.f15459F = -1;
        this.f15462I = new SparseIntArray();
        this.f15463J = new SparseIntArray();
        this.f15464K = new a();
        this.f15465L = new Rect();
        k1(RecyclerView.m.G(context, attributeSet, i10, i11).f15638b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void A0(RecyclerView.x xVar, LinearLayoutManager.c cVar, j.b bVar) {
        int i10;
        int i11 = this.f15459F;
        for (int i12 = 0; i12 < this.f15459F && (i10 = cVar.f15497d) >= 0 && i10 < xVar.b() && i11 > 0; i12++) {
            bVar.a(cVar.f15497d, Math.max(0, cVar.f15500g));
            this.f15464K.getClass();
            i11--;
            cVar.f15497d += cVar.f15498e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int H(RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.f15474p == 0) {
            return this.f15459F;
        }
        if (xVar.b() < 1) {
            return 0;
        }
        return g1(xVar.b() - 1, sVar, xVar) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View M0(RecyclerView.s sVar, RecyclerView.x xVar, boolean z10, boolean z11) {
        int i10;
        int iV;
        int iV2 = v();
        int i11 = 1;
        if (z11) {
            iV = v() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iV2;
            iV = 0;
        }
        int iB = xVar.b();
        F0();
        int iK = this.f15476r.k();
        int iG = this.f15476r.g();
        View view = null;
        View view2 = null;
        while (iV != i10) {
            View viewU = u(iV);
            int iF = RecyclerView.m.F(viewU);
            if (iF >= 0 && iF < iB && h1(iF, sVar, xVar) == 0) {
                if (((RecyclerView.n) viewU.getLayoutParams()).f15641a.i()) {
                    if (view2 == null) {
                        view2 = viewU;
                    }
                } else {
                    if (this.f15476r.e(viewU) < iG && this.f15476r.b(viewU) >= iK) {
                        return viewU;
                    }
                    if (view == null) {
                        view = viewU;
                    }
                }
            }
            iV += i11;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0109  */
    /* JADX WARN: Code duplicated, block: B:82:0x011a  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00df, code lost:
    
        if (r13 == (r2 > r15)) goto L55;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View R(android.view.View r23, int r24, androidx.recyclerview.widget.RecyclerView.s r25, androidx.recyclerview.widget.RecyclerView.x r26) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.R(android.view.View, int, androidx.recyclerview.widget.RecyclerView$s, androidx.recyclerview.widget.RecyclerView$x):android.view.View");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v37 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void S0(RecyclerView.s sVar, RecyclerView.x xVar, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i10;
        int i11;
        int i12;
        int iD;
        int iC;
        int iE;
        int iD2;
        int iW;
        int iW2;
        ?? r10;
        int i13;
        View viewB;
        int iJ = this.f15476r.j();
        boolean z10 = iJ != 1073741824;
        int i14 = v() > 0 ? this.f15460G[this.f15459F] : 0;
        if (z10) {
            l1();
        }
        boolean z11 = cVar.f15498e == 1;
        int iH1 = this.f15459F;
        if (!z11) {
            iH1 = h1(cVar.f15497d, sVar, xVar) + i1(cVar.f15497d, sVar, xVar);
        }
        int i15 = 0;
        while (i15 < this.f15459F && (i13 = cVar.f15497d) >= 0 && i13 < xVar.b() && iH1 > 0) {
            int i16 = cVar.f15497d;
            int iI1 = i1(i16, sVar, xVar);
            if (iI1 > this.f15459F) {
                throw new IllegalArgumentException(p183l7.h.g(E.z.l("Item at position ", i16, " requires ", " spans but GridLayoutManager has only ", iI1), this.f15459F, " spans."));
            }
            iH1 -= iI1;
            if (iH1 < 0 || (viewB = cVar.b(sVar)) == null) {
                break;
            }
            this.f15461H[i15] = viewB;
            i15++;
        }
        if (i15 == 0) {
            bVar.f15491b = true;
            return;
        }
        if (z11) {
            i12 = 1;
            i11 = i15;
            i10 = 0;
        } else {
            i10 = i15 - 1;
            i11 = -1;
            i12 = -1;
        }
        int i17 = 0;
        while (i10 != i11) {
            View view = this.f15461H[i10];
            b bVar2 = (b) view.getLayoutParams();
            int iI2 = i1(RecyclerView.m.F(view), sVar, xVar);
            bVar2.f15467f = iI2;
            bVar2.f15466e = i17;
            i17 += iI2;
            i10 += i12;
        }
        float f10 = 0.0f;
        int i18 = 0;
        for (int i19 = 0; i19 < i15; i19++) {
            View view2 = this.f15461H[i19];
            if (cVar.f15504k != null) {
                r10 = 0;
                r10 = 0;
                if (z11) {
                    b(view2, -1, true);
                } else {
                    b(view2, 0, true);
                }
            } else if (z11) {
                r10 = 0;
                b(view2, -1, false);
            } else {
                r10 = 0;
                b(view2, 0, false);
            }
            RecyclerView recyclerView = this.f15621b;
            Rect rect = this.f15465L;
            if (recyclerView == null) {
                rect.set(r10, r10, r10, r10);
            } else {
                rect.set(recyclerView.J(view2));
            }
            j1(view2, iJ, r10);
            int iC2 = this.f15476r.c(view2);
            if (iC2 > i18) {
                i18 = iC2;
            }
            float fD = (this.f15476r.d(view2) * 1.0f) / ((b) view2.getLayoutParams()).f15467f;
            if (fD > f10) {
                f10 = fD;
            }
        }
        if (z10) {
            d1(Math.max(Math.round(f10 * this.f15459F), i14));
            i18 = 0;
            for (int i20 = 0; i20 < i15; i20++) {
                View view3 = this.f15461H[i20];
                j1(view3, 1073741824, true);
                int iC3 = this.f15476r.c(view3);
                if (iC3 > i18) {
                    i18 = iC3;
                }
            }
        }
        for (int i21 = 0; i21 < i15; i21++) {
            View view4 = this.f15461H[i21];
            if (this.f15476r.c(view4) != i18) {
                b bVar3 = (b) view4.getLayoutParams();
                Rect rect2 = bVar3.f15642b;
                int i22 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) bVar3).topMargin + ((ViewGroup.MarginLayoutParams) bVar3).bottomMargin;
                int i23 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) bVar3).leftMargin + ((ViewGroup.MarginLayoutParams) bVar3).rightMargin;
                int iF1 = f1(bVar3.f15466e, bVar3.f15467f);
                if (this.f15474p == 1) {
                    iW2 = RecyclerView.m.w(iF1, 1073741824, i23, ((ViewGroup.MarginLayoutParams) bVar3).width, false);
                    iW = View.MeasureSpec.makeMeasureSpec(i18 - i22, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i18 - i23, 1073741824);
                    iW = RecyclerView.m.w(iF1, 1073741824, i22, ((ViewGroup.MarginLayoutParams) bVar3).height, false);
                    iW2 = iMakeMeasureSpec;
                }
                if (v0(view4, iW2, iW, (RecyclerView.n) view4.getLayoutParams())) {
                    view4.measure(iW2, iW);
                }
            }
        }
        bVar.f15490a = i18;
        if (this.f15474p != 1) {
            if (cVar.f15499f == -1) {
                int i24 = cVar.f15495b;
                iC = i24 - i18;
                iD = i24;
            } else {
                int i25 = cVar.f15495b;
                iD = i25 + i18;
                iC = i25;
            }
            iE = 0;
            iD2 = 0;
        } else if (cVar.f15499f == -1) {
            iD2 = cVar.f15495b;
            iE = iD2 - i18;
            iC = 0;
            iD = 0;
        } else {
            int i26 = cVar.f15495b;
            iE = i26;
            iD = 0;
            iD2 = i26 + i18;
            iC = 0;
        }
        for (int i27 = 0; i27 < i15; i27++) {
            View view5 = this.f15461H[i27];
            b bVar4 = (b) view5.getLayoutParams();
            if (this.f15474p != 1) {
                iE = E() + this.f15460G[bVar4.f15466e];
                iD2 = this.f15476r.d(view5) + iE;
            } else if (R0()) {
                int iC4 = C() + this.f15460G[this.f15459F - bVar4.f15466e];
                iD = iC4;
                iC = iC4 - this.f15476r.d(view5);
            } else {
                iC = C() + this.f15460G[bVar4.f15466e];
                iD = this.f15476r.d(view5) + iC;
            }
            RecyclerView.m.L(view5, iC, iE, iD, iD2);
            if (bVar4.f15641a.i() || bVar4.f15641a.l()) {
                bVar.f15492c = true;
            }
            bVar.f15493d = view5.hasFocusable() | bVar.f15493d;
        }
        Arrays.fill(this.f15461H, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void T0(RecyclerView.s sVar, RecyclerView.x xVar, LinearLayoutManager.a aVar, int i10) {
        l1();
        if (xVar.b() > 0 && !xVar.f15683g) {
            boolean z10 = i10 == 1;
            int iH1 = h1(aVar.f15486b, sVar, xVar);
            if (z10) {
                while (iH1 > 0) {
                    int i11 = aVar.f15486b;
                    if (i11 <= 0) {
                        break;
                    }
                    int i12 = i11 - 1;
                    aVar.f15486b = i12;
                    iH1 = h1(i12, sVar, xVar);
                }
            } else {
                int iB = xVar.b() - 1;
                int i13 = aVar.f15486b;
                while (i13 < iB) {
                    int i14 = i13 + 1;
                    int iH2 = h1(i14, sVar, xVar);
                    if (iH2 <= iH1) {
                        break;
                    }
                    i13 = i14;
                    iH1 = iH2;
                }
                aVar.f15486b = i13;
            }
        }
        e1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void U(RecyclerView.s sVar, RecyclerView.x xVar, View view, F0.h hVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            T(view, hVar);
            return;
        }
        b bVar = (b) layoutParams;
        int iG1 = g1(bVar.f15641a.b(), sVar, xVar);
        if (this.f15474p == 0) {
            hVar.l(new F0.h.f(AccessibilityNodeInfo.CollectionItemInfo.obtain(bVar.f15466e, bVar.f15467f, iG1, 1, false, false)));
        } else {
            hVar.l(new F0.h.f(AccessibilityNodeInfo.CollectionItemInfo.obtain(iG1, 1, bVar.f15466e, bVar.f15467f, false, false)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void V(int i10, int i11) {
        a aVar = this.f15464K;
        aVar.b();
        aVar.f15469b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void W() {
        a aVar = this.f15464K;
        aVar.b();
        aVar.f15469b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void X(int i10, int i11) {
        a aVar = this.f15464K;
        aVar.b();
        aVar.f15469b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void Y(int i10, int i11) {
        a aVar = this.f15464K;
        aVar.b();
        aVar.f15469b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void Z(int i10, int i11) {
        a aVar = this.f15464K;
        aVar.b();
        aVar.f15469b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Z0(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.Z0(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final void a0(RecyclerView.s sVar, RecyclerView.x xVar) {
        boolean z10 = xVar.f15683g;
        SparseIntArray sparseIntArray = this.f15463J;
        SparseIntArray sparseIntArray2 = this.f15462I;
        if (z10) {
            int iV = v();
            for (int i10 = 0; i10 < iV; i10++) {
                b bVar = (b) u(i10).getLayoutParams();
                int iB = bVar.f15641a.b();
                sparseIntArray2.put(iB, bVar.f15467f);
                sparseIntArray.put(iB, bVar.f15466e);
            }
        }
        super.a0(sVar, xVar);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final void b0(RecyclerView.x xVar) {
        super.b0(xVar);
        this.f15458E = false;
    }

    public final void d1(int i10) {
        int i11;
        int[] iArr = this.f15460G;
        int i12 = this.f15459F;
        if (iArr == null || iArr.length != i12 + 1 || iArr[iArr.length - 1] != i10) {
            iArr = new int[i12 + 1];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i10 / i12;
        int i15 = i10 % i12;
        int i16 = 0;
        for (int i17 = 1; i17 <= i12; i17++) {
            i13 += i15;
            if (i13 <= 0 || i12 - i13 >= i15) {
                i11 = i14;
            } else {
                i11 = i14 + 1;
                i13 -= i12;
            }
            i16 += i11;
            iArr[i17] = i16;
        }
        this.f15460G = iArr;
    }

    public final void e1() {
        View[] viewArr = this.f15461H;
        if (viewArr == null || viewArr.length != this.f15459F) {
            this.f15461H = new View[this.f15459F];
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean f(RecyclerView.n nVar) {
        return nVar instanceof b;
    }

    public final int f1(int i10, int i11) {
        if (this.f15474p != 1 || !R0()) {
            int[] iArr = this.f15460G;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.f15460G;
        int i12 = this.f15459F;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    public final int g1(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        boolean z10 = xVar.f15683g;
        a aVar = this.f15464K;
        if (!z10) {
            return aVar.a(i10, this.f15459F);
        }
        int iB = sVar.b(i10);
        if (iB != -1) {
            return aVar.a(iB, this.f15459F);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i10);
        return 0;
    }

    public final int h1(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        boolean z10 = xVar.f15683g;
        a aVar = this.f15464K;
        if (!z10) {
            int i11 = this.f15459F;
            aVar.getClass();
            return i10 % i11;
        }
        int i12 = this.f15463J.get(i10, -1);
        if (i12 != -1) {
            return i12;
        }
        int iB = sVar.b(i10);
        if (iB != -1) {
            int i13 = this.f15459F;
            aVar.getClass();
            return iB % i13;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 0;
    }

    public final int i1(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        boolean z10 = xVar.f15683g;
        a aVar = this.f15464K;
        if (!z10) {
            aVar.getClass();
            return 1;
        }
        int i11 = this.f15462I.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        if (sVar.b(i10) != -1) {
            aVar.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 1;
    }

    public final void j1(View view, int i10, boolean z10) {
        int iW;
        int iW2;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f15642b;
        int i11 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i12 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int iF1 = f1(bVar.f15466e, bVar.f15467f);
        if (this.f15474p == 1) {
            iW2 = RecyclerView.m.w(iF1, i10, i12, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            iW = RecyclerView.m.w(this.f15476r.l(), this.f15632m, i11, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int iW3 = RecyclerView.m.w(iF1, i10, i11, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int iW4 = RecyclerView.m.w(this.f15476r.l(), this.f15631l, i12, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            iW = iW3;
            iW2 = iW4;
        }
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        if (z10 ? v0(view, iW2, iW, nVar) : t0(view, iW2, iW, nVar)) {
            view.measure(iW2, iW);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final int k(RecyclerView.x xVar) {
        return C0(xVar);
    }

    public final void k1(int i10) {
        if (i10 == this.f15459F) {
            return;
        }
        this.f15458E = true;
        if (i10 < 1) {
            throw new IllegalArgumentException(Dc.a.k(i10, "Span count should be at least 1. Provided "));
        }
        this.f15459F = i10;
        this.f15464K.b();
        k0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final int l(RecyclerView.x xVar) {
        return D0(xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final int l0(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        l1();
        e1();
        return super.l0(i10, sVar, xVar);
    }

    public final void l1() {
        int iB;
        int iE;
        if (this.f15474p == 1) {
            iB = this.f15633n - D();
            iE = C();
        } else {
            iB = this.f15634o - B();
            iE = E();
        }
        d1(iB - iE);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final int n(RecyclerView.x xVar) {
        return C0(xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final int n0(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        l1();
        e1();
        return super.n0(i10, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final int o(RecyclerView.x xVar) {
        return D0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void q0(Rect rect, int i10, int i11) {
        int iG;
        int iG2;
        if (this.f15460G == null) {
            super.q0(rect, i10, i11);
        }
        int iD = D() + C();
        int iB = B() + E();
        if (this.f15474p == 1) {
            int iHeight = rect.height() + iB;
            RecyclerView recyclerView = this.f15621b;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            iG2 = RecyclerView.m.g(i11, iHeight, recyclerView.getMinimumHeight());
            int[] iArr = this.f15460G;
            iG = RecyclerView.m.g(i10, iArr[iArr.length - 1] + iD, this.f15621b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iD;
            RecyclerView recyclerView2 = this.f15621b;
            WeakHashMap<View, V> weakHashMap2 = L.f1469a;
            iG = RecyclerView.m.g(i10, iWidth, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.f15460G;
            iG2 = RecyclerView.m.g(i11, iArr2[iArr2.length - 1] + iB, this.f15621b.getMinimumHeight());
        }
        this.f15621b.setMeasuredDimension(iG, iG2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final RecyclerView.n r() {
        return this.f15474p == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final RecyclerView.n s(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final RecyclerView.n t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int x(RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.f15474p == 1) {
            return this.f15459F;
        }
        if (xVar.b() < 1) {
            return 0;
        }
        return g1(xVar.b() - 1, sVar, xVar) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final boolean y0() {
        return this.f15484z == null && !this.f15458E;
    }
}
