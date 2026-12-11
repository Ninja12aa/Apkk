package u;

import android.hardware.camera2.CameraManager;

/* renamed from: u.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1778s extends CameraManager.AvailabilityCallback {

    /* renamed from: a, reason: collision with root package name */
    public final String f12106a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12107b = true;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1785z f12108c;

    public C1778s(C1785z c1785z, String str) {
        this.f12108c = c1785z;
        this.f12106a = str;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        if (this.f12106a.equals(str)) {
            this.f12107b = true;
            if (this.f12108c.f12194z0 == 4) {
                this.f12108c.J(false);
            }
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        if (this.f12106a.equals(str)) {
            this.f12107b = false;
        }
    }
}
