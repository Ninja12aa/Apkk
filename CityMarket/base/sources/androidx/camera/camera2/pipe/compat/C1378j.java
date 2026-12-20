package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.os.Handler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureSessionWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/camera/camera2/pipe/compat/j;", "Landroid/hardware/camera2/CameraCaptureSession$StateCallback;", "Landroidx/camera/camera2/pipe/compat/E0;", "device", "Landroidx/camera/camera2/pipe/compat/C0$a;", "stateCallback", "Landroidx/camera/camera2/pipe/compat/A1;", "lastStateCallback", "Landroidx/camera/camera2/pipe/internal/c;", "cameraErrorListener", "Landroidx/camera/camera2/pipe/f$a;", "interopCaptureSessionListener", "Landroid/os/Handler;", "callbackHandler", "<init>", "(Landroidx/camera/camera2/pipe/compat/E0;Landroidx/camera/camera2/pipe/compat/C0$a;Landroidx/camera/camera2/pipe/compat/A1;Landroidx/camera/camera2/pipe/internal/c;Landroidx/camera/camera2/pipe/f$a;Landroid/os/Handler;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1378j extends CameraCaptureSession.StateCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final E0 f12942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C0.a f12943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.c f12944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final androidx.camera.camera2.pipe.f.a f12945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Handler f12946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p300se.e<A1> f12947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final p300se.e<C0> f12948g;

    public C1378j(@NotNull E0 device, @NotNull C0.a stateCallback, @Nullable A1 a10, @NotNull androidx.camera.camera2.pipe.internal.c cameraErrorListener, @Nullable androidx.camera.camera2.pipe.f.a aVar, @NotNull Handler callbackHandler) {
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        Intrinsics.checkNotNullParameter(cameraErrorListener, "cameraErrorListener");
        Intrinsics.checkNotNullParameter(callbackHandler, "callbackHandler");
        this.f12942a = device;
        this.f12943b = stateCallback;
        this.f12944c = cameraErrorListener;
        this.f12945d = aVar;
        this.f12946e = callbackHandler;
        this.f12947f = p300se.b.d(a10);
        this.f12948g = p300se.b.d(null);
    }

    public /* synthetic */ C1378j(E0 e10, C0.a aVar, A1 a10, androidx.camera.camera2.pipe.internal.c cVar, androidx.camera.camera2.pipe.f.a aVar2, Handler handler, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(e10, aVar, a10, cVar, (i10 & 16) != 0 ? null : aVar2, handler);
    }

    public final C0 a(CameraCaptureSession cameraCaptureSession, androidx.camera.camera2.pipe.internal.c cVar) {
        C0 c10 = this.f12948g.value;
        if (c10 != null) {
            return c10;
        }
        boolean z10 = cameraCaptureSession instanceof CameraConstrainedHighSpeedCaptureSession;
        Handler handler = this.f12946e;
        E0 e10 = this.f12942a;
        C0 c1362d = z10 ? new C1362d(e10, (CameraConstrainedHighSpeedCaptureSession) cameraCaptureSession, cVar, handler) : new C1359c(e10, cameraCaptureSession, cVar, handler);
        if (this.f12948g.a(null, c1362d)) {
            return c1362d;
        }
        C0 c11 = this.f12948g.value;
        Intrinsics.c(c11);
        return c11;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onActive(@NotNull CameraCaptureSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        androidx.camera.camera2.pipe.internal.c cVar = this.f12944c;
        a(session, cVar);
        this.f12943b.d(a(session, cVar));
        androidx.camera.camera2.pipe.f.a aVar = this.f12945d;
        if (aVar != null) {
            aVar.c(this.f12942a.b());
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onCaptureQueueEmpty(@NotNull CameraCaptureSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        androidx.camera.camera2.pipe.internal.c cVar = this.f12944c;
        a(session, cVar);
        this.f12943b.e(a(session, cVar));
        androidx.camera.camera2.pipe.f.a aVar = this.f12945d;
        if (aVar != null) {
            aVar.e(this.f12942a.b());
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onClosed(@NotNull CameraCaptureSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        androidx.camera.camera2.pipe.internal.c cVar = this.f12944c;
        a(session, cVar);
        C0 c0A = a(session, cVar);
        C0.a aVar = this.f12943b;
        aVar.k(c0A);
        A1 a1B = this.f12947f.b(null);
        if (a1B != null) {
            a1B.a();
        }
        aVar.a();
        androidx.camera.camera2.pipe.f.a aVar2 = this.f12945d;
        if (aVar2 != null) {
            aVar2.d(this.f12942a.b());
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(@NotNull CameraCaptureSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        C0 c0A = a(session, this.f12944c);
        C0.a aVar = this.f12943b;
        aVar.h(c0A);
        A1 a1B = this.f12947f.b(null);
        if (a1B != null) {
            a1B.a();
        }
        aVar.a();
        androidx.camera.camera2.pipe.f.a aVar2 = this.f12945d;
        if (aVar2 != null) {
            aVar2.b(this.f12942a.b());
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(@NotNull CameraCaptureSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.f12943b.i(a(session, this.f12944c));
        A1 a1B = this.f12947f.b(null);
        if (a1B != null) {
            a1B.a();
        }
        androidx.camera.camera2.pipe.f.a aVar = this.f12945d;
        if (aVar != null) {
            aVar.a(this.f12942a.b());
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onReady(@NotNull CameraCaptureSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        androidx.camera.camera2.pipe.internal.c cVar = this.f12944c;
        a(session, cVar);
        this.f12943b.g(a(session, cVar));
        androidx.camera.camera2.pipe.f.a aVar = this.f12945d;
        if (aVar != null) {
            aVar.f(this.f12942a.b());
        }
    }
}
