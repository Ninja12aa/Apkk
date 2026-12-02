package v;

import android.hardware.camera2.CameraDevice;
import u.C1759t;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13663H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ C1759t f13664L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ CameraDevice f13665M;

    public /* synthetic */ j(C1759t c1759t, CameraDevice cameraDevice, int i6) {
        this.f13663H = i6;
        this.f13664L = c1759t;
        this.f13665M = cameraDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13663H) {
            case 0:
                ((CameraDevice.StateCallback) this.f13664L.f13388b).onClosed(this.f13665M);
                return;
            case 1:
                ((CameraDevice.StateCallback) this.f13664L.f13388b).onDisconnected(this.f13665M);
                return;
            default:
                ((CameraDevice.StateCallback) this.f13664L.f13388b).onOpened(this.f13665M);
                return;
        }
    }
}
