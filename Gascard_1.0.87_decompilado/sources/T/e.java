package T;

import B.D;
import B.L0;
import B.M;
import B.RunnableC0004c;
import B.w0;
import B0.RunnableC0042e;
import E1.x;
import H.AbstractC0089n;
import H.B0;
import H.C;
import H.C0;
import H.C0075g;
import H.C0079i;
import H.C0085l;
import H.C0090n0;
import H.C0099s0;
import H.E;
import H.G0;
import H.InterfaceC0074f0;
import H.InterfaceC0076g0;
import H.J0;
import H.S;
import H.U;
import H.V0;
import H.W0;
import H.Z0;
import O2.M0;
import P.l;
import P.n;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.util.Log;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import m0.AbstractC1394c;
import n.H0;
import q2.C1567k;
import u.RunnableC1755o;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends L0 {

    /* renamed from: A, reason: collision with root package name */
    public B0 f4168A;

    /* renamed from: B, reason: collision with root package name */
    public C0 f4169B;

    /* renamed from: p, reason: collision with root package name */
    public final f f4170p;

    /* renamed from: q, reason: collision with root package name */
    public final h f4171q;

    /* renamed from: r, reason: collision with root package name */
    public final D f4172r;

    /* renamed from: s, reason: collision with root package name */
    public final D f4173s;

    /* renamed from: t, reason: collision with root package name */
    public C1567k f4174t;

    /* renamed from: u, reason: collision with root package name */
    public C0079i f4175u;

    /* renamed from: v, reason: collision with root package name */
    public l f4176v;

    /* renamed from: w, reason: collision with root package name */
    public l f4177w;

    /* renamed from: x, reason: collision with root package name */
    public l f4178x;

    /* renamed from: y, reason: collision with root package name */
    public l f4179y;

    /* renamed from: z, reason: collision with root package name */
    public B0 f4180z;

    public e(E e5, E e6, D d6, D d7, HashSet hashSet, Z0 z02) {
        super(I(hashSet));
        HashSet hashSet2;
        this.f4170p = I(hashSet);
        this.f4172r = d6;
        this.f4173s = d7;
        this.f4171q = new h(e5, e6, hashSet, z02, new B1.a(17));
        HashSet hashSet3 = ((L0) hashSet.iterator().next()).f149f;
        if (hashSet3 != null) {
            hashSet2 = new HashSet(hashSet3);
        } else {
            hashSet2 = null;
        }
        this.f149f = hashSet2;
    }

    public static ArrayList H(L0 l02) {
        ArrayList arrayList = new ArrayList();
        if (l02 instanceof e) {
            Iterator it = ((e) l02).f4171q.f4186H.iterator();
            while (it.hasNext()) {
                arrayList.add(((L0) it.next()).f150g.m());
            }
            return arrayList;
        }
        arrayList.add(l02.f150g.m());
        return arrayList;
    }

    public static f I(HashSet hashSet) {
        C0090n0 k6 = C0090n0.k();
        new M(k6, 2);
        k6.r(InterfaceC0074f0.f1310g, 34);
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            L0 l02 = (L0) it.next();
            if (l02.f150g.d(W0.f1240D)) {
                arrayList.add(l02.f150g.m());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        k6.r(f.f4181L, arrayList);
        k6.r(InterfaceC0076g0.f1318m, 2);
        k6.r(W0.f1244I, J0.PREVIEW_VIDEO_STILL);
        return new f(C0099s0.c(k6));
    }

    public final void D() {
        C0 c02 = this.f4169B;
        if (c02 != null) {
            c02.b();
            this.f4169B = null;
        }
        l lVar = this.f4176v;
        if (lVar != null) {
            lVar.b();
            this.f4176v = null;
        }
        l lVar2 = this.f4177w;
        if (lVar2 != null) {
            lVar2.b();
            this.f4177w = null;
        }
        l lVar3 = this.f4178x;
        if (lVar3 != null) {
            lVar3.b();
            this.f4178x = null;
        }
        l lVar4 = this.f4179y;
        if (lVar4 != null) {
            lVar4.b();
            this.f4179y = null;
        }
        C1567k c1567k = this.f4174t;
        if (c1567k != null) {
            ((P.c) c1567k.f12438L).e();
            M0.c(new A.d(22, c1567k));
            this.f4174t = null;
        }
        C0079i c0079i = this.f4175u;
        if (c0079i != null) {
            ((Q.e) c0079i.f1326H).d();
            M0.c(new A.d(24, c0079i));
            this.f4175u = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v8, types: [H.i, java.lang.Object] */
    public final List E(String str, String str2, W0 w02, C0085l c0085l, C0085l c0085l2) {
        boolean z3;
        B.E e5 = c0085l.f1340c;
        M0.a();
        h hVar = this.f4171q;
        if (c0085l2 == null) {
            l F6 = F(str, str2, w02, c0085l, null);
            E c6 = c();
            Objects.requireNonNull(c6);
            C1567k c1567k = new C1567k(c6, new P.c(e5));
            this.f4174t = c1567k;
            boolean z4 = this.j != null;
            int l4 = ((InterfaceC0076g0) this.f150g).l();
            hVar.getClass();
            HashMap hashMap = new HashMap();
            Iterator it = hVar.f4186H.iterator();
            while (it.hasNext()) {
                L0 l02 = (L0) it.next();
                c cVar = hVar.f4196d0;
                E e6 = hVar.f4191Y;
                h hVar2 = hVar;
                boolean z6 = z4;
                R.b q6 = hVar2.q(l02, cVar, e6, F6, l4, z6);
                int f2 = hVar2.f4191Y.a().f(((InterfaceC0076g0) l02.f150g).l());
                g gVar = (g) hVar2.f4188M.get(l02);
                Objects.requireNonNull(gVar);
                gVar.f4184L.f4202c = f2;
                hashMap.put(l02, q6);
                hVar = hVar2;
                z4 = z6;
            }
            h hVar3 = hVar;
            boolean z7 = z4;
            ArrayList arrayList = new ArrayList(hashMap.values());
            if (F6 != null) {
                M0.a();
                StringBuilder sb = new StringBuilder("SurfaceProcessorNode Transform (Processor=");
                P.c cVar2 = (P.c) c1567k.f12438L;
                sb.append(cVar2);
                sb.append("\n   inputEdge = ");
                sb.append(F6);
                x.a("SurfaceProcessorNode", sb.toString());
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    x.a("SurfaceProcessorNode", "   outputConfig = " + ((R.b) it2.next()));
                }
                c1567k.f12440Q = new HashMap();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    R.b bVar = (R.b) it3.next();
                    n nVar = (n) c1567k.f12440Q;
                    Rect rect = bVar.f3886d;
                    int i6 = bVar.f3888f;
                    boolean z8 = bVar.f3889g;
                    Matrix matrix = new Matrix(F6.f3370b);
                    RectF rectF = new RectF(rect);
                    Size size = bVar.f3887e;
                    Iterator it4 = it3;
                    matrix.postConcat(I.i.a(rectF, I.i.h(size), i6, z8));
                    AbstractC1394c.b(I.i.d(I.i.g(I.i.f(rect), i6), size));
                    HashMap hashMap2 = hashMap;
                    Rect rect2 = new Rect(0, 0, size.getWidth(), size.getHeight());
                    H0 b6 = F6.f3375g.b();
                    b6.f11847H = size;
                    nVar.put(bVar, new l(bVar.f3884b, bVar.f3885c, b6.b(), matrix, false, rect2, F6.f3377i - i6, -1, F6.f3373e != z8));
                    it3 = it4;
                    hashMap = hashMap2;
                }
                HashMap hashMap3 = hashMap;
                B.H0 c7 = F6.c(true);
                if (cVar2.f3331e.get()) {
                    c7.b();
                } else {
                    cVar2.b(new RunnableC0004c(cVar2, 19, c7), new B.C0(c7, 1));
                }
                for (Map.Entry entry : ((n) c1567k.f12440Q).entrySet()) {
                    c1567k.h(F6, entry);
                    l lVar = (l) entry.getValue();
                    RunnableC0042e runnableC0042e = new RunnableC0042e(c1567k, F6, entry, 9);
                    lVar.getClass();
                    M0.a();
                    lVar.a();
                    lVar.f3380m.add(runnableC0042e);
                }
                F6.f3382o.add(new G.c(1, (n) c1567k.f12440Q));
                n nVar2 = (n) c1567k.f12440Q;
                HashMap hashMap4 = new HashMap();
                for (Map.Entry entry2 : hashMap3.entrySet()) {
                    hashMap4.put((L0) entry2.getKey(), (l) nVar2.get(entry2.getValue()));
                }
                hVar3.v(hashMap4, hVar3.t(F6, z7));
                Object[] objArr = {this.f4180z.c()};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                arrayList2.add(obj);
                return Collections.unmodifiableList(arrayList2);
            }
            throw new NullPointerException("Null surfaceEdge");
        }
        l F7 = F(str, str2, w02, c0085l, c0085l2);
        Matrix matrix2 = this.f153k;
        E i7 = i();
        Objects.requireNonNull(i7);
        boolean k6 = i7.k();
        Size size2 = c0085l2.f1338a;
        Rect rect3 = this.j;
        if (rect3 != null) {
            z3 = false;
        } else {
            z3 = false;
            rect3 = new Rect(0, 0, size2.getWidth(), size2.getHeight());
        }
        E i8 = i();
        Objects.requireNonNull(i8);
        int h6 = h(i8, z3);
        E i9 = i();
        Objects.requireNonNull(i9);
        l lVar2 = new l(3, 34, c0085l2, matrix2, k6, rect3, h6, -1, m(i9));
        this.f4177w = lVar2;
        Objects.requireNonNull(i());
        this.f4179y = lVar2;
        B0 G4 = G(this.f4177w, w02, c0085l2);
        this.f4168A = G4;
        C0 c02 = this.f4169B;
        if (c02 != null) {
            c02.b();
        }
        C0 c03 = new C0(new d(this, str, str2, w02, c0085l, c0085l2));
        this.f4169B = c03;
        G4.f1138f = c03;
        l lVar3 = this.f4179y;
        E c8 = c();
        E i10 = i();
        Q.e eVar = new Q.e(e5, this.f4172r, this.f4173s);
        ?? obj2 = new Object();
        obj2.f1327L = c8;
        obj2.f1328M = i10;
        obj2.f1326H = eVar;
        this.f4175u = obj2;
        boolean z9 = this.j != null;
        int l6 = ((InterfaceC0076g0) this.f150g).l();
        hVar.getClass();
        HashMap hashMap5 = new HashMap();
        Iterator it5 = hVar.f4186H.iterator();
        while (it5.hasNext()) {
            L0 l03 = (L0) it5.next();
            R.b q7 = hVar.q(l03, hVar.f4196d0, hVar.f4191Y, F7, l6, z9);
            c cVar3 = hVar.f4197e0;
            Objects.requireNonNull(cVar3);
            E e7 = hVar.f4192Z;
            Objects.requireNonNull(e7);
            l lVar4 = lVar3;
            R.b q8 = hVar.q(l03, cVar3, e7, lVar4, l6, z9);
            int f6 = hVar.f4191Y.a().f(((InterfaceC0076g0) l03.f150g).l());
            g gVar2 = (g) hVar.f4188M.get(l03);
            Objects.requireNonNull(gVar2);
            gVar2.f4184L.f4202c = f6;
            hashMap5.put(l03, new Q.a(q7, q8));
            lVar3 = lVar4;
        }
        l lVar5 = lVar3;
        C0079i c0079i = this.f4175u;
        ArrayList arrayList3 = new ArrayList(hashMap5.values());
        Q.b bVar2 = new Q.b(F7, lVar5, arrayList3);
        c0079i.getClass();
        M0.a();
        StringBuilder sb2 = new StringBuilder("DualSurfaceProcessorNode Transform Processor = ");
        Q.e eVar2 = (Q.e) c0079i.f1326H;
        sb2.append(eVar2);
        sb2.append("\n   primary input = ");
        sb2.append(F7);
        sb2.append("\n   secondary input = ");
        sb2.append(lVar5);
        x.a("DualSurfaceProcessorNode", sb2.toString());
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            x.a("SurfaceProcessorNode", "   outputConfig = " + ((Q.a) it6.next()));
        }
        c0079i.f1330X = bVar2;
        c0079i.f1329Q = new HashMap();
        Q.b bVar3 = (Q.b) c0079i.f1330X;
        l lVar6 = bVar3.f3832a;
        l lVar7 = bVar3.f3833b;
        Iterator it7 = bVar3.f3834c.iterator();
        while (it7.hasNext()) {
            Q.a aVar = (Q.a) it7.next();
            n nVar3 = (n) c0079i.f1329Q;
            R.b bVar4 = aVar.f3830a;
            Rect rect4 = bVar4.f3886d;
            int i11 = bVar4.f3888f;
            boolean z10 = bVar4.f3889g;
            Iterator it8 = it7;
            HashMap hashMap6 = hashMap5;
            Matrix matrix3 = new Matrix(lVar6.f3370b);
            RectF rectF2 = new RectF(rect4);
            Size size3 = bVar4.f3887e;
            matrix3.postConcat(I.i.a(rectF2, I.i.h(size3), i11, z10));
            AbstractC1394c.b(I.i.d(I.i.g(I.i.f(rect4), i11), size3));
            Rect rect5 = new Rect(0, 0, size3.getWidth(), size3.getHeight());
            H0 b7 = lVar6.f3375g.b();
            b7.f11847H = size3;
            nVar3.put(aVar, new l(bVar4.f3884b, bVar4.f3885c, b7.b(), matrix3, false, rect5, lVar6.f3377i - i11, -1, lVar6.f3373e != z10));
            it7 = it8;
            hashMap5 = hashMap6;
        }
        HashMap hashMap7 = hashMap5;
        eVar2.c(lVar6.c(true));
        eVar2.c(lVar7.c(false));
        E e8 = (E) c0079i.f1327L;
        E e9 = (E) c0079i.f1328M;
        for (Map.Entry entry3 : ((n) c0079i.f1329Q).entrySet()) {
            C0079i c0079i2 = c0079i;
            l lVar8 = lVar6;
            l lVar9 = lVar7;
            c0079i2.d(e8, e9, lVar8, lVar9, entry3);
            l lVar10 = (l) entry3.getValue();
            E e10 = e9;
            E e11 = e8;
            RunnableC1755o runnableC1755o = new RunnableC1755o(c0079i2, e11, e10, lVar8, lVar9, entry3, 3);
            e8 = e11;
            e9 = e10;
            lVar10.getClass();
            M0.a();
            lVar10.a();
            lVar10.f3380m.add(runnableC1755o);
            c0079i = c0079i2;
            lVar6 = lVar8;
            lVar7 = lVar9;
        }
        n nVar4 = (n) c0079i.f1329Q;
        HashMap hashMap8 = new HashMap();
        for (Map.Entry entry4 : hashMap7.entrySet()) {
            hashMap8.put((L0) entry4.getKey(), (l) nVar4.get(entry4.getValue()));
        }
        hVar.v(hashMap8, hVar.t(F7, z9));
        Object[] objArr2 = {this.f4180z.c(), this.f4168A.c()};
        ArrayList arrayList4 = new ArrayList(2);
        for (int i12 = 0; i12 < 2; i12++) {
            Object obj3 = objArr2[i12];
            Objects.requireNonNull(obj3);
            arrayList4.add(obj3);
        }
        return Collections.unmodifiableList(arrayList4);
    }

    public final l F(String str, String str2, W0 w02, C0085l c0085l, C0085l c0085l2) {
        Matrix matrix = this.f153k;
        E c6 = c();
        Objects.requireNonNull(c6);
        boolean k6 = c6.k();
        Size size = c0085l.f1338a;
        Rect rect = this.j;
        if (rect == null) {
            rect = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        E c7 = c();
        Objects.requireNonNull(c7);
        int h6 = h(c7, false);
        E c8 = c();
        Objects.requireNonNull(c8);
        l lVar = new l(3, 34, c0085l, matrix, k6, rect, h6, -1, m(c8));
        this.f4176v = lVar;
        Objects.requireNonNull(c());
        this.f4178x = lVar;
        B0 G4 = G(this.f4176v, w02, c0085l);
        this.f4180z = G4;
        C0 c02 = this.f4169B;
        if (c02 != null) {
            c02.b();
        }
        C0 c03 = new C0(new d(this, str, str2, w02, c0085l, c0085l2));
        this.f4169B = c03;
        G4.f1138f = c03;
        return this.f4178x;
    }

    public final B0 G(l lVar, W0 w02, C0085l c0085l) {
        B0 d6 = B0.d(w02, c0085l.f1338a);
        w0 w0Var = d6.f1134b;
        h hVar = this.f4171q;
        Iterator it = hVar.f4186H.iterator();
        int i6 = -1;
        while (it.hasNext()) {
            int i7 = ((G0) ((L0) it.next()).f150g.b(W0.f1245t)).f1167g.f1221c;
            List list = G0.j;
            if (list.indexOf(Integer.valueOf(i6)) < list.indexOf(Integer.valueOf(i7))) {
                i6 = i7;
            }
        }
        if (i6 != -1) {
            w0Var.f325H = i6;
        }
        Size size = c0085l.f1338a;
        Iterator it2 = hVar.f4186H.iterator();
        while (it2.hasNext()) {
            G0 c6 = B0.d(((L0) it2.next()).f150g, size).c();
            S s6 = c6.f1167g;
            w0Var.a(s6.f1222d);
            List<AbstractC0089n> list2 = c6.f1165e;
            ArrayList arrayList = d6.f1137e;
            for (AbstractC0089n abstractC0089n : list2) {
                w0Var.b(abstractC0089n);
                if (!arrayList.contains(abstractC0089n)) {
                    arrayList.add(abstractC0089n);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback : c6.f1164d) {
                ArrayList arrayList2 = d6.f1136d;
                if (!arrayList2.contains(stateCallback)) {
                    arrayList2.add(stateCallback);
                }
            }
            for (CameraDevice.StateCallback stateCallback2 : c6.f1163c) {
                ArrayList arrayList3 = d6.f1135c;
                if (!arrayList3.contains(stateCallback2)) {
                    arrayList3.add(stateCallback2);
                }
            }
            w0Var.c(s6.f1220b);
        }
        lVar.getClass();
        M0.a();
        lVar.a();
        AbstractC1394c.f("Consumer can only be linked once.", !lVar.j);
        lVar.j = true;
        d6.b(lVar.f3379l, c0085l.f1340c, -1);
        w0Var.b(hVar.f4193a0);
        U u6 = c0085l.f1343f;
        if (u6 != null) {
            w0Var.c(u6);
        }
        d6.f1140h = c0085l.f1341d;
        a(d6, c0085l);
        return d6;
    }

    @Override // B.L0
    public final W0 f(boolean z3, Z0 z02) {
        f fVar = this.f4170p;
        U a6 = z02.a(fVar.m(), 1);
        if (z3) {
            a6 = U.u(a6, fVar.f4182H);
        }
        if (a6 == null) {
            return null;
        }
        return ((M) l(a6)).b();
    }

    @Override // B.L0
    public final Set j(C c6) {
        HashSet hashSet = this.f4171q.f4186H;
        HashSet hashSet2 = null;
        if (hashSet.isEmpty()) {
            return null;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Set j = ((L0) it.next()).j(c6);
            if (j != null) {
                if (hashSet2 == null) {
                    hashSet2 = new HashSet(j);
                } else {
                    hashSet2.retainAll(j);
                }
            }
        }
        return hashSet2;
    }

    @Override // B.L0
    public final Set k() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // B.L0
    public final V0 l(U u6) {
        return new M(C0090n0.p(u6), 2);
    }

    @Override // B.L0
    public final void r() {
        h hVar = this.f4171q;
        Iterator it = hVar.f4186H.iterator();
        while (it.hasNext()) {
            L0 l02 = (L0) it.next();
            g gVar = (g) hVar.f4188M.get(l02);
            Objects.requireNonNull(gVar);
            l02.b(gVar, null, null, l02.f(true, hVar.f4190X));
        }
    }

    @Override // B.L0
    public final void s() {
        Iterator it = this.f4171q.f4186H.iterator();
        while (it.hasNext()) {
            ((L0) it.next()).s();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x010f, code lost:
    
        if (r15 != false) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0215  */
    @Override // B.L0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final W0 t(C c6, V0 v02) {
        B.E e5;
        Object a6 = v02.a();
        h hVar = this.f4171q;
        HashSet hashSet = hVar.f4194b0;
        c cVar = hVar.f4196d0;
        List k6 = cVar.f4160f.k(34);
        HashSet hashSet2 = cVar.f4158d;
        Iterator it = hashSet2.iterator();
        while (it.hasNext()) {
            W0 w02 = (W0) it.next();
            if (!((Boolean) w02.h(W0.f1239C, Boolean.FALSE)).booleanValue() && (w02 instanceof InterfaceC0076g0)) {
            }
        }
        List list = (List) ((C0099s0) a6).h(InterfaceC0076g0.f1322q, null);
        if (list != null) {
            Iterator it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    if (((Integer) pair.first).equals(34)) {
                        k6 = Arrays.asList((Size[]) pair.second);
                        break;
                    }
                } else {
                    k6 = new ArrayList();
                    break;
                }
            }
        }
        Rational rational = cVar.f4157c;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet3 = new HashSet();
        Iterator it3 = hashSet2.iterator();
        while (it3.hasNext()) {
            hashSet3.addAll(cVar.c((W0) it3.next()));
        }
        Iterator it4 = hashSet3.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            if (!I.b.a(rational, (Size) it4.next())) {
                arrayList.addAll(cVar.g(cVar.f4156b, k6, false));
                break;
            }
        }
        int size = arrayList.size();
        if (!hashSet2.isEmpty()) {
            Iterator it5 = hashSet2.iterator();
            loop4: while (true) {
                if (it5.hasNext()) {
                    Iterator it6 = cVar.c((W0) it5.next()).iterator();
                    boolean z3 = false;
                    boolean z4 = false;
                    while (true) {
                        if (!it6.hasNext()) {
                            break;
                        }
                        boolean a7 = I.b.a(rational, (Size) it6.next());
                        if (a7) {
                            z3 = true;
                        }
                        if (z4 && a7) {
                            break loop4;
                        }
                        if (!a7) {
                            z4 = true;
                        }
                    }
                } else {
                    size = 0;
                    break;
                }
            }
        }
        arrayList.addAll(size, cVar.g(rational, k6, false));
        arrayList.addAll(cVar.f(k6, false));
        if (arrayList.isEmpty()) {
            x.m("ResolutionsMerger", "Failed to find a parent resolution that does not result in double-cropping, this might due to camera not supporting 4:3 and 16:9resolutions or a strict ResolutionSelector settings. Starting resolution selection process with resolutions that might have a smaller FOV.");
            arrayList.addAll(cVar.f(k6, true));
        }
        x.a("ResolutionsMerger", "Parent resolutions: " + arrayList);
        C0090n0 c0090n0 = (C0090n0) a6;
        c0090n0.r(InterfaceC0076g0.f1324s, arrayList);
        C0075g c0075g = W0.f1249x;
        Iterator it7 = hashSet.iterator();
        int i6 = 0;
        while (it7.hasNext()) {
            i6 = Math.max(i6, ((Integer) ((W0) it7.next()).h(W0.f1249x, 0)).intValue());
        }
        c0090n0.r(c0075g, Integer.valueOf(i6));
        ArrayList arrayList2 = new ArrayList();
        Iterator it8 = hashSet.iterator();
        while (it8.hasNext()) {
            B.E e6 = (B.E) ((W0) it8.next()).h(InterfaceC0074f0.f1312i, B.E.f106c);
            e6.getClass();
            arrayList2.add(e6);
        }
        if (!arrayList2.isEmpty()) {
            B.E e7 = (B.E) arrayList2.get(0);
            Integer valueOf = Integer.valueOf(e7.f113a);
            Integer valueOf2 = Integer.valueOf(e7.f114b);
            for (int i7 = 1; i7 < arrayList2.size(); i7++) {
                B.E e8 = (B.E) arrayList2.get(i7);
                Integer valueOf3 = Integer.valueOf(e8.f113a);
                if (!valueOf.equals(0)) {
                    if (!valueOf3.equals(0)) {
                        if (!valueOf.equals(2) || valueOf3.equals(1)) {
                            if ((!valueOf3.equals(2) || valueOf.equals(1)) && !valueOf.equals(valueOf3)) {
                                valueOf = null;
                            }
                        }
                    }
                    Integer valueOf4 = Integer.valueOf(e8.f114b);
                    if (!valueOf2.equals(0)) {
                        valueOf2 = valueOf4;
                    } else if (!valueOf4.equals(0) && !valueOf2.equals(valueOf4)) {
                        valueOf2 = null;
                    }
                    if (valueOf != null && valueOf2 != null) {
                    }
                }
                valueOf = valueOf3;
                Integer valueOf42 = Integer.valueOf(e8.f114b);
                if (!valueOf2.equals(0)) {
                }
                if (valueOf != null) {
                }
            }
            e5 = new B.E(valueOf.intValue(), valueOf2.intValue());
            if (e5 == null) {
                c0090n0.r(InterfaceC0074f0.f1312i, e5);
                C0075g c0075g2 = W0.f1251z;
                Range range = C0085l.f1337h;
                Iterator it9 = hashSet.iterator();
                while (it9.hasNext()) {
                    Range range2 = (Range) ((W0) it9.next()).h(W0.f1251z, range);
                    Objects.requireNonNull(range2);
                    if (C0085l.f1337h.equals(range)) {
                        range = range2;
                    } else {
                        try {
                            range = range.intersect(range2);
                        } catch (IllegalArgumentException unused) {
                            x.a("VirtualCameraAdapter", "No intersected frame rate can be found from the target frame rate settings of the UseCases! Resolved: " + range + " <<>> " + range2);
                            range = range.extend(range2);
                        }
                    }
                }
                c0090n0.r(c0075g2, range);
                Iterator it10 = hVar.f4186H.iterator();
                while (it10.hasNext()) {
                    W0 w03 = (W0) hVar.f4195c0.get((L0) it10.next());
                    Objects.requireNonNull(w03);
                    C0075g c0075g3 = W0.f1242F;
                    if (((Integer) w03.h(c0075g3, 0)).intValue() != 0) {
                        Integer num = (Integer) w03.h(c0075g3, 0);
                        num.intValue();
                        c0090n0.r(c0075g3, num);
                    }
                    if (w03.D() != 0) {
                        c0090n0.r(W0.f1241E, Integer.valueOf(w03.D()));
                    }
                }
                return v02.b();
            }
            throw new IllegalArgumentException("Failed to merge child dynamic ranges, can not find a dynamic range that satisfies all children.");
        }
        e5 = null;
        if (e5 == null) {
        }
    }

    @Override // B.L0
    public final void u() {
        Iterator it = this.f4171q.f4186H.iterator();
        while (it.hasNext()) {
            ((L0) it.next()).u();
        }
    }

    @Override // B.L0
    public final void v() {
        Iterator it = this.f4171q.f4186H.iterator();
        while (it.hasNext()) {
            ((L0) it.next()).v();
        }
    }

    @Override // B.L0
    public final C0085l w(U u6) {
        this.f4180z.a(u6);
        Object[] objArr = {this.f4180z.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        C(Collections.unmodifiableList(arrayList));
        H0 b6 = this.f151h.b();
        b6.f11852Y = u6;
        return b6.b();
    }

    @Override // B.L0
    public final C0085l x(C0085l c0085l, C0085l c0085l2) {
        String d6;
        x.a("StreamSharing", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + c0085l + ", secondaryStreamSpec " + c0085l2);
        String e5 = e();
        if (i() == null) {
            d6 = null;
        } else {
            d6 = i().m().d();
        }
        C(E(e5, d6, this.f150g, c0085l, c0085l2));
        o();
        return c0085l;
    }

    @Override // B.L0
    public final void y() {
        D();
        h hVar = this.f4171q;
        Iterator it = hVar.f4186H.iterator();
        while (it.hasNext()) {
            L0 l02 = (L0) it.next();
            g gVar = (g) hVar.f4188M.get(l02);
            Objects.requireNonNull(gVar);
            l02.B(gVar);
        }
    }
}
