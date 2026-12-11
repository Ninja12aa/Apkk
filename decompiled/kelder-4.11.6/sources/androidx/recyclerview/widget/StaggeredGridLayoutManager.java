package androidx.recyclerview.widget;

import A3.a;
import B.D;
import E1.g;
import K3.e;
import X2.G3;
import a1.C;
import a1.C0612k;
import a1.H;
import a1.J;
import a1.K;
import a1.t;
import a1.u;
import a1.z;
import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.lang.reflect.Field;
import java.util.BitSet;
import w0.I;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends t {

    /* renamed from: h, reason: collision with root package name */
    public final int f6291h;

    /* renamed from: i, reason: collision with root package name */
    public final K[] f6292i;
    public final e j;

    /* renamed from: k, reason: collision with root package name */
    public final e f6293k;

    /* renamed from: l, reason: collision with root package name */
    public final int f6294l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f6295m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f6296n = false;

    /* renamed from: o, reason: collision with root package name */
    public final D f6297o;

    /* renamed from: p, reason: collision with root package name */
    public final int f6298p;

    /* renamed from: q, reason: collision with root package name */
    public J f6299q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f6300r;

    /* renamed from: s, reason: collision with root package name */
    public final a f6301s;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i5, int i6) {
        this.f6291h = -1;
        this.f6295m = false;
        D d4 = new D();
        this.f6297o = d4;
        this.f6298p = 2;
        new Rect();
        new g(this);
        this.f6300r = true;
        this.f6301s = new a(13, this);
        C0612k w3 = t.w(context, attributeSet, i5, i6);
        int i7 = w3.f5211b;
        if (i7 != 0 && i7 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        a(null);
        if (i7 != this.f6294l) {
            this.f6294l = i7;
            e eVar = this.j;
            this.j = this.f6293k;
            this.f6293k = eVar;
            H();
        }
        int i8 = w3.f5212c;
        a(null);
        if (i8 != this.f6291h) {
            d4.f69a = null;
            H();
            this.f6291h = i8;
            new BitSet(this.f6291h);
            this.f6292i = new K[this.f6291h];
            for (int i9 = 0; i9 < this.f6291h; i9++) {
                this.f6292i[i9] = new K(this, i9);
            }
            H();
        }
        boolean z2 = w3.f5213d;
        a(null);
        J j = this.f6299q;
        if (j != null && j.f5144Z != z2) {
            j.f5144Z = z2;
        }
        this.f6295m = z2;
        H();
        this.j = e.s(this, this.f6294l);
        this.f6293k = e.s(this, 1 - this.f6294l);
    }

    @Override // a1.t
    public final void A(AccessibilityEvent accessibilityEvent) {
        super.A(accessibilityEvent);
        if (p() > 0) {
            View O5 = O(false);
            View N5 = N(false);
            if (O5 == null || N5 == null) {
                return;
            }
            ((u) O5.getLayoutParams()).getClass();
            throw null;
        }
    }

    @Override // a1.t
    public final void B(Parcelable parcelable) {
        if (parcelable instanceof J) {
            this.f6299q = (J) parcelable;
            H();
        }
    }

    @Override // a1.t
    public final Parcelable C() {
        J j = this.f6299q;
        if (j != null) {
            J j6 = new J();
            j6.f5139U = j.f5139U;
            j6.f5137S = j.f5137S;
            j6.f5138T = j.f5138T;
            j6.f5140V = j.f5140V;
            j6.f5141W = j.f5141W;
            j6.f5142X = j.f5142X;
            j6.f5144Z = j.f5144Z;
            j6.f5145a0 = j.f5145a0;
            j6.f5146b0 = j.f5146b0;
            j6.f5143Y = j.f5143Y;
            return j6;
        }
        J j7 = new J();
        j7.f5144Z = this.f6295m;
        j7.f5145a0 = false;
        j7.f5146b0 = false;
        j7.f5141W = 0;
        if (p() <= 0) {
            j7.f5137S = -1;
            j7.f5138T = -1;
            j7.f5139U = 0;
            return j7;
        }
        P();
        j7.f5137S = 0;
        View N5 = this.f6296n ? N(true) : O(true);
        if (N5 != null) {
            ((u) N5.getLayoutParams()).getClass();
            throw null;
        }
        j7.f5138T = -1;
        int i5 = this.f6291h;
        j7.f5139U = i5;
        j7.f5140V = new int[i5];
        for (int i6 = 0; i6 < this.f6291h; i6++) {
            K k6 = this.f6292i[i6];
            int i7 = k6.f5148b;
            if (i7 == Integer.MIN_VALUE) {
                if (k6.f5147a.size() == 0) {
                    i7 = Integer.MIN_VALUE;
                } else {
                    View view = (View) k6.f5147a.get(0);
                    H h6 = (H) view.getLayoutParams();
                    k6.f5148b = k6.f5151e.j.w(view);
                    h6.getClass();
                    i7 = k6.f5148b;
                }
            }
            if (i7 != Integer.MIN_VALUE) {
                i7 -= this.j.y();
            }
            j7.f5140V[i6] = i7;
        }
        return j7;
    }

    @Override // a1.t
    public final void D(int i5) {
        if (i5 == 0) {
            J();
        }
    }

    public final boolean J() {
        int i5 = this.f6291h;
        boolean z2 = this.f6296n;
        if (p() == 0 || this.f6298p == 0 || !this.f5229e) {
            return false;
        }
        if (z2) {
            Q();
            P();
        } else {
            P();
            Q();
        }
        int p6 = p();
        int i6 = p6 - 1;
        new BitSet(i5).set(0, i5, true);
        if (this.f6294l == 1) {
            RecyclerView recyclerView = this.f5226b;
            Field field = I.f12291a;
            if (recyclerView.getLayoutDirection() != 1) {
            }
        }
        if (z2) {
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

    public final int K(C c6) {
        if (p() == 0) {
            return 0;
        }
        e eVar = this.j;
        boolean z2 = !this.f6300r;
        return G3.a(c6, eVar, O(z2), N(z2), this, this.f6300r);
    }

    public final void L(C c6) {
        if (p() == 0) {
            return;
        }
        boolean z2 = !this.f6300r;
        View O5 = O(z2);
        View N5 = N(z2);
        if (p() == 0 || c6.a() == 0 || O5 == null || N5 == null) {
            return;
        }
        ((u) O5.getLayoutParams()).getClass();
        throw null;
    }

    public final int M(C c6) {
        if (p() == 0) {
            return 0;
        }
        e eVar = this.j;
        boolean z2 = !this.f6300r;
        return G3.b(c6, eVar, O(z2), N(z2), this, this.f6300r);
    }

    public final View N(boolean z2) {
        int y6 = this.j.y();
        int x6 = this.j.x();
        View view = null;
        for (int p6 = p() - 1; p6 >= 0; p6--) {
            View o6 = o(p6);
            int w3 = this.j.w(o6);
            int v3 = this.j.v(o6);
            if (v3 > y6 && w3 < x6) {
                if (v3 <= x6 || !z2) {
                    return o6;
                }
                if (view == null) {
                    view = o6;
                }
            }
        }
        return view;
    }

    public final View O(boolean z2) {
        int y6 = this.j.y();
        int x6 = this.j.x();
        int p6 = p();
        View view = null;
        for (int i5 = 0; i5 < p6; i5++) {
            View o6 = o(i5);
            int w3 = this.j.w(o6);
            if (this.j.v(o6) > y6 && w3 < x6) {
                if (w3 >= y6 || !z2) {
                    return o6;
                }
                if (view == null) {
                    view = o6;
                }
            }
        }
        return view;
    }

    public final void P() {
        if (p() == 0) {
            return;
        }
        t.v(o(0));
        throw null;
    }

    public final void Q() {
        int p6 = p();
        if (p6 == 0) {
            return;
        }
        t.v(o(p6 - 1));
        throw null;
    }

    @Override // a1.t
    public final void a(String str) {
        RecyclerView recyclerView;
        if (this.f6299q != null || (recyclerView = this.f5226b) == null) {
            return;
        }
        recyclerView.b(str);
    }

    @Override // a1.t
    public final boolean b() {
        return this.f6294l == 0;
    }

    @Override // a1.t
    public final boolean c() {
        return this.f6294l == 1;
    }

    @Override // a1.t
    public final boolean d(u uVar) {
        return uVar instanceof H;
    }

    @Override // a1.t
    public final int f(C c6) {
        return K(c6);
    }

    @Override // a1.t
    public final void g(C c6) {
        L(c6);
    }

    @Override // a1.t
    public final int h(C c6) {
        return M(c6);
    }

    @Override // a1.t
    public final int i(C c6) {
        return K(c6);
    }

    @Override // a1.t
    public final void j(C c6) {
        L(c6);
    }

    @Override // a1.t
    public final int k(C c6) {
        return M(c6);
    }

    @Override // a1.t
    public final u l() {
        return this.f6294l == 0 ? new H(-2, -1) : new H(-1, -2);
    }

    @Override // a1.t
    public final u m(Context context, AttributeSet attributeSet) {
        return new H(context, attributeSet);
    }

    @Override // a1.t
    public final u n(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new H((ViewGroup.MarginLayoutParams) layoutParams) : new H(layoutParams);
    }

    @Override // a1.t
    public final int q(z zVar, C c6) {
        if (this.f6294l == 1) {
            return this.f6291h;
        }
        super.q(zVar, c6);
        return 1;
    }

    @Override // a1.t
    public final int x(z zVar, C c6) {
        if (this.f6294l == 0) {
            return this.f6291h;
        }
        super.x(zVar, c6);
        return 1;
    }

    @Override // a1.t
    public final boolean y() {
        return this.f6298p != 0;
    }

    @Override // a1.t
    public final void z(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f5226b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f6301s);
        }
        for (int i5 = 0; i5 < this.f6291h; i5++) {
            K k6 = this.f6292i[i5];
            k6.f5147a.clear();
            k6.f5148b = Integer.MIN_VALUE;
            k6.f5149c = Integer.MIN_VALUE;
        }
        recyclerView.requestLayout();
    }
}
