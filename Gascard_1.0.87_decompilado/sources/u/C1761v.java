package u;

import android.hardware.camera2.CameraManager;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1761v extends CameraManager.AvailabilityCallback {

    /* renamed from: a, reason: collision with root package name */
    public final String f13400a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f13401b = true;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1737A f13402c;

    public C1761v(C1737A c1737a, String str) {
        this.f13402c = c1737a;
        this.f13400a = str;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        if (this.f13400a.equals(str)) {
            this.f13401b = true;
            if (this.f13402c.f13093X != EnumC1763x.PENDING_OPEN && this.f13402c.f13093X != EnumC1763x.OPENING_WITH_ERROR) {
                return;
            }
            this.f13402c.J(false);
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        if (!this.f13400a.equals(str)) {
            return;
        }
        this.f13401b = false;
    }
}
