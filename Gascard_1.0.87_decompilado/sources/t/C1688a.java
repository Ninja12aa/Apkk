package t;

import A.j;
import H.C0075g;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1688a extends j {

    /* renamed from: M, reason: collision with root package name */
    public static final C0075g f12855M = new C0075g("camera2.captureRequest.templateType", Integer.TYPE, null);

    /* renamed from: Q, reason: collision with root package name */
    public static final C0075g f12856Q = new C0075g("camera2.cameraCaptureSession.streamUseCase", Long.TYPE, null);

    /* renamed from: X, reason: collision with root package name */
    public static final C0075g f12857X = new C0075g("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class, null);

    /* renamed from: Y, reason: collision with root package name */
    public static final C0075g f12858Y = new C0075g("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class, null);

    /* renamed from: Z, reason: collision with root package name */
    public static final C0075g f12859Z = new C0075g("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class, null);

    /* renamed from: a0, reason: collision with root package name */
    public static final C0075g f12860a0 = new C0075g("camera2.cameraCaptureSession.physicalCameraId", String.class, null);

    public static C0075g Y(CaptureRequest.Key key) {
        return new C0075g("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }
}
