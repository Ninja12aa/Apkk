package io.flutter.plugins.firebase.messaging;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterShellArgs;
import io.flutter.embedding.engine.loader.FlutterLoader;
import u.C1770j;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10106S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ long f10107T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f10108U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f10109V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Object f10110W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Object f10111X;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, Object obj4, long j, int i5) {
        this.f10106S = i5;
        this.f10108U = obj;
        this.f10109V = obj2;
        this.f10110W = obj3;
        this.f10111X = obj4;
        this.f10107T = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10106S) {
            case 0:
                ((FlutterFirebaseMessagingBackgroundExecutor) this.f10108U).lambda$startBackgroundIsolate$1((FlutterLoader) this.f10109V, (Handler) this.f10110W, (FlutterShellArgs) this.f10111X, this.f10107T);
                break;
            default:
                ((CameraCaptureSession.CaptureCallback) ((C1770j) this.f10108U).f11994b).onCaptureBufferLost((CameraCaptureSession) this.f10109V, (CaptureRequest) this.f10110W, (Surface) this.f10111X, this.f10107T);
                break;
        }
    }
}
