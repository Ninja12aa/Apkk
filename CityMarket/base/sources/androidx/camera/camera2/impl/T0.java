package androidx.camera.camera2.impl;

import A.C0520e;
import A.C0521f;
import android.util.Log;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.SessionConfig;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3311w0;
import p316te.InterfaceC3301r0;
import p364x.C3346a;

/* JADX INFO: compiled from: UseCaseCamera.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BU\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/camera/camera2/impl/T0;", "Landroidx/camera/camera2/impl/Q0;", "LB/y;", "useCaseGraphContext", "Landroidx/camera/camera2/impl/m1;", "threads", "LO/l0;", "sessionProcessor", "Landroidx/camera/camera2/impl/UseCaseCameraRequestControl;", "requestControl", "LYc/a;", "Landroidx/camera/camera2/impl/k1;", "useCaseSurfaceManagerProvider", "Lx/C;", "sessionConfigAdapterProvider", "Landroidx/camera/camera2/impl/r;", "capturePipelineProvider", "<init>", "(LB/y;Landroidx/camera/camera2/impl/m1;LO/l0;Landroidx/camera/camera2/impl/UseCaseCameraRequestControl;LYc/a;LYc/a;LYc/a;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class T0 implements Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final B.y f11894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final m1 f11895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final O.l0 f11896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final UseCaseCameraRequestControl f11897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Yc.a<k1> f11898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Yc.a<p364x.C> f11899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Yc.a<r> f11900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f11901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final p300se.a f11902i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f11903j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f11904k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f11905l;

    /* JADX INFO: compiled from: UseCaseThreads.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraImpl$setActiveResumeMode$$inlined$confineLaunch$1", f = "UseCaseCamera.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class a extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ T0 f11906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f11907b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p045cd.b bVar, T0 t10, boolean z10) {
            super(2, bVar);
            this.f11906a = t10;
            this.f11907b = z10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new a(bVar, this.f11906a, this.f11907b);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            T0 t10 = this.f11906a;
            if (t10.f11902i.b()) {
                String str = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "UseCaseCamera is closed before setActiveResumeMode, skipping setup.");
                }
            } else {
                t10.f11894a.a().p(this.f11907b);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: UseCaseThreads.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraImpl$start$$inlined$confineLaunch$1", f = "UseCaseCamera.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class b extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ T0 f11908a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p045cd.b bVar, T0 t10) {
            super(2, bVar);
            this.f11908a = t10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new b(bVar, this.f11908a);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00c7  */
        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object next;
            E.Q q10;
            InterfaceC3301r0 interfaceC3301r0A;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            if (this.f11908a.f11902i.b()) {
                String str = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "UseCaseCamera is closed before starting the CameraGraph, skipping setup.");
                }
            } else {
                CameraGraph graph = this.f11908a.f11894a.a();
                B.y yVar = this.f11908a.f11894a;
                p364x.w wVar = yVar.f308c;
                CameraGraph cameraGraphA = yVar.a();
                wVar.getClass();
                Intrinsics.checkNotNullParameter(cameraGraphA, "<set-?>");
                wVar.f37290b = cameraGraphA;
                p364x.l lVar = yVar.f307b;
                CameraGraph cameraGraph = yVar.a();
                lVar.getClass();
                Intrinsics.checkNotNullParameter(cameraGraph, "cameraGraph");
                synchronized (lVar.f37241a) {
                    try {
                        String str2 = C1306c.f12063a;
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "Camera graph updated from " + lVar.f37244d + " to " + cameraGraph);
                        }
                        CameraInternal.State state = lVar.f37245e;
                        CameraInternal.State state2 = CameraInternal.State.CLOSED;
                        if (state != state2) {
                            lVar.c(CameraInternal.State.CLOSING, null);
                            lVar.c(state2, null);
                        }
                        lVar.f37244d = cameraGraph;
                        lVar.f37245e = state2;
                        Unit unit = Unit.f31176a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                graph.start();
                Map surfaceToStreamMap = (Map) this.f11908a.f11894a.f311f.getValue();
                T0 t10 = this.f11908a;
                p364x.C c10 = (p364x.C) t10.f11904k.getValue();
                SessionConfig sessionConfig = ((SessionConfig.g) c10.f37132e.getValue()).c() ? (SessionConfig) c10.f37133f.getValue() : null;
                if (sessionConfig == null) {
                    q10 = null;
                } else {
                    List listUnmodifiableList = Collections.unmodifiableList(sessionConfig.f13652g.f13735a);
                    Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "getSurfaces(...)");
                    List<O.K> listB = sessionConfig.b();
                    Intrinsics.checkNotNullExpressionValue(listB, "getSurfaces(...)");
                    Iterator<T> it = listB.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (listUnmodifiableList.contains((O.K) next));
                    O.K k10 = (O.K) next;
                    if (k10 == null) {
                        q10 = null;
                    } else {
                        q10 = (E.Q) CollectionsKt.J(t10.f11894a.b(C2979o.c(k10)));
                    }
                }
                String str3 = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "Setting up Surfaces with UseCaseSurfaceManager");
                }
                if (((SessionConfig.g) ((p364x.C) this.f11908a.f11904k.getValue()).f37132e.getValue()).c()) {
                    k1 k1Var = (k1) this.f11908a.f11903j.getValue();
                    Intrinsics.checkNotNullExpressionValue(k1Var, "access$getUseCaseSurfaceManager(...)");
                    p364x.C sessionConfigAdapter = (p364x.C) this.f11908a.f11904k.getValue();
                    Intrinsics.checkNotNullExpressionValue(sessionConfigAdapter, "access$getSessionConfigAdapter(...)");
                    k1Var.getClass();
                    Intrinsics.checkNotNullParameter(graph, "graph");
                    Intrinsics.checkNotNullParameter(sessionConfigAdapter, "sessionConfigAdapter");
                    Intrinsics.checkNotNullParameter(surfaceToStreamMap, "surfaceToStreamMap");
                    synchronized (k1Var.f12244e) {
                        try {
                            try {
                                if (k1Var.f12245f != null) {
                                    throw new IllegalStateException("Surfaces should only be set up once!");
                                }
                                if (k1Var.f12248i != null) {
                                    throw new IllegalStateException("Surfaces being setup after stopped!");
                                }
                                if (k1Var.f12247h != null) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                Object value = sessionConfigAdapter.f37134g.getValue();
                                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                List list = (List) value;
                                try {
                                    O.L.a(list);
                                    p316te.N nD = C3279g.d(k1Var.f12240a.f12270a, null, null, new j1(sessionConfigAdapter, k1Var, list, 5000L, surfaceToStreamMap, graph, null), 3);
                                    nD.L(new A3.g(list, 4));
                                    k1Var.f12245f = nD;
                                    interfaceC3301r0A = nD;
                                } catch (O.K.a e10) {
                                    String str4 = C1306c.f12063a;
                                    if (androidx.camera.core.h0.e(5, "CXCP")) {
                                        Log.w(C1306c.f12063a, "Failed to increment DeferrableSurfaces: Surfaces closed");
                                    }
                                    C3279g.e(k1Var.f12240a.f12270a, null, null, new i1(sessionConfigAdapter, e10, null), 3);
                                    interfaceC3301r0A = C3279g.a(Boolean.FALSE);
                                }
                                interfaceC3301r0A.L(c.f11909a);
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } else if (androidx.camera.core.h0.e(6, "CXCP")) {
                    Log.e(C1306c.f12063a, "Unable to create capture session due to conflicting configurations");
                }
                T0 t11 = this.f11908a;
                if (t11.f11896c != null) {
                    new U0(q10, graph, t11);
                }
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: UseCaseCamera.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f11909a = new c();

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th) {
            Throwable th2 = th;
            if (th2 != null && !(th2 instanceof CancellationException)) {
                String str = C1306c.f12063a;
                if (androidx.camera.core.h0.e(6, "CXCP")) {
                    Log.e(C1306c.f12063a, "Surface setup error!", th2);
                }
            }
            return Unit.f31176a;
        }
    }

    public T0(@NotNull B.y useCaseGraphContext, @NotNull m1 threads, @Nullable O.l0 l0Var, @NotNull UseCaseCameraRequestControl requestControl, @NotNull Yc.a<k1> useCaseSurfaceManagerProvider, @NotNull Yc.a<p364x.C> sessionConfigAdapterProvider, @NotNull Yc.a<r> capturePipelineProvider) {
        Intrinsics.checkNotNullParameter(useCaseGraphContext, "useCaseGraphContext");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(requestControl, "requestControl");
        Intrinsics.checkNotNullParameter(useCaseSurfaceManagerProvider, "useCaseSurfaceManagerProvider");
        Intrinsics.checkNotNullParameter(sessionConfigAdapterProvider, "sessionConfigAdapterProvider");
        Intrinsics.checkNotNullParameter(capturePipelineProvider, "capturePipelineProvider");
        this.f11894a = useCaseGraphContext;
        this.f11895b = threads;
        this.f11896c = l0Var;
        this.f11897d = requestControl;
        this.f11898e = useCaseSurfaceManagerProvider;
        this.f11899f = sessionConfigAdapterProvider;
        this.f11900g = capturePipelineProvider;
        this.f11901h = V0.f11920a.b();
        this.f11902i = p300se.b.a(false);
        String str = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "Configured " + this);
        }
        this.f11903j = kotlin.m.b(new C0521f(this, 7));
        this.f11904k = kotlin.m.b(new Ie.V(this, 5));
        this.f11905l = kotlin.m.b(new C0520e(this, 10));
    }

    @Override // androidx.camera.camera2.impl.Q0
    @Nullable
    public final Object a(int i10, int i11, int i12, @NotNull C3346a.C0488a c0488a) {
        return ((r) this.f11905l.getValue()).b(i10, i11, i12);
    }

    @Override // androidx.camera.camera2.impl.Q0
    @NotNull
    public final p316te.M b(boolean z10, @NotNull Set runningUseCases) {
        Intrinsics.checkNotNullParameter(runningUseCases, "runningUseCases");
        return this.f11897d.c(runningUseCases, z10);
    }

    @Override // androidx.camera.camera2.impl.Q0
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final UseCaseCameraRequestControl getF11897d() {
        return this.f11897d;
    }

    @Override // androidx.camera.camera2.impl.Q0
    @NotNull
    public final C3311w0 close() {
        if (!this.f11902i.a()) {
            return C3279g.a(Unit.f31176a);
        }
        this.f11897d.close();
        return C3279g.e(this.f11895b.f12275f, null, null, new S0(null, this), 3);
    }

    @Override // androidx.camera.camera2.impl.Q0
    public final void d(boolean z10) {
        C3279g.e(this.f11895b.f12275f, null, null, new a(null, this, z10), 3);
    }

    @Override // androidx.camera.camera2.impl.Q0
    public final void start() {
        C3279g.e(this.f11895b.f12275f, null, null, new b(null, this), 3);
    }

    @NotNull
    public final String toString() {
        return "UseCaseCamera-" + this.f11901h;
    }
}
