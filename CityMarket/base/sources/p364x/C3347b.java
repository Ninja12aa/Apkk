package p364x;

import D.a;
import D.f;
import E.C0560a;
import E.C0561b;
import E.G;
import E.O;
import R.d;
import R.g;
import R.j;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Log;
import android.util.Rational;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.C1317h0;
import androidx.camera.camera2.impl.C1335q0;
import androidx.camera.camera2.impl.C1338s0;
import androidx.camera.camera2.impl.C1340t0;
import androidx.camera.camera2.impl.C1342u0;
import androidx.camera.camera2.impl.C1344v0;
import androidx.camera.camera2.impl.E0;
import androidx.camera.camera2.impl.I0;
import androidx.camera.camera2.impl.InterfaceC1334q;
import androidx.camera.camera2.impl.J0;
import androidx.camera.camera2.impl.P0;
import androidx.camera.camera2.impl.Q0;
import androidx.camera.camera2.impl.UseCaseCameraRequestControl;
import androidx.camera.camera2.impl.e1;
import androidx.camera.camera2.impl.m1;
import androidx.camera.camera2.impl.n1;
import androidx.camera.camera2.impl.o1;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.core.H;
import androidx.camera.core.I;
import androidx.camera.core.InterfaceC1427n;
import androidx.camera.core.U;
import androidx.camera.core.h0;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.h;
import androidx.camera.core.impl.r;
import androidx.camera.core.j0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p111h0.b;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;
import p316te.C3279g;
import p316te.C3304t;
import p316te.L0;
import p316te.M;
import p380y.e;
import p380y.s;

/* JADX INFO: renamed from: x.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraControlAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001Bq\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lx/b;", "Landroidx/camera/core/impl/h;", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "Landroidx/camera/camera2/impl/h0;", "evCompControl", "Landroidx/camera/camera2/impl/q0;", "flashControl", "Landroidx/camera/camera2/impl/s0;", "focusMeteringControl", "Landroidx/camera/camera2/impl/I0;", "stillCaptureRequestControl", "Landroidx/camera/camera2/impl/P0;", "torchControl", "Landroidx/camera/camera2/impl/v0;", "lowLightBoostControl", "Landroidx/camera/camera2/impl/o1;", "zoomControl", "Lx/F;", "zslControl", "LD/a;", "camera2cameraControl", "Landroidx/camera/camera2/impl/e1;", "useCaseManager", "Landroidx/camera/camera2/impl/m1;", "threads", "Landroidx/camera/camera2/impl/n1;", "videoUsageControl", "<init>", "(Landroidx/camera/camera2/impl/q;Landroidx/camera/camera2/impl/h0;Landroidx/camera/camera2/impl/q0;Landroidx/camera/camera2/impl/s0;Landroidx/camera/camera2/impl/I0;Landroidx/camera/camera2/impl/P0;Landroidx/camera/camera2/impl/v0;Landroidx/camera/camera2/impl/o1;Lx/F;LD/a;Landroidx/camera/camera2/impl/e1;Landroidx/camera/camera2/impl/m1;Landroidx/camera/camera2/impl/n1;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"UnsafeOptInUsageError"})
public final class C3347b implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC1334q f37171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C1335q0 f37172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C1338s0 f37173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final I0 f37174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final P0 f37175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final C1344v0 f37176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final o1 f37177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final F f37178i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final a f37179j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final e1 f37180k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final m1 f37181l;

    public C3347b(@NotNull InterfaceC1334q cameraProperties, @NotNull C1317h0 evCompControl, @NotNull C1335q0 flashControl, @NotNull C1338s0 focusMeteringControl, @NotNull I0 stillCaptureRequestControl, @NotNull P0 torchControl, @NotNull C1344v0 lowLightBoostControl, @NotNull o1 zoomControl, @NotNull F zslControl, @NotNull a camera2cameraControl, @NotNull e1 useCaseManager, @NotNull m1 threads, @NotNull n1 videoUsageControl) {
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(evCompControl, "evCompControl");
        Intrinsics.checkNotNullParameter(flashControl, "flashControl");
        Intrinsics.checkNotNullParameter(focusMeteringControl, "focusMeteringControl");
        Intrinsics.checkNotNullParameter(stillCaptureRequestControl, "stillCaptureRequestControl");
        Intrinsics.checkNotNullParameter(torchControl, "torchControl");
        Intrinsics.checkNotNullParameter(lowLightBoostControl, "lowLightBoostControl");
        Intrinsics.checkNotNullParameter(zoomControl, "zoomControl");
        Intrinsics.checkNotNullParameter(zslControl, "zslControl");
        Intrinsics.checkNotNullParameter(camera2cameraControl, "camera2cameraControl");
        Intrinsics.checkNotNullParameter(useCaseManager, "useCaseManager");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(videoUsageControl, "videoUsageControl");
        this.f37171b = cameraProperties;
        this.f37172c = flashControl;
        this.f37173d = focusMeteringControl;
        this.f37174e = stillCaptureRequestControl;
        this.f37175f = torchControl;
        this.f37176g = lowLightBoostControl;
        this.f37177h = zoomControl;
        this.f37178i = zslControl;
        this.f37179j = camera2cameraControl;
        this.f37180k = useCaseManager;
        this.f37181l = threads;
    }

    @Override // androidx.camera.core.impl.h
    public final void a() {
        this.f37178i.a();
    }

    @Override // androidx.camera.core.impl.h
    public final void b(@NotNull SessionConfig.b sessionConfigBuilder) {
        Intrinsics.checkNotNullParameter(sessionConfigBuilder, "sessionConfigBuilder");
        this.f37178i.b(sessionConfigBuilder);
    }

    @Override // androidx.camera.core.InterfaceC1427n
    @NotNull
    public final ListenableFuture<Void> c(float f10) {
        o1 o1Var = this.f37177h;
        o1Var.getClass();
        if (f10 <= 1.0f && f10 >= 0.0f) {
            return o1Var.b(new E(new E.a(f10), o1Var.f12293b, o1Var.f12294c), true, true);
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Requested linearZoom " + f10 + " is not within valid range [0, 1]");
        g.a aVar = g.f6424a;
        j.a aVar2 = new j.a(illegalArgumentException);
        Intrinsics.checkNotNullExpressionValue(aVar2, "immediateFailedFuture(...)");
        return aVar2;
    }

    @Override // androidx.camera.core.impl.h
    public final void d(@NotNull Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        f.a.f1125b.getClass();
        r rVarV = r.V(f.a.C0014a.a(config).f1126a);
        Intrinsics.checkNotNullExpressionValue(rVarV, "from(...)");
        f bundle = new f(rVarV);
        a aVar = this.f37179j;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        e eVar = aVar.f1112a;
        eVar.Q(bundle);
        C3304t c3304tB = eVar.b(aVar.f1115d, true);
        Intrinsics.checkNotNullParameter(c3304tB, "<this>");
        b.d dVarA = b.a(new Cc.a(9, c3304tB, "addCaptureRequestOptions"));
        Intrinsics.checkNotNullExpressionValue(dVarA, "getFuture(...)");
        Intrinsics.checkNotNullExpressionValue(g.d(dVarA), "nonCancellationPropagating(...)");
    }

    @Override // androidx.camera.core.InterfaceC1427n
    @NotNull
    public final ListenableFuture<Void> e(float f10) {
        o1 o1Var = this.f37177h;
        float f11 = o1Var.f12294c;
        float f12 = o1Var.f12293b;
        if (f10 <= f11 && f10 >= f12) {
            return o1Var.b(new E(f10, f12, f11), true, true);
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Requested zoomRatio " + f10 + " is not within valid range [" + f12 + ", " + f11 + ']');
        g.a aVar = g.f6424a;
        j.a aVar2 = new j.a(illegalArgumentException);
        Intrinsics.checkNotNullExpressionValue(aVar2, "immediateFailedFuture(...)");
        return aVar2;
    }

    @Override // androidx.camera.core.impl.h
    public final void f(int i10) {
        boolean z10 = true;
        this.f37172c.e(i10, true);
        if (i10 != 1 && i10 != 0) {
            z10 = false;
        }
        this.f37178i.e(z10);
    }

    @Override // androidx.camera.core.impl.h
    @NotNull
    public final ListenableFuture g(int i10, int i11, @NotNull List captureConfigs) {
        Intrinsics.checkNotNullParameter(captureConfigs, "captureConfigs");
        I0 i12 = this.f37174e;
        i12.getClass();
        Intrinsics.checkNotNullParameter(captureConfigs, "captureConfigs");
        C3304t c3304tB = C3279g.b();
        C3279g.e(i12.f11787b.f12275f, null, null, new J0(captureConfigs, i10, i11, c3304tB, i12, null), 3);
        ListenableFuture listenableFutureD = g.d(t.a(c3304tB));
        Intrinsics.checkNotNullExpressionValue(listenableFutureD, "nonCancellationPropagating(...)");
        return listenableFutureD;
    }

    @Override // androidx.camera.core.InterfaceC1427n
    @NotNull
    public final ListenableFuture<Void> h(boolean z10) {
        Integer numD;
        androidx.camera.camera2.pipe.g.a aVar = androidx.camera.camera2.pipe.g.f13131T2;
        androidx.camera.camera2.pipe.g f12302c = this.f37171b.getF12302c();
        aVar.getClass();
        Intrinsics.checkNotNullParameter(f12302c, "<this>");
        CameraCharacteristics.Key CONTROL_AE_AVAILABLE_MODES = CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AE_AVAILABLE_MODES, "CONTROL_AE_AVAILABLE_MODES");
        int[] iArr = (int[]) f12302c.l0(CONTROL_AE_AVAILABLE_MODES);
        if ((iArr == null ? false : C2978n.o(iArr, 6)) && ((numD = this.f37176g.f12372g.d()) == null || numD.intValue() != -1)) {
            String str = C1306c.f12063a;
            if (h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "Unable to enable/disable torch when low-light boost is on.");
            }
            IllegalStateException illegalStateException = new IllegalStateException("Torch can not be enabled/disable when low-light boost is on!");
            g.a aVar2 = g.f6424a;
            j.a aVar3 = new j.a(illegalStateException);
            Intrinsics.checkNotNullExpressionValue(aVar3, "immediateFailedFuture(...)");
            return aVar3;
        }
        C3304t c3304tB = P0.b(this.f37175f, z10, 6);
        Intrinsics.checkNotNullParameter(c3304tB, "<this>");
        ListenableFuture listenableFutureA = t.a(c3304tB);
        d dVar = listenableFutureA instanceof d ? (d) listenableFutureA : new d(listenableFutureA);
        i iVar = new i(12);
        androidx.camera.core.impl.utils.executor.b bVarA = androidx.camera.core.impl.utils.executor.a.a();
        g.a aVar4 = g.f6424a;
        R.b bVarF = g.f(dVar, new R.f(iVar), bVarA);
        Intrinsics.checkNotNullExpressionValue(bVarF, "transform(...)");
        ListenableFuture<Void> listenableFutureD = g.d(bVarF);
        Intrinsics.checkNotNullExpressionValue(listenableFutureD, "nonCancellationPropagating(...)");
        return listenableFutureD;
    }

    @Override // androidx.camera.core.impl.h
    @NotNull
    public final Config i() {
        return this.f37179j.f1112a.b0();
    }

    @Override // androidx.camera.core.impl.h
    public final void j(@Nullable U.j jVar) {
        this.f37172c.f12311h = jVar;
    }

    @Override // androidx.camera.core.impl.h
    public final void k() {
        a aVar = this.f37179j;
        aVar.f1112a.E();
        C3304t c3304tB = aVar.f1112a.b(aVar.f1115d, true);
        Intrinsics.checkNotNullParameter(c3304tB, "<this>");
        b.d dVarA = b.a(new Cc.a(9, c3304tB, "clearCaptureRequestOptions"));
        Intrinsics.checkNotNullExpressionValue(dVarA, "getFuture(...)");
        Intrinsics.checkNotNullExpressionValue(g.d(dVarA), "nonCancellationPropagating(...)");
    }

    @Override // androidx.camera.core.InterfaceC1427n
    @NotNull
    public final ListenableFuture<I> l(@NotNull H action) {
        ListenableFuture listenableFutureA;
        List<MeteringRectangle> list;
        List<MeteringRectangle> list2;
        List<MeteringRectangle> list3;
        final C1338s0 c1338s0;
        final M<O> mB;
        G gA;
        Intrinsics.checkNotNullParameter(action, "action");
        C1338s0.a aVar = C1338s0.f12320r;
        C1338s0 c1338s1 = this.f37173d;
        c1338s1.getClass();
        Intrinsics.checkNotNullParameter(action, "action");
        final C3304t c3304tB = C3279g.b();
        UseCaseCameraRequestControl useCaseCameraRequestControl = c1338s1.f12326f;
        if (useCaseCameraRequestControl != null) {
            L0 l9 = c1338s1.f12336p;
            if (l9 != null) {
                l9.b(null);
            }
            L0 l10 = c1338s1.f12337q;
            if (l10 != null) {
                l10.b(null);
            }
            C3304t c3304t = c1338s1.f12335o;
            if (c3304t != null) {
                i.k("Cancelled by another startFocusAndMetering()", c3304t);
            }
            C3304t c3304t2 = c1338s1.f12334n;
            if (c3304t2 != null) {
                i.k("Cancelled by another startFocusAndMetering()", c3304t2);
            }
            c1338s1.f12334n = c3304tB;
            List<j0> list4 = action.f13471b;
            Intrinsics.checkNotNullExpressionValue(list4, "getMeteringPointsAe(...)");
            Integer maxAeRegionCount = c1338s1.f12329i;
            Intrinsics.checkNotNullExpressionValue(maxAeRegionCount, "maxAeRegionCount");
            int iIntValue = maxAeRegionCount.intValue();
            s sVar = c1338s1.f12325e;
            Rect rectD = sVar.d();
            Rational rationalD = c1338s1.d();
            C1338s0.a aVar2 = C1338s0.f12320r;
            A.r rVar = c1338s1.f12322b;
            aVar2.getClass();
            List listA = C1338s0.a.a(list4, iIntValue, rectD, rationalD, 2, rVar);
            List<j0> list5 = action.f13470a;
            Intrinsics.checkNotNullExpressionValue(list5, "getMeteringPointsAf(...)");
            Integer maxAfRegionCount = c1338s1.f12328h;
            Intrinsics.checkNotNullExpressionValue(maxAfRegionCount, "maxAfRegionCount");
            List listA2 = C1338s0.a.a(list5, maxAfRegionCount.intValue(), sVar.d(), c1338s1.d(), 1, c1338s1.f12322b);
            List<j0> list6 = action.f13472c;
            Intrinsics.checkNotNullExpressionValue(list6, "getMeteringPointsAwb(...)");
            Integer maxAwbRegionCount = c1338s1.f12330j;
            Intrinsics.checkNotNullExpressionValue(maxAwbRegionCount, "maxAwbRegionCount");
            List listA3 = C1338s0.a.a(list6, maxAwbRegionCount.intValue(), sVar.d(), c1338s1.d(), 4, c1338s1.f12322b);
            if (listA.isEmpty() && listA2.isEmpty() && listA3.isEmpty()) {
                c3304tB.S(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
                listenableFutureA = t.a(c3304tB);
            } else {
                List listH = listA2;
                if (!listH.isEmpty()) {
                    E0 e10 = c1338s1.f12323c;
                    synchronized (e10.f11742d) {
                        e10.f11750l = 1;
                        Unit unit = Unit.f31176a;
                    }
                    e10.g();
                }
                if (maxAeRegionCount.intValue() > 0) {
                    List listH2 = listA;
                    if (listH2.isEmpty()) {
                        CameraGraph.b.f12460a.getClass();
                        listH2 = C2978n.H(CameraGraph.b.f12461b);
                    }
                    list = listH2;
                } else {
                    list = null;
                }
                if (maxAfRegionCount.intValue() > 0) {
                    if (listH.isEmpty()) {
                        CameraGraph.b.f12460a.getClass();
                        listH = C2978n.H(CameraGraph.b.f12461b);
                    }
                    list2 = listH;
                } else {
                    list2 = null;
                }
                if (maxAwbRegionCount.intValue() > 0) {
                    List listH3 = listA3;
                    if (listH3.isEmpty()) {
                        CameraGraph.b.f12460a.getClass();
                        listH3 = C2978n.H(CameraGraph.b.f12461b);
                    }
                    list3 = listH3;
                } else {
                    list3 = null;
                }
                if (listA2.isEmpty() || !c1338s1.f12331k) {
                    c1338s0 = c1338s1;
                    String str = C1306c.f12063a;
                    if (h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "startFocusAndMetering: updating 3A regions only");
                    }
                    mB = useCaseCameraRequestControl.b(list, list2, list3);
                } else {
                    long j10 = action.f13473d;
                    if (j10 <= 0 || j10 >= 5000) {
                        j10 = 5000;
                    }
                    String str2 = C1306c.f12063a;
                    if (h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "startFocusAndMetering: updating 3A regions & triggering AF");
                    }
                    if (maxAfRegionCount.intValue() > 0) {
                        G.f1333b.getClass();
                        gA = G.a(G.f1334c);
                    } else {
                        gA = null;
                    }
                    C0560a.f1387b.getClass();
                    int i10 = C0560a.f1388c;
                    c1338s0 = c1338s1;
                    ArrayList arrayList = c1338s0.f12332l;
                    if (arrayList == null || (!arrayList.contains(C0560a.a(i10)) && !arrayList.contains(C0560a.a(i10)))) {
                        i10 = 0;
                    }
                    mB = useCaseCameraRequestControl.g(list, list2, list3, null, gA, null, C0560a.a(i10), TimeUnit.NANOSECONDS.convert(j10, TimeUnit.MILLISECONDS));
                }
                final boolean z10 = !listA2.isEmpty();
                mB.L(new Function1() { // from class: androidx.camera.camera2.impl.r0
                    @Override // p174kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.camera.core.I iA;
                        Integer num;
                        Throwable th = (Throwable) obj;
                        C1338s0.a aVar3 = C1338s0.f12320r;
                        C3304t c3304t3 = c3304tB;
                        if (th != null) {
                            String str3 = C1306c.f12063a;
                            if (androidx.camera.core.h0.e(5, "CXCP")) {
                                Log.w(C1306c.f12063a, "propagateToFocusMeteringResultDeferred: completed exceptionally!", th);
                            }
                            c3304t3.S(th);
                        } else {
                            E.O o10 = (E.O) mB.e();
                            String str4 = C1306c.f12063a;
                            if (androidx.camera.core.h0.e(3, "CXCP")) {
                                Log.d(C1306c.f12063a, "propagateToFocusMeteringResultDeferred: result3A = " + o10);
                            }
                            int i11 = o10.f1349a;
                            E.O.a.f1351b.getClass();
                            if (i11 == E.O.a.f1355f) {
                                p183l7.i.k("Camera is not active.", c3304t3);
                            } else {
                                int i12 = E.O.a.f1353d;
                                boolean z11 = false;
                                int i13 = o10.f1349a;
                                if (i13 == i12) {
                                    androidx.camera.core.I iA2 = androidx.camera.core.I.a(false);
                                    Intrinsics.checkNotNullExpressionValue(iA2, "create(...)");
                                    c3304t3.W(iA2);
                                } else {
                                    C1338s0 c1338s2 = c1338s0;
                                    c1338s2.getClass();
                                    if (i13 == 0) {
                                        E.y yVar = o10.f1350b;
                                        if (yVar != null) {
                                            CaptureResult.Key CONTROL_AF_STATE = CaptureResult.CONTROL_AF_STATE;
                                            Intrinsics.checkNotNullExpressionValue(CONTROL_AF_STATE, "CONTROL_AF_STATE");
                                            num = (Integer) yVar.f0(CONTROL_AF_STATE);
                                        } else {
                                            num = null;
                                        }
                                        if (z10) {
                                            C0561b.f1391b.getClass();
                                            int i14 = C0561b.f1392c;
                                            ArrayList arrayList2 = c1338s2.f12333m;
                                            if (!(arrayList2 == null ? false : arrayList2.contains(C0561b.a(i14))) || (yVar != null && (num == null || num.intValue() == 4))) {
                                                z11 = true;
                                            }
                                        }
                                        iA = androidx.camera.core.I.a(z11);
                                        Intrinsics.checkNotNullExpressionValue(iA, "create(...)");
                                    } else {
                                        iA = androidx.camera.core.I.a(false);
                                        Intrinsics.checkNotNullExpressionValue(iA, "create(...)");
                                    }
                                    c3304t3.W(iA);
                                }
                            }
                        }
                        return Unit.f31176a;
                    }
                });
                L0 l11 = c1338s0.f12336p;
                if (l11 != null) {
                    l11.b(null);
                }
                m1 m1Var = c1338s0.f12324d;
                c1338s0.f12336p = C3279g.e(m1Var.f12275f, null, null, new C1342u0(5000L, c3304tB, null), 3);
                if (action.f13473d > 0) {
                    L0 l12 = c1338s0.f12337q;
                    if (l12 != null) {
                        l12.b(null);
                    }
                    c1338s0.f12337q = C3279g.e(m1Var.f12275f, null, null, new C1340t0(action.f13473d, c1338s0, useCaseCameraRequestControl, c3304tB, null), 3);
                }
            }
            ListenableFuture<I> listenableFutureD = g.d(listenableFutureA);
            Intrinsics.checkNotNullExpressionValue(listenableFutureD, "nonCancellationPropagating(...)");
            return listenableFutureD;
        }
        i.k("Camera is not active.", c3304tB);
        listenableFutureA = t.a(c3304tB);
        ListenableFuture<I> listenableFutureD2 = g.d(listenableFutureA);
        Intrinsics.checkNotNullExpressionValue(listenableFutureD2, "nonCancellationPropagating(...)");
        return listenableFutureD2;
    }

    @Override // androidx.camera.core.impl.h
    @NotNull
    public final ListenableFuture m(int i10) {
        Q0 q0I = this.f37180k.i();
        if (q0I != null) {
            b.d dVarA = b.a(new C3346a(this.f37181l.f12275f, q0I, i10, this, 1));
            Intrinsics.checkNotNullExpressionValue(dVarA, "getFuture(...)");
            return dVarA;
        }
        InterfaceC1427n.a aVar = new InterfaceC1427n.a("Camera is not active.");
        g.a aVar2 = g.f6424a;
        j.a aVar3 = new j.a(aVar);
        Intrinsics.checkNotNullExpressionValue(aVar3, "immediateFailedFuture(...)");
        return aVar3;
    }
}
