package B;

import H.C0075g;
import H.C0085l;
import H.C0090n0;
import H.InterfaceC0074f0;
import H.InterfaceC0076g0;
import H.V0;
import H.W0;
import H.Z0;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class L0 {

    /* renamed from: d, reason: collision with root package name */
    public W0 f147d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f148e;

    /* renamed from: f, reason: collision with root package name */
    public HashSet f149f;

    /* renamed from: g, reason: collision with root package name */
    public W0 f150g;

    /* renamed from: h, reason: collision with root package name */
    public C0085l f151h;

    /* renamed from: i, reason: collision with root package name */
    public W0 f152i;
    public Rect j;

    /* renamed from: l, reason: collision with root package name */
    public H.E f154l;

    /* renamed from: m, reason: collision with root package name */
    public H.E f155m;

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f144a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final Object f145b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public J0 f146c = J0.INACTIVE;

    /* renamed from: k, reason: collision with root package name */
    public Matrix f153k = new Matrix();

    /* renamed from: n, reason: collision with root package name */
    public H.G0 f156n = H.G0.a();

    /* renamed from: o, reason: collision with root package name */
    public H.G0 f157o = H.G0.a();

    public L0(W0 w02) {
        this.f148e = w02;
        this.f150g = w02;
    }

    public void A(Rect rect) {
        this.j = rect;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, H.W0] */
    public final void B(H.E e5) {
        y();
        synchronized (this.f145b) {
            try {
                H.E e6 = this.f154l;
                if (e5 == e6) {
                    this.f144a.remove(e6);
                    this.f154l = null;
                }
                H.E e7 = this.f155m;
                if (e5 == e7) {
                    this.f144a.remove(e7);
                    this.f155m = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f151h = null;
        this.j = null;
        this.f150g = this.f148e;
        this.f147d = null;
        this.f152i = null;
    }

    public final void C(List list) {
        if (!list.isEmpty()) {
            this.f156n = (H.G0) list.get(0);
            if (list.size() > 1) {
                this.f157o = (H.G0) list.get(1);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                for (H.Y y2 : ((H.G0) it.next()).b()) {
                    if (y2.j == null) {
                        y2.j = getClass();
                    }
                }
            }
        }
    }

    public final void a(H.B0 b02, C0085l c0085l) {
        Range range = C0085l.f1337h;
        if (!range.equals(c0085l.f1342e)) {
            Range range2 = c0085l.f1342e;
            w0 w0Var = b02.f1134b;
            w0Var.getClass();
            ((C0090n0) w0Var.f328Q).r(H.S.j, range2);
            return;
        }
        synchronized (this.f145b) {
            try {
                H.E e5 = this.f154l;
                e5.getClass();
                ArrayList c6 = e5.m().j().c(AeFpsRangeQuirk.class);
                boolean z3 = true;
                if (c6.size() > 1) {
                    z3 = false;
                }
                AbstractC1394c.a("There should not have more than one AeFpsRangeQuirk.", z3);
                if (!c6.isEmpty()) {
                    Range range3 = ((AeFpsRangeLegacyQuirk) ((AeFpsRangeQuirk) c6.get(0))).f5745a;
                    if (range3 != null) {
                        range = range3;
                    }
                    w0 w0Var2 = b02.f1134b;
                    w0Var2.getClass();
                    ((C0090n0) w0Var2.f328Q).r(H.S.j, range);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(H.E e5, H.E e6, W0 w02, W0 w03) {
        synchronized (this.f145b) {
            this.f154l = e5;
            this.f155m = e6;
            this.f144a.add(e5);
            if (e6 != null) {
                this.f144a.add(e6);
            }
        }
        this.f147d = w02;
        this.f152i = w03;
        this.f150g = n(e5.m(), this.f147d, this.f152i);
        r();
    }

    public final H.E c() {
        H.E e5;
        synchronized (this.f145b) {
            e5 = this.f154l;
        }
        return e5;
    }

    public final H.B d() {
        synchronized (this.f145b) {
            try {
                H.E e5 = this.f154l;
                if (e5 == null) {
                    return H.B.f1142a;
                }
                return e5.n();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String e() {
        H.E c6 = c();
        AbstractC1394c.e("No camera attached to use case: " + this, c6);
        return c6.m().d();
    }

    public abstract W0 f(boolean z3, Z0 z02);

    public final String g() {
        String str = (String) this.f150g.h(L.l.f1741K, "<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(str);
        return str;
    }

    public final int h(H.E e5, boolean z3) {
        int f2 = e5.m().f(((InterfaceC0076g0) this.f150g).l());
        if (!e5.k() && z3) {
            return I.i.i(-f2);
        }
        return f2;
    }

    public final H.E i() {
        H.E e5;
        synchronized (this.f145b) {
            e5 = this.f155m;
        }
        return e5;
    }

    public Set j(H.C c6) {
        return null;
    }

    public Set k() {
        return Collections.EMPTY_SET;
    }

    public abstract V0 l(H.U u6);

    public final boolean m(H.E e5) {
        int intValue = ((Integer) ((InterfaceC0076g0) this.f150g).h(InterfaceC0076g0.f1318m, -1)).intValue();
        if (intValue != -1 && intValue != 0) {
            if (intValue == 1) {
                return true;
            }
            if (intValue == 2) {
                return e5.g();
            }
            throw new AssertionError(AbstractC0025m0.i(intValue, "Unknown mirrorMode: "));
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, H.z0, H.U] */
    public final W0 n(H.C c6, W0 w02, W0 w03) {
        C0090n0 k6;
        if (w03 != null) {
            k6 = C0090n0.p(w03);
            k6.f1367H.remove(L.l.f1741K);
        } else {
            k6 = C0090n0.k();
        }
        TreeMap treeMap = k6.f1367H;
        C0075g c0075g = InterfaceC0076g0.j;
        ?? r22 = this.f148e;
        if (r22.d(c0075g) || r22.d(InterfaceC0076g0.f1319n)) {
            C0075g c0075g2 = InterfaceC0076g0.f1323r;
            if (treeMap.containsKey(c0075g2)) {
                treeMap.remove(c0075g2);
            }
        }
        C0075g c0075g3 = InterfaceC0076g0.f1323r;
        if (r22.d(c0075g3)) {
            C0075g c0075g4 = InterfaceC0076g0.f1321p;
            if (treeMap.containsKey(c0075g4) && ((S.b) r22.b(c0075g3)).f4045b != null) {
                treeMap.remove(c0075g4);
            }
        }
        Iterator it = r22.e().iterator();
        while (it.hasNext()) {
            H.U.F(k6, k6, r22, (C0075g) it.next());
        }
        if (w02 != null) {
            for (C0075g c0075g5 : w02.e()) {
                if (!c0075g5.f1313a.equals(L.l.f1741K.f1313a)) {
                    H.U.F(k6, k6, w02, c0075g5);
                }
            }
        }
        if (treeMap.containsKey(InterfaceC0076g0.f1319n)) {
            C0075g c0075g6 = InterfaceC0076g0.j;
            if (treeMap.containsKey(c0075g6)) {
                treeMap.remove(c0075g6);
            }
        }
        C0075g c0075g7 = InterfaceC0076g0.f1323r;
        if (treeMap.containsKey(c0075g7)) {
            ((S.b) k6.b(c0075g7)).getClass();
        }
        E1.x.a("UseCase", "applyFeaturesToConfig: mFeatureGroup = " + this.f149f + ", this = " + this);
        HashSet<C.c> hashSet = this.f149f;
        if (hashSet != null) {
            int i6 = E.a.f767c;
            Range range = C0085l.f1337h;
            E.e eVar = E.f.f776c;
            E e5 = E.f107d;
            for (C.c cVar : hashSet) {
                if (cVar instanceof E.a) {
                    e5 = ((E.a) cVar).f768a;
                } else if (cVar instanceof E.c) {
                    E.c cVar2 = (E.c) cVar;
                    range = new Range(Integer.valueOf(cVar2.f771a), Integer.valueOf(cVar2.f772b));
                } else if (cVar instanceof E.f) {
                    eVar = ((E.f) cVar).f777a;
                }
            }
            if ((this instanceof t0) || L.g.z(this)) {
                k6.r(InterfaceC0074f0.f1312i, e5);
            }
            k6.r(W0.f1251z, range);
            int i7 = I0.f141a[eVar.ordinal()];
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 == 3) {
                        k6.r(W0.f1241E, 2);
                        k6.r(W0.f1242F, 0);
                    }
                } else {
                    k6.r(W0.f1241E, 0);
                    k6.r(W0.f1242F, 2);
                }
            } else {
                k6.r(W0.f1241E, 1);
                k6.r(W0.f1242F, 1);
            }
        }
        return t(c6, l(k6));
    }

    public final void o() {
        this.f146c = J0.ACTIVE;
        q();
    }

    public final void p() {
        Iterator it = this.f144a.iterator();
        while (it.hasNext()) {
            ((K0) it.next()).o(this);
        }
    }

    public final void q() {
        int ordinal = this.f146c.ordinal();
        HashSet hashSet = this.f144a;
        if (ordinal != 0) {
            if (ordinal == 1) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((K0) it.next()).e(this);
                }
                return;
            }
            return;
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            ((K0) it2.next()).c(this);
        }
    }

    public abstract W0 t(H.C c6, V0 v02);

    public abstract C0085l w(H.U u6);

    public abstract C0085l x(C0085l c0085l, C0085l c0085l2);

    public abstract void y();

    public void z(Matrix matrix) {
        this.f153k = new Matrix(matrix);
    }

    public void r() {
    }

    public void s() {
    }

    public void u() {
    }

    public void v() {
    }
}
