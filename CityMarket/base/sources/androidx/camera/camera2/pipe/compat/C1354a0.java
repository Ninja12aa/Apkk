package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.CameraManager;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.InterfaceC3301r0;
import p363we.C3322b;
import p363we.InterfaceC3326f;
import p395ye.C3391d;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CameraStatusMonitor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/camera/camera2/pipe/compat/a0;", "Landroidx/camera/camera2/pipe/internal/g;", "LYc/a;", "Landroid/hardware/camera2/CameraManager;", "cameraManager", "LG/y;", "threads", "LE/p;", "cameraId", "Lte/r0;", "cameraPipeJob", "<init>", "(LYc/a;LG/y;Ljava/lang/String;Lte/r0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1354a0 implements androidx.camera.camera2.pipe.internal.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final G.y f12786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f12787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CameraManager f12788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C3391d f12789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p300se.a f12790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p363we.V f12791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final p363we.H f12792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p363we.K f12793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final p363we.G f12794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final C3322b f12795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final p316te.L0 f12796k;

    /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.a0$a */
    /* JADX INFO: compiled from: Camera2CameraStatusMonitor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2CameraStatusMonitor$cameraStatusJob$1", f = "Camera2CameraStatusMonitor.kt", l = {69}, m = "invokeSuspend", v = 1)
    public static final class a extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12797a;

        /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Camera2CameraStatusMonitor.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0169a<T> implements InterfaceC3326f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C1354a0 f12799a;

            public C0169a(C1354a0 c1354a0) {
                this.f12799a = c1354a0;
            }

            @Override // p363we.InterfaceC3326f
            public final Object emit(Object obj, p045cd.b bVar) throws Throwable {
                androidx.camera.camera2.pipe.internal.g.a aVar = (androidx.camera.camera2.pipe.internal.g.a) obj;
                boolean z10 = aVar instanceof androidx.camera.camera2.pipe.internal.g.a.C0173a;
                C1354a0 c1354a0 = this.f12799a;
                if (z10) {
                    c1354a0.f12791f.setValue(aVar);
                    Unit unit = Unit.f31176a;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    return unit;
                }
                if (aVar instanceof androidx.camera.camera2.pipe.internal.g.a.c) {
                    c1354a0.f12791f.setValue(aVar);
                    Unit unit2 = Unit.f31176a;
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    return unit2;
                }
                if (!(aVar instanceof androidx.camera.camera2.pipe.internal.g.a.b)) {
                    return Unit.f31176a;
                }
                p363we.K k10 = c1354a0.f12793h;
                Unit unit3 = Unit.f31176a;
                Object objEmit = k10.emit(unit3, bVar);
                return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : unit3;
            }
        }

        public a(p045cd.b<? super a> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return C1354a0.this.new a(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12797a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                C1354a0 c1354a0 = C1354a0.this;
                C3322b c3322b = c1354a0.f12795j;
                C0169a c0169a = new C0169a(c1354a0);
                this.f12797a = 1;
                if (c3322b.collect(c0169a, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    private C1354a0(Yc.a<CameraManager> cameraManager, G.y threads, String cameraId, InterfaceC3301r0 cameraPipeJob) {
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(cameraPipeJob, "cameraPipeJob");
        this.f12786a = threads;
        this.f12787b = cameraId;
        this.f12788c = cameraManager.get();
        p316te.N0 n10 = new p316te.N0(cameraPipeJob);
        p316te.C c10 = threads.f2397h;
        p316te.F f10 = new p316te.F("CXCP-CameraStatusMonitor");
        c10.getClass();
        C3391d c3391dA = p316te.H.a(CoroutineContext.Element.a.c(CoroutineContext.Element.a.c(f10, c10), n10));
        this.f12789d = c3391dA;
        this.f12790e = p300se.b.a(false);
        p363we.V vA = p363we.W.a(androidx.camera.camera2.pipe.internal.g.a.d.f13213a);
        this.f12791f = vA;
        this.f12792g = new p363we.H(vA, null);
        p395ye.C c11 = p363we.M.f36969a;
        p363we.K kA = p363we.M.a(0, 0, BufferOverflow.SUSPEND);
        this.f12793h = kA;
        this.f12794i = new p363we.G(kA, null);
        this.f12795j = new C3322b(new Z(this, null), null, 0, null, 14, null);
        this.f12796k = C3279g.e(c3391dA, null, null, new a(null), 3);
    }

    public /* synthetic */ C1354a0(Yc.a aVar, G.y yVar, String str, InterfaceC3301r0 interfaceC3301r0, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, yVar, str, interfaceC3301r0);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f12790e.a()) {
            InterfaceC3301r0.a aVar = InterfaceC3301r0.f36340i3;
            this.f12796k.b(null);
            p316te.H.b(this.f12789d);
        }
    }

    @Override // androidx.camera.camera2.pipe.internal.g
    @NotNull
    /* JADX INFO: renamed from: d0, reason: from getter */
    public final p363we.G getF12794i() {
        return this.f12794i;
    }

    @Override // androidx.camera.camera2.pipe.internal.g
    @NotNull
    /* JADX INFO: renamed from: w0, reason: from getter */
    public final p363we.H getF12792g() {
        return this.f12792g;
    }
}
