package androidx.recyclerview.widget;

import I3.a;
import K3.e;
import X2.G3;
import a1.C;
import a1.C0612k;
import a1.C0613l;
import a1.t;
import a1.u;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* loaded from: classes.dex */
public class LinearLayoutManager extends t {

    /* renamed from: h, reason: collision with root package name */
    public final int f6229h;

    /* renamed from: i, reason: collision with root package name */
    public a f6230i;
    public final e j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f6231k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f6232l = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6233m = false;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f6234n = true;

    /* renamed from: o, reason: collision with root package name */
    public C0613l f6235o = null;

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i5, int i6) {
        this.f6229h = 1;
        this.f6231k = false;
        C0612k c0612k = new C0612k(0);
        c0612k.f5211b = -1;
        c0612k.f5212c = Integer.MIN_VALUE;
        c0612k.f5213d = false;
        c0612k.f5214e = false;
        C0612k w3 = t.w(context, attributeSet, i5, i6);
        int i7 = w3.f5211b;
        if (i7 != 0 && i7 != 1) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.l(i7, "invalid orientation:"));
        }
        a(null);
        if (i7 != this.f6229h || this.j == null) {
            this.j = e.s(this, i7);
            this.f6229h = i7;
            H();
        }
        boolean z2 = w3.f5213d;
        a(null);
        if (z2 != this.f6231k) {
            this.f6231k = z2;
            H();
        }
        Q(w3.f5214e);
    }

    @Override // a1.t
    public final void A(AccessibilityEvent accessibilityEvent) {
        super.A(accessibilityEvent);
        if (p() > 0) {
            View P5 = P(0, false, p());
            if (P5 != null) {
                ((u) P5.getLayoutParams()).getClass();
                throw null;
            }
            accessibilityEvent.setFromIndex(-1);
            View P6 = P(p() - 1, false, -1);
            if (P6 == null) {
                accessibilityEvent.setToIndex(-1);
            } else {
                ((u) P6.getLayoutParams()).getClass();
                throw null;
            }
        }
    }

    @Override // a1.t
    public final void B(Parcelable parcelable) {
        if (parcelable instanceof C0613l) {
            this.f6235o = (C0613l) parcelable;
            H();
        }
    }

    @Override // a1.t
    public final Parcelable C() {
        C0613l c0613l = this.f6235o;
        if (c0613l != null) {
            C0613l c0613l2 = new C0613l();
            c0613l2.f5215S = c0613l.f5215S;
            c0613l2.f5216T = c0613l.f5216T;
            c0613l2.f5217U = c0613l.f5217U;
            return c0613l2;
        }
        C0613l c0613l3 = new C0613l();
        if (p() <= 0) {
            c0613l3.f5215S = -1;
            return c0613l3;
        }
        M();
        boolean z2 = this.f6232l;
        c0613l3.f5217U = z2;
        if (!z2) {
            t.v(o(z2 ? p() - 1 : 0));
            throw null;
        }
        View o6 = o(z2 ? 0 : p() - 1);
        c0613l3.f5216T = this.j.x() - this.j.v(o6);
        t.v(o6);
        throw null;
    }

    public final int J(C c6) {
        if (p() == 0) {
            return 0;
        }
        M();
        e eVar = this.j;
        boolean z2 = !this.f6234n;
        return G3.a(c6, eVar, O(z2), N(z2), this, this.f6234n);
    }

    public final void K(C c6) {
        if (p() == 0) {
            return;
        }
        M();
        boolean z2 = !this.f6234n;
        View O5 = O(z2);
        View N5 = N(z2);
        if (p() == 0 || c6.a() == 0 || O5 == null || N5 == null) {
            return;
        }
        ((u) O5.getLayoutParams()).getClass();
        throw null;
    }

    public final int L(C c6) {
        if (p() == 0) {
            return 0;
        }
        M();
        e eVar = this.j;
        boolean z2 = !this.f6234n;
        return G3.b(c6, eVar, O(z2), N(z2), this, this.f6234n);
    }

    public final void M() {
        if (this.f6230i == null) {
            this.f6230i = new a(15);
        }
    }

    public final View N(boolean z2) {
        return this.f6232l ? P(0, z2, p()) : P(p() - 1, z2, -1);
    }

    public final View O(boolean z2) {
        return this.f6232l ? P(p() - 1, z2, -1) : P(0, z2, p());
    }

    public final View P(int i5, boolean z2, int i6) {
        M();
        int i7 = z2 ? 24579 : 320;
        return this.f6229h == 0 ? this.f5227c.f(i5, i6, i7, 320) : this.f5228d.f(i5, i6, i7, 320);
    }

    public void Q(boolean z2) {
        a(null);
        if (this.f6233m == z2) {
            return;
        }
        this.f6233m = z2;
        H();
    }

    @Override // a1.t
    public final void a(String str) {
        RecyclerView recyclerView;
        if (this.f6235o != null || (recyclerView = this.f5226b) == null) {
            return;
        }
        recyclerView.b(str);
    }

    @Override // a1.t
    public final boolean b() {
        return this.f6229h == 0;
    }

    @Override // a1.t
    public final boolean c() {
        return this.f6229h == 1;
    }

    @Override // a1.t
    public final int f(C c6) {
        return J(c6);
    }

    @Override // a1.t
    public final void g(C c6) {
        K(c6);
    }

    @Override // a1.t
    public final int h(C c6) {
        return L(c6);
    }

    @Override // a1.t
    public final int i(C c6) {
        return J(c6);
    }

    @Override // a1.t
    public final void j(C c6) {
        K(c6);
    }

    @Override // a1.t
    public final int k(C c6) {
        return L(c6);
    }

    @Override // a1.t
    public u l() {
        return new u(-2, -2);
    }

    @Override // a1.t
    public final boolean y() {
        return true;
    }

    @Override // a1.t
    public final void z(RecyclerView recyclerView) {
    }
}
