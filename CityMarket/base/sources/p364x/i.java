package p364x;

import A.C0520e;
import A.C0521f;
import A.C0528m;
import B.d;
import C.h;
import D.b;
import E.U;
import Ie.V;
import O.InterfaceC0969u;
import O.M;
import O.i0;
import S.j;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.C1313f0;
import androidx.camera.camera2.impl.C1322k;
import androidx.camera.camera2.impl.C1338s0;
import androidx.camera.camera2.impl.InterfaceC1334q;
import androidx.camera.camera2.pipe.g;
import androidx.camera.core.C0;
import androidx.camera.core.CameraState;
import androidx.camera.core.F;
import androidx.camera.core.InterfaceC1433u;
import androidx.camera.core.h0;
import androidx.lifecycle.AbstractC1499w;
import androidx.lifecycle.z;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.collections.H;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;
import p174kotlin.reflect.c;
import p380y.p;

/* JADX INFO: compiled from: CameraInfoAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001bBa\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lx/i;", "LO/u;", "LE/U;", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "LB/d;", "cameraConfig", "Lx/l;", "cameraStateAdapter", "Lx/c;", "cameraControlStateAdapter", "Landroidx/camera/camera2/impl/k;", "cameraCallbackMap", "Landroidx/camera/camera2/impl/s0;", "focusMeteringControl", "Landroidx/camera/camera2/compat/quirk/a;", "cameraQuirks", "LO/M;", "encoderProfilesProvider", "Ly/p;", "streamConfigurationMapCompat", "LC/h;", "intrinsicZoomCalculator", "LS/j;", "streamSpecsCalculator", "<init>", "(Landroidx/camera/camera2/impl/q;LB/d;Lx/l;Lx/c;Landroidx/camera/camera2/impl/k;Landroidx/camera/camera2/impl/s0;Landroidx/camera/camera2/compat/quirk/a;LO/M;Ly/p;LC/h;LS/j;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i implements InterfaceC0969u, U {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final a f37214k = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC1334q f37215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final d f37216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final l f37217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C3348c f37218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.compat.quirk.a f37219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final M f37220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final p f37221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final h f37222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final j f37223i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f37224j;

    /* JADX INFO: compiled from: CameraInfoAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lx/i$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public static Object a(@NotNull InterfaceC1433u interfaceC1433u, @NotNull c type) {
            Intrinsics.checkNotNullParameter(interfaceC1433u, "<this>");
            Intrinsics.checkNotNullParameter(type, "type");
            if (interfaceC1433u instanceof U) {
                return ((U) interfaceC1433u).l(type);
            }
            if (interfaceC1433u instanceof InterfaceC0969u) {
                InterfaceC0969u interfaceC0969u = (InterfaceC0969u) interfaceC1433u;
                if (interfaceC0969u.m() != interfaceC1433u) {
                    InterfaceC0969u interfaceC0969uM = interfaceC0969u.m();
                    Intrinsics.checkNotNullExpressionValue(interfaceC0969uM, "getImplementation(...)");
                    return a(interfaceC0969uM, type);
                }
            }
            return null;
        }
    }

    public i(@NotNull InterfaceC1334q cameraProperties, @NotNull d cameraConfig, @NotNull l cameraStateAdapter, @NotNull C3348c cameraControlStateAdapter, @NotNull C1322k cameraCallbackMap, @NotNull C1338s0 focusMeteringControl, @NotNull androidx.camera.camera2.compat.quirk.a cameraQuirks, @NotNull M encoderProfilesProvider, @NotNull p streamConfigurationMapCompat, @NotNull h intrinsicZoomCalculator, @NotNull j streamSpecsCalculator) {
        String str;
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(cameraConfig, "cameraConfig");
        Intrinsics.checkNotNullParameter(cameraStateAdapter, "cameraStateAdapter");
        Intrinsics.checkNotNullParameter(cameraControlStateAdapter, "cameraControlStateAdapter");
        Intrinsics.checkNotNullParameter(cameraCallbackMap, "cameraCallbackMap");
        Intrinsics.checkNotNullParameter(focusMeteringControl, "focusMeteringControl");
        Intrinsics.checkNotNullParameter(cameraQuirks, "cameraQuirks");
        Intrinsics.checkNotNullParameter(encoderProfilesProvider, "encoderProfilesProvider");
        Intrinsics.checkNotNullParameter(streamConfigurationMapCompat, "streamConfigurationMapCompat");
        Intrinsics.checkNotNullParameter(intrinsicZoomCalculator, "intrinsicZoomCalculator");
        Intrinsics.checkNotNullParameter(streamSpecsCalculator, "streamSpecsCalculator");
        this.f37215a = cameraProperties;
        this.f37216b = cameraConfig;
        this.f37217c = cameraStateAdapter;
        this.f37218d = cameraControlStateAdapter;
        this.f37219e = cameraQuirks;
        this.f37220f = encoderProfilesProvider;
        this.f37221g = streamConfigurationMapCompat;
        this.f37222h = intrinsicZoomCalculator;
        this.f37223i = streamSpecsCalculator;
        C1313f0.f12171a.getClass();
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        g f12302c = cameraProperties.getF12302c();
        CameraCharacteristics.Key INFO_SUPPORTED_HARDWARE_LEVEL = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        Intrinsics.checkNotNullExpressionValue(INFO_SUPPORTED_HARDWARE_LEVEL, "INFO_SUPPORTED_HARDWARE_LEVEL");
        Integer num = (Integer) f12302c.B0(INFO_SUPPORTED_HARDWARE_LEVEL, -1);
        if (num != null && num.intValue() == 2) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (num != null && num.intValue() == 4) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        } else if (num != null && num.intValue() == 0) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (num != null && num.intValue() == 1) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (num != null && num.intValue() == 3) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        } else {
            str = "Unknown value: " + num;
        }
        String str2 = C1306c.f12063a;
        if (h0.e(4, "CXCP")) {
            Log.i(C1306c.f12063a, "Device Level: " + str);
        }
        m.b(new C0520e(this, 18));
        m.b(new C0521f(this, 13));
        this.f37224j = m.b(new V(this, 14));
    }

    @Override // androidx.camera.core.InterfaceC1433u
    public final boolean A() {
        return C0528m.a(this.f37215a);
    }

    @Override // O.InterfaceC0969u
    @NotNull
    public final i0 B() {
        return this.f37219e.a();
    }

    @Override // O.InterfaceC0969u
    @NotNull
    public final List<Size> C(int i10) {
        List<Size> listH;
        Size[] sizeArrB = this.f37221g.b(i10);
        return (sizeArrB == null || (listH = C2978n.H(sizeArrB)) == null) ? EmptyList.f31207a : listH;
    }

    @Override // androidx.camera.core.InterfaceC1433u
    @NotNull
    public final AbstractC1499w<C0> G() {
        return (z) this.f37218d.f37182a.f12296e.getValue();
    }

    @Override // O.InterfaceC0969u
    @NotNull
    public final Set<Integer> I() {
        Set<Integer> destination;
        g f12302c = this.f37215a.getF12302c();
        CameraCharacteristics.Key REQUEST_AVAILABLE_CAPABILITIES = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        Intrinsics.checkNotNullExpressionValue(REQUEST_AVAILABLE_CAPABILITIES, "REQUEST_AVAILABLE_CAPABILITIES");
        int[] iArr = (int[]) f12302c.l0(REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            Intrinsics.checkNotNullParameter(iArr, "<this>");
            int length = iArr.length;
            if (length != 0) {
                if (length != 1) {
                    destination = new LinkedHashSet<>(H.c(iArr.length));
                    Intrinsics.checkNotNullParameter(iArr, "<this>");
                    Intrinsics.checkNotNullParameter(destination, "destination");
                    for (int i10 : iArr) {
                        destination.add(Integer.valueOf(i10));
                    }
                } else {
                    destination = p174kotlin.collections.M.b(Integer.valueOf(iArr[0]));
                }
            } else {
                destination = EmptySet.f31178a;
            }
            if (destination != null) {
                return destination;
            }
        }
        return EmptySet.f31178a;
    }

    @Override // O.InterfaceC0969u
    @NotNull
    public final Set<Integer> J() {
        Set<Integer> setI;
        Integer[] numArrD = this.f37221g.f37628d.d();
        return (numArrD == null || (setI = C2978n.I(numArrD)) == null) ? EmptySet.f31178a : setI;
    }

    @Override // O.InterfaceC0969u
    public final boolean N() {
        g.a aVar = g.f13131T2;
        g f12302c = this.f37215a.getF12302c();
        aVar.getClass();
        return g.a.b(f12302c);
    }

    @Override // O.InterfaceC0969u
    @NotNull
    public final Set<F> a() {
        y.h.a aVar = p380y.h.f37605b;
        g f12302c = this.f37215a.getF12302c();
        aVar.getClass();
        return y.h.a.a(f12302c).f37606a.a();
    }

    @Override // androidx.camera.core.InterfaceC1433u
    public final int d() {
        return v(0);
    }

    @Override // O.InterfaceC0969u
    public final boolean e() {
        g f12302c = this.f37215a.getF12302c();
        CameraCharacteristics.Key CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES = CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES, "CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES");
        int[] iArr = (int[]) f12302c.l0(CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
        return iArr != null && C2978n.o(iArr, 1);
    }

    @Override // O.InterfaceC0969u
    @NotNull
    public final String g() {
        return this.f37216b.f213a;
    }

    @Override // androidx.camera.core.InterfaceC1433u
    @NotNull
    public final AbstractC1499w<Integer> h() {
        return this.f37218d.f37183b.f11873e;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, androidx.camera.camera2.impl.q, java.lang.Object] */
    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        K k10 = J.f31221a;
        if (Intrinsics.a(type, k10.b(b.class))) {
            T t10 = (T) ((b) this.f37224j.getValue());
            Intrinsics.d(t10, "null cannot be cast to non-null type T of androidx.camera.camera2.adapter.CameraInfoAdapter.unwrapAs");
            return t10;
        }
        boolean zA = Intrinsics.a(type, k10.b(InterfaceC1334q.class));
        ?? r10 = (T) this.f37215a;
        if (zA) {
            Intrinsics.d(r10, "null cannot be cast to non-null type T of androidx.camera.camera2.adapter.CameraInfoAdapter.unwrapAs");
            return r10;
        }
        if (!Intrinsics.a(type, k10.b(g.class))) {
            return (T) r10.getF12302c().l(type);
        }
        T t11 = (T) r10.getF12302c();
        Intrinsics.d(t11, "null cannot be cast to non-null type T of androidx.camera.camera2.adapter.CameraInfoAdapter.unwrapAs");
        return t11;
    }

    @Override // O.InterfaceC0969u
    @NotNull
    public final Rect p() {
        g f12302c = this.f37215a.getF12302c();
        CameraCharacteristics.Key SENSOR_INFO_ACTIVE_ARRAY_SIZE = CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE;
        Intrinsics.checkNotNullExpressionValue(SENSOR_INFO_ACTIVE_ARRAY_SIZE, "SENSOR_INFO_ACTIVE_ARRAY_SIZE");
        Rect rect = (Rect) f12302c.l0(SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if ("robolectric".equals(Build.FINGERPRINT) && rect == null) {
            return new Rect(0, 0, 4000, 3000);
        }
        Intrinsics.c(rect);
        return rect;
    }

    @Override // androidx.camera.core.InterfaceC1433u
    @NotNull
    public final AbstractC1499w<CameraState> q() {
        return this.f37217c.f37243c;
    }

    @Override // androidx.camera.core.InterfaceC1433u
    public final int s() {
        g f12302c = this.f37215a.getF12302c();
        CameraCharacteristics.Key LENS_FACING = CameraCharacteristics.LENS_FACING;
        Intrinsics.checkNotNullExpressionValue(LENS_FACING, "LENS_FACING");
        Object objL0 = f12302c.l0(LENS_FACING);
        Intrinsics.c(objL0);
        int iIntValue = ((Number) objL0).intValue();
        if (iIntValue == 0) {
            return 0;
        }
        if (iIntValue == 1) {
            return 1;
        }
        if (iIntValue == 2) {
            return 2;
        }
        String str = C1306c.f12063a;
        if (h0.e(5, "CXCP")) {
            Log.w(C1306c.f12063a, "Unrecognized lens facing: " + iIntValue + '!');
        }
        return -1;
    }

    @Override // O.InterfaceC0969u
    @NotNull
    public final List<Size> t(int i10) {
        List<Size> listH;
        Size[] sizeArrA = this.f37221g.a(i10);
        return (sizeArrA == null || (listH = C2978n.H(sizeArrA)) == null) ? EmptyList.f31207a : listH;
    }

    @NotNull
    public final String toString() {
        return "CameraInfoAdapter<" + this.f37216b + ".cameraId>";
    }

    @Override // androidx.camera.core.InterfaceC1433u
    public final int v(int i10) {
        g f12302c = this.f37215a.getF12302c();
        CameraCharacteristics.Key SENSOR_ORIENTATION = CameraCharacteristics.SENSOR_ORIENTATION;
        Intrinsics.checkNotNullExpressionValue(SENSOR_ORIENTATION, "SENSOR_ORIENTATION");
        Object objL0 = f12302c.l0(SENSOR_ORIENTATION);
        Intrinsics.c(objL0);
        return Q.c.a(Q.c.b(i10), ((Number) objL0).intValue(), 1 == s());
    }

    @Override // O.InterfaceC0969u
    public final Object z() {
        Object objL = this.f37215a.getF12302c().l(J.f31221a.b(CameraCharacteristics.class));
        Intrinsics.c(objL);
        return (CameraCharacteristics) objL;
    }
}
