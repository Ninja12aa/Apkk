package u;

import O2.AbstractC0161a6;
import android.hardware.camera2.CameraManager;
import android.util.Log;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G extends CameraManager.AvailabilityCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B.n0 f13137a;

    public G(B.n0 n0Var) {
        this.f13137a = n0Var;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAccessPrioritiesChanged() {
        Log.d("Camera2PresenceSrc", "System onCameraAccessPrioritiesChanged.");
        AbstractC0161a6.a(new K.g((a0.m) this.f13137a.f(), 1));
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        G5.i.f("cameraId", str);
        Log.d("Camera2PresenceSrc", "System onCameraAvailable: ".concat(str));
        AbstractC0161a6.a(new K.g((a0.m) this.f13137a.f(), 1));
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        G5.i.f("cameraId", str);
        Log.d("Camera2PresenceSrc", "System onCameraUnavailable: ".concat(str));
        AbstractC0161a6.a(new K.g((a0.m) this.f13137a.f(), 1));
    }
}
