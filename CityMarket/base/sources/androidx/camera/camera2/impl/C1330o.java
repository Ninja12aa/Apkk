package androidx.camera.camera2.impl;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.C2976k;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraMetadataIntegration.kt */
/* JADX INFO: loaded from: classes.dex */
public final class C1330o {
    @NotNull
    public static final C2976k a(@NotNull androidx.camera.camera2.pipe.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        CameraCharacteristics.Key CONTROL_AE_AVAILABLE_MODES = CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AE_AVAILABLE_MODES, "CONTROL_AE_AVAILABLE_MODES");
        Object objB0 = gVar.B0(CONTROL_AE_AVAILABLE_MODES, new int[]{0});
        Intrinsics.checkNotNullExpressionValue(objB0, "getOrDefault(...)");
        int[] iArr = (int[]) objB0;
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return new C2976k(iArr);
    }

    @NotNull
    public static final C2976k b(@NotNull androidx.camera.camera2.pipe.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        CameraCharacteristics.Key CONTROL_AF_AVAILABLE_MODES = CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AF_AVAILABLE_MODES, "CONTROL_AF_AVAILABLE_MODES");
        Object objB0 = gVar.B0(CONTROL_AF_AVAILABLE_MODES, new int[]{0});
        Intrinsics.checkNotNullExpressionValue(objB0, "getOrDefault(...)");
        int[] iArr = (int[]) objB0;
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return new C2976k(iArr);
    }

    @NotNull
    public static final C2976k c(@NotNull androidx.camera.camera2.pipe.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        CameraCharacteristics.Key CONTROL_AWB_AVAILABLE_MODES = CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AWB_AVAILABLE_MODES, "CONTROL_AWB_AVAILABLE_MODES");
        Object objB0 = gVar.B0(CONTROL_AWB_AVAILABLE_MODES, new int[]{0});
        Intrinsics.checkNotNullExpressionValue(objB0, "getOrDefault(...)");
        int[] iArr = (int[]) objB0;
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return new C2976k(iArr);
    }

    public static final int d(@NotNull androidx.camera.camera2.pipe.g gVar, int i10) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        if (a(gVar).contains(Integer.valueOf(i10))) {
            return i10;
        }
        return a(gVar).contains(1) ? 1 : 0;
    }

    public static final boolean e(@NotNull androidx.camera.camera2.pipe.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        return Build.VERSION.SDK_INT >= 28 && d(gVar, 5) == 5;
    }
}
