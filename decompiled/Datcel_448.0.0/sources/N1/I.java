package N1;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import x.C1432j;

/* loaded from: classes.dex */
public abstract class I {

    /* renamed from: a, reason: collision with root package name */
    public s3.k f4433a;

    /* renamed from: b, reason: collision with root package name */
    public RecyclerView f4434b;

    /* renamed from: c, reason: collision with root package name */
    public final A0.l f4435c;

    /* renamed from: d, reason: collision with root package name */
    public final A0.l f4436d;

    /* renamed from: e, reason: collision with root package name */
    public C0159u f4437e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f4438f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f4439g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f4440h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f4441i;

    /* renamed from: j, reason: collision with root package name */
    public int f4442j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f4443k;
    public int l;
    public int m;

    /* renamed from: n, reason: collision with root package name */
    public int f4444n;

    /* renamed from: o, reason: collision with root package name */
    public int f4445o;

    public I() {
        E0.x xVar = new E0.x(this, 9);
        L5.c cVar = new L5.c(this);
        this.f4435c = new A0.l((h0) xVar);
        this.f4436d = new A0.l(cVar);
        this.f4438f = false;
        this.f4439g = false;
        this.f4440h = true;
        this.f4441i = true;
    }

    public static int F(View view) {
        return ((J) view.getLayoutParams()).f4446a.b();
    }

    public static H G(Context context, AttributeSet attributeSet, int i9, int i10) {
        H h9 = new H();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, M1.a.f4359a, i9, i10);
        h9.f4429a = obtainStyledAttributes.getInt(0, 1);
        h9.f4430b = obtainStyledAttributes.getInt(10, 1);
        h9.f4431c = obtainStyledAttributes.getBoolean(9, false);
        h9.f4432d = obtainStyledAttributes.getBoolean(11, false);
        obtainStyledAttributes.recycle();
        return h9;
    }

    public static boolean K(int i9, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (i11 > 0 && i9 != i11) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i9;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i9;
        }
        return true;
    }

    public static void L(View view, int i9, int i10, int i11, int i12) {
        J j9 = (J) view.getLayoutParams();
        Rect rect = j9.f4447b;
        view.layout(i9 + rect.left + ((ViewGroup.MarginLayoutParams) j9).leftMargin, i10 + rect.top + ((ViewGroup.MarginLayoutParams) j9).topMargin, (i11 - rect.right) - ((ViewGroup.MarginLayoutParams) j9).rightMargin, (i12 - rect.bottom) - ((ViewGroup.MarginLayoutParams) j9).bottomMargin);
    }

    public static int g(int i9, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i10, i11) : size : Math.min(size, Math.max(i10, i11));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0018, code lost:
    
        if (r6 == 1073741824) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int w(boolean z8, int i9, int i10, int i11, int i12) {
        int max = Math.max(0, i9 - i11);
        if (z8) {
            if (i12 < 0) {
                if (i12 == -1) {
                    if (i10 != Integer.MIN_VALUE) {
                        if (i10 != 0) {
                        }
                    }
                    i12 = max;
                }
                i10 = 0;
                i12 = 0;
            }
            i10 = 1073741824;
        } else {
            if (i12 < 0) {
                if (i12 != -1) {
                    if (i12 == -2) {
                        if (i10 == Integer.MIN_VALUE || i10 == 1073741824) {
                            i12 = max;
                            i10 = Integer.MIN_VALUE;
                        } else {
                            i12 = max;
                            i10 = 0;
                        }
                    }
                    i10 = 0;
                    i12 = 0;
                }
                i12 = max;
            }
            i10 = 1073741824;
        }
        return View.MeasureSpec.makeMeasureSpec(i12, i10);
    }

    public final int A() {
        RecyclerView recyclerView = this.f4434b;
        WeakHashMap weakHashMap = U.L.f6624a;
        return recyclerView.getLayoutDirection();
    }

    public final int B() {
        RecyclerView recyclerView = this.f4434b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int C() {
        RecyclerView recyclerView = this.f4434b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int D() {
        RecyclerView recyclerView = this.f4434b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int E() {
        RecyclerView recyclerView = this.f4434b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int H(O o8, U u6) {
        RecyclerView recyclerView = this.f4434b;
        if (recyclerView == null || recyclerView.f9262x == null || !e()) {
            return 1;
        }
        return this.f4434b.f9262x.a();
    }

    public final void I(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((J) view.getLayoutParams()).f4447b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.f4434b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.f4434b.f9260w;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public boolean J() {
        return false;
    }

    public void M(int i9) {
        RecyclerView recyclerView = this.f4434b;
        if (recyclerView != null) {
            int C8 = recyclerView.f9237e.C();
            for (int i10 = 0; i10 < C8; i10++) {
                recyclerView.f9237e.B(i10).offsetLeftAndRight(i9);
            }
        }
    }

    public void N(int i9) {
        RecyclerView recyclerView = this.f4434b;
        if (recyclerView != null) {
            int C8 = recyclerView.f9237e.C();
            for (int i10 = 0; i10 < C8; i10++) {
                recyclerView.f9237e.B(i10).offsetTopAndBottom(i9);
            }
        }
    }

    public abstract void P(RecyclerView recyclerView);

    public abstract View Q(View view, int i9, O o8, U u6);

    public void R(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f4434b;
        O o8 = recyclerView.f9232b;
        U u6 = recyclerView.f9250p0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z8 = true;
        if (!recyclerView.canScrollVertically(1) && !this.f4434b.canScrollVertically(-1) && !this.f4434b.canScrollHorizontally(-1) && !this.f4434b.canScrollHorizontally(1)) {
            z8 = false;
        }
        accessibilityEvent.setScrollable(z8);
        B b9 = this.f4434b.f9262x;
        if (b9 != null) {
            accessibilityEvent.setItemCount(b9.a());
        }
    }

    public void S(O o8, U u6, View view, V.g gVar) {
        gVar.i(L5.c.O(false, e() ? F(view) : 0, 1, d() ? F(view) : 0, 1));
    }

    public final void T(View view, V.g gVar) {
        X I8 = RecyclerView.I(view);
        if (I8 == null || I8.h() || ((ArrayList) this.f4433a.f16023d).contains(I8.f4492a)) {
            return;
        }
        RecyclerView recyclerView = this.f4434b;
        S(recyclerView.f9232b, recyclerView.f9250p0, view, gVar);
    }

    public abstract void Z(O o8, U u6);

    public abstract void a0(U u6);

    /* JADX WARN: Removed duplicated region for block: B:16:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, int i9, boolean z8) {
        int F5;
        X I8 = RecyclerView.I(view);
        if (z8 || I8.h()) {
            C1432j c1432j = (C1432j) this.f4434b.f9239f.f50b;
            i0 i0Var = (i0) c1432j.get(I8);
            if (i0Var == null) {
                i0Var = i0.a();
                c1432j.put(I8, i0Var);
            }
            i0Var.f4594a |= 1;
        } else {
            this.f4434b.f9239f.c0(I8);
        }
        J j9 = (J) view.getLayoutParams();
        if (I8.p() || I8.i()) {
            if (I8.i()) {
                I8.f4503n.j(I8);
            } else {
                I8.f4501j &= -33;
            }
            this.f4433a.m(view, i9, view.getLayoutParams(), false);
        } else {
            if (view.getParent() == this.f4434b) {
                s3.k kVar = this.f4433a;
                int indexOfChild = ((RecyclerView) ((E0.x) kVar.f16021b).f2012b).indexOfChild(view);
                if (indexOfChild != -1) {
                    F0.l lVar = (F0.l) kVar.f16022c;
                    if (!lVar.I(indexOfChild)) {
                        F5 = indexOfChild - lVar.F(indexOfChild);
                        if (i9 == -1) {
                            i9 = this.f4433a.C();
                        }
                        if (F5 != -1) {
                            throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f4434b.indexOfChild(view) + this.f4434b.y());
                        }
                        if (F5 != i9) {
                            I i10 = this.f4434b.f9264y;
                            View u6 = i10.u(F5);
                            if (u6 == null) {
                                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + F5 + i10.f4434b.toString());
                            }
                            i10.u(F5);
                            i10.f4433a.v(F5);
                            J j10 = (J) u6.getLayoutParams();
                            X I9 = RecyclerView.I(u6);
                            if (I9.h()) {
                                C1432j c1432j2 = (C1432j) i10.f4434b.f9239f.f50b;
                                i0 i0Var2 = (i0) c1432j2.get(I9);
                                if (i0Var2 == null) {
                                    i0Var2 = i0.a();
                                    c1432j2.put(I9, i0Var2);
                                }
                                i0Var2.f4594a = 1 | i0Var2.f4594a;
                            } else {
                                i10.f4434b.f9239f.c0(I9);
                            }
                            i10.f4433a.m(u6, i9, j10, I9.h());
                        }
                    }
                }
                F5 = -1;
                if (i9 == -1) {
                }
                if (F5 != -1) {
                }
            } else {
                this.f4433a.l(view, i9, false);
                j9.f4448c = true;
                C0159u c0159u = this.f4437e;
                if (c0159u != null && c0159u.f4678e) {
                    c0159u.f4675b.getClass();
                    X I10 = RecyclerView.I(view);
                    if ((I10 != null ? I10.b() : -1) == c0159u.f4674a) {
                        c0159u.f4679f = view;
                    }
                }
            }
        }
        if (j9.f4449d) {
            I8.f4492a.invalidate();
            j9.f4449d = false;
        }
    }

    public void c(String str) {
        RecyclerView recyclerView = this.f4434b;
        if (recyclerView != null) {
            recyclerView.i(str);
        }
    }

    public Parcelable c0() {
        return null;
    }

    public abstract boolean d();

    public abstract boolean e();

    public final void e0(O o8) {
        for (int v9 = v() - 1; v9 >= 0; v9--) {
            if (!RecyclerView.I(u(v9)).o()) {
                View u6 = u(v9);
                h0(v9);
                o8.f(u6);
            }
        }
    }

    public boolean f(J j9) {
        return j9 != null;
    }

    public final void f0(O o8) {
        ArrayList arrayList;
        int size = o8.f4456a.size();
        int i9 = size - 1;
        while (true) {
            arrayList = o8.f4456a;
            if (i9 < 0) {
                break;
            }
            View view = ((X) arrayList.get(i9)).f4492a;
            X I8 = RecyclerView.I(view);
            if (!I8.o()) {
                I8.n(false);
                if (I8.j()) {
                    this.f4434b.removeDetachedView(view, false);
                }
                F f9 = this.f4434b.f9227U;
                if (f9 != null) {
                    f9.d(I8);
                }
                I8.n(true);
                X I9 = RecyclerView.I(view);
                I9.f4503n = null;
                I9.f4504o = false;
                I9.f4501j &= -33;
                o8.g(I9);
            }
            i9--;
        }
        arrayList.clear();
        ArrayList arrayList2 = o8.f4457b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.f4434b.invalidate();
        }
    }

    public final void g0(View view, O o8) {
        s3.k kVar = this.f4433a;
        E0.x xVar = (E0.x) kVar.f16021b;
        int indexOfChild = ((RecyclerView) xVar.f2012b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((F0.l) kVar.f16022c).K(indexOfChild)) {
                kVar.W(view);
            }
            xVar.F(indexOfChild);
        }
        o8.f(view);
    }

    public final void h0(int i9) {
        if (u(i9) != null) {
            s3.k kVar = this.f4433a;
            int E8 = kVar.E(i9);
            E0.x xVar = (E0.x) kVar.f16021b;
            View childAt = ((RecyclerView) xVar.f2012b).getChildAt(E8);
            if (childAt == null) {
                return;
            }
            if (((F0.l) kVar.f16022c).K(E8)) {
                kVar.W(childAt);
            }
            xVar.F(E8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ab, code lost:
    
        if ((r5.bottom - r10) > r2) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean i0(RecyclerView recyclerView, View view, Rect rect, boolean z8, boolean z9) {
        int C8 = C();
        int E8 = E();
        int D8 = this.f4444n - D();
        int B8 = this.f4445o - B();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int width = rect.width() + left;
        int height = rect.height() + top;
        int i9 = left - C8;
        int min = Math.min(0, i9);
        int i10 = top - E8;
        int min2 = Math.min(0, i10);
        int i11 = width - D8;
        int max = Math.max(0, i11);
        int max2 = Math.max(0, height - B8);
        if (A() != 1) {
            if (min == 0) {
                min = Math.min(i9, max);
            }
            max = min;
        } else if (max == 0) {
            max = Math.max(min, i11);
        }
        if (min2 == 0) {
            min2 = Math.min(i10, max2);
        }
        int[] iArr = {max, min2};
        int i12 = iArr[0];
        int i13 = iArr[1];
        if (z9) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int C9 = C();
                int E9 = E();
                int D9 = this.f4444n - D();
                int B9 = this.f4445o - B();
                Rect rect2 = this.f4434b.f9256u;
                y(focusedChild, rect2);
                if (rect2.left - i12 < D9) {
                    if (rect2.right - i12 > C9) {
                        if (rect2.top - i13 < B9) {
                        }
                    }
                }
            }
            return false;
        }
        if (i12 != 0 || i13 != 0) {
            if (z8) {
                recyclerView.scrollBy(i12, i13);
                return true;
            }
            recyclerView.Z(i12, i13, false);
            return true;
        }
        return false;
    }

    public abstract int j(U u6);

    public final void j0() {
        RecyclerView recyclerView = this.f4434b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int k(U u6);

    public abstract int k0(int i9, O o8, U u6);

    public abstract int l(U u6);

    public abstract void l0(int i9);

    public abstract int m(U u6);

    public abstract int m0(int i9, O o8, U u6);

    public abstract int n(U u6);

    public final void n0(RecyclerView recyclerView) {
        o0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public abstract int o(U u6);

    public final void o0(int i9, int i10) {
        this.f4444n = View.MeasureSpec.getSize(i9);
        int mode = View.MeasureSpec.getMode(i9);
        this.l = mode;
        if (mode == 0) {
            int[] iArr = RecyclerView.f9200F0;
        }
        this.f4445o = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i10);
        this.m = mode2;
        if (mode2 == 0) {
            int[] iArr2 = RecyclerView.f9200F0;
        }
    }

    public final void p(O o8) {
        for (int v9 = v() - 1; v9 >= 0; v9--) {
            View u6 = u(v9);
            X I8 = RecyclerView.I(u6);
            if (!I8.o()) {
                if (!I8.f() || I8.h() || this.f4434b.f9262x.f4422b) {
                    u(v9);
                    this.f4433a.v(v9);
                    o8.h(u6);
                    this.f4434b.f9239f.c0(I8);
                } else {
                    h0(v9);
                    o8.g(I8);
                }
            }
        }
    }

    public void p0(Rect rect, int i9, int i10) {
        int D8 = D() + C() + rect.width();
        int B8 = B() + E() + rect.height();
        RecyclerView recyclerView = this.f4434b;
        WeakHashMap weakHashMap = U.L.f6624a;
        this.f4434b.setMeasuredDimension(g(i9, D8, recyclerView.getMinimumWidth()), g(i10, B8, this.f4434b.getMinimumHeight()));
    }

    public View q(int i9) {
        int v9 = v();
        for (int i10 = 0; i10 < v9; i10++) {
            View u6 = u(i10);
            X I8 = RecyclerView.I(u6);
            if (I8 != null && I8.b() == i9 && !I8.o() && (this.f4434b.f9250p0.f4478g || !I8.h())) {
                return u6;
            }
        }
        return null;
    }

    public final void q0(int i9, int i10) {
        int v9 = v();
        if (v9 == 0) {
            this.f4434b.n(i9, i10);
            return;
        }
        int i11 = Integer.MIN_VALUE;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MIN_VALUE;
        int i14 = Integer.MAX_VALUE;
        for (int i15 = 0; i15 < v9; i15++) {
            View u6 = u(i15);
            Rect rect = this.f4434b.f9256u;
            y(u6, rect);
            int i16 = rect.left;
            if (i16 < i14) {
                i14 = i16;
            }
            int i17 = rect.right;
            if (i17 > i11) {
                i11 = i17;
            }
            int i18 = rect.top;
            if (i18 < i12) {
                i12 = i18;
            }
            int i19 = rect.bottom;
            if (i19 > i13) {
                i13 = i19;
            }
        }
        this.f4434b.f9256u.set(i14, i12, i11, i13);
        p0(this.f4434b.f9256u, i9, i10);
    }

    public abstract J r();

    public final void r0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f4434b = null;
            this.f4433a = null;
            this.f4444n = 0;
            this.f4445o = 0;
        } else {
            this.f4434b = recyclerView;
            this.f4433a = recyclerView.f9237e;
            this.f4444n = recyclerView.getWidth();
            this.f4445o = recyclerView.getHeight();
        }
        this.l = 1073741824;
        this.m = 1073741824;
    }

    public J s(Context context, AttributeSet attributeSet) {
        return new J(context, attributeSet);
    }

    public final boolean s0(View view, int i9, int i10, J j9) {
        return (!view.isLayoutRequested() && this.f4440h && K(view.getWidth(), i9, ((ViewGroup.MarginLayoutParams) j9).width) && K(view.getHeight(), i10, ((ViewGroup.MarginLayoutParams) j9).height)) ? false : true;
    }

    public J t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof J ? new J((J) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new J((ViewGroup.MarginLayoutParams) layoutParams) : new J(layoutParams);
    }

    public boolean t0() {
        return false;
    }

    public final View u(int i9) {
        s3.k kVar = this.f4433a;
        if (kVar != null) {
            return kVar.B(i9);
        }
        return null;
    }

    public final boolean u0(View view, int i9, int i10, J j9) {
        return (this.f4440h && K(view.getMeasuredWidth(), i9, ((ViewGroup.MarginLayoutParams) j9).width) && K(view.getMeasuredHeight(), i10, ((ViewGroup.MarginLayoutParams) j9).height)) ? false : true;
    }

    public final int v() {
        s3.k kVar = this.f4433a;
        if (kVar != null) {
            return kVar.C();
        }
        return 0;
    }

    public abstract void v0(RecyclerView recyclerView, int i9);

    public final void w0(C0159u c0159u) {
        C0159u c0159u2 = this.f4437e;
        if (c0159u2 != null && c0159u != c0159u2 && c0159u2.f4678e) {
            c0159u2.i();
        }
        this.f4437e = c0159u;
        RecyclerView recyclerView = this.f4434b;
        W w9 = recyclerView.f9247m0;
        w9.f4490t.removeCallbacks(w9);
        w9.f4486c.abortAnimation();
        if (c0159u.f4681h) {
            Log.w("RecyclerView", "An instance of " + c0159u.getClass().getSimpleName() + " was started more than once. Each instance of" + c0159u.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        c0159u.f4675b = recyclerView;
        c0159u.f4676c = this;
        int i9 = c0159u.f4674a;
        if (i9 == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        recyclerView.f9250p0.f4472a = i9;
        c0159u.f4678e = true;
        c0159u.f4677d = true;
        c0159u.f4679f = recyclerView.f9264y.q(i9);
        c0159u.f4675b.f9247m0.a();
        c0159u.f4681h = true;
    }

    public int x(O o8, U u6) {
        RecyclerView recyclerView = this.f4434b;
        if (recyclerView == null || recyclerView.f9262x == null || !d()) {
            return 1;
        }
        return this.f4434b.f9262x.a();
    }

    public boolean x0() {
        return false;
    }

    public void y(View view, Rect rect) {
        int[] iArr = RecyclerView.f9200F0;
        J j9 = (J) view.getLayoutParams();
        Rect rect2 = j9.f4447b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) j9).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) j9).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) j9).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) j9).bottomMargin);
    }

    public final int z() {
        RecyclerView recyclerView = this.f4434b;
        B adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.a();
        }
        return 0;
    }

    public void V() {
    }

    public void O(RecyclerView recyclerView) {
    }

    public void b0(Parcelable parcelable) {
    }

    public void d0(int i9) {
    }

    public void U(int i9, int i10) {
    }

    public void W(int i9, int i10) {
    }

    public void X(int i9, int i10) {
    }

    public void Y(int i9, int i10) {
    }

    public void i(int i9, C0152m c0152m) {
    }

    public void h(int i9, int i10, U u6, C0152m c0152m) {
    }
}
