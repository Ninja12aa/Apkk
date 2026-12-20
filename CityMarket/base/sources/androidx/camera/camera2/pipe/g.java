package androidx.camera.camera2.pipe;

import E.C0575p;
import E.InterfaceC0574o;
import E.InterfaceC0576q;
import E.U;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import androidx.camera.camera2.pipe.compat.A;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;

/* JADX INFO: compiled from: CameraMetadata.kt */
/* JADX INFO: loaded from: classes.dex */
public interface g extends q, U {

    /* JADX INFO: renamed from: T2, reason: collision with root package name */
    @NotNull
    public static final a f13131T2 = a.f13132a;

    /* JADX INFO: compiled from: CameraMetadata.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/g$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f13132a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final int[] f13133b;

        static {
            q.a.C0176a c0176a = q.a.f13359c;
            K k10 = J.f31221a;
            p174kotlin.reflect.c cVarB = k10.b(E.r.class);
            c0176a.getClass();
            q.a.C0176a.a("androidx.camera.camera2.pipe.scalar.streamConfigurationMap", cVarB);
            q.a.C0176a.a("androidx.camera.camera2.pipe.scalar.multiResolutionStreamConfigurationMap", k10.b(InterfaceC0576q.class));
            q.a.C0176a.a("androidx.camera.camera2.pipe.request.availableColorSpaceProfilesMap", k10.b(c.class));
            f13133b = new int[0];
        }

        private a() {
        }

        public static boolean a(@NotNull g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "<this>");
            CameraCharacteristics.Key LENS_INFO_MINIMUM_FOCUS_DISTANCE = CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE;
            Intrinsics.checkNotNullExpressionValue(LENS_INFO_MINIMUM_FOCUS_DISTANCE, "LENS_INFO_MINIMUM_FOCUS_DISTANCE");
            Float f10 = (Float) gVar.l0(LENS_INFO_MINIMUM_FOCUS_DISTANCE);
            if (f10 != null) {
                return f10.floatValue() > 0.0f;
            }
            CameraCharacteristics.Key CONTROL_AF_AVAILABLE_MODES = CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES;
            Intrinsics.checkNotNullExpressionValue(CONTROL_AF_AVAILABLE_MODES, "CONTROL_AF_AVAILABLE_MODES");
            int[] iArr = (int[]) gVar.l0(CONTROL_AF_AVAILABLE_MODES);
            if (iArr == null) {
                return false;
            }
            return C2978n.o(iArr, 1) || C2978n.o(iArr, 2) || C2978n.o(iArr, 4) || C2978n.o(iArr, 3);
        }

        public static boolean b(@NotNull g cameraMetadata) {
            Intrinsics.checkNotNullParameter(cameraMetadata, "<this>");
            if (Build.VERSION.SDK_INT < 33) {
                return false;
            }
            A.f12482a.getClass();
            Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
            g.f13131T2.getClass();
            Intrinsics.checkNotNullParameter(cameraMetadata, "<this>");
            CameraCharacteristics.Key CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES = CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES;
            Intrinsics.checkNotNullExpressionValue(CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES, "CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES");
            int[] iArr = (int[]) cameraMetadata.l0(CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
            if (iArr == null) {
                iArr = f13133b;
            }
            return C2978n.o(iArr, 2);
        }

        public static boolean c(@NotNull g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "<this>");
            CameraCharacteristics.Key INFO_SUPPORTED_HARDWARE_LEVEL = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
            Intrinsics.checkNotNullExpressionValue(INFO_SUPPORTED_HARDWARE_LEVEL, "INFO_SUPPORTED_HARDWARE_LEVEL");
            Integer num = (Integer) gVar.l0(INFO_SUPPORTED_HARDWARE_LEVEL);
            return num != null && num.intValue() == 2;
        }
    }

    <T> T B0(@NotNull CameraCharacteristics.Key<T> key, T t10);

    @NotNull
    Set<CaptureRequest.Key<?>> G0();

    @NotNull
    String c();

    @NotNull
    InterfaceC0574o i0(int i10);

    @NotNull
    g j(@NotNull String str);

    @Nullable
    <T> T l0(@NotNull CameraCharacteristics.Key<T> key);

    @NotNull
    Set<Integer> o0();

    @NotNull
    Set<C0575p> r();
}
