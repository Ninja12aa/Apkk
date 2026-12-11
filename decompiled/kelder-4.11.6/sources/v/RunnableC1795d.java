package v;

import android.hardware.camera2.CameraCaptureSession;

/* renamed from: v.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1795d implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f12212S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C1796e f12213T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f12214U;

    public /* synthetic */ RunnableC1795d(C1796e c1796e, CameraCaptureSession cameraCaptureSession, int i5) {
        this.f12212S = i5;
        this.f12213T = c1796e;
        this.f12214U = cameraCaptureSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12212S) {
            case 0:
                this.f12213T.f12215a.onActive(this.f12214U);
                break;
            case 1:
                this.f12213T.f12215a.onClosed(this.f12214U);
                break;
            case 2:
                this.f12213T.f12215a.onCaptureQueueEmpty(this.f12214U);
                break;
            case 3:
                this.f12213T.f12215a.onConfigured(this.f12214U);
                break;
            case 4:
                this.f12213T.f12215a.onReady(this.f12214U);
                break;
            default:
                this.f12213T.f12215a.onConfigureFailed(this.f12214U);
                break;
        }
    }
}
