package S;

import O.C0952c;
import O.C0953d;
import O.C0966q;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.AbstractC1428o;
import androidx.camera.core.B0;
import androidx.camera.core.C1432t;
import androidx.camera.core.E;
import androidx.camera.core.F;
import androidx.camera.core.InterfaceC1426m;
import androidx.camera.core.InterfaceC1433u;
import androidx.camera.core.U;
import androidx.camera.core.UseCase;
import androidx.camera.core.h0;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.v;
import androidx.camera.core.l0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraUseCaseAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC1426m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.impl.a f6671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.camera.core.impl.a f6672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UseCaseConfigFactory f6673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1432t f6674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f6675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f6676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final I.a f6677g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public B0 f6678h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<AbstractC1428o> f6679i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Range<Integer> f6680j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.camera.core.impl.g f6681k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f6682l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f6683m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Config f6684n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public UseCase f6685o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p000a0.d f6686p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final E f6687q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final E f6688r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final U.e f6689s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final j f6690t;

    /* JADX INFO: compiled from: CameraUseCaseAdapter.java */
    public static final class a extends Exception {
        public a() {
        }

        public a(String str) {
            super(str);
        }

        public a(Throwable th) {
            super(th);
        }
    }

    /* JADX INFO: compiled from: CameraUseCaseAdapter.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v<?> f6691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final v<?> f6692b;

        public b(v<?> vVar, v<?> vVar2) {
            this.f6691a = vVar;
            this.f6692b = vVar2;
        }
    }

    public d(CameraInternal cameraInternal, I.a aVar, j jVar, UseCaseConfigFactory useCaseConfigFactory) {
        C0953d c0953d = new C0953d(cameraInternal.p(), C0966q.f5402a);
        E e10 = E.f13456d;
        this(cameraInternal, null, c0953d, null, e10, e10, aVar, jVar, useCaseConfigFactory);
    }

    public d(CameraInternal cameraInternal, CameraInternal cameraInternal2, C0953d c0953d, C0953d c0953d2, E e10, E e11, I.a aVar, j jVar, UseCaseConfigFactory useCaseConfigFactory) {
        this.f6675e = new ArrayList();
        this.f6676f = new ArrayList();
        this.f6679i = Collections.emptyList();
        this.f6680j = u.f13788a;
        this.f6682l = new Object();
        this.f6683m = true;
        this.f6684n = null;
        this.f6689s = new U.e();
        this.f6681k = c0953d.f5336d;
        this.f6671a = new androidx.camera.core.impl.a(cameraInternal, c0953d);
        if (cameraInternal2 == null || c0953d2 == null) {
            this.f6672b = null;
        } else {
            this.f6672b = new androidx.camera.core.impl.a(cameraInternal2, c0953d2);
        }
        this.f6687q = e10;
        this.f6688r = e11;
        this.f6677g = aVar;
        this.f6673c = useCaseConfigFactory;
        this.f6674d = C1432t.a.b(c0953d, c0953d2);
        this.f6690t = jVar;
    }

    public static boolean A(LinkedHashSet linkedHashSet) {
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            if (useCase instanceof U) {
                v<?> vVar = useCase.f13575h;
                androidx.camera.core.impl.d dVar = androidx.camera.core.impl.m.f13762U;
                if (vVar.b(dVar)) {
                    Integer num = (Integer) vVar.a(dVar);
                    num.getClass();
                    if (num.intValue() == 2) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public static void C(HashMap map) {
        HashSet hashSet;
        for (Map.Entry entry : map.entrySet()) {
            UseCase useCase = (UseCase) entry.getKey();
            Set set = (Set) entry.getValue();
            if (set != null) {
                useCase.getClass();
                hashSet = new HashSet(set);
            } else {
                hashSet = null;
            }
            useCase.f13574g = hashSet;
        }
    }

    public static ArrayList D(List list, Collection collection) {
        ArrayList arrayList = new ArrayList(list);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            useCase.getClass();
            useCase.f13582o = null;
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                AbstractC1428o abstractC1428o = (AbstractC1428o) it2.next();
                if (useCase.p(abstractC1428o.f13892a)) {
                    D0.f.g(useCase + " already has effect" + useCase.f13582o, useCase.f13582o == null);
                    D0.f.b(useCase.p(abstractC1428o.f13892a));
                    useCase.f13582o = abstractC1428o;
                    arrayList.remove(abstractC1428o);
                }
            }
        }
        return arrayList;
    }

    public static HashMap f(LinkedHashSet linkedHashSet, K.a aVar) {
        HashMap map = new HashMap();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            map.put(useCase, useCase.f13574g);
            HashSet hashSet = null;
            Set<J.a> set = aVar != null ? aVar.f4103a : null;
            if (set != null) {
                hashSet = new HashSet(set);
            }
            useCase.f13574g = hashSet;
        }
        return map;
    }

    public static Matrix s(Rect rect, Size size) {
        D0.f.a("Cannot compute viewport crop rects zero sized sensor rect.", rect.width() > 0 && rect.height() > 0);
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    public static U t() {
        U.b bVar = new U.b();
        androidx.camera.core.impl.d dVar = o.f6715b;
        androidx.camera.core.impl.q qVar = bVar.f13559a;
        qVar.s(dVar, "ImageCapture-Extra");
        Integer num = (Integer) qVar.e(androidx.camera.core.impl.m.f13761T, null);
        if (num != null) {
            qVar.s(androidx.camera.core.impl.n.f13770l, num);
        } else {
            U.c cVar = U.f13546C;
            androidx.camera.core.impl.d dVar2 = androidx.camera.core.impl.m.f13762U;
            if (Objects.equals(qVar.e(dVar2, null), 2)) {
                qVar.s(androidx.camera.core.impl.n.f13770l, 32);
            } else if (Objects.equals(qVar.e(dVar2, null), 3)) {
                qVar.s(androidx.camera.core.impl.n.f13770l, 32);
                qVar.s(androidx.camera.core.impl.n.f13771m, 256);
            } else if (Objects.equals(qVar.e(dVar2, null), 1)) {
                qVar.s(androidx.camera.core.impl.n.f13770l, 4101);
                qVar.s(androidx.camera.core.impl.n.f13772n, F.f13461c);
            } else {
                qVar.s(androidx.camera.core.impl.n.f13770l, 256);
            }
        }
        androidx.camera.core.impl.m mVar = new androidx.camera.core.impl.m(r.V(qVar));
        androidx.camera.core.impl.o.A(mVar);
        U u10 = new U(mVar);
        Size size = (Size) qVar.e(androidx.camera.core.impl.o.f13777s, null);
        if (size != null) {
            u10.f13553v = new Rational(size.getWidth(), size.getHeight());
        }
        D0.f.f((Executor) qVar.e(g.f6693a, androidx.camera.core.impl.utils.executor.a.c()), "The IO executor can't be null");
        androidx.camera.core.impl.d dVar3 = androidx.camera.core.impl.m.f13759R;
        if (qVar.f13786P.containsKey(dVar3)) {
            Integer num2 = (Integer) qVar.a(dVar3);
            if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                throw new IllegalArgumentException("The flash mode is not allowed to set: " + num2);
            }
            if (num2.intValue() == 3 && qVar.e(androidx.camera.core.impl.m.f13766Y, null) == null) {
                throw new IllegalArgumentException("A ScreenFlash instance is required for FLASH_MODE_SCREEN but was not found. If value from PreviewView.getScreenFlash() is set to ImageCapture.setScreenFlash(), ensure PreviewView.setScreenFlashWindow() is invoked first.");
            }
        }
        return u10;
    }

    public static HashMap w(List list, UseCaseConfigFactory useCaseConfigFactory, UseCaseConfigFactory useCaseConfigFactory2, Range range) {
        v vVarG;
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            if (useCase instanceof p000a0.d) {
                p000a0.d dVar = (p000a0.d) useCase;
                s sVar = new s(r.V(new l0.a().f13888a));
                androidx.camera.core.impl.o.A(sVar);
                v<?> vVarG2 = new l0(sVar).g(false, useCaseConfigFactory);
                if (vVarG2 == null) {
                    vVarG = null;
                } else {
                    androidx.camera.core.impl.q qVarX = androidx.camera.core.impl.q.X(vVarG2);
                    qVarX.Z(o.f6716c);
                    vVarG = ((p000a0.e) dVar.n(qVarX)).c();
                }
            } else {
                vVarG = useCase.g(false, useCaseConfigFactory);
            }
            v<?> vVarG3 = useCase.g(true, useCaseConfigFactory2);
            androidx.camera.core.impl.q qVarX2 = vVarG3 != null ? androidx.camera.core.impl.q.X(vVarG3) : androidx.camera.core.impl.q.W();
            qVarX2.s(v.f13839D, 0);
            if (!u.f13788a.equals(range)) {
                qVarX2.Y(v.f13840E, Config.OptionPriority.HIGH_PRIORITY_REQUIRED, range);
                qVarX2.s(v.f13841F, Boolean.TRUE);
            }
            map.put(useCase, new b(vVarG, useCase.n(qVarX2).c()));
        }
        return map;
    }

    public final void B(ArrayList arrayList) {
        synchronized (this.f6682l) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((UseCase) it.next()).f13574g = null;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f6675e);
            linkedHashSet.removeAll(arrayList);
            d(r(linkedHashSet, this.f6672b != null));
        }
    }

    @Override // androidx.camera.core.InterfaceC1426m
    public final InterfaceC1433u a() {
        return this.f6671a.f13684b;
    }

    public final void b(Collection<UseCase> collection, K.a aVar) {
        h0.a("CameraUseCaseAdapter", "addUseCases: appUseCasesToAdd = " + collection + ", featureGroup = " + aVar);
        synchronized (this.f6682l) {
            try {
                androidx.camera.core.impl.a aVar2 = this.f6671a;
                androidx.camera.core.impl.g gVar = this.f6681k;
                aVar2.e(gVar);
                androidx.camera.core.impl.a aVar3 = this.f6672b;
                if (aVar3 != null) {
                    aVar3.e(gVar);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.f6675e);
                linkedHashSet.addAll(collection);
                HashMap mapF = f(linkedHashSet, aVar);
                try {
                    d(r(linkedHashSet, this.f6672b != null));
                } catch (IllegalArgumentException e10) {
                    C(mapF);
                    throw new a(e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(S.b bVar) {
        Map<UseCase, u> map = bVar.f6668i.f6699a;
        Collection<UseCase> collection = bVar.f6661b;
        synchronized (this.f6682l) {
            try {
                if (this.f6678h != null && !collection.isEmpty()) {
                    boolean z10 = this.f6671a.f13684b.f5308a.s() == 0;
                    Rect rectP = this.f6671a.f13684b.f5308a.p();
                    B0 b10 = this.f6678h;
                    Rational rational = b10.f13431b;
                    int iV = this.f6671a.f13684b.f5308a.v(b10.f13432c);
                    B0 b11 = this.f6678h;
                    HashMap mapA = q.a(rectP, z10, rational, iV, b11.f13430a, b11.f13433d, map);
                    for (UseCase useCase : collection) {
                        Rect rect = (Rect) mapA.get(useCase);
                        rect.getClass();
                        useCase.G(rect);
                    }
                }
                for (UseCase useCase2 : collection) {
                    Rect rectP2 = this.f6671a.f13684b.f5308a.p();
                    u uVar = map.get(useCase2);
                    uVar.getClass();
                    useCase2.E(s(rectP2, uVar.f()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        List<AbstractC1428o> list = this.f6679i;
        Collection<UseCase> collection2 = bVar.f6661b;
        Collection<UseCase> collection3 = bVar.f6660a;
        ArrayList arrayListD = D(list, collection2);
        ArrayList arrayList = new ArrayList(collection3);
        arrayList.removeAll(collection2);
        ArrayList arrayListD2 = D(arrayListD, arrayList);
        if (!arrayListD2.isEmpty()) {
            h0.f("CameraUseCaseAdapter", "Unused effects: " + arrayListD2);
        }
        Iterator<UseCase> it = bVar.f6664e.iterator();
        while (it.hasNext()) {
            it.next().H(this.f6671a);
        }
        this.f6671a.l(bVar.f6664e);
        if (this.f6672b != null) {
            for (UseCase useCase3 : bVar.f6664e) {
                androidx.camera.core.impl.a aVar = this.f6672b;
                Objects.requireNonNull(aVar);
                useCase3.H(aVar);
            }
            androidx.camera.core.impl.a aVar2 = this.f6672b;
            Objects.requireNonNull(aVar2);
            aVar2.l(bVar.f6664e);
        }
        if (bVar.f6664e.isEmpty()) {
            for (UseCase useCase4 : bVar.f6663d) {
                Map<UseCase, u> map2 = bVar.f6668i.f6699a;
                if (map2.containsKey(useCase4)) {
                    u uVar2 = map2.get(useCase4);
                    Objects.requireNonNull(uVar2);
                    Config configD = uVar2.d();
                    if (configD != null) {
                        SessionConfig sessionConfig = useCase4.f13583p;
                        Config configD2 = uVar2.d();
                        Config config = sessionConfig.f13652g.f13736b;
                        Objects.requireNonNull(configD2);
                        if (configD2.d().size() == sessionConfig.f13652g.f13736b.d().size()) {
                            Iterator<Config.a<?>> it2 = configD2.d().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    Config.a<?> next = it2.next();
                                    if (!config.b(next) || !Objects.equals(config.a(next), configD2.a(next))) {
                                    }
                                }
                            }
                        }
                        useCase4.f13576i = useCase4.B(configD);
                        if (this.f6683m) {
                            this.f6671a.f(useCase4);
                            androidx.camera.core.impl.a aVar3 = this.f6672b;
                            if (aVar3 != null) {
                                aVar3.f(useCase4);
                            }
                        }
                    }
                }
            }
        }
        for (UseCase useCase5 : bVar.f6662c) {
            b bVar2 = bVar.f6667h.get(useCase5);
            Objects.requireNonNull(bVar2);
            androidx.camera.core.impl.a aVar4 = this.f6672b;
            if (aVar4 != null) {
                useCase5.b(this.f6671a, aVar4, bVar2.f6691a, bVar2.f6692b);
                u uVar3 = bVar.f6668i.f6699a.get(useCase5);
                uVar3.getClass();
                i iVar = bVar.f6669j;
                iVar.getClass();
                useCase5.J(uVar3, iVar.f6699a.get(useCase5));
            } else {
                useCase5.b(this.f6671a, null, bVar2.f6691a, bVar2.f6692b);
                u uVar4 = bVar.f6668i.f6699a.get(useCase5);
                uVar4.getClass();
                useCase5.J(uVar4, null);
            }
        }
        if (this.f6683m) {
            this.f6671a.k(bVar.f6662c);
            androidx.camera.core.impl.a aVar5 = this.f6672b;
            if (aVar5 != null) {
                aVar5.k(bVar.f6662c);
            }
        }
        Iterator<UseCase> it3 = bVar.f6662c.iterator();
        while (it3.hasNext()) {
            it3.next().u();
        }
        this.f6675e.clear();
        this.f6675e.addAll(bVar.f6660a);
        this.f6676f.clear();
        this.f6676f.addAll(bVar.f6661b);
        this.f6685o = bVar.f6666g;
        this.f6686p = bVar.f6665f;
    }

    public final void q() {
        synchronized (this.f6682l) {
            try {
                if (!this.f6683m) {
                    if (!this.f6676f.isEmpty()) {
                        this.f6671a.e(this.f6681k);
                        androidx.camera.core.impl.a aVar = this.f6672b;
                        if (aVar != null) {
                            aVar.e(this.f6681k);
                        }
                    }
                    this.f6671a.k(this.f6676f);
                    androidx.camera.core.impl.a aVar2 = this.f6672b;
                    if (aVar2 != null) {
                        aVar2.k(this.f6676f);
                    }
                    synchronized (this.f6682l) {
                        try {
                            Config config = this.f6684n;
                            if (config != null) {
                                this.f6671a.f13685c.d(config);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    Iterator it = this.f6676f.iterator();
                    while (it.hasNext()) {
                        ((UseCase) it.next()).u();
                    }
                    this.f6683m = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:204:0x02ed  */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0181, code lost:
    
        if (r6 != false) goto L110;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final S.b r(java.util.LinkedHashSet r24, boolean r25) {
        /*
            Method dump skipped, instruction units count: 983
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: S.d.r(java.util.LinkedHashSet, boolean):S.b");
    }

    public final void u() {
        synchronized (this.f6682l) {
            try {
                if (this.f6683m) {
                    this.f6671a.l(new ArrayList(this.f6676f));
                    androidx.camera.core.impl.a aVar = this.f6672b;
                    if (aVar != null) {
                        aVar.l(new ArrayList(this.f6676f));
                    }
                    synchronized (this.f6682l) {
                        C0952c c0952c = this.f6671a.f13685c;
                        this.f6684n = c0952c.f13750b.i();
                        c0952c.k();
                    }
                    this.f6683m = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int v() {
        synchronized (this.f6682l) {
            try {
                return this.f6677g.a() == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final HashSet x(LinkedHashSet linkedHashSet, boolean z10) {
        int i10;
        HashSet hashSet = new HashSet();
        synchronized (this.f6682l) {
            try {
                Iterator<AbstractC1428o> it = this.f6679i.iterator();
                AbstractC1428o abstractC1428o = null;
                while (true) {
                    boolean z11 = true;
                    i10 = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    AbstractC1428o next = it.next();
                    int i11 = 0;
                    for (int i12 = next.f13892a; i12 != 0; i12 >>= 1) {
                        i11 += i12 & 1;
                    }
                    if (i11 > 1) {
                        if (abstractC1428o != null) {
                            z11 = false;
                        }
                        D0.f.g("Can only have one sharing effect.", z11);
                        abstractC1428o = next;
                    }
                }
                if (abstractC1428o != null) {
                    i10 = abstractC1428o.f13892a;
                }
                if (z10) {
                    i10 |= 3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            UseCase useCase = (UseCase) it2.next();
            D0.f.a("Only support one level of sharing for now.", !(useCase instanceof p000a0.d));
            if (useCase.p(i10)) {
                hashSet.add(useCase);
            }
        }
        return hashSet;
    }

    public final List<UseCase> y() {
        ArrayList arrayList;
        synchronized (this.f6682l) {
            arrayList = new ArrayList(this.f6675e);
        }
        return arrayList;
    }

    public final boolean z() {
        boolean z10;
        synchronized (this.f6682l) {
            z10 = this.f6681k.F() != null;
        }
        return z10;
    }
}
