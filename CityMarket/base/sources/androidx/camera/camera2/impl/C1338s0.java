package androidx.camera.camera2.impl;

import E.C0560a;
import E.C0561b;
import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.UseCase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FocusMeteringControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000fB1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/camera/camera2/impl/s0;", "Landroidx/camera/camera2/impl/R0;", "Landroidx/camera/camera2/impl/e1$a;", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "LA/r;", "meteringRegionCorrection", "Landroidx/camera/camera2/impl/E0;", "state3AControl", "Landroidx/camera/camera2/impl/m1;", "threads", "Ly/s;", "zoomCompat", "<init>", "(Landroidx/camera/camera2/impl/q;LA/r;Landroidx/camera/camera2/impl/E0;Landroidx/camera/camera2/impl/m1;Ly/s;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1338s0 implements R0, e1.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public static final a f12320r = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC1334q f12321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final A.r f12322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final E0 f12323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final m1 f12324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p380y.s f12325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public UseCaseCameraRequestControl f12326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public Rational f12327g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f12328h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f12329i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f12330j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f12331k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final ArrayList f12332l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final ArrayList f12333m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public C3304t f12334n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public C3304t f12335o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public p316te.L0 f12336p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public p316te.L0 f12337q;

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.s0$a */
    /* JADX INFO: compiled from: FocusMeteringControl.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/impl/s0$a;", "", "<init>", "()V", "", "METERING_WEIGHT_DEFAULT", "I", "", "AUTO_FOCUS_TIMEOUT_DURATION", "J", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static List a(@NotNull List meteringPoints, int i10, @NotNull Rect cropSensorRegion, @NotNull Rational defaultAspectRatio, int i11, @NotNull A.r meteringRegionCorrection) {
            PointF pointF;
            Intrinsics.checkNotNullParameter(meteringPoints, "meteringPoints");
            Intrinsics.checkNotNullParameter(cropSensorRegion, "cropSensorRegion");
            Intrinsics.checkNotNullParameter(defaultAspectRatio, "defaultAspectRatio");
            Intrinsics.checkNotNullParameter(meteringRegionCorrection, "meteringRegionCorrection");
            if (meteringPoints.isEmpty() || i10 == 0) {
                return EmptyList.f31207a;
            }
            ArrayList arrayList = new ArrayList();
            Rational rational = new Rational(cropSensorRegion.width(), cropSensorRegion.height());
            Iterator it = meteringPoints.iterator();
            while (it.hasNext()) {
                androidx.camera.core.j0 j0Var = (androidx.camera.core.j0) it.next();
                if (arrayList.size() >= i10) {
                    break;
                }
                float f10 = j0Var.f13865a;
                if (f10 >= 0.0f && f10 <= 1.0f) {
                    float f11 = j0Var.f13866b;
                    if (f11 >= 0.0f && f11 <= 1.0f) {
                        Rational rational2 = j0Var.f13868d;
                        if (rational2 == null) {
                            rational2 = defaultAspectRatio;
                        }
                        PointF pointFA = meteringRegionCorrection.a(j0Var, i11);
                        if (rational2.equals(rational)) {
                            pointF = new PointF(pointFA.x, pointFA.y);
                        } else if (rational2.compareTo(rational) > 0) {
                            pointF = new PointF(pointFA.x, pointFA.y);
                            float fDoubleValue = (float) (rational2.doubleValue() / rational.doubleValue());
                            pointF.y = (1.0f / fDoubleValue) * (((float) ((((double) fDoubleValue) - 1.0d) / ((double) 2))) + pointF.y);
                        } else {
                            pointF = new PointF(pointFA.x, pointFA.y);
                            float fDoubleValue2 = (float) (rational.doubleValue() / rational2.doubleValue());
                            pointF.x = (1.0f / fDoubleValue2) * (((float) ((((double) fDoubleValue2) - 1.0d) / ((double) 2))) + pointF.x);
                        }
                        int iWidth = (int) ((pointF.x * cropSensorRegion.width()) + cropSensorRegion.left);
                        int iHeight = (int) ((pointF.y * cropSensorRegion.height()) + cropSensorRegion.top);
                        float fWidth = cropSensorRegion.width();
                        float f12 = j0Var.f13867c;
                        int i12 = ((int) (fWidth * f12)) / 2;
                        int iHeight2 = ((int) (f12 * cropSensorRegion.height())) / 2;
                        Rect rect = new Rect(iWidth - i12, iHeight - iHeight2, iWidth + i12, iHeight + iHeight2);
                        rect.left = p174kotlin.ranges.b.c(rect.left, cropSensorRegion.left, cropSensorRegion.right);
                        rect.right = p174kotlin.ranges.b.c(rect.right, cropSensorRegion.left, cropSensorRegion.right);
                        rect.top = p174kotlin.ranges.b.c(rect.top, cropSensorRegion.top, cropSensorRegion.bottom);
                        rect.bottom = p174kotlin.ranges.b.c(rect.bottom, cropSensorRegion.top, cropSensorRegion.bottom);
                        arrayList.add(new MeteringRectangle(rect, 1000));
                    }
                }
            }
            return arrayList;
        }
    }

    public C1338s0(@NotNull InterfaceC1334q cameraProperties, @NotNull A.r meteringRegionCorrection, @NotNull E0 state3AControl, @NotNull m1 threads, @NotNull p380y.s zoomCompat) {
        ArrayList arrayList;
        Object next;
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(meteringRegionCorrection, "meteringRegionCorrection");
        Intrinsics.checkNotNullParameter(state3AControl, "state3AControl");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(zoomCompat, "zoomCompat");
        this.f12321a = cameraProperties;
        this.f12322b = meteringRegionCorrection;
        this.f12323c = state3AControl;
        this.f12324d = threads;
        this.f12325e = zoomCompat;
        androidx.camera.camera2.pipe.g f12302c = cameraProperties.getF12302c();
        CameraCharacteristics.Key CONTROL_MAX_REGIONS_AF = CameraCharacteristics.CONTROL_MAX_REGIONS_AF;
        Intrinsics.checkNotNullExpressionValue(CONTROL_MAX_REGIONS_AF, "CONTROL_MAX_REGIONS_AF");
        this.f12328h = (Integer) f12302c.B0(CONTROL_MAX_REGIONS_AF, 0);
        androidx.camera.camera2.pipe.g f12302c2 = cameraProperties.getF12302c();
        CameraCharacteristics.Key CONTROL_MAX_REGIONS_AE = CameraCharacteristics.CONTROL_MAX_REGIONS_AE;
        Intrinsics.checkNotNullExpressionValue(CONTROL_MAX_REGIONS_AE, "CONTROL_MAX_REGIONS_AE");
        this.f12329i = (Integer) f12302c2.B0(CONTROL_MAX_REGIONS_AE, 0);
        androidx.camera.camera2.pipe.g f12302c3 = cameraProperties.getF12302c();
        CameraCharacteristics.Key CONTROL_MAX_REGIONS_AWB = CameraCharacteristics.CONTROL_MAX_REGIONS_AWB;
        Intrinsics.checkNotNullExpressionValue(CONTROL_MAX_REGIONS_AWB, "CONTROL_MAX_REGIONS_AWB");
        this.f12330j = (Integer) f12302c3.B0(CONTROL_MAX_REGIONS_AWB, 0);
        androidx.camera.camera2.pipe.g.a aVar = androidx.camera.camera2.pipe.g.f13131T2;
        androidx.camera.camera2.pipe.g f12302c4 = cameraProperties.getF12302c();
        aVar.getClass();
        this.f12331k = androidx.camera.camera2.pipe.g.a.a(f12302c4);
        androidx.camera.camera2.pipe.g f12302c5 = cameraProperties.getF12302c();
        CameraCharacteristics.Key CONTROL_AE_AVAILABLE_MODES = CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AE_AVAILABLE_MODES, "CONTROL_AE_AVAILABLE_MODES");
        int[] iArr = (int[]) f12302c5.l0(CONTROL_AE_AVAILABLE_MODES);
        ArrayList arrayList2 = null;
        if (iArr != null) {
            arrayList = new ArrayList(iArr.length);
            for (int i10 : iArr) {
                C0560a.f1387b.getClass();
                arrayList.add(C0560a.C0017a.a(i10));
            }
        } else {
            arrayList = null;
        }
        this.f12332l = arrayList;
        androidx.camera.camera2.pipe.g f12302c6 = this.f12321a.getF12302c();
        CameraCharacteristics.Key CONTROL_AF_AVAILABLE_MODES = CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AF_AVAILABLE_MODES, "CONTROL_AF_AVAILABLE_MODES");
        int[] iArr2 = (int[]) f12302c6.l0(CONTROL_AF_AVAILABLE_MODES);
        if (iArr2 != null) {
            ArrayList arrayList3 = new ArrayList(iArr2.length);
            for (int i11 : iArr2) {
                C0561b.f1391b.getClass();
                Iterator<T> it = C0561b.f1393d.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((C0561b) next).f1394a != i11);
                arrayList3.add((C0561b) next);
            }
            arrayList2 = arrayList3;
        }
        this.f12333m = arrayList2;
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void a(@Nullable UseCaseCameraRequestControl useCaseCameraRequestControl) {
        this.f12326f = useCaseCameraRequestControl;
    }

    @Override // androidx.camera.camera2.impl.e1.a
    public final void b(@NotNull LinkedHashSet runningUseCases) {
        Size sizeC;
        Intrinsics.checkNotNullParameter(runningUseCases, "runningUseCases");
        this.f12327g = null;
        Iterator it = runningUseCases.iterator();
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            if ((useCase instanceof androidx.camera.core.l0) && (sizeC = ((androidx.camera.core.l0) useCase).c()) != null) {
                this.f12327g = new Rational(sizeC.getWidth(), sizeC.getHeight());
            }
        }
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void c() {
        this.f12327g = null;
        C3304t c3304tB = C3279g.b();
        UseCaseCameraRequestControl useCaseCameraRequestControl = this.f12326f;
        if (useCaseCameraRequestControl == null) {
            p183l7.i.k("Camera is not active.", c3304tB);
            return;
        }
        p316te.L0 l9 = this.f12336p;
        if (l9 != null) {
            l9.b(null);
        }
        p316te.L0 l10 = this.f12337q;
        if (l10 != null) {
            l10.b(null);
        }
        C3304t c3304t = this.f12335o;
        if (c3304t != null) {
            p183l7.i.k("Cancelled by another cancelFocusAndMetering()", c3304t);
        }
        this.f12335o = c3304tB;
        C3304t c3304t2 = this.f12334n;
        if (c3304t2 != null) {
            p183l7.i.k("Cancelled by cancelFocusAndMetering()", c3304t2);
        }
        E0 e10 = this.f12323c;
        synchronized (e10.f11742d) {
            e10.f11750l = null;
            Unit unit = Unit.f31176a;
        }
        e10.g();
        p364x.t.c(useCaseCameraRequestControl.k(), c3304tB);
    }

    public final Rational d() {
        Rational rational = this.f12327g;
        if (rational != null) {
            return rational;
        }
        p380y.s sVar = this.f12325e;
        return new Rational(sVar.d().width(), sVar.d().height());
    }
}
