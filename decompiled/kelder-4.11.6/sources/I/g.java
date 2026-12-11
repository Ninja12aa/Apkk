package I;

import B.AbstractC0020i;
import B.B0;
import B.C0013e0;
import B.G0;
import B.InterfaceC0027o;
import B.M;
import B.l0;
import B.r0;
import D.C;
import D.C0069a;
import D.C0073c;
import D.C0080f0;
import D.C0091l;
import D.C0093m;
import D.C0100p0;
import D.C0111v0;
import D.C0116y;
import D.C0117y0;
import D.D;
import D.F;
import D.InterfaceC0112w;
import D.J0;
import D.K0;
import D.Q0;
import D.S;
import D.a1;
import D.c1;
import D.d1;
import F.s;
import H1.u;
import X2.AbstractC0356y2;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import n.C1610n;
import t.C1737a;
import u.AbstractC1781v;
import u.V;

/* loaded from: classes.dex */
public final class g implements InterfaceC0027o {

    /* renamed from: S, reason: collision with root package name */
    public final F f2070S;

    /* renamed from: T, reason: collision with root package name */
    public final F f2071T;

    /* renamed from: U, reason: collision with root package name */
    public final n2.g f2072U;

    /* renamed from: V, reason: collision with root package name */
    public final V f2073V;

    /* renamed from: W, reason: collision with root package name */
    public final a f2074W;

    /* renamed from: X, reason: collision with root package name */
    public final ArrayList f2075X;

    /* renamed from: Y, reason: collision with root package name */
    public final ArrayList f2076Y;

    /* renamed from: Z, reason: collision with root package name */
    public final C1610n f2077Z;

    /* renamed from: a0, reason: collision with root package name */
    public J3.c f2078a0;

    /* renamed from: b0, reason: collision with root package name */
    public List f2079b0;

    /* renamed from: c0, reason: collision with root package name */
    public final C0116y f2080c0;

    /* renamed from: d0, reason: collision with root package name */
    public final Object f2081d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f2082e0;

    /* renamed from: f0, reason: collision with root package name */
    public S f2083f0;

    /* renamed from: g0, reason: collision with root package name */
    public G0 f2084g0;

    /* renamed from: h0, reason: collision with root package name */
    public Q.d f2085h0;

    /* renamed from: i0, reason: collision with root package name */
    public final J0 f2086i0;

    /* renamed from: j0, reason: collision with root package name */
    public final K0 f2087j0;

    /* renamed from: k0, reason: collision with root package name */
    public final K0 f2088k0;

    /* renamed from: l0, reason: collision with root package name */
    public final l0 f2089l0;
    public final l0 m0;

    public g(F f6, F f7, K0 k02, K0 k03, C1610n c1610n, n2.g gVar, V v3) {
        l0 l0Var = l0.f229a;
        this.f2075X = new ArrayList();
        this.f2076Y = new ArrayList();
        this.f2079b0 = Collections.EMPTY_LIST;
        this.f2081d0 = new Object();
        this.f2082e0 = true;
        this.f2083f0 = null;
        this.f2070S = f6;
        this.f2071T = f7;
        this.f2089l0 = l0Var;
        this.m0 = l0Var;
        this.f2077Z = c1610n;
        this.f2072U = gVar;
        this.f2073V = v3;
        C0116y c0116y = k02.f929c;
        this.f2080c0 = c0116y;
        c0116y.k();
        this.f2086i0 = new J0(f6.l());
        this.f2087j0 = k02;
        this.f2088k0 = k03;
        this.f2074W = s(k02, k03);
    }

    public static Matrix o(Rect rect, Size size) {
        v0.e.b(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    public static a s(K0 k02, K0 k03) {
        StringBuilder sb = new StringBuilder();
        sb.append(k02.f1077a.f());
        sb.append(k03 == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : k03.f1077a.f());
        return new a(sb.toString(), k02.f929c.f1191S);
    }

    public static HashMap t(ArrayList arrayList, d1 d1Var, V v3) {
        a1 g2;
        HashMap hashMap = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            G0 g02 = (G0) it.next();
            if (g02 instanceof Q.d) {
                Q.d dVar = (Q.d) g02;
                a1 g6 = new M(2).d().g(false, d1Var);
                if (g6 == null) {
                    g2 = null;
                } else {
                    C0100p0 v4 = C0100p0.v(g6);
                    v4.f1185S.remove(l.f2102F);
                    g2 = ((A.g) dVar.l(v4)).b();
                }
            } else {
                g2 = g02.g(false, d1Var);
            }
            a1 g7 = g02.g(true, v3);
            f fVar = new f();
            fVar.f2068a = g2;
            fVar.f2069b = g7;
            hashMap.put(g02, fVar);
        }
        return hashMap;
    }

    public static boolean x(C0091l c0091l, Q0 q0) {
        C0111v0 c0111v0 = q0.f976g.f953b;
        C1737a c1737a = c0091l.f1134d;
        if (c1737a.c().size() != q0.f976g.f953b.c().size()) {
            return true;
        }
        for (C0073c c0073c : c1737a.c()) {
            if (!c0111v0.f1185S.containsKey(c0073c) || !Objects.equals(c0111v0.f(c0073c), c1737a.f(c0073c))) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList z(ArrayList arrayList, List list) {
        ArrayList arrayList2 = new ArrayList(list);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((G0) it.next()).getClass();
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                throw AbstractC0020i.h(it2);
            }
        }
        return arrayList2;
    }

    public final void A(LinkedHashSet linkedHashSet, boolean z2) {
        int i5;
        int i6;
        HashMap hashMap;
        C0091l c0091l;
        C1737a c1737a;
        boolean z6;
        synchronized (this.f2081d0) {
            w();
            synchronized (this.f2081d0) {
                try {
                    i5 = 0;
                    if (!this.f2079b0.isEmpty()) {
                        Iterator it = linkedHashSet.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z6 = false;
                                break;
                            }
                            G0 g02 = (G0) it.next();
                            if (g02 instanceof C0013e0) {
                                a1 a1Var = g02.f103f;
                                C0073c c0073c = C0080f0.f1103X;
                                if (a1Var.h(c0073c)) {
                                    Integer num = (Integer) a1Var.f(c0073c);
                                    num.getClass();
                                    if (num.intValue() == 1) {
                                        z6 = true;
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        if (z6) {
                            throw new IllegalArgumentException("Ultra HDR image capture does not support for use with CameraEffect.");
                        }
                    }
                } finally {
                }
            }
            if (!z2) {
                w();
            }
            Q.d q2 = q(linkedHashSet, z2);
            G0 h6 = h(linkedHashSet, q2);
            ArrayList arrayList = new ArrayList(linkedHashSet);
            if (h6 != null) {
                arrayList.add(h6);
            }
            if (q2 != null) {
                arrayList.add(q2);
                arrayList.removeAll(q2.f2898p.f2914S);
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList2.removeAll(this.f2076Y);
            ArrayList arrayList3 = new ArrayList(arrayList);
            arrayList3.retainAll(this.f2076Y);
            ArrayList arrayList4 = new ArrayList(this.f2076Y);
            arrayList4.removeAll(arrayList);
            HashMap t3 = t(arrayList2, (d1) this.f2080c0.g(InterfaceC0112w.f1186a, d1.f1078a), this.f2073V);
            Map map = Collections.EMPTY_MAP;
            try {
                synchronized (this.f2081d0) {
                    try {
                        i6 = this.f2077Z.f11189a == 2 ? 1 : 0;
                    } finally {
                    }
                }
                HashMap p6 = p(i6, this.f2070S.k(), arrayList2, arrayList3, t3);
                if (this.f2071T != null) {
                    synchronized (this.f2081d0) {
                        try {
                            if (this.f2077Z.f11189a == 2) {
                                i5 = 1;
                            }
                        } finally {
                        }
                    }
                    F f6 = this.f2071T;
                    Objects.requireNonNull(f6);
                    int i7 = i5;
                    hashMap = p6;
                    map = p(i7, f6.k(), arrayList2, arrayList3, t3);
                } else {
                    hashMap = p6;
                }
                B(hashMap, arrayList);
                ArrayList z7 = z(arrayList, this.f2079b0);
                ArrayList arrayList5 = new ArrayList(linkedHashSet);
                arrayList5.removeAll(arrayList);
                ArrayList z8 = z(arrayList5, z7);
                if (z8.size() > 0) {
                    B5.a.h("CameraUseCaseAdapter", "Unused effects: " + z8);
                }
                Iterator it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    ((G0) it2.next()).C(this.f2070S);
                }
                this.f2070S.f(arrayList4);
                if (this.f2071T != null) {
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        G0 g03 = (G0) it3.next();
                        F f7 = this.f2071T;
                        Objects.requireNonNull(f7);
                        g03.C(f7);
                    }
                    F f8 = this.f2071T;
                    Objects.requireNonNull(f8);
                    f8.f(arrayList4);
                }
                if (arrayList4.isEmpty()) {
                    Iterator it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        G0 g04 = (G0) it4.next();
                        if (hashMap.containsKey(g04) && (c1737a = (c0091l = (C0091l) hashMap.get(g04)).f1134d) != null && x(c0091l, g04.f109m)) {
                            g04.f104g = g04.w(c1737a);
                            if (this.f2082e0) {
                                this.f2070S.h(g04);
                                F f9 = this.f2071T;
                                if (f9 != null) {
                                    f9.h(g04);
                                }
                            }
                        }
                    }
                }
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    G0 g05 = (G0) it5.next();
                    f fVar = (f) t3.get(g05);
                    Objects.requireNonNull(fVar);
                    F f10 = this.f2071T;
                    if (f10 != null) {
                        g05.a(this.f2070S, f10, fVar.f2068a, fVar.f2069b);
                        C0091l c0091l2 = (C0091l) hashMap.get(g05);
                        c0091l2.getClass();
                        g05.f104g = g05.x(c0091l2, (C0091l) map.get(g05));
                    } else {
                        g05.a(this.f2070S, null, fVar.f2068a, fVar.f2069b);
                        C0091l c0091l3 = (C0091l) hashMap.get(g05);
                        c0091l3.getClass();
                        g05.f104g = g05.x(c0091l3, null);
                    }
                }
                if (this.f2082e0) {
                    this.f2070S.g(arrayList2);
                    F f11 = this.f2071T;
                    if (f11 != null) {
                        f11.g(arrayList2);
                    }
                }
                Iterator it6 = arrayList2.iterator();
                while (it6.hasNext()) {
                    ((G0) it6.next()).q();
                }
                this.f2075X.clear();
                this.f2075X.addAll(linkedHashSet);
                this.f2076Y.clear();
                this.f2076Y.addAll(arrayList);
                this.f2084g0 = h6;
                this.f2085h0 = q2;
            } catch (IllegalArgumentException e6) {
                if (!z2) {
                    w();
                    if (this.f2077Z.f11189a != 2) {
                        A(linkedHashSet, true);
                        return;
                    }
                }
                throw e6;
            }
        }
    }

    public final void B(HashMap hashMap, ArrayList arrayList) {
        synchronized (this.f2081d0) {
            try {
                if (this.f2078a0 != null && !arrayList.isEmpty()) {
                    boolean z2 = this.f2070S.k().c() == 0;
                    Rect j = this.f2070S.l().j();
                    Rational rational = (Rational) this.f2078a0.f2167T;
                    D k6 = this.f2070S.k();
                    this.f2078a0.getClass();
                    int g2 = k6.g(0);
                    this.f2078a0.getClass();
                    HashMap a3 = AbstractC0356y2.a(j, z2, rational, g2, hashMap);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        G0 g02 = (G0) it.next();
                        Rect rect = (Rect) a3.get(g02);
                        rect.getClass();
                        g02.B(rect);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    G0 g03 = (G0) it2.next();
                    Rect j6 = this.f2070S.l().j();
                    C0091l c0091l = (C0091l) hashMap.get(g03);
                    c0091l.getClass();
                    g03.z(o(j6, c0091l.f1131a));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // B.InterfaceC0027o
    public final C a() {
        return this.f2086i0;
    }

    @Override // B.InterfaceC0027o
    public final D b() {
        return this.f2087j0;
    }

    public final void c(List list) {
        synchronized (this.f2081d0) {
            try {
                this.f2070S.n(this.f2080c0);
                F f6 = this.f2071T;
                if (f6 != null) {
                    f6.n(this.f2080c0);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.f2075X);
                linkedHashSet.addAll(list);
                try {
                    A(linkedHashSet, this.f2071T != null);
                } catch (IllegalArgumentException e6) {
                    throw new e(e6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        synchronized (this.f2081d0) {
            try {
                if (!this.f2082e0) {
                    if (!this.f2076Y.isEmpty()) {
                        this.f2070S.n(this.f2080c0);
                        F f6 = this.f2071T;
                        if (f6 != null) {
                            f6.n(this.f2080c0);
                        }
                    }
                    this.f2070S.g(this.f2076Y);
                    F f7 = this.f2071T;
                    if (f7 != null) {
                        f7.g(this.f2076Y);
                    }
                    synchronized (this.f2081d0) {
                        try {
                            if (this.f2083f0 != null) {
                                this.f2070S.l().f(this.f2083f0);
                            }
                        } finally {
                        }
                    }
                    Iterator it = this.f2076Y.iterator();
                    while (it.hasNext()) {
                        ((G0) it.next()).q();
                    }
                    this.f2082e0 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final G0 h(LinkedHashSet linkedHashSet, Q.d dVar) {
        boolean z2;
        boolean z6;
        G0 g02;
        synchronized (this.f2081d0) {
            try {
                ArrayList arrayList = new ArrayList(linkedHashSet);
                if (dVar != null) {
                    arrayList.add(dVar);
                    arrayList.removeAll(dVar.f2898p.f2914S);
                }
                synchronized (this.f2081d0) {
                    z2 = false;
                    z6 = ((Integer) this.f2080c0.g(InterfaceC0112w.f1187b, 0)).intValue() == 1;
                }
                if (z6) {
                    Iterator it = arrayList.iterator();
                    boolean z7 = false;
                    boolean z8 = false;
                    while (it.hasNext()) {
                        G0 g03 = (G0) it.next();
                        if (!(g03 instanceof r0) && !(g03 instanceof Q.d)) {
                            if (g03 instanceof C0013e0) {
                                z7 = true;
                            }
                        }
                        z8 = true;
                    }
                    if (!z7 || z8) {
                        Iterator it2 = arrayList.iterator();
                        boolean z9 = false;
                        while (it2.hasNext()) {
                            G0 g04 = (G0) it2.next();
                            if (!(g04 instanceof r0) && !(g04 instanceof Q.d)) {
                                if (g04 instanceof C0013e0) {
                                    z9 = true;
                                }
                            }
                            z2 = true;
                        }
                        if (z2 && !z9) {
                            G0 g05 = this.f2084g0;
                            if (g05 instanceof C0013e0) {
                                g02 = g05;
                            } else {
                                M m6 = new M(1);
                                m6.f122b.x(l.f2101E, "ImageCapture-Extra");
                                g02 = m6.c();
                            }
                        }
                    } else {
                        G0 g06 = this.f2084g0;
                        if (!(g06 instanceof r0)) {
                            M m7 = new M(2);
                            m7.f122b.x(l.f2101E, "Preview-Extra");
                            r0 d4 = m7.d();
                            d4.F(new u(6));
                            g02 = d4;
                        }
                    }
                }
                g02 = null;
            } finally {
            }
        }
        return g02;
    }

    public final HashMap p(int i5, D d4, ArrayList arrayList, ArrayList arrayList2, HashMap hashMap) {
        n2.g gVar;
        Rect rect;
        boolean z2;
        ArrayList arrayList3 = new ArrayList();
        String f6 = d4.f();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        Iterator it = arrayList2.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            gVar = this.f2072U;
            if (!hasNext) {
                break;
            }
            G0 g02 = (G0) it.next();
            int p6 = g02.f103f.p();
            Size c6 = g02.c();
            u.r0 r0Var = (u.r0) ((HashMap) gVar.f11324T).get(f6);
            C0093m b2 = r0Var != null ? C0093m.b(i5, p6, c6, r0Var.i(p6)) : null;
            int p7 = g02.f103f.p();
            Size c7 = g02.c();
            C0091l c0091l = g02.f104g;
            c0091l.getClass();
            C0069a c0069a = new C0069a(b2, p7, c7, c0091l.f1132b, Q.d.I(g02), g02.f104g.f1134d, (Range) g02.f103f.g(a1.f1054x, null));
            arrayList3.add(c0069a);
            hashMap3.put(c0069a, g02);
            hashMap2.put(g02, g02.f104g);
        }
        if (!arrayList.isEmpty()) {
            HashMap hashMap4 = new HashMap();
            HashMap hashMap5 = new HashMap();
            try {
                rect = this.f2070S.l().j();
            } catch (NullPointerException unused) {
                rect = null;
            }
            B0 b02 = new B0(d4, rect != null ? s.e(rect) : null);
            Iterator it2 = arrayList.iterator();
            boolean z6 = false;
            while (it2.hasNext()) {
                G0 g03 = (G0) it2.next();
                f fVar = (f) hashMap.get(g03);
                a1 n4 = g03.n(d4, fVar.f2068a, fVar.f2069b);
                hashMap4.put(n4, g03);
                hashMap5.put(n4, b02.u(n4));
                a1 a1Var = g03.f103f;
                if (a1Var instanceof C0117y0) {
                    z6 = ((C0117y0) a1Var).r() == 2;
                }
            }
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z2 = false;
                    break;
                }
                G0 g04 = (G0) it3.next();
                if (g04 != null) {
                    if (g04.f103f.h(a1.f1046A)) {
                        if (g04.f103f.i() == c1.f1067V) {
                            z2 = true;
                            break;
                        }
                    } else {
                        Log.e("CameraUseCaseAdapter", g04 + " UseCase does not have capture type.");
                    }
                }
            }
            gVar.getClass();
            v0.e.b(!hashMap5.isEmpty(), "No new use cases to be bound.");
            u.r0 r0Var2 = (u.r0) ((HashMap) gVar.f11324T).get(f6);
            if (r0Var2 == null) {
                throw new IllegalArgumentException(AbstractC1781v.d("No such camera id in supported combination list: ", f6));
            }
            Pair g2 = r0Var2.g(i5, arrayList3, hashMap5, z6, z2);
            for (Map.Entry entry : hashMap4.entrySet()) {
                hashMap2.put((G0) entry.getValue(), (C0091l) ((Map) g2.first).get(entry.getKey()));
            }
            for (Map.Entry entry2 : ((Map) g2.second).entrySet()) {
                if (hashMap3.containsKey(entry2.getKey())) {
                    hashMap2.put((G0) hashMap3.get(entry2.getKey()), (C0091l) entry2.getValue());
                }
            }
        }
        return hashMap2;
    }

    public final Q.d q(LinkedHashSet linkedHashSet, boolean z2) {
        boolean z6;
        synchronized (this.f2081d0) {
            try {
                HashSet u3 = u(linkedHashSet, z2);
                if (u3.size() < 2) {
                    w();
                    return null;
                }
                Q.d dVar = this.f2085h0;
                if (dVar != null && dVar.f2898p.f2914S.equals(u3)) {
                    Q.d dVar2 = this.f2085h0;
                    Objects.requireNonNull(dVar2);
                    return dVar2;
                }
                int[] iArr = {1, 2, 4};
                HashSet hashSet = new HashSet();
                Iterator it = u3.iterator();
                while (it.hasNext()) {
                    G0 g02 = (G0) it.next();
                    for (int i5 = 0; i5 < 3; i5++) {
                        int i6 = iArr[i5];
                        Iterator it2 = g02.k().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z6 = false;
                                break;
                            }
                            int intValue = ((Integer) it2.next()).intValue();
                            if ((i6 & intValue) == intValue) {
                                z6 = true;
                                break;
                            }
                        }
                        if (z6) {
                            if (hashSet.contains(Integer.valueOf(i6))) {
                                return null;
                            }
                            hashSet.add(Integer.valueOf(i6));
                        }
                    }
                }
                return new Q.d(this.f2070S, this.f2071T, this.f2089l0, this.m0, u3, this.f2073V);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r() {
        synchronized (this.f2081d0) {
            try {
                if (this.f2082e0) {
                    this.f2070S.f(new ArrayList(this.f2076Y));
                    F f6 = this.f2071T;
                    if (f6 != null) {
                        f6.f(new ArrayList(this.f2076Y));
                    }
                    synchronized (this.f2081d0) {
                        C l6 = this.f2070S.l();
                        this.f2083f0 = l6.b();
                        l6.g();
                    }
                    this.f2082e0 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final HashSet u(LinkedHashSet linkedHashSet, boolean z2) {
        int i5;
        HashSet hashSet = new HashSet();
        synchronized (this.f2081d0) {
            Iterator it = this.f2079b0.iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    throw null;
                }
                throw new ClassCastException();
            }
            i5 = z2 ? 3 : 0;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            G0 g02 = (G0) it2.next();
            v0.e.b(!(g02 instanceof Q.d), "Only support one level of sharing for now.");
            Iterator it3 = g02.k().iterator();
            while (true) {
                if (it3.hasNext()) {
                    int intValue = ((Integer) it3.next()).intValue();
                    if ((i5 & intValue) == intValue) {
                        hashSet.add(g02);
                        break;
                    }
                }
            }
        }
        return hashSet;
    }

    public final List v() {
        ArrayList arrayList;
        synchronized (this.f2081d0) {
            arrayList = new ArrayList(this.f2075X);
        }
        return arrayList;
    }

    public final void w() {
        synchronized (this.f2081d0) {
            this.f2080c0.k();
        }
    }

    public final void y(ArrayList arrayList) {
        synchronized (this.f2081d0) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f2075X);
            linkedHashSet.removeAll(arrayList);
            A(linkedHashSet, this.f2071T != null);
        }
    }
}
