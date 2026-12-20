package p364x;

import E.A;
import E.L;
import E.U;
import E.x;
import E.y;
import O.InterfaceC0963n;
import O.q0;
import Q.l;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Log;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.O0;
import androidx.camera.core.h0;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;
import androidx.camera.core.impl.utils.ExifData;
import java.nio.BufferUnderflowException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.http2.Settings;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.reflect.c;

/* JADX INFO: compiled from: CaptureResultAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lx/q;", "LO/n;", "LE/U;", "LE/L;", "requestMetadata", "LE/A;", "frameNumber", "LE/x;", "result", "<init>", "(LE/L;JLE/x;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q implements InterfaceC0963n, U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final L f37273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final x f37274b;

    private q(L requestMetadata, long j10, x result) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(result, "result");
        this.f37273a = requestMetadata;
        this.f37274b = result;
    }

    public /* synthetic */ q(L l9, long j10, x xVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(l9, j10, xVar);
    }

    @Override // O.InterfaceC0963n
    @NotNull
    public final q0 a() {
        return (q0) this.f37273a.d(O0.f11862a, q0.f5404b);
    }

    @Override // O.InterfaceC0963n
    @NotNull
    public final CameraCaptureMetaData$FlashState d() {
        y metadata = this.f37274b.getMetadata();
        CaptureResult.Key FLASH_STATE = CaptureResult.FLASH_STATE;
        Intrinsics.checkNotNullExpressionValue(FLASH_STATE, "FLASH_STATE");
        Integer num = (Integer) metadata.f0(FLASH_STATE);
        if ((num != null && num.intValue() == 0) || (num != null && num.intValue() == 1)) {
            return CameraCaptureMetaData$FlashState.NONE;
        }
        if (num != null && num.intValue() == 2) {
            return CameraCaptureMetaData$FlashState.READY;
        }
        if ((num != null && num.intValue() == 3) || (num != null && num.intValue() == 4)) {
            return CameraCaptureMetaData$FlashState.FIRED;
        }
        if (num == null) {
            return CameraCaptureMetaData$FlashState.UNKNOWN;
        }
        String str = C1306c.f12063a;
        if (h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "Unknown flash state (" + num.intValue() + ") for " + ((Object) A.b(metadata.M0())) + '!');
        }
        return CameraCaptureMetaData$FlashState.UNKNOWN;
    }

    @Override // O.InterfaceC0963n
    public final void e(@NotNull ExifData.b exifBuilder) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(exifBuilder, "exifBuilder");
        super.e(exifBuilder);
        y metadata = this.f37274b.getMetadata();
        try {
            CaptureResult.Key JPEG_ORIENTATION = CaptureResult.JPEG_ORIENTATION;
            Intrinsics.checkNotNullExpressionValue(JPEG_ORIENTATION, "JPEG_ORIENTATION");
            Integer num = (Integer) metadata.f0(JPEG_ORIENTATION);
            if (num != null) {
                exifBuilder.d(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            String str = C1306c.f12063a;
            if (h0.e(5, "CXCP")) {
                Log.w(C1306c.f12063a, "Failed to get JPEG orientation.");
            }
        }
        CaptureResult.Key SENSOR_EXPOSURE_TIME = CaptureResult.SENSOR_EXPOSURE_TIME;
        Intrinsics.checkNotNullExpressionValue(SENSOR_EXPOSURE_TIME, "SENSOR_EXPOSURE_TIME");
        Long l9 = (Long) metadata.f0(SENSOR_EXPOSURE_TIME);
        ArrayList arrayList = exifBuilder.f13800a;
        if (l9 != null) {
            exifBuilder.c("ExposureTime", String.valueOf(l9.longValue() / TimeUnit.SECONDS.toNanos(1L)), arrayList);
        }
        CaptureResult.Key LENS_APERTURE = CaptureResult.LENS_APERTURE;
        Intrinsics.checkNotNullExpressionValue(LENS_APERTURE, "LENS_APERTURE");
        Float f10 = (Float) metadata.f0(LENS_APERTURE);
        if (f10 != null) {
            exifBuilder.c("FNumber", String.valueOf(f10.floatValue()), arrayList);
        }
        CaptureResult.Key SENSOR_SENSITIVITY = CaptureResult.SENSOR_SENSITIVITY;
        Intrinsics.checkNotNullExpressionValue(SENSOR_SENSITIVITY, "SENSOR_SENSITIVITY");
        Integer num2 = (Integer) metadata.f0(SENSOR_SENSITIVITY);
        if (num2 != null) {
            int iIntValue = num2.intValue();
            exifBuilder.c("SensitivityType", String.valueOf(3), arrayList);
            exifBuilder.c("PhotographicSensitivity", String.valueOf(Math.min(Settings.DEFAULT_INITIAL_WINDOW_SIZE, iIntValue)), arrayList);
            CaptureResult.Key CONTROL_POST_RAW_SENSITIVITY_BOOST = CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST;
            Intrinsics.checkNotNullExpressionValue(CONTROL_POST_RAW_SENSITIVITY_BOOST, "CONTROL_POST_RAW_SENSITIVITY_BOOST");
            Integer num3 = (Integer) metadata.f0(CONTROL_POST_RAW_SENSITIVITY_BOOST);
            if (num3 != null) {
                int iIntValue2 = iIntValue * ((int) (num3.intValue() / 100.0f));
                exifBuilder.c("SensitivityType", String.valueOf(3), arrayList);
                exifBuilder.c("PhotographicSensitivity", String.valueOf(Math.min(Settings.DEFAULT_INITIAL_WINDOW_SIZE, iIntValue2)), arrayList);
            }
        }
        CaptureResult.Key LENS_FOCAL_LENGTH = CaptureResult.LENS_FOCAL_LENGTH;
        Intrinsics.checkNotNullExpressionValue(LENS_FOCAL_LENGTH, "LENS_FOCAL_LENGTH");
        Float f11 = (Float) metadata.f0(LENS_FOCAL_LENGTH);
        if (f11 != null) {
            exifBuilder.c("FocalLength", new l((long) (f11.floatValue() * 1000.0f), 1000L).toString(), arrayList);
        }
        CaptureResult.Key CONTROL_AWB_MODE = CaptureResult.CONTROL_AWB_MODE;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AWB_MODE, "CONTROL_AWB_MODE");
        Integer num4 = (Integer) metadata.f0(CONTROL_AWB_MODE);
        if (num4 != null) {
            int iIntValue3 = num4.intValue();
            ExifData.WhiteBalanceMode whiteBalanceMode = ExifData.WhiteBalanceMode.AUTO;
            if (iIntValue3 == 0) {
                whiteBalanceMode = ExifData.WhiteBalanceMode.MANUAL;
            }
            int iOrdinal = whiteBalanceMode.ordinal();
            if (iOrdinal != 0) {
                strValueOf = iOrdinal != 1 ? null : String.valueOf(1);
            } else {
                strValueOf = String.valueOf(0);
            }
            exifBuilder.c("WhiteBalance", strValueOf, arrayList);
        }
    }

    @Override // O.InterfaceC0963n
    @NotNull
    public final CameraCaptureMetaData$AwbState g() {
        y metadata = this.f37274b.getMetadata();
        CaptureResult.Key CONTROL_AWB_STATE = CaptureResult.CONTROL_AWB_STATE;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AWB_STATE, "CONTROL_AWB_STATE");
        Integer num = (Integer) metadata.f0(CONTROL_AWB_STATE);
        if (num != null && num.intValue() == 0) {
            return CameraCaptureMetaData$AwbState.INACTIVE;
        }
        if (num != null && num.intValue() == 1) {
            return CameraCaptureMetaData$AwbState.METERING;
        }
        if (num != null && num.intValue() == 2) {
            return CameraCaptureMetaData$AwbState.CONVERGED;
        }
        if (num != null && num.intValue() == 3) {
            return CameraCaptureMetaData$AwbState.LOCKED;
        }
        if (num == null) {
            return CameraCaptureMetaData$AwbState.UNKNOWN;
        }
        String str = C1306c.f12063a;
        if (h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "Unknown AWB state (" + num.intValue() + ") for " + ((Object) A.b(metadata.M0())) + '!');
        }
        return CameraCaptureMetaData$AwbState.UNKNOWN;
    }

    @Override // O.InterfaceC0963n
    public final long getTimestamp() {
        y metadata = this.f37274b.getMetadata();
        CaptureResult.Key SENSOR_TIMESTAMP = CaptureResult.SENSOR_TIMESTAMP;
        Intrinsics.checkNotNullExpressionValue(SENSOR_TIMESTAMP, "SENSOR_TIMESTAMP");
        Object objQ = metadata.Q(SENSOR_TIMESTAMP);
        Intrinsics.checkNotNullExpressionValue(objQ, "getOrDefault(...)");
        return ((Number) objQ).longValue();
    }

    @Override // O.InterfaceC0963n
    @NotNull
    public final CameraCaptureMetaData$AeState h() {
        y metadata = this.f37274b.getMetadata();
        CaptureResult.Key CONTROL_AE_STATE = CaptureResult.CONTROL_AE_STATE;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AE_STATE, "CONTROL_AE_STATE");
        Integer num = (Integer) metadata.f0(CONTROL_AE_STATE);
        if (num != null && num.intValue() == 0) {
            return CameraCaptureMetaData$AeState.INACTIVE;
        }
        if ((num != null && num.intValue() == 1) || (num != null && num.intValue() == 5)) {
            return CameraCaptureMetaData$AeState.SEARCHING;
        }
        if (num != null && num.intValue() == 4) {
            return CameraCaptureMetaData$AeState.FLASH_REQUIRED;
        }
        if (num != null && num.intValue() == 2) {
            return CameraCaptureMetaData$AeState.CONVERGED;
        }
        if (num != null && num.intValue() == 3) {
            return CameraCaptureMetaData$AeState.LOCKED;
        }
        if (num == null) {
            return CameraCaptureMetaData$AeState.UNKNOWN;
        }
        String str = C1306c.f12063a;
        if (h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "Unknown AE state (" + num.intValue() + ") for " + ((Object) A.b(metadata.M0())) + '!');
        }
        return CameraCaptureMetaData$AeState.UNKNOWN;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [E.U, E.x, T, java.lang.Object] */
    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        boolean zA = Intrinsics.a(type, J.f31221a.b(x.class));
        ?? r10 = (T) this.f37274b;
        if (!zA) {
            return (T) r10.l(type);
        }
        Intrinsics.d(r10, "null cannot be cast to non-null type T of androidx.camera.camera2.adapter.CaptureResultAdapter.unwrapAs");
        return r10;
    }

    @Override // O.InterfaceC0963n
    @NotNull
    public final CaptureResult m() {
        Object objL = l(J.f31221a.b(TotalCaptureResult.class));
        if (objL != null) {
            return (CaptureResult) objL;
        }
        throw new IllegalStateException(("Failed to unwrap " + this + " as TotalCaptureResult").toString());
    }

    @Override // O.InterfaceC0963n
    @NotNull
    public final CameraCaptureMetaData$AfState p() {
        y metadata = this.f37274b.getMetadata();
        CaptureResult.Key CONTROL_AF_STATE = CaptureResult.CONTROL_AF_STATE;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AF_STATE, "CONTROL_AF_STATE");
        Integer num = (Integer) metadata.f0(CONTROL_AF_STATE);
        if (num != null && num.intValue() == 0) {
            return CameraCaptureMetaData$AfState.INACTIVE;
        }
        if ((num != null && num.intValue() == 3) || (num != null && num.intValue() == 1)) {
            return CameraCaptureMetaData$AfState.SCANNING;
        }
        if (num != null && num.intValue() == 4) {
            return CameraCaptureMetaData$AfState.LOCKED_FOCUSED;
        }
        if (num != null && num.intValue() == 5) {
            return CameraCaptureMetaData$AfState.LOCKED_NOT_FOCUSED;
        }
        if (num != null && num.intValue() == 2) {
            return CameraCaptureMetaData$AfState.PASSIVE_FOCUSED;
        }
        if (num != null && num.intValue() == 6) {
            return CameraCaptureMetaData$AfState.PASSIVE_NOT_FOCUSED;
        }
        if (num == null) {
            return CameraCaptureMetaData$AfState.UNKNOWN;
        }
        String str = C1306c.f12063a;
        if (h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "Unknown AF state (" + num.intValue() + ") for " + ((Object) A.b(metadata.M0())) + '!');
        }
        return CameraCaptureMetaData$AfState.UNKNOWN;
    }
}
