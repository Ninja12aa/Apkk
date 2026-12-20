package p000a0;

import B.r;
import O.AbstractC0961l;
import O.InterfaceC0969u;
import W.c;
import W.h;
import W.s;
import W.v;
import W.w;
import X.b;
import X.j;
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
import androidx.camera.core.AbstractC1428o;
import androidx.camera.core.E;
import androidx.camera.core.F;
import androidx.camera.core.UseCase;
import androidx.camera.core.h0;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.StreamUseCase;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.f;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.n;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.p;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.u;
import androidx.camera.core.l0;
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
import java.util.UUID;

/* JADX INFO: compiled from: StreamSharing.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends UseCase {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public s f10453A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public s f10454B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public s f10455C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public s f10456D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public s f10457E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public SessionConfig.b f10458F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public SessionConfig.b f10459G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public SessionConfig.c f10460H;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final f f10461r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final h f10462s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final E f10463t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final E f10464u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public v f10465v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public v f10466w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public j f10467x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public v f10468y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public s f10469z;

    /* JADX INFO: compiled from: StreamSharing.java */
    public interface a {
    }

    public d(CameraInternal cameraInternal, CameraInternal cameraInternal2, E e10, E e11, Set<UseCase> set, UseCaseConfigFactory useCaseConfigFactory) {
        super(P(set));
        this.f10461r = P(set);
        this.f10463t = e10;
        this.f10464u = e11;
        this.f10462s = new h(cameraInternal, cameraInternal2, set, useCaseConfigFactory, new r(this, 9));
        HashSet hashSet = set.iterator().next().f13574g;
        this.f13574g = hashSet != null ? new HashSet(hashSet) : null;
    }

    public static f P(Set<UseCase> set) {
        e eVar = new e();
        androidx.camera.core.impl.d dVar = n.f13770l;
        q qVar = eVar.f10470a;
        qVar.s(dVar, 34);
        ArrayList arrayList = new ArrayList();
        for (UseCase useCase : set) {
            if (useCase.f13575h.b(androidx.camera.core.impl.v.f13845J)) {
                arrayList.add(useCase.f13575h.D());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        qVar.s(f.f10471Q, arrayList);
        qVar.s(o.f13776r, 2);
        qVar.s(androidx.camera.core.impl.v.f13850O, StreamUseCase.PREVIEW_VIDEO_STILL);
        return new f(androidx.camera.core.impl.r.V(qVar));
    }

    @Override // androidx.camera.core.UseCase
    public final void A() {
        Iterator<UseCase> it = this.f10462s.f10477a.iterator();
        while (it.hasNext()) {
            it.next().A();
        }
    }

    @Override // androidx.camera.core.UseCase
    public final u B(Config config) {
        this.f10458F.f13656b.c(config);
        Object[] objArr = {this.f10458F.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        I(Collections.unmodifiableList(arrayList));
        f.b bVarI = this.f13576i.i();
        bVarI.f13722f = config;
        return bVarI.a();
    }

    @Override // androidx.camera.core.UseCase
    public final u C(u uVar, u uVar2) {
        h0.a("StreamSharing", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + uVar + ", secondaryStreamSpec " + uVar2);
        I(M(f(), j() == null ? null : j().p().g(), this.f13575h, uVar, uVar2));
        s();
        return uVar;
    }

    @Override // androidx.camera.core.UseCase
    public final void D() {
        K();
        h hVar = this.f10462s;
        for (UseCase useCase : hVar.f10477a) {
            g gVar = (g) hVar.f10479c.get(useCase);
            Objects.requireNonNull(gVar);
            useCase.H(gVar);
        }
    }

    public final void K() {
        SessionConfig.c cVar = this.f10460H;
        if (cVar != null) {
            cVar.b();
            this.f10460H = null;
        }
        s sVar = this.f10469z;
        if (sVar != null) {
            sVar.c();
            this.f10469z = null;
        }
        s sVar2 = this.f10453A;
        if (sVar2 != null) {
            sVar2.c();
            this.f10453A = null;
        }
        s sVar3 = this.f10454B;
        if (sVar3 != null) {
            sVar3.c();
            this.f10454B = null;
        }
        s sVar4 = this.f10455C;
        if (sVar4 != null) {
            sVar4.c();
            this.f10455C = null;
        }
        s sVar5 = this.f10456D;
        if (sVar5 != null) {
            sVar5.c();
            this.f10456D = null;
        }
        s sVar6 = this.f10457E;
        if (sVar6 != null) {
            sVar6.c();
            this.f10457E = null;
        }
        v vVar = this.f10466w;
        if (vVar != null) {
            vVar.b();
            this.f10466w = null;
        }
        j jVar = this.f10467x;
        if (jVar != null) {
            jVar.f9239a.release();
            Q.q.c(new F.E(jVar, 9));
            this.f10467x = null;
        }
        v vVar2 = this.f10465v;
        if (vVar2 != null) {
            vVar2.b();
            this.f10465v = null;
        }
        v vVar3 = this.f10468y;
        if (vVar3 != null) {
            vVar3.b();
            this.f10468y = null;
        }
    }

    public final v L(CameraInternal cameraInternal, u uVar) {
        AbstractC1428o abstractC1428o = this.f13582o;
        if (abstractC1428o == null || abstractC1428o.f13893b != 1) {
            return new v(cameraInternal, new h(uVar.b()), "StreamSharing");
        }
        v vVar = new v(cameraInternal, new w(abstractC1428o), "StreamSharing");
        this.f10465v = vVar;
        return vVar;
    }

    public final List<SessionConfig> M(String str, String str2, androidx.camera.core.impl.v<?> vVar, u uVar, u uVar2) {
        int i10;
        l0 l0Var;
        Q.q.a();
        if (uVar2 == null) {
            s sVarN = N(str, str2, vVar, uVar, null);
            CameraInternal cameraInternalD = d();
            Objects.requireNonNull(cameraInternalD);
            v vVarL = L(cameraInternalD, uVar);
            this.f10466w = vVarL;
            R(sVarN, vVarL, false);
            Object[] objArr = {this.f10458F.c()};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            return Collections.unmodifiableList(arrayList);
        }
        s sVarN2 = N(str, str2, vVar, uVar, uVar2);
        Matrix matrix = this.f13579l;
        CameraInternal cameraInternalJ = j();
        Objects.requireNonNull(cameraInternalJ);
        boolean zN = cameraInternalJ.n();
        Size sizeF = uVar2.f();
        Rect rect = this.f13578k;
        if (rect == null) {
            rect = new Rect(0, 0, sizeF.getWidth(), sizeF.getHeight());
        }
        CameraInternal cameraInternalJ2 = j();
        Objects.requireNonNull(cameraInternalJ2);
        int i11 = i(cameraInternalJ2, false);
        CameraInternal cameraInternalJ3 = j();
        Objects.requireNonNull(cameraInternalJ3);
        s sVar = new s(3, 34, uVar2, matrix, zN, rect, i11, -1, q(cameraInternalJ3));
        this.f10453A = sVar;
        Objects.requireNonNull(j());
        this.f10455C = sVar;
        SessionConfig.b bVarO = O(this.f10453A, vVar, uVar2);
        this.f10459G = bVarO;
        SessionConfig.c cVar = this.f10460H;
        if (cVar != null) {
            cVar.b();
        }
        SessionConfig.c cVar2 = new SessionConfig.c(new c(this, str, str2, vVar, uVar, uVar2));
        this.f10460H = cVar2;
        bVarO.f13660f = cVar2;
        s sVar2 = this.f10455C;
        j jVar = new j(d(), j(), new X.h(uVar.b(), this.f10463t, this.f10464u), "StreamSharing");
        this.f10467x = jVar;
        AbstractC1428o abstractC1428o = this.f13582o;
        h hVar = this.f10462s;
        if (abstractC1428o != null) {
            boolean z10 = this.f13578k != null;
            int iM = m();
            Iterator<UseCase> it = hVar.f10477a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    l0Var = null;
                    break;
                }
                UseCase next = it.next();
                if (next instanceof l0) {
                    l0Var = (l0) next;
                    break;
                }
            }
            l0Var.getClass();
            i10 = 0;
            s next2 = jVar.b(new b(sVarN2, sVar2, Arrays.asList(new X.a(hVar.r(l0Var, hVar.f10487k, hVar.f10482f, sVarN2, iM, z10, false), hVar.r(l0Var, hVar.f10487k, hVar.f10483g, sVar2, iM, z10, false))))).values().iterator().next();
            this.f10456D = next2;
            if (this.f13582o.f13893b == 1) {
                this.f10457E = next2;
            } else {
                Objects.requireNonNull(next2);
                CameraInternal cameraInternalD2 = d();
                Objects.requireNonNull(cameraInternalD2);
                this.f10457E = Q(next2, cameraInternalD2);
            }
            CameraInternal cameraInternalD3 = d();
            Objects.requireNonNull(cameraInternalD3);
            v vVarL2 = L(cameraInternalD3, uVar);
            this.f10468y = vVarL2;
            R(this.f10457E, vVarL2, true);
        } else {
            i10 = 0;
            boolean z11 = this.f13578k != null;
            int iM2 = m();
            hVar.getClass();
            HashMap map = new HashMap();
            for (UseCase useCase : hVar.f10477a) {
                HashMap map2 = map;
                Y.b bVarR = hVar.r(useCase, hVar.f10487k, hVar.f10482f, sVarN2, iM2, z11, false);
                b bVar = hVar.f10488l;
                Objects.requireNonNull(bVar);
                CameraInternal cameraInternal = hVar.f10483g;
                Objects.requireNonNull(cameraInternal);
                Y.b bVarR2 = hVar.r(useCase, bVar, cameraInternal, sVar2, iM2, z11, false);
                int iV = hVar.f10482f.a().v(((o) useCase.f13575h).S(0));
                g gVar = (g) hVar.f10479c.get(useCase);
                Objects.requireNonNull(gVar);
                gVar.f10475c.f10496c = iV;
                map2.put(useCase, new X.a(bVarR, bVarR2));
                map = map2;
            }
            HashMap map3 = map;
            j.c cVarB = this.f10467x.b(new b(sVarN2, sVar2, new ArrayList(map3.values())));
            HashMap map4 = new HashMap();
            for (Map.Entry entry : map3.entrySet()) {
                map4.put((UseCase) entry.getKey(), cVarB.get(entry.getValue()));
            }
            hVar.w(map4, hVar.u(sVarN2, z11));
        }
        Object[] objArr2 = {this.f10458F.c(), this.f10459G.c()};
        ArrayList arrayList2 = new ArrayList(2);
        for (int i12 = i10; i12 < 2; i12++) {
            Object obj2 = objArr2[i12];
            Objects.requireNonNull(obj2);
            arrayList2.add(obj2);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    public final s N(String str, String str2, androidx.camera.core.impl.v<?> vVar, u uVar, u uVar2) {
        Matrix matrix = this.f13579l;
        CameraInternal cameraInternalD = d();
        Objects.requireNonNull(cameraInternalD);
        boolean zN = cameraInternalD.n();
        Size sizeF = uVar.f();
        Rect rect = this.f13578k;
        if (rect == null) {
            rect = new Rect(0, 0, sizeF.getWidth(), sizeF.getHeight());
        }
        Rect rect2 = rect;
        CameraInternal cameraInternalD2 = d();
        Objects.requireNonNull(cameraInternalD2);
        int i10 = i(cameraInternalD2, false);
        CameraInternal cameraInternalD3 = d();
        Objects.requireNonNull(cameraInternalD3);
        s sVar = new s(3, 34, uVar, matrix, zN, rect2, i10, -1, q(cameraInternalD3));
        this.f10469z = sVar;
        boolean z10 = str2 != null;
        CameraInternal cameraInternalD4 = d();
        Objects.requireNonNull(cameraInternalD4);
        AbstractC1428o abstractC1428o = this.f13582o;
        if (abstractC1428o != null && abstractC1428o.f13894c != 2 && !z10 && abstractC1428o.f13893b != 1) {
            sVar = Q(sVar, cameraInternalD4);
        }
        this.f10454B = sVar;
        SessionConfig.b bVarO = O(this.f10469z, vVar, uVar);
        this.f10458F = bVarO;
        SessionConfig.c cVar = this.f10460H;
        if (cVar != null) {
            cVar.b();
        }
        SessionConfig.c cVar2 = new SessionConfig.c(new c(this, str, str2, vVar, uVar, uVar2));
        this.f10460H = cVar2;
        bVarO.f13660f = cVar2;
        return this.f10454B;
    }

    public final SessionConfig.b O(s sVar, androidx.camera.core.impl.v<?> vVar, u uVar) {
        SessionConfig.b bVarD = SessionConfig.b.d(vVar, uVar.f());
        h hVar = this.f10462s;
        Iterator<UseCase> it = hVar.f10477a.iterator();
        int i10 = -1;
        while (it.hasNext()) {
            int i11 = it.next().f13575h.x().f13652g.f13737c;
            Integer numValueOf = Integer.valueOf(i10);
            List<Integer> list = SessionConfig.f13645j;
            if (list.indexOf(numValueOf) < list.indexOf(Integer.valueOf(i11))) {
                i10 = i11;
            }
        }
        i.a aVar = bVarD.f13656b;
        if (i10 != -1) {
            aVar.f13744c = i10;
        }
        Size sizeF = uVar.f();
        Iterator<UseCase> it2 = hVar.f10477a.iterator();
        while (it2.hasNext()) {
            SessionConfig sessionConfigC = SessionConfig.b.d(it2.next().f13575h, sizeF).c();
            i iVar = sessionConfigC.f13652g;
            aVar.a(iVar.f13739e);
            for (AbstractC0961l abstractC0961l : sessionConfigC.f13650e) {
                aVar.b(abstractC0961l);
                ArrayList arrayList = bVarD.f13659e;
                if (!arrayList.contains(abstractC0961l)) {
                    arrayList.add(abstractC0961l);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback : sessionConfigC.f13649d) {
                ArrayList arrayList2 = bVarD.f13658d;
                if (!arrayList2.contains(stateCallback)) {
                    arrayList2.add(stateCallback);
                }
            }
            for (CameraDevice.StateCallback stateCallback2 : sessionConfigC.f13648c) {
                ArrayList arrayList3 = bVarD.f13657c;
                if (!arrayList3.contains(stateCallback2)) {
                    arrayList3.add(stateCallback2);
                }
            }
            bVarD.a(iVar.f13736b);
        }
        sVar.getClass();
        Q.q.a();
        sVar.b();
        D0.f.g("Consumer can only be linked once.", !sVar.f8689j);
        sVar.f8689j = true;
        bVarD.b(sVar.f8691l, uVar.b(), -1);
        aVar.b(hVar.f10484h);
        if (uVar.d() != null) {
            bVarD.a(uVar.d());
        }
        bVarD.f13662h = uVar.g();
        a(bVarD, uVar);
        return bVarD;
    }

    public final s Q(s sVar, CameraInternal cameraInternal) {
        int i10;
        Rect rect;
        AbstractC1428o abstractC1428o = this.f13582o;
        abstractC1428o.getClass();
        this.f10465v = new v(cameraInternal, new w(abstractC1428o), "StreamSharing");
        AbstractC1428o abstractC1428o2 = this.f13582o;
        abstractC1428o2.getClass();
        boolean z10 = false;
        if (abstractC1428o2.f13894c == 1) {
            CameraInternal cameraInternalD = d();
            cameraInternalD.getClass();
            i10 = i(cameraInternalD, false);
        } else {
            i10 = 0;
        }
        AbstractC1428o abstractC1428o3 = this.f13582o;
        abstractC1428o3.getClass();
        if (abstractC1428o3.f13894c == 1) {
            Size sizeF = sVar.f8686g.f();
            RectF rectF = Q.r.f6100a;
            rect = new Rect(0, 0, sizeF.getWidth(), sizeF.getHeight());
        } else {
            rect = sVar.f8683d;
        }
        Size sizeH = Q.r.h(Q.r.g(rect), i10);
        AbstractC1428o abstractC1428o4 = this.f13582o;
        abstractC1428o4.getClass();
        if (abstractC1428o4.f13894c == 1) {
            CameraInternal cameraInternalD2 = d();
            cameraInternalD2.getClass();
            if (cameraInternalD2.c() && cameraInternalD2.n()) {
                z10 = true;
            }
        }
        Y.b bVar = new Y.b(UUID.randomUUID(), sVar.f8685f, sVar.f8680a, rect, sizeH, i10, z10, true);
        s sVar2 = this.f10465v.c(new c(sVar, Collections.singletonList(bVar))).get(bVar);
        Objects.requireNonNull(sVar2);
        return sVar2;
    }

    public final void R(s sVar, v vVar, boolean z10) {
        boolean z11 = this.f13578k != null;
        int iM = m();
        h hVar = this.f10462s;
        hVar.getClass();
        HashMap map = new HashMap();
        for (UseCase useCase : hVar.f10477a) {
            Y.b bVarR = hVar.r(useCase, hVar.f10487k, hVar.f10482f, sVar, iM, z11, z10);
            int iV = hVar.f10482f.a().v(((o) useCase.f13575h).S(0));
            g gVar = (g) hVar.f10479c.get(useCase);
            Objects.requireNonNull(gVar);
            gVar.f10475c.f10496c = iV;
            map.put(useCase, bVarR);
        }
        v.c cVarC = vVar.c(new c(sVar, new ArrayList(map.values())));
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            map2.put((UseCase) entry.getKey(), cVarC.get(entry.getValue()));
        }
        hVar.w(map2, hVar.u(sVar, z11));
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.v<?> g(boolean z10, UseCaseConfigFactory useCaseConfigFactory) {
        f fVar = this.f10461r;
        Config configA = useCaseConfigFactory.a(fVar.D(), 1);
        if (z10) {
            configA = Config.I(configA, fVar.f10472P);
        }
        if (configA == null) {
            return null;
        }
        return ((e) n(configA)).c();
    }

    @Override // androidx.camera.core.UseCase
    public final Set<F> k(InterfaceC0969u interfaceC0969u) {
        Set<UseCase> set = this.f10462s.f10477a;
        HashSet hashSet = null;
        if (set.isEmpty()) {
            return null;
        }
        Iterator<UseCase> it = set.iterator();
        while (it.hasNext()) {
            Set<F> setK = it.next().k(interfaceC0969u);
            if (setK != null) {
                if (hashSet == null) {
                    hashSet = new HashSet(setK);
                } else {
                    hashSet.retainAll(setK);
                }
            }
        }
        return hashSet;
    }

    @Override // androidx.camera.core.UseCase
    public final Set<Integer> l() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.v.b<?, ?, ?> n(Config config) {
        return new e(q.X(config));
    }

    @Override // androidx.camera.core.UseCase
    public final void v() {
        h hVar = this.f10462s;
        for (UseCase useCase : hVar.f10477a) {
            g gVar = (g) hVar.f10479c.get(useCase);
            Objects.requireNonNull(gVar);
            useCase.b(gVar, null, null, useCase.g(true, hVar.f10481e));
        }
    }

    @Override // androidx.camera.core.UseCase
    public final void w() {
        Iterator<UseCase> it = this.f10462s.f10477a.iterator();
        while (it.hasNext()) {
            it.next().w();
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01bc  */
    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.v<?> x(InterfaceC0969u interfaceC0969u, androidx.camera.core.impl.v.b<?, ?, ?> bVar) {
        Rational rational;
        boolean z10;
        List<Size> arrayList;
        Z.c cVarK;
        p pVarB = bVar.b();
        h hVar = this.f10462s;
        b bVar2 = hVar.f10487k;
        InterfaceC0969u interfaceC0969u2 = bVar2.f10443f;
        List<Size> listC = interfaceC0969u2.C(34);
        Set<androidx.camera.core.impl.v<?>> set = bVar2.f10441d;
        for (androidx.camera.core.impl.v<?> vVar : set) {
            if (!vVar.u() && (vVar instanceof o) && (cVarK = ((o) vVar).k()) != null && cVarK.f10140c == 1) {
                ArrayList arrayList2 = new ArrayList(listC);
                arrayList2.addAll(interfaceC0969u2.t(34));
                listC = arrayList2;
                break;
            }
        }
        F f10 = null;
        List list = (List) pVarB.e(o.f13780v, null);
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    arrayList = new ArrayList<>();
                    break;
                }
                Pair pair = (Pair) it.next();
                if (((Integer) pair.first).equals(34)) {
                    arrayList = Arrays.asList((Size[]) pair.second);
                    break;
                }
            }
            listC = arrayList;
        }
        ArrayList arrayList3 = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator<androidx.camera.core.impl.v<?>> it2 = set.iterator();
        while (it2.hasNext()) {
            hashSet.addAll(bVar2.c(it2.next()));
        }
        Iterator it3 = hashSet.iterator();
        while (true) {
            boolean zHasNext = it3.hasNext();
            rational = bVar2.f10440c;
            if (!zHasNext) {
                break;
            }
            if (!Q.a.a(rational, (Size) it3.next())) {
                arrayList3.addAll(bVar2.g(bVar2.f10439b, listC, false));
                break;
            }
        }
        int size = arrayList3.size();
        if (!set.isEmpty()) {
            Iterator<androidx.camera.core.impl.v<?>> it4 = set.iterator();
            loop4: do {
                if (!it4.hasNext()) {
                    size = 0;
                    break;
                }
                Iterator<Size> it5 = bVar2.c(it4.next()).iterator();
                z10 = false;
                boolean z11 = false;
                while (it5.hasNext()) {
                    boolean zA = Q.a.a(rational, it5.next());
                    if (zA) {
                        z10 = true;
                    }
                    if (z11 && zA) {
                        break loop4;
                    }
                    if (!zA) {
                        z11 = true;
                    }
                }
            } while (z10);
        }
        arrayList3.addAll(size, bVar2.g(rational, listC, false));
        arrayList3.addAll(bVar2.f(listC, false));
        if (arrayList3.isEmpty()) {
            h0.f("ResolutionsMerger", "Failed to find a parent resolution that does not result in double-cropping, this might due to camera not supporting 4:3 and 16:9resolutions or a strict ResolutionSelector settings. Starting resolution selection process with resolutions that might have a smaller FOV.");
            arrayList3.addAll(bVar2.f(listC, true));
        }
        h0.a("ResolutionsMerger", "Parent resolutions: " + arrayList3);
        pVarB.s(o.f13782x, arrayList3);
        androidx.camera.core.impl.d dVar = androidx.camera.core.impl.v.f13838C;
        HashSet hashSet2 = hVar.f10485i;
        Iterator it6 = hashSet2.iterator();
        int iMax = 0;
        while (it6.hasNext()) {
            iMax = Math.max(iMax, ((androidx.camera.core.impl.v) it6.next()).r());
        }
        pVarB.s(dVar, Integer.valueOf(iMax));
        ArrayList arrayList4 = new ArrayList();
        Iterator it7 = hashSet2.iterator();
        while (it7.hasNext()) {
            arrayList4.add(((androidx.camera.core.impl.v) it7.next()).i());
        }
        if (!arrayList4.isEmpty()) {
            F f11 = (F) arrayList4.get(0);
            Integer numValueOf = Integer.valueOf(f11.f13468a);
            Integer numValueOf2 = Integer.valueOf(f11.f13469b);
            int i10 = 1;
            while (true) {
                if (i10 >= arrayList4.size()) {
                    f10 = new F(numValueOf.intValue(), numValueOf2.intValue());
                    break;
                }
                F f12 = (F) arrayList4.get(i10);
                Integer numValueOf3 = Integer.valueOf(f12.f13468a);
                if (numValueOf.equals(0)) {
                    numValueOf = numValueOf3;
                } else if (!numValueOf3.equals(0)) {
                    if (numValueOf.equals(2) && !numValueOf3.equals(1)) {
                        numValueOf = numValueOf3;
                    } else if ((!numValueOf3.equals(2) || numValueOf.equals(1)) && !numValueOf.equals(numValueOf3)) {
                        numValueOf = null;
                    }
                }
                Integer numValueOf4 = Integer.valueOf(f12.f13469b);
                if (numValueOf2.equals(0)) {
                    numValueOf2 = numValueOf4;
                } else if (!numValueOf4.equals(0) && !numValueOf2.equals(numValueOf4)) {
                    numValueOf2 = null;
                }
                if (numValueOf == null || numValueOf2 == null) {
                    break;
                }
                i10++;
            }
        }
        if (f10 == null) {
            throw new IllegalArgumentException("Failed to merge child dynamic ranges, can not find a dynamic range that satisfies all children.");
        }
        pVarB.s(n.f13772n, f10);
        androidx.camera.core.impl.d dVar2 = androidx.camera.core.impl.v.f13840E;
        Range<Integer> rangeExtend = u.f13788a;
        Iterator it8 = hashSet2.iterator();
        while (it8.hasNext()) {
            Range<Integer> rangeJ = ((androidx.camera.core.impl.v) it8.next()).J(rangeExtend);
            Objects.requireNonNull(rangeJ);
            if (u.f13788a.equals(rangeExtend)) {
                rangeExtend = rangeJ;
            } else {
                try {
                    rangeExtend = rangeExtend.intersect(rangeJ);
                } catch (IllegalArgumentException unused) {
                    h0.a("VirtualCameraAdapter", "No intersected frame rate can be found from the target frame rate settings of the UseCases! Resolved: " + rangeExtend + " <<>> " + rangeJ);
                    rangeExtend = rangeExtend.extend(rangeJ);
                }
            }
        }
        pVarB.s(dVar2, rangeExtend);
        Iterator<UseCase> it9 = hVar.f10477a.iterator();
        while (it9.hasNext()) {
            androidx.camera.core.impl.v vVar2 = (androidx.camera.core.impl.v) hVar.f10486j.get(it9.next());
            Objects.requireNonNull(vVar2);
            if (vVar2.E() != 0) {
                pVarB.s(androidx.camera.core.impl.v.f13847L, Integer.valueOf(vVar2.E()));
            }
            if (vVar2.N() != 0) {
                pVarB.s(androidx.camera.core.impl.v.f13846K, Integer.valueOf(vVar2.N()));
            }
        }
        return bVar.c();
    }

    @Override // androidx.camera.core.UseCase
    public final void z() {
        Iterator<UseCase> it = this.f10462s.f10477a.iterator();
        while (it.hasNext()) {
            it.next().z();
        }
    }
}
