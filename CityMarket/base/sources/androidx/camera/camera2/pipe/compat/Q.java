package androidx.camera.camera2.pipe.compat;

import E.C0573n;
import E.C0575p;
import E.C0577s;
import E.InterfaceC0570k;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import androidx.camera.camera2.pipe.CameraGraph;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;
import p316te.InterfaceC3301r0;
import p363we.InterfaceC3326f;

/* JADX INFO: compiled from: Camera2CameraController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0002&'B\u0091\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%¨\u0006("}, d2 = {"Landroidx/camera/camera2/pipe/compat/Q;", "LE/k;", "Lte/G;", "scope", "LG/y;", "threads", "LE/S;", "strictMode", "Landroidx/camera/camera2/pipe/CameraGraph$a;", "graphConfig", "LH/l;", "graphListener", "LE/T;", "surfaceTracker", "Landroidx/camera/camera2/pipe/internal/g;", "cameraStatusMonitor", "Landroidx/camera/camera2/pipe/compat/R0;", "captureSessionFactory", "Landroidx/camera/camera2/pipe/compat/f0;", "captureSequenceProcessorFactory", "Landroidx/camera/camera2/pipe/compat/s0;", "camera2DeviceManager", "LE/s;", "cameraSurfaceManager", "Landroidx/camera/camera2/pipe/compat/z0;", "camera2Quirks", "LG/z;", "timeSource", "Landroidx/camera/camera2/pipe/e;", "cameraGraphId", "Landroidx/camera/camera2/pipe/compat/Q$d;", "shutdownListener", "LH/y;", "streamGraph", "Landroidx/camera/camera2/pipe/compat/X0;", "concurrentSessionSequencers", "<init>", "(Lte/G;LG/y;LE/S;Landroidx/camera/camera2/pipe/CameraGraph$a;LH/l;LE/T;Landroidx/camera/camera2/pipe/internal/g;Landroidx/camera/camera2/pipe/compat/R0;Landroidx/camera/camera2/pipe/compat/f0;Landroidx/camera/camera2/pipe/compat/s0;LE/s;Landroidx/camera/camera2/pipe/compat/z0;LG/z;Landroidx/camera/camera2/pipe/e;Landroidx/camera/camera2/pipe/compat/Q$d;LH/y;Landroidx/camera/camera2/pipe/compat/X0;)V", "d", "c", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Q implements InterfaceC0570k {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    @NotNull
    public static final c f12672F = new c(null);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final long f12673G;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    @Nullable
    public CaptureSessionState f12674A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    @Nullable
    public Object f12675B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    @Nullable
    public p316te.L0 f12676C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    @Nullable
    public p316te.L0 f12677D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    @Nullable
    public p316te.L0 f12678E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p316te.G f12679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final G.y f12680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final E.S f12681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final CameraGraph.a f12682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final H.l f12683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final E.T f12684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.g f12685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final R0 f12686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final InterfaceC1369f0 f12687i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final InterfaceC1396s0 f12688j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final C0577s f12689k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final C1410z0 f12690l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final G.z f12691m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.e f12692n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final d f12693o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final H.y f12694p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final Object f12695q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f12696r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public InterfaceC0570k.a f12697s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public androidx.camera.camera2.pipe.internal.g.a f12698t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public C0573n f12699u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public G.A f12700v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public p316te.L0 f12701w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public final W0 f12702x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final C3304t f12703y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    public D1 f12704z;

    /* JADX INFO: compiled from: Camera2CameraController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2CameraController$1", f = "Camera2CameraController.kt", l = {124}, m = "invokeSuspend", v = 1)
    public static final class a extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12705a;

        /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.Q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Camera2CameraController.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0167a<T> implements InterfaceC3326f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Q f12707a;

            public C0167a(Q q10) {
                this.f12707a = q10;
            }

            @Override // p363we.InterfaceC3326f
            public final Object emit(Object obj, p045cd.b bVar) {
                androidx.camera.camera2.pipe.internal.g.a aVar = (androidx.camera.camera2.pipe.internal.g.a) obj;
                boolean z10 = aVar instanceof androidx.camera.camera2.pipe.internal.g.a.C0173a;
                Q q10 = this.f12707a;
                if (z10) {
                    String str = ((androidx.camera.camera2.pipe.internal.g.a.C0173a) aVar).f13210a;
                    String str2 = q10.f12682d.f12442a;
                    int i10 = C0575p.f1441b;
                    if (!Intrinsics.a(str, str2)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    Q.a(q10, aVar);
                } else if (aVar instanceof androidx.camera.camera2.pipe.internal.g.a.c) {
                    String str3 = ((androidx.camera.camera2.pipe.internal.g.a.c) aVar).f13212a;
                    String str4 = q10.f12682d.f12442a;
                    int i11 = C0575p.f1441b;
                    if (!Intrinsics.a(str3, str4)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    Q.a(q10, aVar);
                }
                return Unit.f31176a;
            }
        }

        public a(p045cd.b<? super a> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return Q.this.new a(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type cd.b to androidx.camera.camera2.pipe.compat.Q$a for r4v1 'this'  cd.b
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p077ed.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r4.f12705a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L11:
                kotlin.q.b(r5)
                goto L30
            L15:
                kotlin.q.b(r5)
                androidx.camera.camera2.pipe.compat.Q r5 = androidx.camera.camera2.pipe.compat.Q.this
                androidx.camera.camera2.pipe.internal.g r1 = r5.f12685g
                we.H r1 = r1.getF12792g()
                androidx.camera.camera2.pipe.compat.Q$a$a r3 = new androidx.camera.camera2.pipe.compat.Q$a$a
                r3.<init>(r5)
                r4.f12705a = r2
                we.U<T> r5 = r1.f36947a
                java.lang.Object r5 = r5.collect(r3, r4)
                if (r5 != r0) goto L30
                return r0
            L30:
                Zc.h r5 = new Zc.h
                r5.<init>()
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.pipe.compat.Q.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Camera2CameraController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2CameraController$2", f = "Camera2CameraController.kt", l = {140}, m = "invokeSuspend", v = 1)
    public static final class b extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12708a;

        /* JADX INFO: compiled from: Camera2CameraController.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements InterfaceC3326f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Q f12710a;

            public a(Q q10) {
                this.f12710a = q10;
            }

            @Override // p363we.InterfaceC3326f
            public final Object emit(Object obj, p045cd.b bVar) {
                Q.a(this.f12710a, androidx.camera.camera2.pipe.internal.g.a.b.f13211a);
                return Unit.f31176a;
            }
        }

        public b(p045cd.b<? super b> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return Q.this.new b(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type cd.b to androidx.camera.camera2.pipe.compat.Q$b for r4v1 'this'  cd.b
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p077ed.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r4.f12708a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L11:
                kotlin.q.b(r5)
                goto L30
            L15:
                kotlin.q.b(r5)
                androidx.camera.camera2.pipe.compat.Q r5 = androidx.camera.camera2.pipe.compat.Q.this
                androidx.camera.camera2.pipe.internal.g r1 = r5.f12685g
                we.G r1 = r1.getF12794i()
                androidx.camera.camera2.pipe.compat.Q$b$a r3 = new androidx.camera.camera2.pipe.compat.Q$b$a
                r3.<init>(r5)
                r4.f12708a = r2
                we.J<T> r5 = r1.f36946a
                java.lang.Object r5 = r5.collect(r3, r4)
                if (r5 != r0) goto L30
                return r0
            L30:
                Zc.h r5 = new Zc.h
                r5.<init>()
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.pipe.compat.Q.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Camera2CameraController.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"Landroidx/camera/camera2/pipe/compat/Q$c;", "", "<init>", "()V", "", "RESTART_TIMEOUT_WHEN_ENABLED_MS", "J", "", "MS_TO_NS", "I", "LG/g;", "PRIORITIES_CHANGED_THRESHOLD_NS", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Camera2CameraController.kt */
    public interface d {
        void h(@NotNull InterfaceC0570k interfaceC0570k);
    }

    /* JADX INFO: compiled from: Camera2CameraController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2CameraController", f = "Camera2CameraController.kt", l = {340}, m = "awaitClosed", v = 1)
    public static final class e extends p077ed.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f12711a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12713c;

        public e(p045cd.b<? super e> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12711a = obj;
            this.f12713c |= Integer.MIN_VALUE;
            return Q.this.q(this);
        }
    }

    /* JADX INFO: compiled from: Camera2CameraController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2CameraController$detachSessionAndCamera$job$1", f = "Camera2CameraController.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class f extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CaptureSessionState f12714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ D1 f12715b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(CaptureSessionState captureSessionState, D1 d10, p045cd.b<? super f> bVar) {
            super(2, bVar);
            this.f12714a = captureSessionState;
            this.f12715b = d10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new f(this.f12714a, this.f12715b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((f) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Exception {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            CaptureSessionState captureSessionState = this.f12714a;
            if (captureSessionState != null) {
                captureSessionState.r();
            }
            D1 d10 = this.f12715b;
            if (d10 != null) {
                d10.a(null);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: Camera2CameraController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2CameraController$startLocked$5", f = "Camera2CameraController.kt", l = {251}, m = "invokeSuspend", v = 1)
    public static final class g extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12716a;

        public g(p045cd.b<? super g> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return Q.this.new g(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((g) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Type inference failed for: r4v0, types: [T, androidx.camera.camera2.pipe.compat.CaptureSessionState] */
        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            D1 d10;
            ?? r10;
            Object objCollect;
            Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12716a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                Q q10 = Q.this;
                this.f12716a = 1;
                c cVar = Q.f12672F;
                q10.getClass();
                p174kotlin.jvm.internal.I i11 = new p174kotlin.jvm.internal.I();
                synchronized (q10.f12695q) {
                    d10 = q10.f12704z;
                    r10 = q10.f12674A;
                    i11.f31220a = r10;
                    Unit unit = Unit.f31176a;
                }
                if (d10 == null || r10 == 0 || (objCollect = d10.getState().collect(new S(i11, q10), this)) != obj2) {
                    objCollect = Unit.f31176a;
                }
                if (objCollect == obj2) {
                    return obj2;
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

    /* JADX INFO: compiled from: Camera2CameraController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2CameraController$tryRestart$2", f = "Camera2CameraController.kt", l = {181}, m = "invokeSuspend", v = 1)
    public static final class h extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f12719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q f12720c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j10, Q q10, p045cd.b<? super h> bVar) {
            super(2, bVar);
            this.f12719b = j10;
            this.f12720c = q10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new h(this.f12719b, this.f12720c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((h) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12718a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                long j10 = this.f12719b;
                this.f12718a = 1;
                if (p316te.P.a(j10, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            Q q10 = this.f12720c;
            synchronized (q10.f12695q) {
                try {
                    if (!q10.d() && !Intrinsics.a(q10.f12697s, InterfaceC0570k.a.g.f1425a) && !Intrinsics.a(q10.f12697s, InterfaceC0570k.a.f.f1424a)) {
                        G.i.f2339a.getClass();
                        if (G.i.f2340b) {
                            Log.d("CXCP", "Restarting " + q10 + "...");
                        }
                        q10.f12684f.a();
                        Q.b(q10);
                        q10.e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return Unit.f31176a;
        }
    }

    static {
        int i10 = G.g.f2336b;
        f12673G = 200000000L;
    }

    public Q(@NotNull p316te.G scope, @NotNull G.y threads, @NotNull E.S strictMode, @NotNull CameraGraph.a graphConfig, @NotNull H.l graphListener, @NotNull E.T surfaceTracker, @NotNull androidx.camera.camera2.pipe.internal.g cameraStatusMonitor, @NotNull R0 captureSessionFactory, @NotNull InterfaceC1369f0 captureSequenceProcessorFactory, @NotNull InterfaceC1396s0 camera2DeviceManager, @NotNull C0577s cameraSurfaceManager, @NotNull C1410z0 camera2Quirks, @NotNull G.z timeSource, @NotNull androidx.camera.camera2.pipe.e cameraGraphId, @NotNull d shutdownListener, @NotNull H.y streamGraph, @NotNull X0 concurrentSessionSequencers) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(strictMode, "strictMode");
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        Intrinsics.checkNotNullParameter(graphListener, "graphListener");
        Intrinsics.checkNotNullParameter(surfaceTracker, "surfaceTracker");
        Intrinsics.checkNotNullParameter(cameraStatusMonitor, "cameraStatusMonitor");
        Intrinsics.checkNotNullParameter(captureSessionFactory, "captureSessionFactory");
        Intrinsics.checkNotNullParameter(captureSequenceProcessorFactory, "captureSequenceProcessorFactory");
        Intrinsics.checkNotNullParameter(camera2DeviceManager, "camera2DeviceManager");
        Intrinsics.checkNotNullParameter(cameraSurfaceManager, "cameraSurfaceManager");
        Intrinsics.checkNotNullParameter(camera2Quirks, "camera2Quirks");
        Intrinsics.checkNotNullParameter(timeSource, "timeSource");
        Intrinsics.checkNotNullParameter(cameraGraphId, "cameraGraphId");
        Intrinsics.checkNotNullParameter(shutdownListener, "shutdownListener");
        Intrinsics.checkNotNullParameter(streamGraph, "streamGraph");
        Intrinsics.checkNotNullParameter(concurrentSessionSequencers, "concurrentSessionSequencers");
        this.f12679a = scope;
        this.f12680b = threads;
        this.f12681c = strictMode;
        this.f12682d = graphConfig;
        this.f12683e = graphListener;
        this.f12684f = surfaceTracker;
        this.f12685g = cameraStatusMonitor;
        this.f12686h = captureSessionFactory;
        this.f12687i = captureSequenceProcessorFactory;
        this.f12688j = camera2DeviceManager;
        this.f12689k = cameraSurfaceManager;
        this.f12690l = camera2Quirks;
        this.f12691m = timeSource;
        this.f12692n = cameraGraphId;
        this.f12693o = shutdownListener;
        this.f12694p = streamGraph;
        this.f12695q = new Object();
        this.f12696r = true;
        this.f12697s = InterfaceC0570k.a.f.f1424a;
        this.f12698t = new androidx.camera.camera2.pipe.internal.g.a.c(graphConfig.f12442a, null);
        this.f12702x = null;
        this.f12703y = C3279g.b();
        this.f12677D = C3279g.e(scope, null, null, new a(null), 3);
        this.f12678E = C3279g.e(scope, null, null, new b(null), 3);
    }

    public static final void a(Q q10, androidx.camera.camera2.pipe.internal.g.a aVar) {
        q10.getClass();
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", q10 + " (" + ((Object) C0575p.c(q10.f12682d.f12442a)) + ") camera status changed: " + aVar);
        }
        synchronized (q10.f12695q) {
            try {
                if (!q10.d()) {
                    if ((aVar instanceof androidx.camera.camera2.pipe.internal.g.a.C0173a) || (aVar instanceof androidx.camera.camera2.pipe.internal.g.a.c)) {
                        q10.f12698t = aVar;
                    } else if (aVar instanceof androidx.camera.camera2.pipe.internal.g.a.b) {
                        q10.f12700v = G.A.a(q10.f12691m.a());
                    }
                    q10.f();
                    Unit unit = Unit.f31176a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void b(Q q10) {
        if (q10.d()) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Ignoring stop(): " + q10 + " is already closed");
                return;
            }
            return;
        }
        InterfaceC0570k.a aVar = q10.f12697s;
        InterfaceC0570k.a.g gVar = InterfaceC0570k.a.g.f1425a;
        if (Intrinsics.a(aVar, gVar) || Intrinsics.a(q10.f12697s, InterfaceC0570k.a.f.f1424a)) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Ignoring stop(): " + q10 + " already stopping or stopped");
                return;
            }
            return;
        }
        D1 d10 = q10.f12704z;
        CaptureSessionState captureSessionState = q10.f12674A;
        q10.f12704z = null;
        q10.f12674A = null;
        q10.f12697s = gVar;
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", "Stopping " + q10);
        }
        q10.c(captureSessionState, d10);
    }

    public final void c(CaptureSessionState captureSessionState, D1 d10) {
        p316te.L0 l0E = C3279g.e(this.f12679a, null, null, new f(captureSessionState, d10, null), 3);
        if (Intrinsics.a(this.f12697s, InterfaceC0570k.a.b.f1420a)) {
            l0E.L(new A3.g(this, 5));
        }
    }

    @Override // E.InterfaceC0570k
    public final void close() {
        synchronized (this.f12695q) {
            try {
                if (d()) {
                    return;
                }
                this.f12697s = InterfaceC0570k.a.b.f1420a;
                G.i.f2339a.getClass();
                boolean z10 = G.i.f2340b;
                if (z10) {
                    Log.d("CXCP", "Closed " + this);
                }
                D1 d10 = this.f12704z;
                CaptureSessionState captureSessionState = this.f12674A;
                this.f12704z = null;
                this.f12674A = null;
                p316te.L0 l9 = this.f12701w;
                if (l9 != null) {
                    InterfaceC3301r0.a aVar = InterfaceC3301r0.f36340i3;
                    l9.b(null);
                }
                p316te.L0 l10 = this.f12676C;
                if (l10 != null) {
                    InterfaceC3301r0.a aVar2 = InterfaceC3301r0.f36340i3;
                    l10.b(null);
                }
                this.f12676C = null;
                p316te.L0 l11 = this.f12677D;
                if (l11 != null) {
                    InterfaceC3301r0.a aVar3 = InterfaceC3301r0.f36340i3;
                    l11.b(null);
                }
                this.f12677D = null;
                p316te.L0 l12 = this.f12678E;
                if (l12 != null) {
                    InterfaceC3301r0.a aVar4 = InterfaceC3301r0.f36340i3;
                    l12.b(null);
                }
                this.f12678E = null;
                this.f12685g.close();
                c(captureSessionState, d10);
                CameraGraph.a aVar5 = this.f12682d;
                if (aVar5.f12458q.f12468g || this.f12690l.a(aVar5.f12442a)) {
                    if (z10) {
                        Log.d("CXCP", "Quirk: Closing " + ((Object) C0575p.c(this.f12682d.f12442a)) + " during " + this + "#close");
                    }
                    this.f12688j.c(this.f12682d.f12442a);
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d() {
        return Intrinsics.a(this.f12697s, InterfaceC0570k.a.b.f1420a) || Intrinsics.a(this.f12697s, InterfaceC0570k.a.C0018a.f1419a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Map] */
    public final void e() {
        if (d()) {
            G.i.f2339a.getClass();
            if (G.i.f2341c) {
                Log.i("CXCP", "Ignoring start(): " + this + " is already closed");
                return;
            }
            return;
        }
        InterfaceC0570k.a aVar = this.f12697s;
        InterfaceC0570k.a.e eVar = InterfaceC0570k.a.e.f1423a;
        if (Intrinsics.a(aVar, eVar)) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Ignoring start(): " + this + " is already started");
                return;
            }
            return;
        }
        this.f12699u = null;
        CameraGraph.a aVar2 = this.f12682d;
        String str = aVar2.f12442a;
        G1 g1B = this.f12688j.b(str, CollectionsKt.i0(p174kotlin.collections.O.d(p174kotlin.collections.M.b(C0575p.a(str)), C0575p.a(str))), this.f12683e, new D7.a(this, 4));
        if (g1B == null) {
            G.i.f2339a.getClass();
            if (G.i.f2343e) {
                Log.e("CXCP", "Failed to start " + this + ": Open request submission failed");
                return;
            }
            return;
        }
        if (this.f12704z != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f12674A != null) {
            throw new IllegalStateException("Check failed.");
        }
        this.f12704z = g1B;
        CaptureSessionState captureSessionState = new CaptureSessionState(this.f12683e, this.f12686h, this.f12687i, this.f12689k, this.f12691m, aVar2.f12458q, this.f12702x, this.f12694p, this.f12681c, this.f12680b, this.f12679a);
        this.f12674A = captureSessionState;
        ?? r10 = this.f12675B;
        if (r10 != 0) {
            captureSessionState.n(r10);
        }
        this.f12697s = eVar;
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", "Started " + this);
        }
        p316te.L0 l9 = this.f12676C;
        if (l9 != null) {
            InterfaceC3301r0.a aVar3 = InterfaceC3301r0.f36340i3;
            l9.b(null);
        }
        this.f12676C = C3279g.e(this.f12679a, null, null, new g(null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a5  */
    public final void f() {
        boolean z10;
        boolean z11;
        long jA = this.f12691m.a();
        InterfaceC0570k.a controllerState = this.f12697s;
        C0573n c0573n = this.f12699u;
        androidx.camera.camera2.pipe.internal.g.a cameraAvailability = this.f12698t;
        G.A a10 = this.f12700v;
        f12672F.getClass();
        Intrinsics.checkNotNullParameter(controllerState, "controllerState");
        Intrinsics.checkNotNullParameter(cameraAvailability, "cameraAvailability");
        boolean z12 = true;
        if (cameraAvailability instanceof androidx.camera.camera2.pipe.internal.g.a.C0173a) {
            C0573n.f1426b.getClass();
            if (c0573n == null ? false : C0573n.b(c0573n.f1440a, C0573n.f1429e)) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        if (a10 == null) {
            z11 = false;
        } else {
            long j10 = jA - a10.f2309a;
            int i10 = G.g.f2336b;
            if (G.g.b(j10, f12673G) <= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        if (Intrinsics.a(controllerState, InterfaceC0570k.a.c.f1421a)) {
            if (!z10 && !z11) {
                int i11 = Build.VERSION.SDK_INT;
                if (29 <= i11 && i11 < 33) {
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        Log.d("CXCP", "Quirk for multi-resume activated: Kicking off restart.");
                    }
                } else {
                    z12 = false;
                }
            }
        } else if (Intrinsics.a(controllerState, InterfaceC0570k.a.d.f1422a) && z10) {
            C0573n.f1426b.getClass();
            if (c0573n == null ? false : C0573n.b(c0573n.f1440a, C0573n.f1435k)) {
                z12 = false;
            } else {
                if (c0573n == null ? false : C0573n.b(c0573n.f1440a, C0573n.f1434j)) {
                    z12 = false;
                }
            }
        } else {
            z12 = false;
        }
        if (z12) {
            long j11 = this.f12682d.f12458q.f12469h ? 700L : 0L;
            p316te.L0 l9 = this.f12701w;
            if (l9 != null) {
                l9.b(null);
            }
            this.f12701w = C3279g.e(this.f12679a, null, null, new h(j11, this, null), 3);
            return;
        }
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", this + ": Not restarting. Controller state = " + this.f12697s + ", last camera error = " + this.f12699u + ", camera availability = " + this.f12698t + ", last camera priorities changed = " + this.f12700v + ", current timestamp = " + ((Object) G.A.b(jA)) + '.');
        }
    }

    @Override // E.InterfaceC0570k
    public final void p(boolean z10) {
        synchronized (this.f12695q) {
            this.f12696r = z10;
            Unit unit = Unit.f31176a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // E.InterfaceC0570k
    @Nullable
    public final Object q(@NotNull p045cd.b<? super Boolean> bVar) {
        e eVar;
        if (bVar instanceof e) {
            eVar = (e) bVar;
            int i10 = eVar.f12713c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f12713c = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(bVar);
            }
        } else {
            eVar = new e(bVar);
        }
        Object obj = eVar.f12711a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = eVar.f12713c;
        if (i11 == 0) {
            kotlin.q.b(obj);
            G.i.f2339a.getClass();
            boolean z10 = G.i.f2340b;
            if (z10) {
                Log.d("CXCP", this + "#awaitClosed");
            }
            synchronized (this.f12695q) {
                try {
                    if (Intrinsics.a(this.f12697s, InterfaceC0570k.a.C0018a.f1419a)) {
                        if (z10) {
                            Log.d("CXCP", this + "#awaitClosed: Controller is already closed.");
                        }
                        return Boolean.TRUE;
                    }
                    if (!Intrinsics.a(this.f12697s, InterfaceC0570k.a.b.f1420a)) {
                        if (G.i.f2342d) {
                            Log.w("CXCP", this + "#awaitClosed: Controller isn't closing!");
                        }
                        return Boolean.FALSE;
                    }
                    Unit unit = Unit.f31176a;
                    C3304t c3304t = this.f12703y;
                    eVar.f12713c = 1;
                    if (c3304t.y(eVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        return Boolean.TRUE;
    }

    @Override // E.InterfaceC0570k
    public final void r(@NotNull Map<E.Q, ? extends Surface> surfaceMap) {
        Intrinsics.checkNotNullParameter(surfaceMap, "surfaceMap");
        synchronized (this.f12695q) {
            if (d()) {
                return;
            }
            this.f12675B = surfaceMap;
            CaptureSessionState captureSessionState = this.f12674A;
            if (captureSessionState != null) {
                captureSessionState.n(surfaceMap);
            }
        }
    }

    @Override // E.InterfaceC0570k
    public final void start() {
        synchronized (this.f12695q) {
            e();
            Unit unit = Unit.f31176a;
        }
    }

    @NotNull
    public final String toString() {
        return "Camera2CameraController(" + this.f12692n + ')';
    }
}
