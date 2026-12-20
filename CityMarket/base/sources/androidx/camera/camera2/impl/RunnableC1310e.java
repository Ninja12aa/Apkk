package androidx.camera.camera2.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1310e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x.n.a f12131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f12132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureRequest f12133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CaptureResult f12134e;

    public /* synthetic */ RunnableC1310e(x.n.a aVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult, int i10) {
        this.f12130a = i10;
        this.f12131b = aVar;
        this.f12132c = cameraCaptureSession;
        this.f12133d = captureRequest;
        this.f12134e = captureResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CaptureResult captureResult = this.f12134e;
        CaptureRequest captureRequest = this.f12133d;
        CameraCaptureSession cameraCaptureSession = this.f12132c;
        x.n.a aVar = this.f12131b;
        switch (this.f12130a) {
            case 0:
                C1322k.a aVar2 = C1322k.f12233d;
                aVar.f37259a.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                break;
            default:
                C1322k.a aVar3 = C1322k.f12233d;
                aVar.f37259a.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                break;
        }
    }
}
