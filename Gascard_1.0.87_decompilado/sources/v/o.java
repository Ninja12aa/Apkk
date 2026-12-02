package v;

import android.hardware.camera2.CameraManager;
import java.util.concurrent.Executor;
import u1.RunnableC1772g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o extends CameraManager.AvailabilityCallback {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f13672a;

    /* renamed from: b, reason: collision with root package name */
    public final CameraManager.AvailabilityCallback f13673b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f13674c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public boolean f13675d = false;

    public o(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f13672a = executor;
        this.f13673b = availabilityCallback;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAccessPrioritiesChanged() {
        synchronized (this.f13674c) {
            try {
                if (!this.f13675d) {
                    this.f13672a.execute(new RunnableC1772g(1, this));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        synchronized (this.f13674c) {
            try {
                if (!this.f13675d) {
                    this.f13672a.execute(new n(this, str, 0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        synchronized (this.f13674c) {
            try {
                if (!this.f13675d) {
                    this.f13672a.execute(new n(this, str, 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
