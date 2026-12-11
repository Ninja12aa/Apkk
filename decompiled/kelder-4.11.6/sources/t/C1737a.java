package t;

import D.C0073c;
import J3.c;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;

/* renamed from: t.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1737a extends c {

    /* renamed from: U, reason: collision with root package name */
    public static final C0073c f11773U = new C0073c("camera2.captureRequest.templateType", Integer.TYPE, null);

    /* renamed from: V, reason: collision with root package name */
    public static final C0073c f11774V = new C0073c("camera2.cameraCaptureSession.streamUseCase", Long.TYPE, null);

    /* renamed from: W, reason: collision with root package name */
    public static final C0073c f11775W = new C0073c("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class, null);

    /* renamed from: X, reason: collision with root package name */
    public static final C0073c f11776X = new C0073c("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class, null);

    /* renamed from: Y, reason: collision with root package name */
    public static final C0073c f11777Y = new C0073c("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class, null);

    /* renamed from: Z, reason: collision with root package name */
    public static final C0073c f11778Z = new C0073c("camera2.cameraCaptureSession.physicalCameraId", String.class, null);

    public static C0073c J(CaptureRequest.Key key) {
        return new C0073c("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }
}
