package O;

import android.hardware.camera2.CaptureResult;
import android.util.Log;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.core.impl.CameraCaptureMetaData$AeMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConvergenceUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set<CameraCaptureMetaData$AfState> f5286a = Collections.unmodifiableSet(EnumSet.of(CameraCaptureMetaData$AfState.PASSIVE_FOCUSED, CameraCaptureMetaData$AfState.PASSIVE_NOT_FOCUSED, CameraCaptureMetaData$AfState.LOCKED_FOCUSED, CameraCaptureMetaData$AfState.LOCKED_NOT_FOCUSED));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<CameraCaptureMetaData$AwbState> f5287b = Collections.unmodifiableSet(EnumSet.of(CameraCaptureMetaData$AwbState.CONVERGED, CameraCaptureMetaData$AwbState.UNKNOWN));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set<CameraCaptureMetaData$AeState> f5288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set<CameraCaptureMetaData$AeState> f5289d;

    static {
        CameraCaptureMetaData$AeState cameraCaptureMetaData$AeState = CameraCaptureMetaData$AeState.CONVERGED;
        CameraCaptureMetaData$AeState cameraCaptureMetaData$AeState2 = CameraCaptureMetaData$AeState.FLASH_REQUIRED;
        CameraCaptureMetaData$AeState cameraCaptureMetaData$AeState3 = CameraCaptureMetaData$AeState.UNKNOWN;
        Set<CameraCaptureMetaData$AeState> setUnmodifiableSet = Collections.unmodifiableSet(EnumSet.of(cameraCaptureMetaData$AeState, cameraCaptureMetaData$AeState2, cameraCaptureMetaData$AeState3));
        f5288c = setUnmodifiableSet;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setUnmodifiableSet);
        enumSetCopyOf.remove(cameraCaptureMetaData$AeState2);
        enumSetCopyOf.remove(cameraCaptureMetaData$AeState3);
        f5289d = Collections.unmodifiableSet(enumSetCopyOf);
    }

    private J() {
    }

    public static boolean a(p364x.q qVar, boolean z10) {
        CameraCaptureMetaData$AfMode cameraCaptureMetaData$AfMode;
        CameraCaptureMetaData$AeMode cameraCaptureMetaData$AeMode;
        CameraCaptureMetaData$AwbMode cameraCaptureMetaData$AwbMode;
        E.y metadata = qVar.f37274b.getMetadata();
        CaptureResult.Key CONTROL_AF_MODE = CaptureResult.CONTROL_AF_MODE;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AF_MODE, "CONTROL_AF_MODE");
        Integer num = (Integer) metadata.f0(CONTROL_AF_MODE);
        if ((num != null && num.intValue() == 0) || (num != null && num.intValue() == 5)) {
            cameraCaptureMetaData$AfMode = CameraCaptureMetaData$AfMode.OFF;
        } else if ((num != null && num.intValue() == 1) || (num != null && num.intValue() == 2)) {
            cameraCaptureMetaData$AfMode = CameraCaptureMetaData$AfMode.ON_MANUAL_AUTO;
        } else if ((num != null && num.intValue() == 4) || (num != null && num.intValue() == 3)) {
            cameraCaptureMetaData$AfMode = CameraCaptureMetaData$AfMode.ON_CONTINUOUS_AUTO;
        } else if (num == null) {
            cameraCaptureMetaData$AfMode = CameraCaptureMetaData$AfMode.UNKNOWN;
        } else {
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "Unknown AF mode (" + num.intValue() + ") for " + ((Object) E.A.b(metadata.M0())) + '!');
            }
            cameraCaptureMetaData$AfMode = CameraCaptureMetaData$AfMode.UNKNOWN;
        }
        boolean z11 = cameraCaptureMetaData$AfMode == CameraCaptureMetaData$AfMode.OFF || f5286a.contains(qVar.p());
        E.y metadata2 = qVar.f37274b.getMetadata();
        CaptureResult.Key CONTROL_AE_MODE = CaptureResult.CONTROL_AE_MODE;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AE_MODE, "CONTROL_AE_MODE");
        Integer num2 = (Integer) metadata2.f0(CONTROL_AE_MODE);
        if (num2 != null && num2.intValue() == 0) {
            cameraCaptureMetaData$AeMode = CameraCaptureMetaData$AeMode.OFF;
        } else if (num2 != null && num2.intValue() == 1) {
            cameraCaptureMetaData$AeMode = CameraCaptureMetaData$AeMode.ON;
        } else if (num2 != null && num2.intValue() == 2) {
            cameraCaptureMetaData$AeMode = CameraCaptureMetaData$AeMode.ON_AUTO_FLASH;
        } else if (num2 != null && num2.intValue() == 3) {
            cameraCaptureMetaData$AeMode = CameraCaptureMetaData$AeMode.ON_ALWAYS_FLASH;
        } else if (num2 != null && num2.intValue() == 4) {
            cameraCaptureMetaData$AeMode = CameraCaptureMetaData$AeMode.ON_AUTO_FLASH_REDEYE;
        } else if (num2 == null) {
            cameraCaptureMetaData$AeMode = CameraCaptureMetaData$AeMode.UNKNOWN;
        } else {
            String str2 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "Unknown AE mode (" + num2.intValue() + ") for " + ((Object) E.A.b(metadata2.M0())) + '!');
            }
            cameraCaptureMetaData$AeMode = CameraCaptureMetaData$AeMode.UNKNOWN;
        }
        boolean z12 = cameraCaptureMetaData$AeMode == CameraCaptureMetaData$AeMode.OFF;
        boolean z13 = !z10 ? !(z12 || f5288c.contains(qVar.h())) : !(z12 || f5289d.contains(qVar.h()));
        E.y metadata3 = qVar.f37274b.getMetadata();
        CaptureResult.Key CONTROL_AWB_MODE = CaptureResult.CONTROL_AWB_MODE;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AWB_MODE, "CONTROL_AWB_MODE");
        Integer num3 = (Integer) metadata3.f0(CONTROL_AWB_MODE);
        if (num3 != null && num3.intValue() == 0) {
            cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.OFF;
        } else if (num3 != null && num3.intValue() == 1) {
            cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.AUTO;
        } else if (num3 != null && num3.intValue() == 2) {
            cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.INCANDESCENT;
        } else if (num3 != null && num3.intValue() == 3) {
            cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.FLUORESCENT;
        } else if (num3 != null && num3.intValue() == 4) {
            cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.WARM_FLUORESCENT;
        } else if (num3 != null && num3.intValue() == 5) {
            cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.DAYLIGHT;
        } else if (num3 != null && num3.intValue() == 6) {
            cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.CLOUDY_DAYLIGHT;
        } else if (num3 != null && num3.intValue() == 7) {
            cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.TWILIGHT;
        } else if (num3 != null && num3.intValue() == 8) {
            cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.SHADE;
        } else if (num3 == null) {
            cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.UNKNOWN;
        } else {
            String str3 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "Unknown AWB mode (" + num3.intValue() + ") for " + ((Object) E.A.b(metadata3.M0())) + '!');
            }
            cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.UNKNOWN;
        }
        boolean z14 = cameraCaptureMetaData$AwbMode == CameraCaptureMetaData$AwbMode.OFF || f5287b.contains(qVar.g());
        androidx.camera.core.h0.a("ConvergenceUtils", "checkCaptureResult, AE=" + qVar.h() + " AF =" + qVar.p() + " AWB=" + qVar.g());
        return z11 && z13 && z14;
    }
}
