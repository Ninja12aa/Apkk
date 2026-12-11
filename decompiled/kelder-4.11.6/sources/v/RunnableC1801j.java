package v;

import android.hardware.camera2.CameraDevice;
import u.C1777q;

/* renamed from: v.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1801j implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f12222S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C1777q f12223T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ CameraDevice f12224U;

    public /* synthetic */ RunnableC1801j(C1777q c1777q, CameraDevice cameraDevice, int i5) {
        this.f12222S = i5;
        this.f12223T = c1777q;
        this.f12224U = cameraDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12222S) {
            case 0:
                ((CameraDevice.StateCallback) this.f12223T.f12075b).onClosed(this.f12224U);
                break;
            case 1:
                ((CameraDevice.StateCallback) this.f12223T.f12075b).onDisconnected(this.f12224U);
                break;
            default:
                ((CameraDevice.StateCallback) this.f12223T.f12075b).onOpened(this.f12224U);
                break;
        }
    }
}
