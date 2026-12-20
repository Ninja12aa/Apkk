package p000a0;

import D0.f;
import O.AbstractC0961l;
import O.InterfaceC0963n;
import O.K;
import Q.q;
import Q.r;
import W.o;
import W.s;
import Y.b;
import android.util.Size;
import androidx.camera.core.U;
import androidx.camera.core.UseCase;
import androidx.camera.core.h0;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.v;
import androidx.camera.core.l0;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: VirtualCameraAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements UseCase.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<UseCase> f10477a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final UseCaseConfigFactory f10481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CameraInternal f10482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CameraInternal f10483g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f10485i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f10486j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f10487k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f10488l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f10478b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f10479c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f10480d = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f10484h = new a(this);

    /* JADX INFO: compiled from: VirtualCameraAdapter.java */
    public static class a extends AbstractC0961l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<h> f10489a;

        public a(h hVar) {
            this.f10489a = new WeakReference<>(hVar);
        }

        @Override // O.AbstractC0961l
        public final void b(int i10, InterfaceC0963n interfaceC0963n) {
            h hVar = this.f10489a.get();
            if (hVar != null) {
                Iterator<UseCase> it = hVar.f10477a.iterator();
                while (it.hasNext()) {
                    SessionConfig sessionConfig = it.next().f13583p;
                    Iterator<AbstractC0961l> it2 = sessionConfig.f13652g.f13739e.iterator();
                    while (it2.hasNext()) {
                        it2.next().b(i10, new i(sessionConfig.f13652g.f13741g, interfaceC0963n));
                    }
                }
            }
        }
    }

    public h(CameraInternal cameraInternal, CameraInternal cameraInternal2, Set<UseCase> set, UseCaseConfigFactory useCaseConfigFactory, d.a aVar) {
        this.f10482f = cameraInternal;
        this.f10483g = cameraInternal2;
        this.f10481e = useCaseConfigFactory;
        this.f10477a = set;
        HashMap map = new HashMap();
        for (UseCase useCase : set) {
            map.put(useCase, useCase.r(cameraInternal.p(), null, useCase.g(true, useCaseConfigFactory)));
        }
        this.f10486j = map;
        HashSet hashSet = new HashSet(map.values());
        this.f10485i = hashSet;
        this.f10487k = new b(cameraInternal, hashSet);
        if (this.f10483g != null) {
            this.f10488l = new b(this.f10483g, hashSet);
        }
        for (UseCase useCase2 : set) {
            this.f10480d.put(useCase2, Boolean.FALSE);
            this.f10479c.put(useCase2, new g(cameraInternal, this, aVar));
        }
    }

    public static void s(s sVar, K k10, SessionConfig sessionConfig) {
        sVar.e();
        try {
            q.a();
            sVar.b();
            s.a aVar = sVar.f8691l;
            Objects.requireNonNull(aVar);
            aVar.g(k10, new o(aVar, 0));
        } catch (K.a unused) {
            SessionConfig.d dVar = sessionConfig.f13651f;
            if (dVar != null) {
                dVar.a(sessionConfig, SessionConfig.SessionError.SESSION_ERROR_SURFACE_NEEDS_RESET);
            }
        }
    }

    public static K t(UseCase useCase) {
        List<K> listB = useCase instanceof U ? useCase.f13583p.b() : Collections.unmodifiableList(useCase.f13583p.f13652g.f13735a);
        f.g(null, listB.size() <= 1);
        if (listB.size() == 1) {
            return listB.get(0);
        }
        return null;
    }

    @Override // androidx.camera.core.UseCase.b
    public final void b(UseCase useCase) {
        q.a();
        if (v(useCase)) {
            return;
        }
        this.f10480d.put(useCase, Boolean.TRUE);
        K kT = t(useCase);
        if (kT != null) {
            s sVar = (s) this.f10478b.get(useCase);
            Objects.requireNonNull(sVar);
            s(sVar, kT, useCase.f13583p);
        }
    }

    @Override // androidx.camera.core.UseCase.b
    public final void d(UseCase useCase) {
        K kT;
        q.a();
        s sVar = (s) this.f10478b.get(useCase);
        Objects.requireNonNull(sVar);
        if (v(useCase) && (kT = t(useCase)) != null) {
            s(sVar, kT, useCase.f13583p);
        }
    }

    @Override // androidx.camera.core.UseCase.b
    public final void f(UseCase useCase) {
        q.a();
        if (v(useCase)) {
            s sVar = (s) this.f10478b.get(useCase);
            Objects.requireNonNull(sVar);
            K kT = t(useCase);
            if (kT != null) {
                s(sVar, kT, useCase.f13583p);
                return;
            }
            q.a();
            sVar.b();
            sVar.f8691l.a();
        }
    }

    @Override // androidx.camera.core.UseCase.b
    public final void q(UseCase useCase) {
        q.a();
        if (v(useCase)) {
            this.f10480d.put(useCase, Boolean.FALSE);
            s sVar = (s) this.f10478b.get(useCase);
            Objects.requireNonNull(sVar);
            q.a();
            sVar.b();
            sVar.f8691l.a();
        }
    }

    public final b r(UseCase useCase, b bVar, CameraInternal cameraInternal, s sVar, int i10, boolean z10, boolean z11) {
        int i11;
        int iV = cameraInternal.a().v(i10);
        boolean zF = r.f(sVar.f8681b);
        v<?> vVar = (v) this.f10486j.get(useCase);
        Objects.requireNonNull(vVar);
        p000a0.a aVarB = bVar.b(vVar, sVar.f8683d, r.b(sVar.f8681b), z10);
        int iJ = r.j((sVar.f8688i + cameraInternal.a().v(((androidx.camera.core.impl.o) useCase.f13575h).S(0))) - iV);
        boolean zQ = z11 ? false : useCase.q(cameraInternal) ^ zF;
        if (useCase instanceof l0) {
            i11 = 1;
        } else {
            i11 = useCase instanceof U ? 4 : 2;
        }
        return new b(UUID.randomUUID(), i11, useCase instanceof U ? 256 : 34, aVarB.f10433a, r.h(aVarB.f10434b, iJ), iJ, zQ, false);
    }

    public final HashMap u(s sVar, boolean z10) {
        HashMap map = new HashMap();
        for (UseCase useCase : this.f10477a) {
            v<?> vVar = (v) this.f10486j.get(useCase);
            Objects.requireNonNull(vVar);
            Size size = this.f10487k.b(vVar, sVar.f8683d, r.b(sVar.f8681b), z10).f10435c;
            map.put(useCase, size);
            h0.a("VirtualCameraAdapter", "Selected child size: " + size + ", useCase: " + useCase);
        }
        return map;
    }

    public final boolean v(UseCase useCase) {
        Boolean bool = (Boolean) this.f10480d.get(useCase);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    public final void w(HashMap map, HashMap map2) {
        HashMap map3 = this.f10478b;
        map3.clear();
        map3.putAll(map);
        for (Map.Entry entry : map3.entrySet()) {
            UseCase useCase = (UseCase) entry.getKey();
            s sVar = (s) entry.getValue();
            useCase.G(sVar.f8683d);
            useCase.E(sVar.f8681b);
            androidx.camera.core.impl.f.b bVarI = sVar.f8686g.i();
            Size size = (Size) map2.get(useCase);
            if (size != null) {
                bVarI.f13718b = size;
            }
            useCase.J(bVarI.a(), null);
            useCase.u();
        }
    }
}
