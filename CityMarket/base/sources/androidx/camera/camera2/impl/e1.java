package androidx.camera.camera2.impl;

import O.InterfaceC0969u;
import O.l0;
import android.content.Context;
import android.media.MediaCodec;
import android.util.Log;
import android.util.Pair;
import android.util.Size;
import androidx.camera.camera2.adapter.SupportedSurfaceCombination;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.StreamUseCase;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.stabilization.VideoStabilization;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3273d;
import p316te.C3311w0;
import p364x.C;

/* JADX INFO: compiled from: UseCaseManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001(B©\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'¨\u0006)"}, d2 = {"Landroidx/camera/camera2/impl/e1;", "", "Landroidx/camera/camera2/pipe/h;", "cameraPipe", "LI/a;", "cameraCoordinator", "LB/p;", "builder", "Lx/F;", "zslControl", "Landroidx/camera/camera2/impl/v0;", "lowLightBoostControl", "Ljava/util/Set;", "Landroidx/camera/camera2/impl/R0;", "controls", "LD/a;", "camera2CameraControl", "Lx/l;", "cameraStateAdapter", "LYc/a;", "Landroidx/camera/core/impl/CameraInternal;", "cameraInternal", "Landroidx/camera/camera2/impl/m1;", "useCaseThreads", "LO/u;", "cameraInfoInternal", "LO/M;", "encoderProfilesProvider", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "Landroidx/camera/core/B;", "cameraXConfig", "Landroidx/camera/camera2/impl/m;", "cameraGraphConfigProvider", "Landroid/content/Context;", "context", "Landroidx/camera/camera2/impl/g0;", "displayInfoManager", "<init>", "(Landroidx/camera/camera2/pipe/h;LI/a;LB/p;Lx/F;Landroidx/camera/camera2/impl/v0;Ljava/util/Set;LD/a;Lx/l;LYc/a;LYc/a;LYc/a;LO/M;Landroidx/camera/camera2/impl/q;Landroidx/camera/core/B;Landroidx/camera/camera2/impl/m;Landroid/content/Context;Landroidx/camera/camera2/impl/g0;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e1 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f12139A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.h f12140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final I.a f12141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final B.p f12142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p364x.F f12143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C1344v0 f12144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p364x.l f12145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Yc.a<CameraInternal> f12146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Yc.a<InterfaceC0969u> f12147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final O.M f12148i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final InterfaceC1334q f12149j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final androidx.camera.core.B f12150k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final C1326m f12151l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final Object f12152m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public O.l0 f12153n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f12154o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f12155p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f12156q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f12157r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f12158s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f12159t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final C1352z0 f12160u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final SupportedSurfaceCombination f12161v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final C.e f12162w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final D7.b f12163x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public volatile B.o f12164y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public final ArrayList f12165z;

    /* JADX INFO: compiled from: UseCaseManager.kt */
    public interface a {
        void b(@NotNull LinkedHashSet linkedHashSet);
    }

    public e1(@NotNull androidx.camera.camera2.pipe.h cameraPipe, @NotNull I.a cameraCoordinator, @NotNull B.p builder, @NotNull p364x.F zslControl, @NotNull C1344v0 lowLightBoostControl, @NotNull Set<R0> controls, @NotNull D.a camera2CameraControl, @NotNull p364x.l cameraStateAdapter, @NotNull Yc.a<CameraInternal> cameraInternal, @NotNull Yc.a<m1> useCaseThreads, @NotNull Yc.a<InterfaceC0969u> cameraInfoInternal, @NotNull O.M encoderProfilesProvider, @NotNull InterfaceC1334q cameraProperties, @NotNull androidx.camera.core.B cameraXConfig, @NotNull C1326m cameraGraphConfigProvider, @NotNull Context context, @NotNull C1315g0 displayInfoManager) {
        Intrinsics.checkNotNullParameter(cameraPipe, "cameraPipe");
        Intrinsics.checkNotNullParameter(cameraCoordinator, "cameraCoordinator");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(zslControl, "zslControl");
        Intrinsics.checkNotNullParameter(lowLightBoostControl, "lowLightBoostControl");
        Intrinsics.checkNotNullParameter(controls, "controls");
        Intrinsics.checkNotNullParameter(camera2CameraControl, "camera2CameraControl");
        Intrinsics.checkNotNullParameter(cameraStateAdapter, "cameraStateAdapter");
        Intrinsics.checkNotNullParameter(cameraInternal, "cameraInternal");
        Intrinsics.checkNotNullParameter(useCaseThreads, "useCaseThreads");
        Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
        Intrinsics.checkNotNullParameter(encoderProfilesProvider, "encoderProfilesProvider");
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(cameraXConfig, "cameraXConfig");
        Intrinsics.checkNotNullParameter(cameraGraphConfigProvider, "cameraGraphConfigProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(displayInfoManager, "displayInfoManager");
        this.f12140a = cameraPipe;
        this.f12141b = cameraCoordinator;
        this.f12142c = builder;
        this.f12143d = zslControl;
        this.f12144e = lowLightBoostControl;
        this.f12145f = cameraStateAdapter;
        this.f12146g = cameraInternal;
        this.f12147h = cameraInfoInternal;
        this.f12148i = encoderProfilesProvider;
        this.f12149j = cameraProperties;
        this.f12150k = cameraXConfig;
        this.f12151l = cameraGraphConfigProvider;
        this.f12152m = new Object();
        this.f12154o = new LinkedHashSet();
        this.f12155p = new LinkedHashSet();
        this.f12157r = true;
        this.f12158s = true;
        this.f12159t = new LinkedHashSet();
        C1352z0.a aVar = new C1352z0.a(cameraProperties, displayInfoManager);
        this.f12160u = new C1352z0(aVar.f12437a, new C1352z0.b(), aVar.f12438b);
        this.f12161v = new SupportedSurfaceCombination(context, cameraProperties.getF12302c(), encoderProfilesProvider, androidx.camera.core.featuregroup.impl.a.f13611b);
        this.f12162w = new C.e(cameraProperties.getF12302c());
        this.f12163x = new D7.b(this, 7);
        this.f12165z = new ArrayList();
        LinkedHashSet linkedHashSetK0 = CollectionsKt.k0(controls);
        linkedHashSetK0.add(camera2CameraControl);
        this.f12139A = linkedHashSetK0;
    }

    public final void a(@NotNull UseCase useCase) {
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        synchronized (this.f12152m) {
            try {
                if (this.f12155p.add(useCase)) {
                    m();
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b(LinkedHashSet linkedHashSet) {
        boolean zBooleanValue = ((Boolean) this.f12150k.f13428P.e(androidx.camera.core.B.f13427a0, Boolean.TRUE)).booleanValue();
        C1352z0 c1352z0 = this.f12160u;
        if (zBooleanValue && !this.f12154o.contains(c1352z0) && k(linkedHashSet)) {
            c();
            return true;
        }
        if (!linkedHashSet.contains(c1352z0) || k(linkedHashSet)) {
            return false;
        }
        g(c1352z0);
        h(C2979o.c(c1352z0));
        c1352z0.H(this.f12146g.get());
        return true;
    }

    public final void c() {
        CameraInternal cameraInternal = this.f12146g.get();
        C1352z0 c1352z0 = this.f12160u;
        c1352z0.b(cameraInternal, null, null, null);
        c1352z0.J(androidx.camera.core.impl.u.a(B0.f11704a).a(), null);
        d(C2979o.c(c1352z0));
        a(c1352z0);
    }

    public final void d(@NotNull List<? extends UseCase> useCases) {
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        synchronized (this.f12152m) {
            if (useCases.isEmpty()) {
                String str = C1306c.f12063a;
                if (androidx.camera.core.h0.e(5, "CXCP")) {
                    Log.w(C1306c.f12063a, "Attach [] from " + this + " (Ignored)");
                }
                return;
            }
            String str2 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "Attaching " + useCases + " from " + this);
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : useCases) {
                if (!this.f12154o.contains((UseCase) obj)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((UseCase) it.next()).z();
            }
            if (this.f12154o.addAll(useCases) && !b(CollectionsKt.L(this.f12154o, this.f12155p))) {
                o();
                this.f12144e.b(CollectionsKt.i0(this.f12154o));
                l(this.f12154o);
            }
            if (this.f12157r) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((UseCase) it2.next()).w();
                }
            } else {
                this.f12159t.addAll(arrayList);
            }
            Unit unit = Unit.f31176a;
        }
    }

    @Nullable
    public final Object e(@NotNull p077ed.i iVar) {
        List listI0;
        synchronized (this.f12152m) {
            f();
            this.f12160u.D();
            listI0 = CollectionsKt.i0(this.f12165z);
        }
        Object objB = C3273d.b(listI0, iVar);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f31176a;
    }

    public final void f() {
        O.l0 l0Var;
        Q0 q0I = i();
        this.f12164y = null;
        this.f12141b.e(this.f12147h.get());
        if (q0I != null) {
            C3311w0 c3311w0Close = q0I.close();
            this.f12165z.add(c3311w0Close);
            c3311w0Close.L(new Ce.c(2, this, c3311w0Close));
        }
        synchronized (this.f12152m) {
            l0Var = this.f12153n;
        }
        if (l0Var != null) {
            l0Var.b();
        }
    }

    public final void g(@NotNull UseCase useCase) {
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        synchronized (this.f12152m) {
            try {
                if (this.f12155p.remove(useCase)) {
                    m();
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(@NotNull List<? extends UseCase> useCases) {
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        synchronized (this.f12152m) {
            if (useCases.isEmpty()) {
                String str = C1306c.f12063a;
                if (androidx.camera.core.h0.e(5, "CXCP")) {
                    Log.w(C1306c.f12063a, "Detaching [] from " + this + " (Ignored)");
                }
                return;
            }
            String str2 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "Detaching " + useCases + " from " + this);
            }
            this.f12155p.removeAll(useCases);
            for (UseCase useCase : useCases) {
                if (this.f12154o.contains(useCase)) {
                    useCase.A();
                }
            }
            if (this.f12154o.removeAll(useCases)) {
                if (b(CollectionsKt.L(this.f12154o, this.f12155p))) {
                    return;
                }
                if (this.f12154o.isEmpty()) {
                    this.f12143d.g(false);
                    this.f12144e.b(EmptyList.f31207a);
                } else {
                    o();
                    this.f12144e.b(CollectionsKt.i0(this.f12154o));
                }
                l(this.f12154o);
            }
            this.f12159t.removeAll(useCases);
            Unit unit = Unit.f31176a;
        }
    }

    @Nullable
    public final Q0 i() {
        B.o oVar = this.f12164y;
        if (oVar != null) {
            return oVar.f278m.get();
        }
        return null;
    }

    public final int j() {
        synchronized (this.f12152m) {
            if (this.f12141b.a() == 2) {
                return 1;
            }
            Unit unit = Unit.f31176a;
            return 0;
        }
    }

    public final boolean k(LinkedHashSet linkedHashSet) {
        boolean z10;
        SupportedSurfaceCombination supportedSurfaceCombination;
        int i10;
        boolean zB;
        androidx.camera.core.impl.v<?> vVar;
        List listC;
        boolean z11 = false;
        if (!((Boolean) this.f12150k.f13428P.e(androidx.camera.core.B.f13427a0, Boolean.TRUE)).booleanValue()) {
            return false;
        }
        if (!linkedHashSet.isEmpty()) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                UseCase useCase = (UseCase) it.next();
                C1352z0 c1352z0 = this.f12160u;
                if (!Intrinsics.a(useCase, c1352z0)) {
                    List<O.K> listB = useCase.f13583p.b();
                    Intrinsics.checkNotNullExpressionValue(listB, "getSurfaces(...)");
                    if (!listB.isEmpty()) {
                        LinkedHashSet linkedHashSet2 = this.f12154o;
                        ArrayList<UseCase> arrayList = new ArrayList();
                        for (Object obj : linkedHashSet2) {
                            if (!Intrinsics.a((UseCase) obj, c1352z0)) {
                                arrayList.add(obj);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            return z11;
                        }
                        if (!arrayList.isEmpty()) {
                            SessionConfig.g gVar = new SessionConfig.g();
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                gVar.a(((UseCase) it2.next()).f13583p);
                            }
                            SessionConfig sessionConfigB = gVar.b();
                            Intrinsics.checkNotNullExpressionValue(sessionConfigB, "build(...)");
                            List listUnmodifiableList = Collections.unmodifiableList(sessionConfigB.f13652g.f13735a);
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "getSurfaces(...)");
                            List<O.K> listB2 = sessionConfigB.b();
                            Intrinsics.checkNotNullExpressionValue(listB2, "getSurfaces(...)");
                            if (!listB2.isEmpty()) {
                                List<O.K> list = listB2;
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator<T> it3 = list.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            z10 = true;
                                            break;
                                        }
                                        if (!Intrinsics.a(((O.K) it3.next()).f5303j, MediaCodec.class)) {
                                            z10 = z11;
                                            break;
                                        }
                                    }
                                } else {
                                    z10 = true;
                                    break;
                                }
                                boolean zIsEmpty = listUnmodifiableList.isEmpty();
                                if (z10 || zIsEmpty) {
                                    if (c1352z0.c() == null) {
                                        c1352z0.J(androidx.camera.core.impl.u.a(B0.f11704a).a(), null);
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator it4 = arrayList.iterator();
                                    while (true) {
                                        boolean zHasNext = it4.hasNext();
                                        supportedSurfaceCombination = this.f12161v;
                                        if (!zHasNext) {
                                            break;
                                        }
                                        UseCase useCase2 = (UseCase) it4.next();
                                        Size sizeC = useCase2.c();
                                        androidx.camera.core.impl.u uVar = useCase2.f13576i;
                                        if (sizeC == null || uVar == null) {
                                            String str = C1306c.f12063a;
                                            if (androidx.camera.core.h0.e(5, "CXCP")) {
                                                Log.w(C1306c.f12063a, "Invalid surface resolution or stream spec is found.");
                                            }
                                            arrayList2.clear();
                                            break;
                                        }
                                        int iJ = j();
                                        int iM = useCase2.f13575h.m();
                                        StreamUseCase streamUseCaseB = useCase2.f13575h.B();
                                        Intrinsics.checkNotNullExpressionValue(streamUseCaseB, "getStreamUseCase(...)");
                                        SurfaceConfig surfaceConfigR = supportedSurfaceCombination.r(iJ, iM, sizeC, streamUseCaseB);
                                        int iM2 = useCase2.f13575h.m();
                                        androidx.camera.core.F fB = uVar.b();
                                        if (useCase2 instanceof p000a0.d) {
                                            androidx.camera.core.impl.v<?> vVar2 = ((p000a0.d) useCase2).f13575h;
                                            Intrinsics.d(vVar2, "null cannot be cast to non-null type androidx.camera.core.streamsharing.StreamSharingConfig");
                                            listC = (List) ((p000a0.f) vVar2).a(p000a0.f.f10471Q);
                                            Intrinsics.c(listC);
                                        } else {
                                            listC = C2979o.c(useCase2.f13575h.D());
                                        }
                                        List list2 = listC;
                                        Config configD = uVar.d();
                                        if (configD == null) {
                                            configD = androidx.camera.core.impl.q.W();
                                            Intrinsics.checkNotNullExpressionValue(configD, "create(...)");
                                        }
                                        androidx.camera.core.impl.c cVar = new androidx.camera.core.impl.c(surfaceConfigR, iM2, sizeC, fB, list2, configD, uVar.g(), uVar.c(), useCase2.f13575h.O(), useCase2.f13575h.G(sizeC));
                                        Intrinsics.checkNotNullExpressionValue(cVar, "create(...)");
                                        arrayList2.add(cVar);
                                    }
                                    if (arrayList2.isEmpty()) {
                                        zB = z11;
                                    } else {
                                        ArrayList arrayList3 = new ArrayList();
                                        for (UseCase useCase3 : arrayList) {
                                            List<O.K> listB3 = useCase3.f13583p.b();
                                            Intrinsics.checkNotNullExpressionValue(listB3, "getSurfaces(...)");
                                            for (O.K k10 : listB3) {
                                                int iJ2 = j();
                                                int iM3 = useCase3.f13575h.m();
                                                Size size = k10.f5301h;
                                                Intrinsics.checkNotNullExpressionValue(size, "getPrescribedSize(...)");
                                                StreamUseCase streamUseCaseB2 = useCase3.f13575h.B();
                                                Intrinsics.checkNotNullExpressionValue(streamUseCaseB2, "getStreamUseCase(...)");
                                                arrayList3.add(supportedSurfaceCombination.r(iJ2, iM3, size, streamUseCaseB2));
                                            }
                                        }
                                        int iJ3 = j();
                                        Iterator it5 = this.f12162w.d(arrayList2, C2979o.c(c1352z0.f13575h), C2979o.c(0)).entrySet().iterator();
                                        while (true) {
                                            if (!it5.hasNext()) {
                                                i10 = 8;
                                                break;
                                            }
                                            if (((androidx.camera.core.F) ((Map.Entry) it5.next()).getValue()).f13469b == 10) {
                                                i10 = 10;
                                                break;
                                            }
                                        }
                                        boolean zA = Q.s.a(arrayList);
                                        VideoStabilization videoStabilizationB = Q.s.b(arrayList, new G.r(2));
                                        ArrayList arrayList4 = new ArrayList();
                                        for (Object obj2 : arrayList) {
                                            if (obj2 instanceof androidx.camera.core.U) {
                                                arrayList4.add(obj2);
                                            }
                                        }
                                        androidx.camera.core.U u10 = (androidx.camera.core.U) CollectionsKt.firstOrNull(arrayList4);
                                        SupportedSurfaceCombination.c cVar2 = new SupportedSurfaceCombination.c(iJ3, i10, zA, videoStabilizationB, (u10 == null || (vVar = u10.f13575h) == null || vVar.m() != 4101) ? false : true, false, false, false, null, false, 992, null);
                                        ArrayList arrayList5 = new ArrayList();
                                        arrayList5.addAll(arrayList3);
                                        int iJ4 = j();
                                        int iM4 = c1352z0.f13575h.m();
                                        Size sizeC2 = c1352z0.c();
                                        Intrinsics.c(sizeC2);
                                        StreamUseCase streamUseCaseB3 = c1352z0.f13575h.B();
                                        Intrinsics.checkNotNullExpressionValue(streamUseCaseB3, "getStreamUseCase(...)");
                                        arrayList5.add(supportedSurfaceCombination.r(iJ4, iM4, sizeC2, streamUseCaseB3));
                                        Unit unit = Unit.f31176a;
                                        zB = SupportedSurfaceCombination.b(supportedSurfaceCombination, cVar2, arrayList5);
                                        String str2 = C1306c.f12063a;
                                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                                            Log.d(C1306c.f12063a, "Combination of " + arrayList3 + " + " + c1352z0 + " is supported: " + zB);
                                        }
                                    }
                                    if (zB) {
                                        return true;
                                    }
                                }
                            }
                        }
                        return false;
                    }
                }
                z11 = false;
            }
        }
        return z11;
    }

    public final void l(LinkedHashSet linkedHashSet) {
        O.l0 l0Var;
        final O.l0 l0Var2;
        O.l0 l0Var3;
        Pair pairC;
        Integer num;
        f();
        List listI0 = CollectionsKt.i0(linkedHashSet);
        boolean zIsEmpty = listI0.isEmpty();
        LinkedHashSet<R0> linkedHashSet2 = this.f12139A;
        if (zIsEmpty) {
            for (R0 r10 : linkedHashSet2) {
                r10.a(null);
                r10.c();
            }
            return;
        }
        if (!this.f12157r) {
            Iterator it = linkedHashSet2.iterator();
            while (it.hasNext()) {
                ((R0) it.next()).a(null);
            }
        }
        final p364x.w graphStateToCameraStateAdapter = new p364x.w(this.f12145f);
        synchronized (this.f12152m) {
            l0Var = this.f12153n;
        }
        final boolean z10 = (l0Var == null || (pairC = O.l0.c()) == null || (num = (Integer) pairC.first) == null || num.intValue() != 1) ? false : true;
        final p364x.C sessionConfigAdapter = new p364x.C(listI0, this.f12158s);
        Yc.a<InterfaceC0969u> aVar = this.f12147h;
        if (z10) {
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "Setting up UseCaseManager with OperatingMode.EXTENSION");
            }
            synchronized (this.f12152m) {
                l0Var3 = this.f12153n;
            }
            Intrinsics.c(l0Var3);
            aVar.get();
            l0Var3.d();
        }
        Intrinsics.checkNotNullParameter(sessionConfigAdapter, "sessionConfigAdapter");
        Intrinsics.checkNotNullParameter(graphStateToCameraStateAdapter, "graphStateToCameraStateAdapter");
        B.t.a aVar2 = B.t.f292f;
        D7.b cameraGraphFactory = this.f12163x;
        synchronized (this.f12152m) {
            l0Var2 = this.f12153n;
        }
        aVar2.getClass();
        Intrinsics.checkNotNullParameter(sessionConfigAdapter, "sessionConfigAdapter");
        final C1326m cameraGraphConfigProvider = this.f12151l;
        Intrinsics.checkNotNullParameter(cameraGraphConfigProvider, "cameraGraphConfigProvider");
        Intrinsics.checkNotNullParameter(cameraGraphFactory, "cameraGraphFactory");
        Intrinsics.checkNotNullParameter(graphStateToCameraStateAdapter, "graphStateToCameraStateAdapter");
        B.t tVar = new B.t(cameraGraphFactory, graphStateToCameraStateAdapter, sessionConfigAdapter, l0Var2, kotlin.m.b(new Function0() { // from class: B.s
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i10;
                int i11;
                Pair pairC2;
                C c10 = sessionConfigAdapter;
                Integer num2 = null;
                SessionConfig sessionConfig = ((SessionConfig.g) c10.f37132e.getValue()).c() ? (SessionConfig) c10.f37133f.getValue() : null;
                boolean z11 = z10;
                if (z11) {
                    CameraGraph.d.f12474b.getClass();
                    i10 = CameraGraph.d.f12476d;
                } else {
                    i10 = 0;
                    if (sessionConfig == null) {
                        CameraGraph.d.f12474b.getClass();
                    } else {
                        int i12 = sessionConfig.f13653h;
                        if (i12 != 1) {
                            if (i12 == 0) {
                                CameraGraph.d.f12474b.getClass();
                            } else {
                                CameraGraph.d.f12474b.getClass();
                                if (i12 == 0 || i12 == CameraGraph.d.f12475c) {
                                    G.i.f2339a.getClass();
                                    if (G.i.f2343e) {
                                        Log.e("CXCP", "Custom operating mode " + i12 + " conflicts with standard modes");
                                    }
                                    Unit.f31176a.getClass();
                                    throw new IllegalArgumentException("kotlin.Unit");
                                }
                                i11 = i12;
                            }
                            if (z11 && l0Var2 != null && (pairC2 = l0.c()) != null) {
                                num2 = (Integer) pairC2.second;
                            }
                            return cameraGraphConfigProvider.a(i11, sessionConfig, false, graphStateToCameraStateAdapter, num2, (Map) c10.f37130c.getValue(), (Map) c10.f37131d.getValue());
                        }
                        CameraGraph.d.f12474b.getClass();
                        i10 = CameraGraph.d.f12475c;
                    }
                }
                i11 = i10;
                if (z11) {
                    num2 = (Integer) pairC2.second;
                }
                return cameraGraphConfigProvider.a(i11, sessionConfig, false, graphStateToCameraStateAdapter, num2, (Map) c10.f37130c.getValue(), (Map) c10.f37131d.getValue());
            }
        }));
        if (!this.f12157r) {
            this.f12141b.f(aVar.get());
            return;
        }
        B.n nVar = (B.n) this.f12142c;
        nVar.getClass();
        this.f12164y = new B.o(nVar.f264a, nVar.f265b, tVar);
        Q0 q0I = i();
        if (q0I == null) {
            throw new IllegalStateException("Required value was null.");
        }
        q0I.start();
        Iterator it2 = this.f12139A.iterator();
        while (it2.hasNext()) {
            ((R0) it2.next()).a(q0I.getF11897d());
        }
        q0I.d(this.f12156q);
        n(CollectionsKt.L(this.f12154o, this.f12155p));
        String str2 = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "Notifying " + this.f12159t + " camera control ready");
        }
        Iterator it3 = this.f12159t.iterator();
        while (it3.hasNext()) {
            ((UseCase) it3.next()).w();
        }
        this.f12159t.clear();
    }

    public final void m() {
        LinkedHashSet linkedHashSet = this.f12154o;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        LinkedHashSet linkedHashSetL = CollectionsKt.L(linkedHashSet, this.f12155p);
        boolean zBooleanValue = ((Boolean) this.f12150k.f13428P.e(androidx.camera.core.B.f13427a0, Boolean.TRUE)).booleanValue();
        UseCase useCase = this.f12160u;
        if (zBooleanValue && !linkedHashSet.contains(useCase) && k(linkedHashSetL)) {
            c();
            return;
        }
        if (!linkedHashSetL.contains(useCase) || k(linkedHashSetL)) {
            n(linkedHashSetL);
            return;
        }
        g(useCase);
        h(C2979o.c(useCase));
        useCase.H(this.f12146g.get());
    }

    public final void n(LinkedHashSet linkedHashSet) {
        Q0 q0I = i();
        if (q0I != null) {
            q0I.b(this.f12158s, linkedHashSet);
            for (R0 r10 : this.f12139A) {
                if (r10 instanceof a) {
                    ((a) r10).b(linkedHashSet);
                }
            }
        }
    }

    public final void o() {
        LinkedHashSet linkedHashSet = this.f12154o;
        boolean z10 = false;
        if (linkedHashSet == null || !linkedHashSet.isEmpty()) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                if (((UseCase) it.next()).f13575h.R()) {
                    z10 = true;
                    break;
                }
            }
        }
        this.f12143d.g(z10);
    }

    @NotNull
    public final String toString() {
        return "UseCaseManager<" + this.f12151l + '>';
    }
}
