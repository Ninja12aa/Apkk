package C;

import E.C0575p;
import E.InterfaceC0572m;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Log;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.core.f0;
import androidx.camera.core.h0;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraCompatibilityFilter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LC/a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f885a = 0;

    static {
        new a();
    }

    private a() {
    }

    public static final boolean a(@NotNull String cameraId, @NotNull InterfaceC0572m cameraDevices) throws f0 {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(cameraDevices, "cameraDevices");
        if (Intrinsics.a(Build.FINGERPRINT, "robolectric")) {
            String str = C1306c.f12063a;
            if (!h0.e(3, "CXCP")) {
                return true;
            }
            Log.d(C1306c.f12063a, "isBackwardCompatible method returns true because robolectric build detected.");
            return true;
        }
        try {
            C0575p.b(cameraId);
            androidx.camera.camera2.pipe.g gVarC = cameraDevices.c(cameraId, null);
            if (gVarC == null) {
                throw new IllegalStateException("Required value was null.");
            }
            CameraCharacteristics.Key REQUEST_AVAILABLE_CAPABILITIES = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
            Intrinsics.checkNotNullExpressionValue(REQUEST_AVAILABLE_CAPABILITIES, "REQUEST_AVAILABLE_CAPABILITIES");
            int[] iArr = (int[]) gVarC.l0(REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                return C2978n.o(iArr, 0);
            }
            return false;
        } catch (CameraAccessException e10) {
            String str2 = C1306c.f12063a;
            if (h0.e(6, "CXCP")) {
                Log.e(C1306c.f12063a, "Error while accessing metadata for cameraID: " + cameraId, e10);
            }
            throw new f0(e10);
        }
    }
}
