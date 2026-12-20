package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.accessibility.g0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.primitives.Ints;
import java.util.Arrays;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: a, reason: collision with root package name */
    boolean f4090a;

    /* renamed from: b, reason: collision with root package name */
    int f4091b;

    /* renamed from: c, reason: collision with root package name */
    int[] f4092c;

    /* renamed from: d, reason: collision with root package name */
    View[] f4093d;

    /* renamed from: e, reason: collision with root package name */
    final SparseIntArray f4094e;

    /* renamed from: f, reason: collision with root package name */
    final SparseIntArray f4095f;

    /* renamed from: g, reason: collision with root package name */
    c f4096g;

    /* renamed from: h, reason: collision with root package name */
    final Rect f4097h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f4098i;

    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int e(int i10, int i11) {
            return i10 % i11;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i10) {
            return 1;
        }
    }

    public static class b extends RecyclerView.p {

        /* renamed from: e, reason: collision with root package name */
        int f4099e;

        /* renamed from: f, reason: collision with root package name */
        int f4100f;

        public b(int i10, int i11) {
            super(i10, i11);
            this.f4099e = -1;
            this.f4100f = 0;
        }

        public int e() {
            return this.f4099e;
        }

        public int f() {
            return this.f4100f;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4099e = -1;
            this.f4100f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4099e = -1;
            this.f4100f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f4099e = -1;
            this.f4100f = 0;
        }
    }

    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final SparseIntArray f4101a = new SparseIntArray();

        /* renamed from: b, reason: collision with root package name */
        final SparseIntArray f4102b = new SparseIntArray();

        /* renamed from: c, reason: collision with root package name */
        private boolean f4103c = false;

        /* renamed from: d, reason: collision with root package name */
        private boolean f4104d = false;

        static int a(SparseIntArray sparseIntArray, int i10) {
            int size = sparseIntArray.size() - 1;
            int i11 = 0;
            while (i11 <= size) {
                int i12 = (i11 + size) >>> 1;
                if (sparseIntArray.keyAt(i12) < i10) {
                    i11 = i12 + 1;
                } else {
                    size = i12 - 1;
                }
            }
            int i13 = i11 - 1;
            if (i13 < 0 || i13 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i13);
        }

        int b(int i10, int i11) {
            if (!this.f4104d) {
                return d(i10, i11);
            }
            int i12 = this.f4102b.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int d10 = d(i10, i11);
            this.f4102b.put(i10, d10);
            return d10;
        }

        int c(int i10, int i11) {
            if (!this.f4103c) {
                return e(i10, i11);
            }
            int i12 = this.f4101a.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int e10 = e(i10, i11);
            this.f4101a.put(i10, e10);
            return e10;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int d(int i10, int i11) {
            int i12;
            int i13;
            int a10;
            if (this.f4104d && (a10 = a(this.f4102b, i10)) != -1) {
                int i14 = this.f4102b.get(a10);
                i12 = a10 + 1;
                i13 = c(a10, i11) + f(a10);
                i14 = i13 == i11 ? i14 + 1 : 0;
                int f10 = f(i10);
                while (i12 < i10) {
                    int f11 = f(i12);
                    i13 += f11;
                    if (i13 == i11) {
                        i14++;
                        i13 = 0;
                    } else if (i13 > i11) {
                        i14++;
                        i13 = f11;
                    }
                    i12++;
                }
                return i13 + f10 <= i11 ? i14 + 1 : i14;
            }
            i12 = 0;
            i13 = 0;
            int f102 = f(i10);
            while (i12 < i10) {
            }
            if (i13 + f102 <= i11) {
            }
        }

        public abstract int e(int i10, int i11);

        public abstract int f(int i10);

        public void g() {
            this.f4102b.clear();
        }

        public void h() {
            this.f4101a.clear();
        }
    }

    public GridLayoutManager(Context context, int i10, int i11, boolean z10) {
        super(context, i11, z10);
        this.f4090a = false;
        this.f4091b = -1;
        this.f4094e = new SparseIntArray();
        this.f4095f = new SparseIntArray();
        this.f4096g = new a();
        this.f4097h = new Rect();
        b0(i10);
    }

    private void K(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        if (z10) {
            i12 = i10;
            i11 = 0;
            i13 = 1;
        } else {
            i11 = i10 - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View view = this.f4093d[i11];
            b bVar = (b) view.getLayoutParams();
            int X = X(vVar, a0Var, getPosition(view));
            bVar.f4100f = X;
            bVar.f4099e = i14;
            i14 += X;
            i11 += i13;
        }
    }

    private void L() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            b bVar = (b) getChildAt(i10).getLayoutParams();
            int a10 = bVar.a();
            this.f4094e.put(a10, bVar.f());
            this.f4095f.put(a10, bVar.e());
        }
    }

    private void M(int i10) {
        this.f4092c = N(this.f4092c, this.f4091b, i10);
    }

    static int[] N(int[] iArr, int i10, int i11) {
        int i12;
        if (iArr == null || iArr.length != i10 + 1 || iArr[iArr.length - 1] != i11) {
            iArr = new int[i10 + 1];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i11 / i10;
        int i15 = i11 % i10;
        int i16 = 0;
        for (int i17 = 1; i17 <= i10; i17++) {
            i13 += i15;
            if (i13 <= 0 || i10 - i13 >= i15) {
                i12 = i14;
            } else {
                i12 = i14 + 1;
                i13 -= i10;
            }
            i16 += i12;
            iArr[i17] = i16;
        }
        return iArr;
    }

    private void O() {
        this.f4094e.clear();
        this.f4095f.clear();
    }

    private int P(RecyclerView.a0 a0Var) {
        if (getChildCount() != 0 && a0Var.b() != 0) {
            ensureLayoutState();
            boolean isSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
            View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled, true);
            View findFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled, true);
            if (findFirstVisibleChildClosestToStart != null && findFirstVisibleChildClosestToEnd != null) {
                int b10 = this.f4096g.b(getPosition(findFirstVisibleChildClosestToStart), this.f4091b);
                int b11 = this.f4096g.b(getPosition(findFirstVisibleChildClosestToEnd), this.f4091b);
                int max = this.mShouldReverseLayout ? Math.max(0, ((this.f4096g.b(a0Var.b() - 1, this.f4091b) + 1) - Math.max(b10, b11)) - 1) : Math.max(0, Math.min(b10, b11));
                if (isSmoothScrollbarEnabled) {
                    return Math.round((max * (Math.abs(this.mOrientationHelper.d(findFirstVisibleChildClosestToEnd) - this.mOrientationHelper.g(findFirstVisibleChildClosestToStart)) / ((this.f4096g.b(getPosition(findFirstVisibleChildClosestToEnd), this.f4091b) - this.f4096g.b(getPosition(findFirstVisibleChildClosestToStart), this.f4091b)) + 1))) + (this.mOrientationHelper.m() - this.mOrientationHelper.g(findFirstVisibleChildClosestToStart)));
                }
                return max;
            }
        }
        return 0;
    }

    private int Q(RecyclerView.a0 a0Var) {
        if (getChildCount() != 0 && a0Var.b() != 0) {
            ensureLayoutState();
            View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
            View findFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
            if (findFirstVisibleChildClosestToStart != null && findFirstVisibleChildClosestToEnd != null) {
                if (!isSmoothScrollbarEnabled()) {
                    return this.f4096g.b(a0Var.b() - 1, this.f4091b) + 1;
                }
                int d10 = this.mOrientationHelper.d(findFirstVisibleChildClosestToEnd) - this.mOrientationHelper.g(findFirstVisibleChildClosestToStart);
                int b10 = this.f4096g.b(getPosition(findFirstVisibleChildClosestToStart), this.f4091b);
                return (int) ((d10 / ((this.f4096g.b(getPosition(findFirstVisibleChildClosestToEnd), this.f4091b) - b10) + 1)) * (this.f4096g.b(a0Var.b() - 1, this.f4091b) + 1));
            }
        }
        return 0;
    }

    private void R(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.a aVar, int i10) {
        boolean z10 = i10 == 1;
        int W = W(vVar, a0Var, aVar.f4106b);
        if (z10) {
            while (W > 0) {
                int i11 = aVar.f4106b;
                if (i11 <= 0) {
                    return;
                }
                int i12 = i11 - 1;
                aVar.f4106b = i12;
                W = W(vVar, a0Var, i12);
            }
            return;
        }
        int b10 = a0Var.b() - 1;
        int i13 = aVar.f4106b;
        while (i13 < b10) {
            int i14 = i13 + 1;
            int W2 = W(vVar, a0Var, i14);
            if (W2 <= W) {
                break;
            }
            i13 = i14;
            W = W2;
        }
        aVar.f4106b = i13;
    }

    private void S() {
        View[] viewArr = this.f4093d;
        if (viewArr == null || viewArr.length != this.f4091b) {
            this.f4093d = new View[this.f4091b];
        }
    }

    private int V(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10) {
        if (!a0Var.e()) {
            return this.f4096g.b(i10, this.f4091b);
        }
        int f10 = vVar.f(i10);
        if (f10 != -1) {
            return this.f4096g.b(f10, this.f4091b);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i10);
        return 0;
    }

    private int W(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10) {
        if (!a0Var.e()) {
            return this.f4096g.c(i10, this.f4091b);
        }
        int i11 = this.f4095f.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int f10 = vVar.f(i10);
        if (f10 != -1) {
            return this.f4096g.c(f10, this.f4091b);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 0;
    }

    private int X(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10) {
        if (!a0Var.e()) {
            return this.f4096g.f(i10);
        }
        int i11 = this.f4094e.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int f10 = vVar.f(i10);
        if (f10 != -1) {
            return this.f4096g.f(f10);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 1;
    }

    private void Y(float f10, int i10) {
        M(Math.max(Math.round(f10 * this.f4091b), i10));
    }

    private void Z(View view, int i10, boolean z10) {
        int i11;
        int i12;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f4171b;
        int i13 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i14 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int T = T(bVar.f4099e, bVar.f4100f);
        if (this.mOrientation == 1) {
            i12 = RecyclerView.o.getChildMeasureSpec(T, i10, i14, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            i11 = RecyclerView.o.getChildMeasureSpec(this.mOrientationHelper.n(), getHeightMode(), i13, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int childMeasureSpec = RecyclerView.o.getChildMeasureSpec(T, i10, i13, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int childMeasureSpec2 = RecyclerView.o.getChildMeasureSpec(this.mOrientationHelper.n(), getWidthMode(), i14, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            i11 = childMeasureSpec;
            i12 = childMeasureSpec2;
        }
        a0(view, i12, i11, z10);
    }

    private void a0(View view, int i10, int i11, boolean z10) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        if (z10 ? shouldReMeasureChild(view, i10, i11, pVar) : shouldMeasureChild(view, i10, i11, pVar)) {
            view.measure(i10, i11);
        }
    }

    private void c0() {
        int height;
        int paddingTop;
        if (getOrientation() == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        M(height - paddingTop);
    }

    int T(int i10, int i11) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.f4092c;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.f4092c;
        int i12 = this.f4091b;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    public int U() {
        return this.f4091b;
    }

    public void b0(int i10) {
        if (i10 == this.f4091b) {
            return;
        }
        this.f4090a = true;
        if (i10 >= 1) {
            this.f4091b = i10;
            this.f4096g.h();
            requestLayout();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean checkLayoutParams(RecyclerView.p pVar) {
        return pVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void collectPrefetchPositionsForLayoutState(RecyclerView.a0 a0Var, LinearLayoutManager.c cVar, RecyclerView.o.c cVar2) {
        int i10 = this.f4091b;
        for (int i11 = 0; i11 < this.f4091b && cVar.c(a0Var) && i10 > 0; i11++) {
            int i12 = cVar.f4117d;
            cVar2.a(i12, Math.max(0, cVar.f4120g));
            i10 -= this.f4096g.f(i12);
            cVar.f4117d += cVar.f4118e;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollOffset(RecyclerView.a0 a0Var) {
        return this.f4098i ? P(a0Var) : super.computeHorizontalScrollOffset(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollRange(RecyclerView.a0 a0Var) {
        return this.f4098i ? Q(a0Var) : super.computeHorizontalScrollRange(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollOffset(RecyclerView.a0 a0Var) {
        return this.f4098i ? P(a0Var) : super.computeVerticalScrollOffset(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollRange(RecyclerView.a0 a0Var) {
        return this.f4098i ? Q(a0Var) : super.computeVerticalScrollRange(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View findReferenceChild(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10, int i11, int i12) {
        ensureLayoutState();
        int m10 = this.mOrientationHelper.m();
        int i13 = this.mOrientationHelper.i();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i10 != i11) {
            View childAt = getChildAt(i10);
            int position = getPosition(childAt);
            if (position >= 0 && position < i12 && W(vVar, a0Var, position) == 0) {
                if (((RecyclerView.p) childAt.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.mOrientationHelper.g(childAt) < i13 && this.mOrientationHelper.d(childAt) >= m10) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i10 += i14;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int getColumnCountForAccessibility(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.mOrientation == 1) {
            return this.f4091b;
        }
        if (a0Var.b() < 1) {
            return 0;
        }
        return V(vVar, a0Var, a0Var.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int getRowCountForAccessibility(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.mOrientation == 0) {
            return this.f4091b;
        }
        if (a0Var.b() < 1) {
            return 0;
        }
        return V(vVar, a0Var, a0Var.b() - 1) + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009f, code lost:
    
        r21.f4111b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a1, code lost:
    
        return;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void layoutChunk(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int f10;
        int i18;
        int i19;
        int childMeasureSpec;
        int i20;
        View d10;
        int l10 = this.mOrientationHelper.l();
        boolean z10 = l10 != 1073741824;
        int i21 = getChildCount() > 0 ? this.f4092c[this.f4091b] : 0;
        if (z10) {
            c0();
        }
        boolean z11 = cVar.f4118e == 1;
        int i22 = this.f4091b;
        if (!z11) {
            i22 = W(vVar, a0Var, cVar.f4117d) + X(vVar, a0Var, cVar.f4117d);
        }
        int i23 = 0;
        while (i23 < this.f4091b && cVar.c(a0Var) && i22 > 0) {
            int i24 = cVar.f4117d;
            int X = X(vVar, a0Var, i24);
            if (X > this.f4091b) {
                throw new IllegalArgumentException("Item at position " + i24 + " requires " + X + " spans but GridLayoutManager has only " + this.f4091b + " spans.");
            }
            i22 -= X;
            if (i22 < 0 || (d10 = cVar.d(vVar)) == null) {
                break;
            }
            this.f4093d[i23] = d10;
            i23++;
        }
        K(vVar, a0Var, i23, z11);
        float f11 = 0.0f;
        int i25 = 0;
        for (int i26 = 0; i26 < i23; i26++) {
            View view = this.f4093d[i26];
            if (cVar.f4125l == null) {
                if (z11) {
                    addView(view);
                } else {
                    addView(view, 0);
                }
            } else if (z11) {
                addDisappearingView(view);
            } else {
                addDisappearingView(view, 0);
            }
            calculateItemDecorationsForChild(view, this.f4097h);
            Z(view, l10, false);
            int e10 = this.mOrientationHelper.e(view);
            if (e10 > i25) {
                i25 = e10;
            }
            float f12 = (this.mOrientationHelper.f(view) * 1.0f) / ((b) view.getLayoutParams()).f4100f;
            if (f12 > f11) {
                f11 = f12;
            }
        }
        if (z10) {
            Y(f11, i21);
            i25 = 0;
            for (int i27 = 0; i27 < i23; i27++) {
                View view2 = this.f4093d[i27];
                Z(view2, Ints.MAX_POWER_OF_TWO, true);
                int e11 = this.mOrientationHelper.e(view2);
                if (e11 > i25) {
                    i25 = e11;
                }
            }
        }
        for (int i28 = 0; i28 < i23; i28++) {
            View view3 = this.f4093d[i28];
            if (this.mOrientationHelper.e(view3) != i25) {
                b bVar2 = (b) view3.getLayoutParams();
                Rect rect = bVar2.f4171b;
                int i29 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar2).topMargin + ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
                int i30 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar2).leftMargin + ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
                int T = T(bVar2.f4099e, bVar2.f4100f);
                if (this.mOrientation == 1) {
                    i20 = RecyclerView.o.getChildMeasureSpec(T, Ints.MAX_POWER_OF_TWO, i30, ((ViewGroup.MarginLayoutParams) bVar2).width, false);
                    childMeasureSpec = View.MeasureSpec.makeMeasureSpec(i25 - i29, Ints.MAX_POWER_OF_TWO);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i25 - i30, Ints.MAX_POWER_OF_TWO);
                    childMeasureSpec = RecyclerView.o.getChildMeasureSpec(T, Ints.MAX_POWER_OF_TWO, i29, ((ViewGroup.MarginLayoutParams) bVar2).height, false);
                    i20 = makeMeasureSpec;
                }
                a0(view3, i20, childMeasureSpec, true);
            }
        }
        bVar.f4110a = i25;
        if (this.mOrientation == 1) {
            if (cVar.f4119f == -1) {
                i15 = cVar.f4115b;
                i19 = i15 - i25;
            } else {
                i19 = cVar.f4115b;
                i15 = i19 + i25;
            }
            i13 = i19;
            i14 = 0;
            i12 = 0;
        } else {
            if (cVar.f4119f == -1) {
                i11 = cVar.f4115b;
                i10 = i11 - i25;
            } else {
                i10 = cVar.f4115b;
                i11 = i10 + i25;
            }
            i12 = i10;
            i13 = 0;
            i14 = i11;
            i15 = 0;
        }
        int i31 = 0;
        while (i31 < i23) {
            View view4 = this.f4093d[i31];
            b bVar3 = (b) view4.getLayoutParams();
            if (this.mOrientation != 1) {
                int paddingTop = getPaddingTop() + this.f4092c[bVar3.f4099e];
                i16 = paddingTop;
                i17 = i14;
                f10 = this.mOrientationHelper.f(view4) + paddingTop;
            } else if (isLayoutRTL()) {
                int paddingLeft = getPaddingLeft() + this.f4092c[this.f4091b - bVar3.f4099e];
                i12 = paddingLeft - this.mOrientationHelper.f(view4);
                f10 = i15;
                i17 = paddingLeft;
                i16 = i13;
            } else {
                int paddingLeft2 = getPaddingLeft() + this.f4092c[bVar3.f4099e];
                f10 = i15;
                i18 = paddingLeft2;
                i16 = i13;
                i17 = this.mOrientationHelper.f(view4) + paddingLeft2;
                layoutDecoratedWithMargins(view4, i18, i16, i17, f10);
                if (!bVar3.c() || bVar3.b()) {
                    bVar.f4112c = true;
                }
                bVar.f4113d |= view4.hasFocusable();
                i31++;
                i15 = f10;
                i14 = i17;
                i13 = i16;
                i12 = i18;
            }
            i18 = i12;
            layoutDecoratedWithMargins(view4, i18, i16, i17, f10);
            if (!bVar3.c()) {
            }
            bVar.f4112c = true;
            bVar.f4113d |= view4.hasFocusable();
            i31++;
            i15 = f10;
            i14 = i17;
            i13 = i16;
            i12 = i18;
        }
        Arrays.fill(this.f4093d, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void onAnchorReady(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.a aVar, int i10) {
        super.onAnchorReady(vVar, a0Var, aVar, i10);
        c0();
        if (a0Var.b() > 0 && !a0Var.e()) {
            R(vVar, a0Var, aVar, i10);
        }
        S();
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d1, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00f1, code lost:
    
        if (r13 == (r2 > r7)) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010f  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onFocusSearchFailed(View view, int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int childCount;
        int i11;
        int i12;
        View view2;
        View view3;
        int i13;
        int i14;
        int i15;
        int i16;
        RecyclerView.v vVar2 = vVar;
        RecyclerView.a0 a0Var2 = a0Var;
        View findContainingItemView = findContainingItemView(view);
        View view4 = null;
        if (findContainingItemView == null) {
            return null;
        }
        b bVar = (b) findContainingItemView.getLayoutParams();
        int i17 = bVar.f4099e;
        int i18 = bVar.f4100f + i17;
        if (super.onFocusSearchFailed(view, i10, vVar, a0Var) == null) {
            return null;
        }
        if ((convertFocusDirectionToLayoutDirection(i10) == 1) != this.mShouldReverseLayout) {
            i11 = getChildCount() - 1;
            childCount = -1;
            i12 = -1;
        } else {
            childCount = getChildCount();
            i11 = 0;
            i12 = 1;
        }
        boolean z10 = this.mOrientation == 1 && isLayoutRTL();
        int V = V(vVar2, a0Var2, i11);
        int i19 = i11;
        int i20 = 0;
        int i21 = -1;
        int i22 = -1;
        int i23 = 0;
        View view5 = null;
        while (i19 != childCount) {
            int V2 = V(vVar2, a0Var2, i19);
            View childAt = getChildAt(i19);
            if (childAt == findContainingItemView) {
                break;
            }
            if (!childAt.hasFocusable() || V2 == V) {
                b bVar2 = (b) childAt.getLayoutParams();
                int i24 = bVar2.f4099e;
                view2 = findContainingItemView;
                int i25 = bVar2.f4100f + i24;
                if (childAt.hasFocusable() && i24 == i17 && i25 == i18) {
                    return childAt;
                }
                if (!(childAt.hasFocusable() && view4 == null) && (childAt.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int min = Math.min(i25, i18) - Math.max(i24, i17);
                    if (childAt.hasFocusable()) {
                        if (min <= i20) {
                            if (min == i20) {
                            }
                        }
                    } else if (view4 == null) {
                        i13 = i20;
                        i14 = childCount;
                        if (isViewPartiallyVisible(childAt, false, true)) {
                            i15 = i23;
                            if (min > i15) {
                                i16 = i22;
                            } else {
                                if (min == i15) {
                                    i16 = i22;
                                } else {
                                    i16 = i22;
                                }
                                i22 = i16;
                                i23 = i15;
                                i20 = i13;
                                view5 = view3;
                                i19 += i12;
                                vVar2 = vVar;
                                a0Var2 = a0Var;
                                findContainingItemView = view2;
                                childCount = i14;
                            }
                            if (childAt.hasFocusable()) {
                                int i26 = bVar2.f4099e;
                                i23 = Math.min(i25, i18) - Math.max(i24, i17);
                                i22 = i26;
                                i20 = i13;
                                view5 = childAt;
                            } else {
                                i21 = bVar2.f4099e;
                                i22 = i16;
                                i23 = i15;
                                view5 = view3;
                                view4 = childAt;
                                i20 = Math.min(i25, i18) - Math.max(i24, i17);
                            }
                            i19 += i12;
                            vVar2 = vVar;
                            a0Var2 = a0Var;
                            findContainingItemView = view2;
                            childCount = i14;
                        }
                        i16 = i22;
                        i15 = i23;
                        i22 = i16;
                        i23 = i15;
                        i20 = i13;
                        view5 = view3;
                        i19 += i12;
                        vVar2 = vVar;
                        a0Var2 = a0Var;
                        findContainingItemView = view2;
                        childCount = i14;
                    }
                } else {
                    view3 = view5;
                }
                i13 = i20;
                i14 = childCount;
                i16 = i22;
                i15 = i23;
                if (childAt.hasFocusable()) {
                }
                i19 += i12;
                vVar2 = vVar;
                a0Var2 = a0Var;
                findContainingItemView = view2;
                childCount = i14;
            } else {
                if (view4 != null) {
                    break;
                }
                view2 = findContainingItemView;
                view3 = view5;
            }
            i13 = i20;
            i14 = childCount;
            i16 = i22;
            i15 = i23;
            i22 = i16;
            i23 = i15;
            i20 = i13;
            view5 = view3;
            i19 += i12;
            vVar2 = vVar;
            a0Var2 = a0Var;
            findContainingItemView = view2;
            childCount = i14;
        }
        return view4 != null ? view4 : view5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.v vVar, RecyclerView.a0 a0Var, View view, g0 g0Var) {
        int i10;
        int e10;
        int f10;
        boolean z10;
        boolean z11;
        int i11;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, g0Var);
            return;
        }
        b bVar = (b) layoutParams;
        int V = V(vVar, a0Var, bVar.a());
        if (this.mOrientation == 0) {
            i11 = bVar.e();
            i10 = bVar.f();
            f10 = 1;
            z10 = false;
            z11 = false;
            e10 = V;
        } else {
            i10 = 1;
            e10 = bVar.e();
            f10 = bVar.f();
            z10 = false;
            z11 = false;
            i11 = V;
        }
        g0Var.f0(g0.c.a(i11, i10, e10, f10, z10, z11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        this.f4096g.h();
        this.f4096g.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f4096g.h();
        this.f4096g.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        this.f4096g.h();
        this.f4096g.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        this.f4096g.h();
        this.f4096g.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        this.f4096g.h();
        this.f4096g.g();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void onLayoutChildren(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (a0Var.e()) {
            L();
        }
        super.onLayoutChildren(vVar, a0Var);
        O();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void onLayoutCompleted(RecyclerView.a0 a0Var) {
        super.onLayoutCompleted(a0Var);
        this.f4090a = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int scrollHorizontallyBy(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        c0();
        S();
        return super.scrollHorizontallyBy(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int scrollVerticallyBy(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        c0();
        S();
        return super.scrollVerticallyBy(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void setMeasuredDimension(Rect rect, int i10, int i11) {
        int chooseSize;
        int chooseSize2;
        if (this.f4092c == null) {
            super.setMeasuredDimension(rect, i10, i11);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.mOrientation == 1) {
            chooseSize2 = RecyclerView.o.chooseSize(i11, rect.height() + paddingTop, getMinimumHeight());
            int[] iArr = this.f4092c;
            chooseSize = RecyclerView.o.chooseSize(i10, iArr[iArr.length - 1] + paddingLeft, getMinimumWidth());
        } else {
            chooseSize = RecyclerView.o.chooseSize(i10, rect.width() + paddingLeft, getMinimumWidth());
            int[] iArr2 = this.f4092c;
            chooseSize2 = RecyclerView.o.chooseSize(i11, iArr2[iArr2.length - 1] + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(chooseSize, chooseSize2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setStackFromEnd(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.setStackFromEnd(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.f4090a;
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f4090a = false;
        this.f4091b = -1;
        this.f4094e = new SparseIntArray();
        this.f4095f = new SparseIntArray();
        this.f4096g = new a();
        this.f4097h = new Rect();
        b0(RecyclerView.o.getProperties(context, attributeSet, i10, i11).f4167b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }
}
