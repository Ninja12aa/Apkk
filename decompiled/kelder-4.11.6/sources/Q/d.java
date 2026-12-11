package Q;

import B.B0;
import B.E0;
import B.G0;
import B.J;
import B.l0;
import C.l;
import D.AbstractC0097o;
import D.C0091l;
import D.C0100p0;
import D.C0111v0;
import D.F;
import D.InterfaceC0082g0;
import D.InterfaceC0084h0;
import D.M0;
import D.N;
import D.N0;
import D.O;
import D.Q0;
import D.S;
import D.Z0;
import D.a1;
import D.d1;
import F.s;
import M.n;
import M.q;
import X2.AbstractC0294o;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.util.Log;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import t.C1737a;
import u.V;

/* loaded from: classes.dex */
public final class d extends G0 {

    /* renamed from: A, reason: collision with root package name */
    public N0 f2896A;

    /* renamed from: o, reason: collision with root package name */
    public final e f2897o;

    /* renamed from: p, reason: collision with root package name */
    public final g f2898p;

    /* renamed from: q, reason: collision with root package name */
    public final l0 f2899q;

    /* renamed from: r, reason: collision with root package name */
    public final l0 f2900r;

    /* renamed from: s, reason: collision with root package name */
    public B0 f2901s;

    /* renamed from: t, reason: collision with root package name */
    public l f2902t;

    /* renamed from: u, reason: collision with root package name */
    public n f2903u;

    /* renamed from: v, reason: collision with root package name */
    public n f2904v;

    /* renamed from: w, reason: collision with root package name */
    public n f2905w;

    /* renamed from: x, reason: collision with root package name */
    public n f2906x;

    /* renamed from: y, reason: collision with root package name */
    public M0 f2907y;

    /* renamed from: z, reason: collision with root package name */
    public M0 f2908z;

    public d(F f6, F f7, l0 l0Var, l0 l0Var2, HashSet hashSet, V v3) {
        super(J(hashSet));
        this.f2897o = J(hashSet);
        this.f2899q = l0Var;
        this.f2900r = l0Var2;
        this.f2898p = new g(f6, f7, hashSet, v3, new J(12, this));
    }

    public static ArrayList I(G0 g02) {
        ArrayList arrayList = new ArrayList();
        if (!(g02 instanceof d)) {
            arrayList.add(g02.f103f.i());
            return arrayList;
        }
        Iterator it = ((d) g02).f2898p.f2914S.iterator();
        while (it.hasNext()) {
            arrayList.add(((G0) it.next()).f103f.i());
        }
        return arrayList;
    }

    public static e J(HashSet hashSet) {
        C0100p0 s6 = C0100p0.s();
        new A.g(s6, 2);
        s6.x(InterfaceC0082g0.f1112g, 34);
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            G0 g02 = (G0) it.next();
            if (g02.f103f.h(a1.f1046A)) {
                arrayList.add(g02.f103f.i());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        s6.x(e.f2909T, arrayList);
        s6.x(InterfaceC0084h0.f1116l, 2);
        return new e(C0111v0.q(s6));
    }

    public final void E() {
        N0 n02 = this.f2896A;
        if (n02 != null) {
            n02.b();
            this.f2896A = null;
        }
        n nVar = this.f2903u;
        if (nVar != null) {
            nVar.c();
            this.f2903u = null;
        }
        n nVar2 = this.f2904v;
        if (nVar2 != null) {
            nVar2.c();
            this.f2904v = null;
        }
        n nVar3 = this.f2905w;
        if (nVar3 != null) {
            nVar3.c();
            this.f2905w = null;
        }
        n nVar4 = this.f2906x;
        if (nVar4 != null) {
            nVar4.c();
            this.f2906x = null;
        }
        B0 b02 = this.f2901s;
        if (b02 != null) {
            b02.D();
            this.f2901s = null;
        }
        l lVar = this.f2902t;
        if (lVar != null) {
            ((N.e) lVar.f430T).d();
            AbstractC0294o.c(new A.b(17, lVar));
            this.f2902t = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List F(String str, String str2, a1 a1Var, C0091l c0091l, C0091l c0091l2) {
        AbstractC0294o.a();
        g gVar = this.f2898p;
        if (c0091l2 == null) {
            G(str, str2, a1Var, c0091l, null);
            F d4 = d();
            Objects.requireNonNull(d4);
            this.f2901s = new B0(d4, new M.f(c0091l.f1132b));
            boolean z2 = this.f106i != null;
            n nVar = this.f2905w;
            int t3 = ((InterfaceC0084h0) this.f103f).t(0);
            gVar.getClass();
            HashMap hashMap = new HashMap();
            Iterator it = gVar.f2914S.iterator();
            while (it.hasNext()) {
                G0 g02 = (G0) it.next();
                b bVar = gVar.f2924c0;
                F f6 = gVar.f2919X;
                g gVar2 = gVar;
                boolean z6 = z2;
                hashMap.put(g02, gVar2.p(g02, bVar, f6, nVar, t3, z6));
                z2 = z6;
                gVar = gVar2;
            }
            g gVar3 = gVar;
            q G5 = this.f2901s.G(new M.c(this.f2905w, new ArrayList(hashMap.values())));
            HashMap hashMap2 = new HashMap();
            for (Map.Entry entry : hashMap.entrySet()) {
                hashMap2.put((G0) entry.getKey(), (n) G5.get(entry.getValue()));
            }
            gVar3.u(hashMap2);
            Object[] objArr = {this.f2907y.d()};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            return Collections.unmodifiableList(arrayList);
        }
        g gVar4 = gVar;
        G(str, str2, a1Var, c0091l, c0091l2);
        Matrix matrix = this.j;
        F j = j();
        Objects.requireNonNull(j);
        boolean i5 = j.i();
        Rect rect = this.f106i;
        if (rect == null) {
            Size size = c0091l2.f1131a;
            rect = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        Rect rect2 = rect;
        F j6 = j();
        Objects.requireNonNull(j6);
        int i6 = i(j6, false);
        F j7 = j();
        Objects.requireNonNull(j7);
        n nVar2 = new n(3, 34, c0091l2, matrix, i5, rect2, i6, -1, m(j7));
        this.f2904v = nVar2;
        Objects.requireNonNull(j());
        this.f2906x = nVar2;
        M0 H5 = H(this.f2904v, a1Var, c0091l2);
        this.f2908z = H5;
        N0 n02 = this.f2896A;
        if (n02 != null) {
            n02.b();
        }
        N0 n03 = new N0(new c(this, str, str2, a1Var, c0091l, c0091l2));
        this.f2896A = n03;
        H5.f936f = n03;
        F d6 = d();
        F j8 = j();
        N.e eVar = new N.e(c0091l.f1132b, this.f2899q, this.f2900r);
        l lVar = new l();
        lVar.f431U = d6;
        lVar.f432V = j8;
        lVar.f430T = eVar;
        this.f2902t = lVar;
        boolean z7 = this.f106i != null;
        n nVar3 = this.f2905w;
        n nVar4 = this.f2906x;
        int t6 = ((InterfaceC0084h0) this.f103f).t(0);
        gVar4.getClass();
        HashMap hashMap3 = new HashMap();
        Iterator it2 = gVar4.f2914S.iterator();
        while (it2.hasNext()) {
            G0 g03 = (G0) it2.next();
            g gVar5 = gVar4;
            O.b p6 = gVar5.p(g03, gVar4.f2924c0, gVar4.f2919X, nVar3, t6, z7);
            n nVar5 = nVar3;
            F f7 = gVar5.f2920Y;
            Objects.requireNonNull(f7);
            n nVar6 = nVar4;
            hashMap3.put(g03, new N.a(p6, gVar5.p(g03, gVar5.f2925d0, f7, nVar6, t6, z7)));
            nVar4 = nVar6;
            nVar3 = nVar5;
            gVar4 = gVar5;
        }
        g gVar6 = gVar4;
        l lVar2 = this.f2902t;
        N.b bVar2 = new N.b(this.f2905w, this.f2906x, new ArrayList(hashMap3.values()));
        lVar2.getClass();
        AbstractC0294o.a();
        lVar2.f433W = bVar2;
        lVar2.f429S = new q();
        N.b bVar3 = (N.b) lVar2.f433W;
        n nVar7 = bVar3.f2482a;
        Iterator it3 = bVar3.f2484c.iterator();
        while (it3.hasNext()) {
            N.a aVar = (N.a) it3.next();
            q qVar = (q) lVar2.f429S;
            O.b bVar4 = aVar.f2480a;
            Matrix matrix2 = new Matrix();
            Size e6 = s.e(bVar4.f2774d);
            int i7 = bVar4.f2776f;
            Size g2 = s.g(e6, i7);
            Size size2 = bVar4.f2775e;
            v0.e.a(s.d(g2, size2));
            Rect rect3 = new Rect(0, 0, size2.getWidth(), size2.getHeight());
            l a3 = nVar7.f2435g.a();
            a3.f430T = size2;
            qVar.put(aVar, new n(bVar4.f2772b, bVar4.f2773c, a3.c(), matrix2, false, rect3, nVar7.f2437i - i7, -1, nVar7.f2433e != bVar4.f2777g));
        }
        E0 d7 = nVar7.d((F) lVar2.f431U, true);
        N.e eVar2 = (N.e) lVar2.f430T;
        eVar2.c(d7);
        n nVar8 = bVar3.f2483b;
        eVar2.c(nVar8.d((F) lVar2.f432V, false));
        for (Map.Entry entry2 : ((q) lVar2.f429S).entrySet()) {
            F f8 = (F) lVar2.f431U;
            F f9 = (F) lVar2.f432V;
            n nVar9 = nVar8;
            n nVar10 = nVar7;
            lVar2.f(f8, f9, nVar10, nVar9, entry2);
            l lVar3 = lVar2;
            lVar2 = lVar3;
            ((n) entry2.getValue()).a(new N.f(lVar3, f8, f9, nVar10, nVar9, entry2, 0));
            nVar7 = nVar10;
            nVar8 = nVar9;
        }
        q qVar2 = (q) lVar2.f429S;
        HashMap hashMap4 = new HashMap();
        for (Map.Entry entry3 : hashMap3.entrySet()) {
            hashMap4.put((G0) entry3.getKey(), (n) qVar2.get(entry3.getValue()));
        }
        gVar6.u(hashMap4);
        Object[] objArr2 = {this.f2907y.d(), this.f2908z.d()};
        ArrayList arrayList2 = new ArrayList(2);
        for (int i8 = 0; i8 < 2; i8++) {
            Object obj2 = objArr2[i8];
            Objects.requireNonNull(obj2);
            arrayList2.add(obj2);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    public final void G(String str, String str2, a1 a1Var, C0091l c0091l, C0091l c0091l2) {
        Matrix matrix = this.j;
        F d4 = d();
        Objects.requireNonNull(d4);
        boolean i5 = d4.i();
        Size size = c0091l.f1131a;
        Rect rect = this.f106i;
        if (rect == null) {
            rect = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        F d6 = d();
        Objects.requireNonNull(d6);
        int i6 = i(d6, false);
        F d7 = d();
        Objects.requireNonNull(d7);
        n nVar = new n(3, 34, c0091l, matrix, i5, rect, i6, -1, m(d7));
        this.f2903u = nVar;
        Objects.requireNonNull(d());
        this.f2905w = nVar;
        M0 H5 = H(this.f2903u, a1Var, c0091l);
        this.f2907y = H5;
        N0 n02 = this.f2896A;
        if (n02 != null) {
            n02.b();
        }
        N0 n03 = new N0(new c(this, str, str2, a1Var, c0091l, c0091l2));
        this.f2896A = n03;
        H5.f936f = n03;
    }

    public final M0 H(n nVar, a1 a1Var, C0091l c0091l) {
        M0 e6 = M0.e(a1Var, c0091l.f1131a);
        g gVar = this.f2898p;
        Iterator it = gVar.f2914S.iterator();
        int i5 = -1;
        while (it.hasNext()) {
            int i6 = ((Q0) ((G0) it.next()).f103f.f(a1.f1049s)).f976g.f954c;
            Integer valueOf = Integer.valueOf(i5);
            List list = Q0.f969i;
            if (list.indexOf(valueOf) < list.indexOf(Integer.valueOf(i6))) {
                i5 = i6;
            }
        }
        N n4 = e6.f932b;
        if (i5 != -1) {
            n4.f942c = i5;
        }
        Iterator it2 = gVar.f2914S.iterator();
        while (it2.hasNext()) {
            Q0 d4 = M0.e(((G0) it2.next()).f103f, c0091l.f1131a).d();
            O o6 = d4.f976g;
            n4.a(o6.f956e);
            for (AbstractC0097o abstractC0097o : d4.f974e) {
                n4.b(abstractC0097o);
                ArrayList arrayList = e6.f935e;
                if (!arrayList.contains(abstractC0097o)) {
                    arrayList.add(abstractC0097o);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback : d4.f973d) {
                ArrayList arrayList2 = e6.f934d;
                if (!arrayList2.contains(stateCallback)) {
                    arrayList2.add(stateCallback);
                }
            }
            for (CameraDevice.StateCallback stateCallback2 : d4.f972c) {
                ArrayList arrayList3 = e6.f933c;
                if (!arrayList3.contains(stateCallback2)) {
                    arrayList3.add(stateCallback2);
                }
            }
            n4.c(o6.f953b);
        }
        nVar.getClass();
        AbstractC0294o.a();
        nVar.b();
        v0.e.g(!nVar.j, "Consumer can only be linked once.");
        nVar.j = true;
        e6.c(nVar.f2439l, c0091l.f1132b, -1);
        n4.b(gVar.f2921Z);
        C1737a c1737a = c0091l.f1134d;
        if (c1737a != null) {
            n4.c(c1737a);
        }
        return e6;
    }

    @Override // B.G0
    public final a1 g(boolean z2, d1 d1Var) {
        e eVar = this.f2897o;
        S a3 = d1Var.a(eVar.i(), 1);
        if (z2) {
            a3 = S.o(a3, eVar.f2910S);
        }
        if (a3 == null) {
            return null;
        }
        return ((A.g) l(a3)).b();
    }

    @Override // B.G0
    public final Set k() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // B.G0
    public final Z0 l(S s6) {
        return new A.g(C0100p0.v(s6), 2);
    }

    @Override // B.G0
    public final void r() {
        g gVar = this.f2898p;
        Iterator it = gVar.f2914S.iterator();
        while (it.hasNext()) {
            G0 g02 = (G0) it.next();
            f fVar = (f) gVar.f2916U.get(g02);
            Objects.requireNonNull(fVar);
            g02.a(fVar, null, null, g02.g(true, gVar.f2918W));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d7  */
    @Override // B.G0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final D.a1 t(D.D r13, D.Z0 r14) {
        /*
            Method dump skipped, instructions count: 591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Q.d.t(D.D, D.Z0):D.a1");
    }

    @Override // B.G0
    public final void u() {
        Iterator it = this.f2898p.f2914S.iterator();
        while (it.hasNext()) {
            G0 g02 = (G0) it.next();
            g02.u();
            g02.s();
        }
    }

    @Override // B.G0
    public final void v() {
        Iterator it = this.f2898p.f2914S.iterator();
        while (it.hasNext()) {
            ((G0) it.next()).v();
        }
    }

    @Override // B.G0
    public final C0091l w(C1737a c1737a) {
        this.f2907y.b(c1737a);
        Object[] objArr = {this.f2907y.d()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        D(Collections.unmodifiableList(arrayList));
        l a3 = this.f104g.a();
        a3.f429S = c1737a;
        return a3.c();
    }

    @Override // B.G0
    public final C0091l x(C0091l c0091l, C0091l c0091l2) {
        D(F(f(), j() == null ? null : j().k().f(), this.f103f, c0091l, c0091l2));
        o();
        return c0091l;
    }

    @Override // B.G0
    public final void y() {
        E();
        g gVar = this.f2898p;
        Iterator it = gVar.f2914S.iterator();
        while (it.hasNext()) {
            G0 g02 = (G0) it.next();
            f fVar = (f) gVar.f2916U.get(g02);
            Objects.requireNonNull(fVar);
            g02.C(fVar);
        }
    }
}
