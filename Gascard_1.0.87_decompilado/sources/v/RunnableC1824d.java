package v;

import android.hardware.camera2.CameraCaptureSession;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1824d implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13653H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ C1825e f13654L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f13655M;

    public /* synthetic */ RunnableC1824d(C1825e c1825e, CameraCaptureSession cameraCaptureSession, int i6) {
        this.f13653H = i6;
        this.f13654L = c1825e;
        this.f13655M = cameraCaptureSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13653H) {
            case 0:
                this.f13654L.f13656a.onActive(this.f13655M);
                return;
            case 1:
                this.f13654L.f13656a.onClosed(this.f13655M);
                return;
            case 2:
                E2.a.o(this.f13654L.f13656a, this.f13655M);
                return;
            case 3:
                this.f13654L.f13656a.onConfigured(this.f13655M);
                return;
            case 4:
                this.f13654L.f13656a.onReady(this.f13655M);
                return;
            default:
                this.f13654L.f13656a.onConfigureFailed(this.f13655M);
                return;
        }
    }
}
