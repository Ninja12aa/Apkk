package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import G.D.a;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.CharsKt;
import p316te.C3279g;
import p316te.InterfaceC3301r0;
import p363we.C3327g;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2DeviceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/camera/camera2/pipe/compat/b;", "", "Landroidx/camera/camera2/pipe/compat/g;", "androidCameraState", "", "LE/p;", "allCameraIds", "Lte/G;", "scope", "Lkotlin/Function1;", "", "closeCallback", "<init>", "(Landroidx/camera/camera2/pipe/compat/g;Ljava/util/Set;Lte/G;Lkotlin/jvm/functions/Function1;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1356b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C1371g f12809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Set<C0575p> f12810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public G1 f12811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final G.D f12812d;

    /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.b$a */
    /* JADX INFO: compiled from: Camera2DeviceManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.ActiveCamera$1", f = "Camera2DeviceManager.kt", l = {137}, m = "invokeSuspend", v = 1)
    public static final class a extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12813a;

        /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Camera2DeviceManager.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/compat/J0;", "it", "", "<anonymous>", "(Landroidx/camera/camera2/pipe/compat/J0;)Z"}, k = 3, mv = {2, 1, 0})
        @p077ed.e(c = "androidx.camera.camera2.pipe.compat.ActiveCamera$1$1", f = "Camera2DeviceManager.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class C0170a extends p077ed.i implements Function2<J0, p045cd.b<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f12815a;

            public C0170a(p045cd.b<? super C0170a> bVar) {
                super(2, bVar);
            }

            @Override // p077ed.a
            public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
                C0170a c0170a = new C0170a(bVar);
                c0170a.f12815a = obj;
                return c0170a;
            }

            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(J0 j10, p045cd.b<? super Boolean> bVar) {
                return ((C0170a) create(j10, bVar)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                kotlin.q.b(obj);
                J0 j10 = (J0) this.f12815a;
                return Boolean.valueOf((j10 instanceof L0) || (j10 instanceof K0));
            }
        }

        public a(p045cd.b<? super a> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return C1356b.this.new a(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12813a;
            C1356b c1356b = C1356b.this;
            if (i10 == 0) {
                kotlin.q.b(obj);
                p363we.V v10 = c1356b.f12809a.f12895u;
                C0170a c0170a = new C0170a(null);
                this.f12813a = 1;
                if (C3327g.e(v10, c0170a, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            c1356b.f12812d.a();
            return Unit.f31176a;
        }
    }

    public C1356b(@NotNull C1371g androidCameraState, @NotNull Set<C0575p> allCameraIds, @NotNull p316te.G scope, @NotNull Function1<? super C1356b, Unit> closeCallback) {
        Intrinsics.checkNotNullParameter(androidCameraState, "androidCameraState");
        Intrinsics.checkNotNullParameter(allCameraIds, "allCameraIds");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(closeCallback, "closeCallback");
        this.f12809a = androidCameraState;
        this.f12810b = allCameraIds;
        this.f12812d = new G.D(scope, 1000L, true, new C1353a(0, closeCallback, this));
        C3279g.e(scope, null, null, new a(null), 3);
    }

    @Nullable
    public final G.D.a a() {
        G.D d10 = this.f12812d;
        synchronized (d10.f2314d) {
            try {
                if (d10.f2317g) {
                    return null;
                }
                int i10 = d10.f2315e + 1;
                d10.f2315e = i10;
                if (i10 == 1) {
                    p316te.L0 l9 = d10.f2316f;
                    if (l9 != null) {
                        InterfaceC3301r0.a aVar = InterfaceC3301r0.f36340i3;
                        l9.b(null);
                    }
                    d10.f2316f = null;
                }
                Unit unit = Unit.f31176a;
                return d10.new a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public final Object b(@NotNull p077ed.c cVar) {
        Object objE = C3327g.e(this.f12809a.f12895u, new C1374h(null), cVar);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objE != coroutineSingletons) {
            objE = Unit.f31176a;
        }
        return objE == coroutineSingletons ? objE : Unit.f31176a;
    }

    public final void c() {
        this.f12812d.a();
        this.f12809a.a();
    }

    @Nullable
    public final Unit d(@NotNull G1 g10, @Nullable G.C c10) {
        Unit unit;
        G1 g11 = this.f12811c;
        this.f12811c = g10;
        if (g11 != null) {
            g11.a(null);
        }
        p363we.V v10 = this.f12809a.f12895u;
        synchronized (g10.f12556e) {
            try {
                if (g10.f12557f) {
                    if (c10 != null) {
                        c10.release();
                    }
                    unit = Unit.f31176a;
                } else {
                    g10.f12562k = C3279g.e(g10.f12554c, null, null, new F1(v10, g10, null), 3);
                    g10.f12563l = c10;
                    unit = Unit.f31176a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return unit == CoroutineSingletons.COROUTINE_SUSPENDED ? unit : Unit.f31176a;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ActiveCamera(cameraId=");
        sb2.append((Object) C0575p.c(this.f12809a.f12875a));
        sb2.append(")@");
        String string = Integer.toString(hashCode(), CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb2.append(string);
        return sb2.toString();
    }
}
