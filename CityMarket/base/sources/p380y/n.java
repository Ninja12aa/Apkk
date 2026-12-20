package p380y;

import S.k;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.util.Range;
import android.util.Rational;
import androidx.camera.camera2.impl.C1303a0;
import androidx.camera.camera2.impl.InterfaceC1334q;
import androidx.camera.camera2.impl.UseCaseCameraRequestControl;
import androidx.camera.camera2.impl.m1;
import androidx.camera.camera2.pipe.g;
import androidx.camera.core.InterfaceC1427n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.H;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;
import p316te.C3279g;
import p316te.C3304t;
import p364x.t;

/* JADX INFO: compiled from: EvCompCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ly/n;", "Ly/k;", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "Landroidx/camera/camera2/impl/m1;", "threads", "Landroidx/camera/camera2/impl/a0;", "comboRequestListener", "<init>", "(Landroidx/camera/camera2/impl/q;Landroidx/camera/camera2/impl/m1;Landroidx/camera/camera2/impl/a0;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC1334q f37614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final m1 f37615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C1303a0 f37616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Range<Integer> f37617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Rational f37619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public C3304t f37620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public m f37621h;

    public n(@NotNull InterfaceC1334q cameraProperties, @NotNull m1 threads, @NotNull C1303a0 comboRequestListener) {
        Integer num;
        Rational rational;
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(comboRequestListener, "comboRequestListener");
        this.f37614a = cameraProperties;
        this.f37615b = threads;
        this.f37616c = comboRequestListener;
        g f12302c = cameraProperties.getF12302c();
        CameraCharacteristics.Key CONTROL_AE_COMPENSATION_RANGE = CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AE_COMPENSATION_RANGE, "CONTROL_AE_COMPENSATION_RANGE");
        Object objB0 = f12302c.B0(CONTROL_AE_COMPENSATION_RANGE, l.f37611a);
        Intrinsics.checkNotNullExpressionValue(objB0, "getOrDefault(...)");
        Range<Integer> range = (Range) objB0;
        this.f37617d = range;
        Integer num2 = (Integer) range.getUpper();
        boolean z10 = (num2 == null || num2.intValue() != 0) && ((num = (Integer) range.getLower()) == null || num.intValue() != 0);
        this.f37618e = z10;
        if (z10) {
            g f12302c2 = cameraProperties.getF12302c();
            CameraCharacteristics.Key CONTROL_AE_COMPENSATION_STEP = CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP;
            Intrinsics.checkNotNullExpressionValue(CONTROL_AE_COMPENSATION_STEP, "CONTROL_AE_COMPENSATION_STEP");
            Object objL0 = f12302c2.l0(CONTROL_AE_COMPENSATION_STEP);
            Intrinsics.c(objL0);
            rational = (Rational) objL0;
        } else {
            rational = Rational.ZERO;
            Intrinsics.c(rational);
        }
        this.f37619f = rational;
    }

    @Override // p380y.k
    public final void a(@NotNull InterfaceC1427n.a throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        C3304t c3304t = this.f37620g;
        if (c3304t != null) {
            c3304t.S(throwable);
        }
    }

    @Override // p380y.k
    @NotNull
    public final C3304t b(@NotNull UseCaseCameraRequestControl requestControl, boolean z10) {
        Intrinsics.checkNotNullParameter(requestControl, "requestControl");
        C3304t c3304tB = C3279g.b();
        C3304t c3304t = this.f37620g;
        if (c3304t != null) {
            if (z10) {
                i.k("Cancelled by another setExposureCompensationIndex()", c3304t);
            } else {
                t.c(c3304tB, c3304t);
            }
        }
        this.f37620g = c3304tB;
        m mVar = this.f37621h;
        C1303a0 c1303a0 = this.f37616c;
        if (mVar != null) {
            c1303a0.c(mVar);
            this.f37621h = null;
        }
        UseCaseCameraRequestControl.i(requestControl, H.d(new Pair(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, 0)));
        m mVar2 = new m(0, c3304tB);
        c1303a0.a(mVar2, this.f37615b.f12274e);
        c3304tB.L(new k(5, this, mVar2));
        this.f37621h = mVar2;
        return c3304tB;
    }

    @Override // p380y.k
    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getF37618e() {
        return this.f37618e;
    }

    @Override // p380y.k
    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Rational getF37619f() {
        return this.f37619f;
    }

    @Override // p380y.k
    @NotNull
    public final Range<Integer> e() {
        return this.f37617d;
    }
}
