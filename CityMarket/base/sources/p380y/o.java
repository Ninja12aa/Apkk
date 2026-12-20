package p380y;

import E.C0575p;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Log;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.InterfaceC1334q;
import androidx.camera.camera2.impl.UseCaseCameraRequestControl;
import androidx.camera.camera2.pipe.g;
import androidx.camera.core.h0;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.M;

/* JADX INFO: compiled from: ZoomCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Ly/o;", "Ly/s;", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "<init>", "(Landroidx/camera/camera2/impl/q;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f37622b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final List<CameraCharacteristics.Key<Rect>> f37623c = C2979o.c(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC1334q f37624a;

    /* JADX INFO: compiled from: ZoomCompat.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ly/o$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public o(@NotNull InterfaceC1334q cameraProperties) {
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        this.f37624a = cameraProperties;
    }

    @Override // p380y.s
    public final float a() {
        return 1.0f;
    }

    @Override // p380y.s
    public final float b() {
        return 1.0f;
    }

    @Override // p380y.s
    @NotNull
    public final M<Unit> c(float f10, @NotNull UseCaseCameraRequestControl requestControl) {
        Intrinsics.checkNotNullParameter(requestControl, "requestControl");
        return C3279g.a(Unit.f31176a);
    }

    @Override // p380y.s
    @NotNull
    public final Rect d() {
        g f12302c = this.f37624a.getF12302c();
        Intrinsics.checkNotNullParameter(f12302c, "<this>");
        CameraCharacteristics.Key SENSOR_INFO_ACTIVE_ARRAY_SIZE = CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE;
        Intrinsics.checkNotNullExpressionValue(SENSOR_INFO_ACTIVE_ARRAY_SIZE, "SENSOR_INFO_ACTIVE_ARRAY_SIZE");
        Rect rect = (Rect) f12302c.l0(SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if (rect != null) {
            return rect;
        }
        String str = C1306c.f12063a;
        if (h0.e(5, "CXCP")) {
            Log.w(C1306c.f12063a, "Failed to read SENSOR_INFO_ACTIVE_ARRAY_SIZE for " + ((Object) C0575p.c(f12302c.getF12756a())) + '!');
        }
        return new Rect(0, 0, 4000, 3000);
    }

    @Override // p380y.s
    @NotNull
    public final M<Unit> e(@NotNull UseCaseCameraRequestControl requestControl) {
        Intrinsics.checkNotNullParameter(requestControl, "requestControl");
        return C3279g.a(Unit.f31176a);
    }
}
