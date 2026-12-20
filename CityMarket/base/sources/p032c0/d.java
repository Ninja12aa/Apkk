package p032c0;

import D0.f;
import F6.m;
import O.A;
import O.C0953d;
import O.C0958i;
import O.C0966q;
import O.D;
import O.InterfaceC0968t;
import O.InterfaceC0969u;
import O.O;
import Q.q;
import R.g;
import R.j;
import android.content.Context;
import android.os.Trace;
import androidx.camera.core.B;
import androidx.camera.core.C1432t;
import androidx.camera.core.C1435w;
import androidx.camera.core.C1437y;
import androidx.camera.core.CameraX;
import androidx.camera.core.E;
import androidx.camera.core.InterfaceC1431s;
import androidx.camera.core.InterfaceC1434v;
import androidx.camera.core.UseCase;
import androidx.camera.core.g0;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.utils.executor.c;
import androidx.camera.core.p0;
import androidx.lifecycle.InterfaceC1494q;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.StringCompanionObject;
import p364x.C3349d;

/* JADX INFO: compiled from: LifecycleCameraProviderImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lc0/d;", "", "Landroidx/camera/core/v;", "<init>", "()V", "camera-lifecycle"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d implements InterfaceC1434v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object f16425a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public a f16426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public R.d f16427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public ListenableFuture<Void> f16428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public CameraX f16429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public g f16430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public Context f16431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final HashMap f16432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final HashSet<g.a> f16433i;

    /* JADX INFO: compiled from: LifecycleCameraProviderImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements B.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ B f16434a;

        public a(B b10) {
            this.f16434a = b10;
        }

        @Override // androidx.camera.core.B.b
        public final B getCameraXConfig() {
            return this.f16434a;
        }
    }

    public d() {
        g.a aVar = g.f6424a;
        j.c cVar = j.c.f6431b;
        Intrinsics.checkNotNullExpressionValue(cVar, "immediateFuture(...)");
        this.f16428d = cVar;
        this.f16432h = new HashMap();
        this.f16433i = new HashSet<>();
    }

    public static final androidx.camera.core.impl.g c(d dVar, C1435w c1435w, InterfaceC0969u interfaceC0969u) {
        dVar.getClass();
        Iterator<InterfaceC1431s> it = c1435w.f13970a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1431s next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.getClass();
            C0958i c0958i = InterfaceC1431s.f13947a;
            if (!Intrinsics.a(c0958i, c0958i)) {
                synchronized (O.f5306a) {
                }
                Intrinsics.c(dVar.f16431g);
            }
        }
        return C0966q.f5402a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ac A[Catch: all -> 0x00a9, DONT_GENERATE, TRY_LEAVE, TryCatch #3 {all -> 0x00a9, blocks: (B:11:0x0075, B:13:0x0088, B:15:0x0094, B:17:0x0098, B:21:0x00a3, B:22:0x00a6, B:26:0x00ac), top: B:80:0x0075, outer: #0 }] */
    /* JADX WARN: Multi-variable type inference failed */
    public static b d(d dVar, InterfaceC1494q interfaceC1494q, C1435w c1435w, g0 g0Var) {
        CameraInternal cameraInternalC;
        C0953d c0953dF;
        b bVarB;
        Collection collectionUnmodifiableCollection;
        Collection collection;
        boolean zContains;
        androidx.camera.core.impl.a aVar;
        E secondaryCompositionSettings = E.f13456d;
        Intrinsics.checkNotNullExpressionValue(secondaryCompositionSettings, "DEFAULT");
        Intrinsics.checkNotNullExpressionValue(secondaryCompositionSettings, "DEFAULT");
        dVar.getClass();
        p366x1.a.a("CX:bindToLifecycle-internal");
        try {
            q.a();
            Pair pair = new Pair(c1435w, null);
            C1435w c1435w2 = (C1435w) pair.f31174a;
            C1435w c1435w3 = (C1435w) pair.f31175b;
            CameraX cameraX = dVar.f16429e;
            Intrinsics.c(cameraX);
            CameraInternal camera = c1435w2.c(cameraX.f13437a.h());
            Intrinsics.checkNotNullExpressionValue(camera, "select(...)");
            camera.o(true);
            C0953d adapterCameraInfo = dVar.f(c1435w2);
            boolean z10 = false;
            if (c1435w3 != null) {
                CameraX cameraX2 = dVar.f16429e;
                Intrinsics.c(cameraX2);
                cameraInternalC = c1435w3.c(cameraX2.f13437a.h());
                cameraInternalC.o(false);
                c0953dF = dVar.f(c1435w3);
            } else {
                cameraInternalC = null;
                c0953dF = null;
            }
            C1432t c1432tB = C1432t.a.b(adapterCameraInfo, c0953dF);
            g gVar = dVar.f16430f;
            Intrinsics.c(gVar);
            synchronized (gVar.f16437a) {
                try {
                    b bVar = (b) gVar.f16438b.get(new p032c0.a(System.identityHashCode(interfaceC1494q), c1432tB));
                    if (bVar != null) {
                        S.d dVar2 = bVar.f16418c;
                        if (dVar2.f6671a.f13683a.j() || ((aVar = dVar2.f6672b) != null && aVar.f13683a.j())) {
                            z10 = true;
                        }
                        if (z10) {
                            gVar.k(bVar);
                            bVarB = null;
                        } else {
                            bVarB = bVar;
                        }
                    } else {
                        bVarB = bVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            g gVar2 = dVar.f16430f;
            Intrinsics.c(gVar2);
            synchronized (gVar2.f16437a) {
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(gVar2.f16438b.values());
            }
            for (UseCase useCase : g0Var.f13953f) {
                for (Object obj : collectionUnmodifiableCollection) {
                    Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                    b bVar2 = (b) obj;
                    synchronized (bVar2.f16416a) {
                        collection = collectionUnmodifiableCollection;
                        zContains = ((ArrayList) bVar2.f16418c.y()).contains(useCase);
                    }
                    if (zContains && !Intrinsics.a(bVar2.q(), interfaceC1494q)) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.f31225a;
                        String str = String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{useCase}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        throw new IllegalStateException(str);
                    }
                    collectionUnmodifiableCollection = collection;
                }
            }
            if (bVarB == null) {
                g gVar3 = dVar.f16430f;
                Intrinsics.c(gVar3);
                CameraX cameraX3 = dVar.f16429e;
                Intrinsics.c(cameraX3);
                C1437y c1437y = cameraX3.f13447k;
                if (c1437y == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                Intrinsics.checkNotNullParameter(camera, "camera");
                Intrinsics.checkNotNullParameter(adapterCameraInfo, "adapterCameraInfo");
                Intrinsics.checkNotNullParameter(secondaryCompositionSettings, "compositionSettings");
                Intrinsics.checkNotNullParameter(secondaryCompositionSettings, "secondaryCompositionSettings");
                S.d dVar3 = new S.d(camera, cameraInternalC, adapterCameraInfo, c0953dF, secondaryCompositionSettings, secondaryCompositionSettings, c1437y.f13974b, c1437y.f13976d, c1437y.f13975c);
                CameraX cameraX4 = dVar.f16429e;
                Intrinsics.c(cameraX4);
                bVarB = gVar3.b(interfaceC1494q, dVar3, (p0) cameraX4.f13451o.getValue());
            }
            if (!g0Var.f13953f.isEmpty()) {
                g gVar4 = dVar.f16430f;
                Intrinsics.c(gVar4);
                CameraX cameraX5 = dVar.f16429e;
                Intrinsics.c(cameraX5);
                InterfaceC0968t interfaceC0968t = cameraX5.f13443g;
                if (interfaceC0968t == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                gVar4.a(bVarB, g0Var, interfaceC0968t.getF37200e());
                dVar.f16433i.add(new p032c0.a(System.identityHashCode(interfaceC1494q), c1432tB));
            }
            Trace.endSection();
            return bVarB;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // androidx.camera.core.InterfaceC1434v
    public final void a(@NotNull Set<C1432t> removedCameraIds) {
        Intrinsics.checkNotNullParameter(removedCameraIds, "removedCameraIds");
        q.a();
        synchronized (this.f16425a) {
            try {
                for (C1432t c1432t : removedCameraIds) {
                    Set setKeySet = this.f16432h.keySet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : setKeySet) {
                        if (Intrinsics.a(((C1432t) obj).f13958a, c1432t.f13958a)) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        this.f16432h.remove((C1432t) it.next());
                    }
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.InterfaceC1434v
    public final void b(@NotNull Set<C1432t> addedCameraIds) {
        Intrinsics.checkNotNullParameter(addedCameraIds, "addedCameraIds");
    }

    public final void e(@NotNull B cameraXConfig) {
        Intrinsics.checkNotNullParameter(cameraXConfig, "cameraXConfig");
        p366x1.a.a("CX:configureInstanceInternal");
        try {
            synchronized (this.f16425a) {
                f.g("CameraX has already been configured. To use a different configuration, shutdown() must be called.", this.f16426b == null);
                this.f16426b = new a(cameraXConfig);
                Unit unit = Unit.f31176a;
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @NotNull
    public final C0953d f(@NotNull C1435w cameraSelector) {
        Object c0953d;
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        p366x1.a.a("CX:getCameraInfo");
        try {
            CameraX cameraX = this.f16429e;
            Intrinsics.c(cameraX);
            InterfaceC0969u interfaceC0969uP = cameraSelector.c(cameraX.f13437a.h()).getF37226b();
            Intrinsics.checkNotNullExpressionValue(interfaceC0969uP, "getCameraInfoInternal(...)");
            androidx.camera.core.impl.g gVarC = c(this, cameraSelector, interfaceC0969uP);
            String strG = interfaceC0969uP.g();
            Intrinsics.checkNotNullExpressionValue(strG, "getCameraId(...)");
            C1432t c1432tA = C1432t.a.a(strG, null, ((C0966q.a) gVarC).f5403P);
            synchronized (this.f16425a) {
                try {
                    c0953d = this.f16432h.get(c1432tA);
                    if (c0953d == null) {
                        c0953d = new C0953d(interfaceC0969uP, gVarC);
                        this.f16432h.put(c1432tA, c0953d);
                    }
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            C0953d c0953d2 = (C0953d) c0953d;
            Trace.endSection();
            return c0953d2;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final void g(CameraX cameraX, Context context) {
        A a10;
        synchronized (this.f16425a) {
            this.f16429e = cameraX;
            this.f16431g = context;
            if (cameraX != null && (a10 = cameraX.f13450n) != null) {
                c executor = androidx.camera.core.impl.utils.executor.a.d();
                Intrinsics.checkNotNullExpressionValue(executor, "mainThreadExecutor(...)");
                Intrinsics.checkNotNullParameter(this, "listener");
                Intrinsics.checkNotNullParameter(executor, "executor");
                a10.f5261n.add(new A.b(this, executor));
                executor.execute(new m(7, a10, this));
                Unit unit = Unit.f31176a;
            }
        }
    }

    public final void h() {
        D d10;
        p366x1.a.a("CX:unbindAll");
        try {
            q.a();
            CameraX cameraX = this.f16429e;
            if (cameraX != null) {
                InterfaceC0968t interfaceC0968t = cameraX.f13443g;
                if (interfaceC0968t == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                C3349d f37200e = interfaceC0968t.getF37200e();
                synchronized (f37200e.f37186c) {
                    f37200e.f37190g = 0;
                    d10 = f37200e.f37187d;
                }
                if (d10 != null) {
                    f37200e.f37191h = false;
                    f37200e.f37188e = EmptyList.f31207a;
                    Iterator<CameraInternal> it = d10.h().iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        boolean z10 = it.next() instanceof p364x.j;
                    }
                }
            }
            g gVar = this.f16430f;
            Intrinsics.c(gVar);
            gVar.j(this.f16433i);
            Unit unit = Unit.f31176a;
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
