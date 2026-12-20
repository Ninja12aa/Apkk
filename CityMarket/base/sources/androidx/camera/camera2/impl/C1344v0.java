package androidx.camera.camera2.impl;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.os.Build;
import android.util.Log;
import androidx.camera.camera2.pipe.compat.C1386n;
import androidx.camera.core.InterfaceC1427n;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.SessionConfig;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2978n;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;
import p316te.C3311w0;
import p316te.InterfaceC3302s;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LowLightBoostControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/camera/camera2/impl/v0;", "Landroidx/camera/camera2/impl/R0;", "Landroidx/camera/camera2/pipe/g;", "cameraMetadata", "Landroidx/camera/camera2/impl/E0;", "state3AControl", "Landroidx/camera/camera2/impl/m1;", "threads", "Landroidx/camera/camera2/impl/a0;", "comboRequestListener", "<init>", "(Landroidx/camera/camera2/pipe/g;Landroidx/camera/camera2/impl/E0;Landroidx/camera/camera2/impl/m1;Landroidx/camera/camera2/impl/a0;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1344v0 implements R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final androidx.camera.camera2.pipe.g f12366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final E0 f12367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final m1 f12368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public UseCaseCameraRequestControl f12369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final androidx.lifecycle.z<Integer> f12372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final AtomicInteger f12373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public InterfaceC3302s<Unit> f12374i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public C3311w0 f12375j;

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.v0$a */
    /* JADX INFO: compiled from: LowLightBoostControl.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/camera/camera2/impl/v0$a", "Landroidx/camera/camera2/pipe/t$a;", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements androidx.camera.camera2.pipe.t.a {
        public a() {
        }

        @Override // androidx.camera.camera2.pipe.t.a
        public final void u(E.L requestMetadata, long j10, C1386n totalCaptureResult) {
            Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
            Intrinsics.checkNotNullParameter(totalCaptureResult, "totalCaptureResult");
            if (Build.VERSION.SDK_INT >= 35) {
                C1344v0 c1344v0 = C1344v0.this;
                if (c1344v0.f12369d == null || !c1344v0.f12371f) {
                    return;
                }
                CaptureResult.Key CONTROL_LOW_LIGHT_BOOST_STATE = CaptureResult.CONTROL_LOW_LIGHT_BOOST_STATE;
                Intrinsics.checkNotNullExpressionValue(CONTROL_LOW_LIGHT_BOOST_STATE, "CONTROL_LOW_LIGHT_BOOST_STATE");
                Integer num = (Integer) totalCaptureResult.f13001c.f0(CONTROL_LOW_LIGHT_BOOST_STATE);
                if (num != null) {
                    c1344v0.d(c1344v0.f12372g, num.intValue() != 1 ? 0 : 1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.v0$b */
    /* JADX INFO: compiled from: LowLightBoostControl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)Z"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.LowLightBoostControl$onSessionConfigChanged$1", f = "LowLightBoostControl.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class b extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<UseCase> f12378b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends UseCase> list, p045cd.b<? super b> bVar) {
            super(2, bVar);
            this.f12378b = list;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return C1344v0.this.new b(this.f12378b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Boolean> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            List<UseCase> list = this.f12378b;
            C1344v0.this.getClass();
            SessionConfig.g gVar = new SessionConfig.g();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                gVar.a(((UseCase) it.next()).f13583p);
            }
            SessionConfig sessionConfigB = gVar.b();
            Intrinsics.checkNotNullExpressionValue(sessionConfigB, "build(...)");
            return Boolean.valueOf(((Number) sessionConfigB.f13652g.a().getUpper()).intValue() > 30);
        }
    }

    public C1344v0(@Nullable androidx.camera.camera2.pipe.g gVar, @NotNull E0 state3AControl, @NotNull m1 threads, @NotNull C1303a0 comboRequestListener) {
        Intrinsics.checkNotNullParameter(state3AControl, "state3AControl");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(comboRequestListener, "comboRequestListener");
        this.f12366a = gVar;
        this.f12367b = state3AControl;
        this.f12368c = threads;
        boolean z10 = false;
        if (gVar != null) {
            androidx.camera.camera2.pipe.g.f13131T2.getClass();
            Intrinsics.checkNotNullParameter(gVar, "<this>");
            CameraCharacteristics.Key CONTROL_AE_AVAILABLE_MODES = CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES;
            Intrinsics.checkNotNullExpressionValue(CONTROL_AE_AVAILABLE_MODES, "CONTROL_AE_AVAILABLE_MODES");
            int[] iArr = (int[]) gVar.l0(CONTROL_AE_AVAILABLE_MODES);
            if (iArr == null ? false : C2978n.o(iArr, 6)) {
                z10 = true;
            }
        }
        this.f12370e = z10;
        this.f12372g = new androidx.lifecycle.z<>(-1);
        this.f12373h = new AtomicInteger(-1);
        if (z10) {
            comboRequestListener.a(new a(), threads.f12274e);
        }
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void a(@Nullable UseCaseCameraRequestControl useCaseCameraRequestControl) {
        this.f12369d = useCaseCameraRequestControl;
        if (this.f12371f) {
            if (useCaseCameraRequestControl != null) {
                e(true, false);
            } else {
                d(this.f12372g, 0);
            }
        }
    }

    public final void b(@NotNull List<? extends UseCase> useCases) {
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        if (this.f12370e) {
            if (useCases.isEmpty()) {
                this.f12375j = C3279g.a(Boolean.FALSE);
            } else {
                this.f12375j = C3279g.d(this.f12368c.f12275f, null, null, new b(useCases, null), 3);
            }
        }
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void c() {
        InterfaceC3302s<Unit> interfaceC3302s = this.f12374i;
        if (interfaceC3302s != null) {
            interfaceC3302s.S(new InterfaceC1427n.a("There is a new enableLowLightBoost being set"));
        }
        this.f12374i = null;
        e(false, true);
    }

    public final void d(androidx.lifecycle.z<Integer> zVar, int i10) {
        if (this.f12373h.getAndSet(i10) != i10) {
            if (Q.q.b()) {
                zVar.k(Integer.valueOf(i10));
            } else {
                zVar.l(Integer.valueOf(i10));
            }
        }
    }

    @NotNull
    public final C3304t e(boolean z10, boolean z11) {
        String str = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "LowLightBoostControl#setLowLightBoostAsync: lowLightBoost = " + z10);
        }
        C3304t c3304tB = C3279g.b();
        if (this.f12370e) {
            C3279g.e(this.f12368c.f12275f, null, null, new C1346w0(null, this, c3304tB, z10, z11), 3);
            return c3304tB;
        }
        c3304tB.S(new IllegalStateException("Low Light Boost is not supported!"));
        return c3304tB;
    }
}
