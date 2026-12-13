package G6;

import android.hardware.Camera;

/* loaded from: classes.dex */
public final class n extends b8.b {

    /* renamed from: J, reason: collision with root package name */
    public boolean f2476J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f2477K;

    @Override // a8.a
    public void setAutoFocus(boolean z8) {
        if (this.f2477K) {
            super.setAutoFocus(this.f2476J);
        }
    }

    @Override // a8.a
    public void setupCameraPreview(a8.e eVar) {
        Camera camera;
        Camera.Parameters parameters;
        if (eVar != null && (camera = eVar.f8494a) != null && (parameters = camera.getParameters()) != null) {
            try {
                this.f2477K = parameters.getSupportedFocusModes().contains("auto");
                parameters.setFocusMode("continuous-picture");
                camera.setParameters(parameters);
            } catch (Exception unused) {
                this.f2476J = true;
            }
        }
        super.setupCameraPreview(eVar);
    }
}
