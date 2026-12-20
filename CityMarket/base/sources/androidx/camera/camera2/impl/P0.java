package androidx.camera.camera2.impl;

import A.C0528m;
import E.C0560a;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.util.Log;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;

/* JADX INFO: compiled from: TorchControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/camera/camera2/impl/P0;", "Landroidx/camera/camera2/impl/R0;", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "Landroidx/camera/camera2/impl/E0;", "state3AControl", "Landroidx/camera/camera2/impl/m1;", "threads", "<init>", "(Landroidx/camera/camera2/impl/q;Landroidx/camera/camera2/impl/E0;Landroidx/camera/camera2/impl/m1;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class P0 implements R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final E0 f11869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public UseCaseCameraRequestControl f11870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f11871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public a f11872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final androidx.lifecycle.z<Integer> f11873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f11875g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final androidx.lifecycle.z<Integer> f11876h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public C3304t f11877i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public C3304t f11878j;

    /* JADX INFO: compiled from: TorchControl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0081@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/impl/P0$a;", "", "a", "value", "", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final C0160a f11879b = new C0160a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f11880c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f11881d = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11882a;

        /* JADX INFO: renamed from: androidx.camera.camera2.impl.P0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TorchControl.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/impl/P0$a$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0160a {
            private C0160a() {
            }

            public /* synthetic */ C0160a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private /* synthetic */ a(int i10) {
            this.f11882a = i10;
        }

        public static final /* synthetic */ a a(int i10) {
            return new a(i10);
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return this.f11882a == ((a) obj).f11882a;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f11882a);
        }

        public final String toString() {
            return androidx.camera.camera2.pipe.internal.j.o(new StringBuilder("TorchMode(value="), this.f11882a, ')');
        }
    }

    public P0(@NotNull InterfaceC1334q cameraProperties, @NotNull E0 state3AControl, @NotNull m1 threads) {
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(state3AControl, "state3AControl");
        Intrinsics.checkNotNullParameter(threads, "threads");
        this.f11869a = state3AControl;
        this.f11871c = C0528m.a(cameraProperties);
        boolean z10 = false;
        this.f11873e = new androidx.lifecycle.z<>(0);
        androidx.camera.camera2.pipe.g.a aVar = androidx.camera.camera2.pipe.g.f13131T2;
        androidx.camera.camera2.pipe.g cameraMetadata = cameraProperties.getF12302c();
        aVar.getClass();
        Intrinsics.checkNotNullParameter(cameraMetadata, "<this>");
        int i10 = Build.VERSION.SDK_INT;
        int iIntValue = 1;
        if (i10 >= 35) {
            int i11 = androidx.camera.camera2.pipe.compat.E.f12543a;
            Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
            CameraCharacteristics.Key FLASH_TORCH_STRENGTH_MAX_LEVEL = CameraCharacteristics.FLASH_TORCH_STRENGTH_MAX_LEVEL;
            Intrinsics.checkNotNullExpressionValue(FLASH_TORCH_STRENGTH_MAX_LEVEL, "FLASH_TORCH_STRENGTH_MAX_LEVEL");
            Integer num = (Integer) cameraMetadata.l0(FLASH_TORCH_STRENGTH_MAX_LEVEL);
            if (num != null && num.intValue() > 1) {
                z10 = true;
            }
        }
        this.f11874f = z10;
        androidx.camera.camera2.pipe.g cameraMetadata2 = cameraProperties.getF12302c();
        Intrinsics.checkNotNullParameter(cameraMetadata2, "<this>");
        if (i10 >= 35) {
            int i12 = androidx.camera.camera2.pipe.compat.E.f12543a;
            Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
            CameraCharacteristics.Key FLASH_TORCH_STRENGTH_DEFAULT_LEVEL = CameraCharacteristics.FLASH_TORCH_STRENGTH_DEFAULT_LEVEL;
            Intrinsics.checkNotNullExpressionValue(FLASH_TORCH_STRENGTH_DEFAULT_LEVEL, "FLASH_TORCH_STRENGTH_DEFAULT_LEVEL");
            Integer num2 = (Integer) cameraMetadata2.l0(FLASH_TORCH_STRENGTH_DEFAULT_LEVEL);
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
        }
        this.f11875g = iIntValue;
        androidx.camera.camera2.pipe.g cameraMetadata3 = cameraProperties.getF12302c();
        Intrinsics.checkNotNullParameter(cameraMetadata3, "<this>");
        if (i10 >= 35) {
            int i13 = androidx.camera.camera2.pipe.compat.E.f12543a;
            Intrinsics.checkNotNullParameter(cameraMetadata3, "cameraMetadata");
            CameraCharacteristics.Key FLASH_TORCH_STRENGTH_MAX_LEVEL2 = CameraCharacteristics.FLASH_TORCH_STRENGTH_MAX_LEVEL;
            Intrinsics.checkNotNullExpressionValue(FLASH_TORCH_STRENGTH_MAX_LEVEL2, "FLASH_TORCH_STRENGTH_MAX_LEVEL");
        }
        this.f11876h = new androidx.lifecycle.z<>(Integer.valueOf(iIntValue));
    }

    public static C3304t b(P0 p10, boolean z10, int i10) {
        int i11;
        boolean z11 = (i10 & 2) != 0;
        p10.getClass();
        if (z10) {
            a.f11879b.getClass();
            i11 = a.f11880c;
        } else {
            a.f11879b.getClass();
            i11 = 0;
        }
        return p10.d(i11, z11, false);
    }

    public static /* synthetic */ C3304t e(P0 p10, int i10, boolean z10, int i11) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return p10.d(i10, true, z10);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    @Override // androidx.camera.camera2.impl.R0
    public final void a(@Nullable UseCaseCameraRequestControl useCaseCameraRequestControl) {
        boolean z10;
        this.f11870b = useCaseCameraRequestControl;
        if (this.f11872d != null) {
            Integer numD = this.f11873e.d();
            if (numD != null) {
                z10 = numD.intValue() == 1;
            }
            b(this, z10, 4);
        }
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void c() {
        C3304t c3304t = this.f11877i;
        if (c3304t != null) {
            p183l7.i.k("There is a new enableTorch being set", c3304t);
        }
        this.f11877i = null;
        C3304t c3304t2 = this.f11878j;
        if (c3304t2 != null) {
            p183l7.i.k("There is a new torch strength being set", c3304t2);
        }
        this.f11878j = null;
        if (this.f11872d != null) {
            a.f11879b.getClass();
            f(0);
            b(this, false, 6);
            this.f11872d = null;
        }
    }

    @NotNull
    public final C3304t d(int i10, boolean z10, boolean z11) {
        int i11;
        p316te.M<E.O> mF;
        int i12 = 1;
        String str = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            String str2 = C1306c.f12063a;
            StringBuilder sb2 = new StringBuilder("TorchControl#setTorchAsync: torch mode = ");
            a.C0160a c0160a = a.f11879b;
            sb2.append((Object) ("TorchMode(value=" + i10 + ')'));
            Log.d(str2, sb2.toString());
        }
        C3304t destination = C3279g.b();
        if (!z11 && !this.f11871c) {
            destination.S(new IllegalStateException("No flash unit"));
            return destination;
        }
        UseCaseCameraRequestControl useCaseCameraRequestControl = this.f11870b;
        if (useCaseCameraRequestControl != null) {
            f(i10);
            if (z10) {
                C3304t c3304t = this.f11877i;
                if (c3304t != null) {
                    p183l7.i.k("There is a new enableTorch being set", c3304t);
                }
                this.f11877i = null;
            } else {
                C3304t c3304t2 = this.f11877i;
                if (c3304t2 != null) {
                    p364x.t.c(destination, c3304t2);
                }
            }
            this.f11877i = destination;
            a.C0160a c0160a2 = a.f11879b;
            c0160a2.getClass();
            Integer num = i10 == 0 ? null : 1;
            E0 e10 = this.f11869a;
            synchronized (e10.f11742d) {
                e10.f11749k = num;
                Unit unit = Unit.f31176a;
            }
            e10.g();
            C0560a.C0017a c0017a = C0560a.f1387b;
            int iF = e10.f();
            c0017a.getClass();
            C0560a c0560aA = C0560a.C0017a.a(iF);
            if (c0560aA != null) {
                i11 = c0560aA.f1390a;
            } else {
                if (androidx.camera.core.h0.e(5, "CXCP")) {
                    Log.w(C1306c.f12063a, "TorchControl#setTorchAsync: Failed to convert ae mode of value " + e10.f() + " with AeMode.fromIntOrNull, fallback to AeMode.ON");
                }
                i11 = C0560a.f1388c;
            }
            c0160a2.getClass();
            if (i10 == 0) {
                mF = useCaseCameraRequestControl.f(i11);
            } else {
                c0160a2.getClass();
                if (i10 == a.f11880c) {
                    Integer numD = this.f11876h.d();
                    if (numD != null) {
                        g(numD.intValue());
                    }
                } else {
                    g(this.f11875g);
                }
                mF = useCaseCameraRequestControl.a();
            }
            G.r transform = new G.r(4);
            Intrinsics.checkNotNullParameter(mF, "<this>");
            Intrinsics.checkNotNullParameter(destination, "destination");
            Intrinsics.checkNotNullParameter(transform, "transform");
            mF.L(new p180l4.b(i12, mF, destination, transform));
        } else {
            p183l7.i.k("Camera is not active.", destination);
        }
        return destination;
    }

    public final void f(int i10) {
        this.f11872d = a.a(i10);
        a.f11879b.getClass();
        int i11 = i10 == a.f11880c ? 1 : 0;
        androidx.lifecycle.z<Integer> zVar = this.f11873e;
        if (Q.q.b()) {
            zVar.k(Integer.valueOf(i11));
        } else {
            zVar.l(Integer.valueOf(i11));
        }
    }

    public final void g(int i10) {
        p316te.M mI;
        C3304t c3304tB = C3279g.b();
        if (Build.VERSION.SDK_INT < 35 || !this.f11874f) {
            c3304tB.S(new UnsupportedOperationException("Configuring torch strength is not supported on the device."));
            return;
        }
        C3304t c3304t = this.f11878j;
        if (c3304t != null) {
            if (c3304t != null) {
                p183l7.i.k("There is a new torch strength being set", c3304t);
            }
            this.f11878j = null;
        }
        this.f11878j = c3304tB;
        c3304tB.L(new D7.b(this, 6));
        LinkedHashMap parameters = new LinkedHashMap();
        int i11 = p380y.d.f37596a;
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        parameters.put(CaptureRequest.FLASH_STRENGTH_LEVEL, Integer.valueOf(i10));
        UseCaseCameraRequestControl useCaseCameraRequestControl = this.f11870b;
        if (useCaseCameraRequestControl == null || (mI = UseCaseCameraRequestControl.i(useCaseCameraRequestControl, parameters)) == null) {
            p183l7.i.k("Camera is not active.", c3304tB);
        } else {
            p364x.t.c(mI, c3304tB);
            Unit unit = Unit.f31176a;
        }
    }
}
