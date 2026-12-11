package v;

import android.hardware.camera2.CameraManager;
import u.C1778s;

/* renamed from: v.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1805n extends CameraManager.AvailabilityCallback {

    /* renamed from: a, reason: collision with root package name */
    public final G.k f12230a;

    /* renamed from: b, reason: collision with root package name */
    public final C1778s f12231b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f12232c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public boolean f12233d = false;

    public C1805n(G.k kVar, C1778s c1778s) {
        this.f12230a = kVar;
        this.f12231b = c1778s;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAccessPrioritiesChanged() {
        synchronized (this.f12232c) {
            try {
                if (!this.f12233d) {
                    this.f12230a.execute(new com.facebook.appevents.b(19, this));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        synchronized (this.f12232c) {
            try {
                if (!this.f12233d) {
                    this.f12230a.execute(new RunnableC1804m(this, str, 0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        synchronized (this.f12232c) {
            try {
                if (!this.f12233d) {
                    this.f12230a.execute(new RunnableC1804m(this, str, 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
