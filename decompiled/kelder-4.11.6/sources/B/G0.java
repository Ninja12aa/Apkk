package B;

import D.C0073c;
import D.C0091l;
import D.C0100p0;
import D.InterfaceC0084h0;
import D.Q0;
import D.Z0;
import D.a1;
import D.d1;
import X2.AbstractC0276l;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import t.C1737a;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public abstract class G0 {

    /* renamed from: d, reason: collision with root package name */
    public a1 f101d;

    /* renamed from: e, reason: collision with root package name */
    public a1 f102e;

    /* renamed from: f, reason: collision with root package name */
    public a1 f103f;

    /* renamed from: g, reason: collision with root package name */
    public C0091l f104g;

    /* renamed from: h, reason: collision with root package name */
    public a1 f105h;

    /* renamed from: i, reason: collision with root package name */
    public Rect f106i;

    /* renamed from: k, reason: collision with root package name */
    public D.F f107k;

    /* renamed from: l, reason: collision with root package name */
    public D.F f108l;

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f98a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final Object f99b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public int f100c = 2;
    public Matrix j = new Matrix();

    /* renamed from: m, reason: collision with root package name */
    public Q0 f109m = Q0.a();

    /* renamed from: n, reason: collision with root package name */
    public Q0 f110n = Q0.a();

    public G0(a1 a1Var) {
        this.f102e = a1Var;
        this.f103f = a1Var;
    }

    public final boolean A(int i5) {
        Size size;
        int t3 = ((InterfaceC0084h0) this.f103f).t(-1);
        if (t3 != -1 && t3 == i5) {
            return false;
        }
        Z0 l6 = l(this.f102e);
        InterfaceC0084h0 interfaceC0084h0 = (InterfaceC0084h0) l6.b();
        int t6 = interfaceC0084h0.t(-1);
        if (t6 == -1 || t6 != i5) {
            M m6 = (M) l6;
            switch (m6.f121a) {
                case 0:
                    m6.f122b.x(InterfaceC0084h0.j, Integer.valueOf(i5));
                    break;
                case 1:
                    m6.f122b.x(InterfaceC0084h0.j, Integer.valueOf(i5));
                    break;
                case 2:
                    C0073c c0073c = InterfaceC0084h0.j;
                    Integer valueOf = Integer.valueOf(i5);
                    C0100p0 c0100p0 = m6.f122b;
                    c0100p0.x(c0073c, valueOf);
                    c0100p0.x(InterfaceC0084h0.f1115k, Integer.valueOf(i5));
                    break;
                default:
                    m6.f122b.x(InterfaceC0084h0.j, Integer.valueOf(i5));
                    break;
            }
        }
        if (t6 != -1 && i5 != -1 && t6 != i5) {
            if (Math.abs(AbstractC0276l.b(i5) - AbstractC0276l.b(t6)) % 180 == 90 && (size = (Size) interfaceC0084h0.g(InterfaceC0084h0.f1117m, null)) != null) {
                M m7 = (M) l6;
                Size size2 = new Size(size.getHeight(), size.getWidth());
                switch (m7.f121a) {
                    case 0:
                        m7.f122b.x(InterfaceC0084h0.f1117m, size2);
                        break;
                    case 1:
                        m7.f122b.x(InterfaceC0084h0.f1117m, size2);
                        break;
                    case 2:
                        m7.f122b.x(InterfaceC0084h0.f1117m, size2);
                        break;
                    default:
                        throw new UnsupportedOperationException("setTargetResolution is not supported.");
                }
            }
        }
        this.f102e = l6.b();
        D.F d4 = d();
        if (d4 == null) {
            this.f103f = this.f102e;
            return true;
        }
        this.f103f = n(d4.k(), this.f101d, this.f105h);
        return true;
    }

    public void B(Rect rect) {
        this.f106i = rect;
    }

    public final void C(D.F f6) {
        y();
        synchronized (this.f99b) {
            try {
                D.F f7 = this.f107k;
                if (f6 == f7) {
                    this.f98a.remove(f7);
                    this.f107k = null;
                }
                D.F f8 = this.f108l;
                if (f6 == f8) {
                    this.f98a.remove(f8);
                    this.f108l = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f104g = null;
        this.f106i = null;
        this.f103f = this.f102e;
        this.f101d = null;
        this.f105h = null;
    }

    public final void D(List list) {
        if (list.isEmpty()) {
            return;
        }
        this.f109m = (Q0) list.get(0);
        if (list.size() > 1) {
            this.f110n = (Q0) list.get(1);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            for (D.X x6 : ((Q0) it.next()).b()) {
                if (x6.j == null) {
                    x6.j = getClass();
                }
            }
        }
    }

    public final void a(D.F f6, D.F f7, a1 a1Var, a1 a1Var2) {
        synchronized (this.f99b) {
            this.f107k = f6;
            this.f108l = f7;
            this.f98a.add(f6);
            if (f7 != null) {
                this.f98a.add(f7);
            }
        }
        this.f101d = a1Var;
        this.f105h = a1Var2;
        this.f103f = n(f6.k(), this.f101d, this.f105h);
        r();
    }

    public final int b() {
        return ((Integer) ((InterfaceC0084h0) this.f103f).g(InterfaceC0084h0.f1115k, -1)).intValue();
    }

    public final Size c() {
        C0091l c0091l = this.f104g;
        if (c0091l != null) {
            return c0091l.f1131a;
        }
        return null;
    }

    public final D.F d() {
        D.F f6;
        synchronized (this.f99b) {
            f6 = this.f107k;
        }
        return f6;
    }

    public final D.C e() {
        synchronized (this.f99b) {
            try {
                D.F f6 = this.f107k;
                if (f6 == null) {
                    return D.C.f895a;
                }
                return f6.l();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String f() {
        D.F d4 = d();
        v0.e.f(d4, "No camera attached to use case: " + this);
        return d4.k().f();
    }

    public abstract a1 g(boolean z2, d1 d1Var);

    public final String h() {
        String str = (String) this.f103f.g(I.l.f2101E, "<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(str);
        return str;
    }

    public final int i(D.F f6, boolean z2) {
        int g2 = f6.k().g(((InterfaceC0084h0) this.f103f).t(0));
        return (f6.i() || !z2) ? g2 : F.s.h(-g2);
    }

    public final D.F j() {
        D.F f6;
        synchronized (this.f99b) {
            f6 = this.f108l;
        }
        return f6;
    }

    public Set k() {
        return Collections.EMPTY_SET;
    }

    public abstract Z0 l(D.S s6);

    public final boolean m(D.F f6) {
        int intValue = ((Integer) ((InterfaceC0084h0) this.f103f).g(InterfaceC0084h0.f1116l, -1)).intValue();
        if (intValue == -1 || intValue == 0) {
            return false;
        }
        if (intValue == 1) {
            return true;
        }
        if (intValue == 2) {
            return f6.k().c() == 0;
        }
        throw new AssertionError(android.support.v4.media.session.a.l(intValue, "Unknown mirrorMode: "));
    }

    public final a1 n(D.D d4, a1 a1Var, a1 a1Var2) {
        C0100p0 s6;
        if (a1Var2 != null) {
            s6 = C0100p0.v(a1Var2);
            s6.f1185S.remove(I.l.f2101E);
        } else {
            s6 = C0100p0.s();
        }
        boolean h6 = this.f102e.h(InterfaceC0084h0.f1114i);
        TreeMap treeMap = s6.f1185S;
        if (h6 || this.f102e.h(InterfaceC0084h0.f1117m)) {
            C0073c c0073c = InterfaceC0084h0.f1121q;
            if (treeMap.containsKey(c0073c)) {
                treeMap.remove(c0073c);
            }
        }
        a1 a1Var3 = this.f102e;
        C0073c c0073c2 = InterfaceC0084h0.f1121q;
        if (a1Var3.h(c0073c2)) {
            C0073c c0073c3 = InterfaceC0084h0.f1119o;
            if (treeMap.containsKey(c0073c3) && ((P.b) this.f102e.f(c0073c2)).f2834b != null) {
                treeMap.remove(c0073c3);
            }
        }
        Iterator it = this.f102e.c().iterator();
        while (it.hasNext()) {
            D.S.l(s6, s6, this.f102e, (C0073c) it.next());
        }
        if (a1Var != null) {
            for (C0073c c0073c4 : a1Var.c()) {
                if (!c0073c4.f1059a.equals(I.l.f2101E.f1059a)) {
                    D.S.l(s6, s6, a1Var, c0073c4);
                }
            }
        }
        if (treeMap.containsKey(InterfaceC0084h0.f1117m)) {
            C0073c c0073c5 = InterfaceC0084h0.f1114i;
            if (treeMap.containsKey(c0073c5)) {
                treeMap.remove(c0073c5);
            }
        }
        C0073c c0073c6 = InterfaceC0084h0.f1121q;
        if (treeMap.containsKey(c0073c6)) {
            ((P.b) s6.f(c0073c6)).getClass();
        }
        return t(d4, l(s6));
    }

    public final void o() {
        this.f100c = 1;
        q();
    }

    public final void p() {
        Iterator it = this.f98a.iterator();
        while (it.hasNext()) {
            ((F0) it.next()).o(this);
        }
    }

    public final void q() {
        int j = AbstractC1781v.j(this.f100c);
        HashSet hashSet = this.f98a;
        if (j == 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((F0) it.next()).c(this);
            }
        } else {
            if (j != 1) {
                return;
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ((F0) it2.next()).e(this);
            }
        }
    }

    public abstract a1 t(D.D d4, Z0 z02);

    public abstract C0091l w(C1737a c1737a);

    public abstract C0091l x(C0091l c0091l, C0091l c0091l2);

    public void z(Matrix matrix) {
        this.j = new Matrix(matrix);
    }

    public void r() {
    }

    public void s() {
    }

    public void u() {
    }

    public void v() {
    }

    public void y() {
    }
}
