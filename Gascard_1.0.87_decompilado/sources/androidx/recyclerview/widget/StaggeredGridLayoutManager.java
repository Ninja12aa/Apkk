package androidx.recyclerview.widget;

import B0.AbstractC0050m;
import B0.RunnableC0053p;
import L0.C;
import L0.C0124k;
import L0.H;
import L0.J;
import L0.K;
import L0.L;
import L0.s;
import L0.t;
import L0.y;
import O2.U0;
import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.BitSet;
import n0.z;
import p4.C1546a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends s {

    /* renamed from: h, reason: collision with root package name */
    public final int f6154h;

    /* renamed from: i, reason: collision with root package name */
    public final L[] f6155i;
    public final AbstractC0050m j;

    /* renamed from: k, reason: collision with root package name */
    public final AbstractC0050m f6156k;

    /* renamed from: l, reason: collision with root package name */
    public final int f6157l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f6158m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f6159n = false;

    /* renamed from: o, reason: collision with root package name */
    public final J f6160o;

    /* renamed from: p, reason: collision with root package name */
    public final int f6161p;

    /* renamed from: q, reason: collision with root package name */
    public K f6162q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f6163r;

    /* renamed from: s, reason: collision with root package name */
    public final RunnableC0053p f6164s;

    /* JADX WARN: Type inference failed for: r1v0, types: [L0.J, java.lang.Object] */
    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        this.f6154h = -1;
        this.f6158m = false;
        ?? obj = new Object();
        this.f6160o = obj;
        this.f6161p = 2;
        new Rect();
        new C1546a(5, this);
        this.f6163r = true;
        this.f6164s = new RunnableC0053p(9, this);
        C0124k w6 = s.w(context, attributeSet, i6, i7);
        int i8 = w6.f1838b;
        if (i8 != 0 && i8 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        a(null);
        if (i8 != this.f6157l) {
            this.f6157l = i8;
            AbstractC0050m abstractC0050m = this.j;
            this.j = this.f6156k;
            this.f6156k = abstractC0050m;
            H();
        }
        int i9 = w6.f1839c;
        a(null);
        if (i9 != this.f6154h) {
            obj.f1764a = null;
            H();
            this.f6154h = i9;
            new BitSet(this.f6154h);
            this.f6155i = new L[this.f6154h];
            for (int i10 = 0; i10 < this.f6154h; i10++) {
                this.f6155i[i10] = new L(this, i10);
            }
            H();
        }
        boolean z3 = w6.f1840d;
        a(null);
        K k6 = this.f6162q;
        if (k6 != null && k6.f1772a0 != z3) {
            k6.f1772a0 = z3;
        }
        this.f6158m = z3;
        H();
        this.j = AbstractC0050m.c(this, this.f6157l);
        this.f6156k = AbstractC0050m.c(this, 1 - this.f6157l);
    }

    @Override // L0.s
    public final void A(AccessibilityEvent accessibilityEvent) {
        super.A(accessibilityEvent);
        if (p() > 0) {
            View M6 = M(false);
            View L3 = L(false);
            if (M6 != null && L3 != null) {
                ((t) M6.getLayoutParams()).getClass();
                throw null;
            }
        }
    }

    @Override // L0.s
    public final void B(Parcelable parcelable) {
        if (parcelable instanceof K) {
            this.f6162q = (K) parcelable;
            H();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [L0.K, android.os.Parcelable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [L0.K, android.os.Parcelable, java.lang.Object] */
    @Override // L0.s
    public final Parcelable C() {
        View M6;
        K k6 = this.f6162q;
        if (k6 != null) {
            ?? obj = new Object();
            obj.f1767M = k6.f1767M;
            obj.f1765H = k6.f1765H;
            obj.f1766L = k6.f1766L;
            obj.f1768Q = k6.f1768Q;
            obj.f1769X = k6.f1769X;
            obj.f1770Y = k6.f1770Y;
            obj.f1772a0 = k6.f1772a0;
            obj.f1773b0 = k6.f1773b0;
            obj.f1774c0 = k6.f1774c0;
            obj.f1771Z = k6.f1771Z;
            return obj;
        }
        ?? obj2 = new Object();
        obj2.f1772a0 = this.f6158m;
        obj2.f1773b0 = false;
        obj2.f1774c0 = false;
        obj2.f1769X = 0;
        if (p() > 0) {
            N();
            obj2.f1765H = 0;
            if (this.f6159n) {
                M6 = L(true);
            } else {
                M6 = M(true);
            }
            if (M6 == null) {
                obj2.f1766L = -1;
                int i6 = this.f6154h;
                obj2.f1767M = i6;
                obj2.f1768Q = new int[i6];
                for (int i7 = 0; i7 < this.f6154h; i7++) {
                    L l4 = this.f6155i[i7];
                    ArrayList arrayList = l4.f1775a;
                    int i8 = l4.f1776b;
                    if (i8 == Integer.MIN_VALUE) {
                        if (arrayList.size() == 0) {
                            i8 = Integer.MIN_VALUE;
                        } else {
                            View view = (View) arrayList.get(0);
                            H h6 = (H) view.getLayoutParams();
                            l4.f1776b = l4.f1779e.j.f(view);
                            h6.getClass();
                            i8 = l4.f1776b;
                        }
                    }
                    if (i8 != Integer.MIN_VALUE) {
                        i8 -= this.j.h();
                    }
                    obj2.f1768Q[i7] = i8;
                }
                return obj2;
            }
            ((t) M6.getLayoutParams()).getClass();
            throw null;
        }
        obj2.f1765H = -1;
        obj2.f1766L = -1;
        obj2.f1767M = 0;
        return obj2;
    }

    @Override // L0.s
    public final void D(int i6) {
        if (i6 == 0) {
            J();
        }
    }

    public final boolean J() {
        if (p() == 0 || this.f6161p == 0 || !this.f1854e) {
            return false;
        }
        boolean z3 = this.f6159n;
        if (z3) {
            O();
            N();
        } else {
            N();
            O();
        }
        int p6 = p();
        int i6 = p6 - 1;
        int i7 = this.f6154h;
        new BitSet(i7).set(0, i7, true);
        if (this.f6157l == 1) {
            RecyclerView recyclerView = this.f1851b;
            Field field = z.f12105a;
            if (recyclerView.getLayoutDirection() != 1) {
            }
        }
        if (z3) {
            p6 = -1;
        } else {
            i6 = 0;
        }
        if (i6 == p6) {
            return false;
        }
        ((H) o(i6).getLayoutParams()).getClass();
        throw null;
    }

    public final void K(C c6) {
        if (p() != 0) {
            boolean z3 = !this.f6163r;
            View M6 = M(z3);
            View L3 = L(z3);
            if (p() != 0 && c6.a() != 0 && M6 != null && L3 != null) {
                ((t) M6.getLayoutParams()).getClass();
                throw null;
            }
        }
    }

    public final View L(boolean z3) {
        int h6 = this.j.h();
        int g6 = this.j.g();
        View view = null;
        for (int p6 = p() - 1; p6 >= 0; p6--) {
            View o6 = o(p6);
            int f2 = this.j.f(o6);
            int e5 = this.j.e(o6);
            if (e5 > h6 && f2 < g6) {
                if (e5 > g6 && z3) {
                    if (view == null) {
                        view = o6;
                    }
                } else {
                    return o6;
                }
            }
        }
        return view;
    }

    public final View M(boolean z3) {
        int h6 = this.j.h();
        int g6 = this.j.g();
        int p6 = p();
        View view = null;
        for (int i6 = 0; i6 < p6; i6++) {
            View o6 = o(i6);
            int f2 = this.j.f(o6);
            if (this.j.e(o6) > h6 && f2 < g6) {
                if (f2 < h6 && z3) {
                    if (view == null) {
                        view = o6;
                    }
                } else {
                    return o6;
                }
            }
        }
        return view;
    }

    public final void N() {
        if (p() == 0) {
            return;
        }
        s.v(o(0));
        throw null;
    }

    public final void O() {
        int p6 = p();
        if (p6 == 0) {
            return;
        }
        s.v(o(p6 - 1));
        throw null;
    }

    @Override // L0.s
    public final void a(String str) {
        RecyclerView recyclerView;
        if (this.f6162q == null && (recyclerView = this.f1851b) != null) {
            recyclerView.b(str);
        }
    }

    @Override // L0.s
    public final boolean b() {
        if (this.f6157l == 0) {
            return true;
        }
        return false;
    }

    @Override // L0.s
    public final boolean c() {
        if (this.f6157l == 1) {
            return true;
        }
        return false;
    }

    @Override // L0.s
    public final boolean d(t tVar) {
        return tVar instanceof H;
    }

    @Override // L0.s
    public final int f(C c6) {
        if (p() == 0) {
            return 0;
        }
        boolean z3 = !this.f6163r;
        return U0.a(c6, this.j, M(z3), L(z3), this, this.f6163r);
    }

    @Override // L0.s
    public final void g(C c6) {
        K(c6);
    }

    @Override // L0.s
    public final int h(C c6) {
        if (p() == 0) {
            return 0;
        }
        boolean z3 = !this.f6163r;
        return U0.b(c6, this.j, M(z3), L(z3), this, this.f6163r);
    }

    @Override // L0.s
    public final int i(C c6) {
        if (p() == 0) {
            return 0;
        }
        boolean z3 = !this.f6163r;
        return U0.a(c6, this.j, M(z3), L(z3), this, this.f6163r);
    }

    @Override // L0.s
    public final void j(C c6) {
        K(c6);
    }

    @Override // L0.s
    public final int k(C c6) {
        if (p() == 0) {
            return 0;
        }
        boolean z3 = !this.f6163r;
        return U0.b(c6, this.j, M(z3), L(z3), this, this.f6163r);
    }

    @Override // L0.s
    public final t l() {
        if (this.f6157l == 0) {
            return new t(-2, -1);
        }
        return new t(-1, -2);
    }

    @Override // L0.s
    public final t m(Context context, AttributeSet attributeSet) {
        return new t(context, attributeSet);
    }

    @Override // L0.s
    public final t n(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new t((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new t(layoutParams);
    }

    @Override // L0.s
    public final int q(y yVar, C c6) {
        if (this.f6157l == 1) {
            return this.f6154h;
        }
        super.q(yVar, c6);
        return 1;
    }

    @Override // L0.s
    public final int x(y yVar, C c6) {
        if (this.f6157l == 0) {
            return this.f6154h;
        }
        super.x(yVar, c6);
        return 1;
    }

    @Override // L0.s
    public final boolean y() {
        if (this.f6161p != 0) {
            return true;
        }
        return false;
    }

    @Override // L0.s
    public final void z(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f1851b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f6164s);
        }
        for (int i6 = 0; i6 < this.f6154h; i6++) {
            L l4 = this.f6155i[i6];
            l4.f1775a.clear();
            l4.f1776b = Integer.MIN_VALUE;
            l4.f1777c = Integer.MIN_VALUE;
        }
        recyclerView.requestLayout();
    }
}
