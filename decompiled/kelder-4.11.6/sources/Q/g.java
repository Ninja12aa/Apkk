package Q;

import B.C0013e0;
import B.F0;
import B.G0;
import B.J;
import B.m0;
import B.r0;
import D.F;
import D.InterfaceC0084h0;
import D.O0;
import D.Q0;
import D.W;
import D.X;
import D.a1;
import F.s;
import M.j;
import M.m;
import M.n;
import X2.AbstractC0294o;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import u.V;

/* loaded from: classes.dex */
public final class g implements F0 {

    /* renamed from: S, reason: collision with root package name */
    public final HashSet f2914S;

    /* renamed from: W, reason: collision with root package name */
    public final V f2918W;

    /* renamed from: X, reason: collision with root package name */
    public final F f2919X;

    /* renamed from: Y, reason: collision with root package name */
    public final F f2920Y;

    /* renamed from: a0, reason: collision with root package name */
    public final HashSet f2922a0;

    /* renamed from: b0, reason: collision with root package name */
    public final HashMap f2923b0;

    /* renamed from: c0, reason: collision with root package name */
    public final b f2924c0;

    /* renamed from: d0, reason: collision with root package name */
    public final b f2925d0;

    /* renamed from: T, reason: collision with root package name */
    public final HashMap f2915T = new HashMap();

    /* renamed from: U, reason: collision with root package name */
    public final HashMap f2916U = new HashMap();

    /* renamed from: V, reason: collision with root package name */
    public final HashMap f2917V = new HashMap();

    /* renamed from: Z, reason: collision with root package name */
    public final m0 f2921Z = new m0(2, this);

    public g(F f6, F f7, HashSet hashSet, V v3, J j) {
        this.f2919X = f6;
        this.f2920Y = f7;
        this.f2918W = v3;
        this.f2914S = hashSet;
        HashMap hashMap = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            G0 g02 = (G0) it.next();
            hashMap.put(g02, g02.n(f6.k(), null, g02.g(true, v3)));
        }
        this.f2923b0 = hashMap;
        HashSet hashSet2 = new HashSet(hashMap.values());
        this.f2922a0 = hashSet2;
        this.f2924c0 = new b(f6, hashSet2);
        if (this.f2920Y != null) {
            this.f2925d0 = new b(this.f2920Y, hashSet2);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            G0 g03 = (G0) it2.next();
            this.f2917V.put(g03, Boolean.FALSE);
            this.f2916U.put(g03, new f(f6, this, j));
        }
    }

    public static void q(n nVar, X x6, Q0 q0) {
        nVar.e();
        try {
            AbstractC0294o.a();
            nVar.b();
            m mVar = nVar.f2439l;
            Objects.requireNonNull(mVar);
            mVar.g(x6, new j(mVar, 0));
        } catch (W unused) {
            O0 o02 = q0.f975f;
            if (o02 != null) {
                o02.a(q0);
            }
        }
    }

    public static X r(G0 g02) {
        List b2 = g02 instanceof C0013e0 ? g02.f109m.b() : Collections.unmodifiableList(g02.f109m.f976g.f952a);
        v0.e.g(b2.size() <= 1, null);
        if (b2.size() == 1) {
            return (X) b2.get(0);
        }
        return null;
    }

    @Override // B.F0
    public final void c(G0 g02) {
        AbstractC0294o.a();
        if (t(g02)) {
            return;
        }
        this.f2917V.put(g02, Boolean.TRUE);
        X r6 = r(g02);
        if (r6 != null) {
            q(s(g02), r6, g02.f109m);
        }
    }

    @Override // B.F0
    public final void e(G0 g02) {
        AbstractC0294o.a();
        if (t(g02)) {
            this.f2917V.put(g02, Boolean.FALSE);
            n s6 = s(g02);
            AbstractC0294o.a();
            s6.b();
            s6.f2439l.a();
        }
    }

    @Override // B.F0
    public final void h(G0 g02) {
        AbstractC0294o.a();
        if (t(g02)) {
            n s6 = s(g02);
            X r6 = r(g02);
            if (r6 != null) {
                q(s6, r6, g02.f109m);
                return;
            }
            AbstractC0294o.a();
            s6.b();
            s6.f2439l.a();
        }
    }

    @Override // B.F0
    public final void o(G0 g02) {
        X r6;
        AbstractC0294o.a();
        n s6 = s(g02);
        if (t(g02) && (r6 = r(g02)) != null) {
            q(s6, r6, g02.f109m);
        }
    }

    public final O.b p(G0 g02, b bVar, F f6, n nVar, int i5, boolean z2) {
        boolean z6;
        Size size;
        int g2 = f6.k().g(i5);
        Matrix matrix = nVar.f2430b;
        RectF rectF = s.f1472a;
        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
        matrix.mapVectors(fArr);
        float f7 = fArr[0];
        float f8 = fArr[1];
        float f9 = fArr[2];
        float f10 = fArr[3];
        float f11 = (f8 * f10) + (f7 * f9);
        float f12 = (f7 * f10) - (f8 * f9);
        double sqrt = Math.sqrt((f8 * f8) + (f7 * f7)) * Math.sqrt((f10 * f10) + (f9 * f9));
        boolean z7 = ((float) Math.toDegrees(Math.atan2(((double) f12) / sqrt, ((double) f11) / sqrt))) > 0.0f;
        a1 a1Var = (a1) this.f2923b0.get(g02);
        Objects.requireNonNull(a1Var);
        nVar.f2430b.getValues(new float[9]);
        int h6 = s.h((int) Math.round(Math.atan2(r8[3], r8[0]) * 57.29577951308232d));
        bVar.getClass();
        boolean c6 = s.c(h6);
        Rect rect = nVar.f2432d;
        if (c6) {
            rect = new Rect(rect.top, rect.left, rect.bottom, rect.right);
            z6 = true;
        } else {
            z6 = false;
        }
        if (z2) {
            size = s.e(rect);
            Iterator it = bVar.b(a1Var).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Size e6 = s.e(b.a((Size) it.next(), size));
                if (!b.c(e6, size)) {
                    size = e6;
                    break;
                }
            }
        } else {
            Size e7 = s.e(rect);
            List b2 = bVar.b(a1Var);
            Iterator it2 = b2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    Iterator it3 = b2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            size = e7;
                            break;
                        }
                        Size size2 = (Size) it3.next();
                        if (!b.c(size2, e7)) {
                            size = size2;
                            break;
                        }
                    }
                } else {
                    Size size3 = (Size) it2.next();
                    Rational rational = F.b.f1422a;
                    Size size4 = L.b.f2324c;
                    if (!F.b.a(e7, rational, size4)) {
                        rational = F.b.f1424c;
                        if (!F.b.a(e7, rational, size4)) {
                            rational = b.g(e7);
                        }
                    }
                    if (!bVar.d(rational, size3) && !b.c(size3, e7)) {
                        size = size3;
                        break;
                    }
                }
            }
            rect = b.a(e7, size);
        }
        Pair pair = new Pair(rect, size);
        Rect rect2 = (Rect) pair.first;
        Size size5 = (Size) pair.second;
        if (z6) {
            Size size6 = new Size(size5.getHeight(), size5.getWidth());
            rect2 = new Rect(rect2.top, rect2.left, rect2.bottom, rect2.right);
            size5 = size6;
        }
        Pair pair2 = new Pair(rect2, size5);
        Rect rect3 = (Rect) pair2.first;
        Size size7 = (Size) pair2.second;
        int g6 = this.f2919X.k().g(((InterfaceC0084h0) g02.f103f).t(0));
        f fVar = (f) this.f2916U.get(g02);
        Objects.requireNonNull(fVar);
        fVar.f2912T.f2930c = g6;
        int h7 = s.h((nVar.f2437i + g6) - g2);
        return new O.b(UUID.randomUUID(), g02 instanceof r0 ? 1 : g02 instanceof C0013e0 ? 4 : 2, g02 instanceof C0013e0 ? 256 : 34, rect3, s.g(size7, h7), h7, g02.m(f6) ^ z7);
    }

    public final n s(G0 g02) {
        n nVar = (n) this.f2915T.get(g02);
        Objects.requireNonNull(nVar);
        return nVar;
    }

    public final boolean t(G0 g02) {
        Boolean bool = (Boolean) this.f2917V.get(g02);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    public final void u(HashMap hashMap) {
        HashMap hashMap2 = this.f2915T;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        for (Map.Entry entry : hashMap2.entrySet()) {
            G0 g02 = (G0) entry.getKey();
            n nVar = (n) entry.getValue();
            g02.B(nVar.f2432d);
            g02.z(nVar.f2430b);
            g02.f104g = g02.x(nVar.f2435g, null);
            g02.q();
        }
    }
}
