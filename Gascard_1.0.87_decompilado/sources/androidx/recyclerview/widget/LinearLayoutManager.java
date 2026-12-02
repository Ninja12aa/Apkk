package androidx.recyclerview.widget;

import B.AbstractC0025m0;
import B0.AbstractC0050m;
import L0.C;
import L0.C0124k;
import L0.C0125l;
import L0.s;
import L0.t;
import O2.U0;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import io.sentry.util.g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class LinearLayoutManager extends s {

    /* renamed from: h, reason: collision with root package name */
    public final int f6091h;

    /* renamed from: i, reason: collision with root package name */
    public g f6092i;
    public final AbstractC0050m j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f6093k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f6094l = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6095m = false;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f6096n = true;

    /* renamed from: o, reason: collision with root package name */
    public C0125l f6097o = null;

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        this.f6091h = 1;
        this.f6093k = false;
        C0124k c0124k = new C0124k(0);
        c0124k.f1838b = -1;
        c0124k.f1839c = Integer.MIN_VALUE;
        c0124k.f1840d = false;
        c0124k.f1841e = false;
        C0124k w6 = s.w(context, attributeSet, i6, i7);
        int i8 = w6.f1838b;
        if (i8 != 0 && i8 != 1) {
            throw new IllegalArgumentException(AbstractC0025m0.i(i8, "invalid orientation:"));
        }
        a(null);
        if (i8 != this.f6091h || this.j == null) {
            this.j = AbstractC0050m.c(this, i8);
            this.f6091h = i8;
            H();
        }
        boolean z3 = w6.f1840d;
        a(null);
        if (z3 != this.f6093k) {
            this.f6093k = z3;
            H();
        }
        Q(w6.f1841e);
    }

    @Override // L0.s
    public final void A(AccessibilityEvent accessibilityEvent) {
        super.A(accessibilityEvent);
        if (p() > 0) {
            View P6 = P(0, p(), false);
            if (P6 == null) {
                accessibilityEvent.setFromIndex(-1);
                View P7 = P(p() - 1, -1, false);
                if (P7 == null) {
                    accessibilityEvent.setToIndex(-1);
                    return;
                } else {
                    ((t) P7.getLayoutParams()).getClass();
                    throw null;
                }
            }
            ((t) P6.getLayoutParams()).getClass();
            throw null;
        }
    }

    @Override // L0.s
    public final void B(Parcelable parcelable) {
        if (parcelable instanceof C0125l) {
            this.f6097o = (C0125l) parcelable;
            H();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [L0.l, android.os.Parcelable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [L0.l, android.os.Parcelable, java.lang.Object] */
    @Override // L0.s
    public final Parcelable C() {
        C0125l c0125l = this.f6097o;
        if (c0125l != null) {
            ?? obj = new Object();
            obj.f1842H = c0125l.f1842H;
            obj.f1843L = c0125l.f1843L;
            obj.f1844M = c0125l.f1844M;
            return obj;
        }
        ?? obj2 = new Object();
        if (p() > 0) {
            M();
            boolean z3 = this.f6094l;
            obj2.f1844M = z3;
            int i6 = 0;
            if (z3) {
                if (!z3) {
                    i6 = p() - 1;
                }
                View o6 = o(i6);
                obj2.f1843L = this.j.g() - this.j.e(o6);
                s.v(o6);
                throw null;
            }
            if (z3) {
                i6 = p() - 1;
            }
            s.v(o(i6));
            throw null;
        }
        obj2.f1842H = -1;
        return obj2;
    }

    public final int J(C c6) {
        if (p() == 0) {
            return 0;
        }
        M();
        boolean z3 = !this.f6096n;
        return U0.a(c6, this.j, O(z3), N(z3), this, this.f6096n);
    }

    public final void K(C c6) {
        if (p() != 0) {
            M();
            boolean z3 = !this.f6096n;
            View O6 = O(z3);
            View N6 = N(z3);
            if (p() != 0 && c6.a() != 0 && O6 != null && N6 != null) {
                ((t) O6.getLayoutParams()).getClass();
                throw null;
            }
        }
    }

    public final int L(C c6) {
        if (p() == 0) {
            return 0;
        }
        M();
        boolean z3 = !this.f6096n;
        return U0.b(c6, this.j, O(z3), N(z3), this, this.f6096n);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [io.sentry.util.g, java.lang.Object] */
    public final void M() {
        if (this.f6092i == null) {
            this.f6092i = new Object();
        }
    }

    public final View N(boolean z3) {
        if (this.f6094l) {
            return P(0, p(), z3);
        }
        return P(p() - 1, -1, z3);
    }

    public final View O(boolean z3) {
        if (this.f6094l) {
            return P(p() - 1, -1, z3);
        }
        return P(0, p(), z3);
    }

    public final View P(int i6, int i7, boolean z3) {
        int i8;
        M();
        if (z3) {
            i8 = 24579;
        } else {
            i8 = 320;
        }
        if (this.f6091h == 0) {
            return this.f1852c.z(i6, i7, i8, 320);
        }
        return this.f1853d.z(i6, i7, i8, 320);
    }

    public void Q(boolean z3) {
        a(null);
        if (this.f6095m == z3) {
            return;
        }
        this.f6095m = z3;
        H();
    }

    @Override // L0.s
    public final void a(String str) {
        RecyclerView recyclerView;
        if (this.f6097o == null && (recyclerView = this.f1851b) != null) {
            recyclerView.b(str);
        }
    }

    @Override // L0.s
    public final boolean b() {
        if (this.f6091h == 0) {
            return true;
        }
        return false;
    }

    @Override // L0.s
    public final boolean c() {
        if (this.f6091h == 1) {
            return true;
        }
        return false;
    }

    @Override // L0.s
    public final int f(C c6) {
        return J(c6);
    }

    @Override // L0.s
    public final void g(C c6) {
        K(c6);
    }

    @Override // L0.s
    public final int h(C c6) {
        return L(c6);
    }

    @Override // L0.s
    public final int i(C c6) {
        return J(c6);
    }

    @Override // L0.s
    public final void j(C c6) {
        K(c6);
    }

    @Override // L0.s
    public final int k(C c6) {
        return L(c6);
    }

    @Override // L0.s
    public t l() {
        return new t(-2, -2);
    }

    @Override // L0.s
    public final boolean y() {
        return true;
    }

    @Override // L0.s
    public final void z(RecyclerView recyclerView) {
    }
}
