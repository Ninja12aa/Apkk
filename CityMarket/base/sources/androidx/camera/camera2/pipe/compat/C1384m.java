package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.CameraExtensionSession;
import android.hardware.camera2.CameraExtensionSession$StateCallback;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtensionSessionWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/camera/camera2/pipe/compat/m;", "Landroid/hardware/camera2/CameraExtensionSession$StateCallback;", "Landroidx/camera/camera2/pipe/compat/E0;", "device", "Landroidx/camera/camera2/pipe/compat/F0$a;", "stateCallback", "Landroidx/camera/camera2/pipe/compat/A1;", "lastStateCallback", "Landroidx/camera/camera2/pipe/internal/c;", "cameraErrorListener", "Landroidx/camera/camera2/pipe/f$a;", "interopCaptureSessionListener", "Ljava/util/concurrent/Executor;", "callbackExecutor", "<init>", "(Landroidx/camera/camera2/pipe/compat/E0;Landroidx/camera/camera2/pipe/compat/F0$a;Landroidx/camera/camera2/pipe/compat/A1;Landroidx/camera/camera2/pipe/internal/c;Landroidx/camera/camera2/pipe/f$a;Ljava/util/concurrent/Executor;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1384m extends CameraExtensionSession$StateCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final E0 f12982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final F0.a f12983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.c f12984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final androidx.camera.camera2.pipe.f.a f12985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Executor f12986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p300se.e<A1> f12987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final p300se.e<F0> f12988g;

    public C1384m(@NotNull E0 device, @NotNull F0.a stateCallback, @Nullable A1 a10, @NotNull androidx.camera.camera2.pipe.internal.c cameraErrorListener, @Nullable androidx.camera.camera2.pipe.f.a aVar, @NotNull Executor callbackExecutor) {
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        Intrinsics.checkNotNullParameter(cameraErrorListener, "cameraErrorListener");
        Intrinsics.checkNotNullParameter(callbackExecutor, "callbackExecutor");
        this.f12982a = device;
        this.f12983b = stateCallback;
        this.f12984c = cameraErrorListener;
        this.f12985d = aVar;
        this.f12986e = callbackExecutor;
        this.f12987f = p300se.b.d(a10);
        this.f12988g = p300se.b.d(null);
    }

    public /* synthetic */ C1384m(E0 e10, F0.a aVar, A1 a10, androidx.camera.camera2.pipe.internal.c cVar, androidx.camera.camera2.pipe.f.a aVar2, Executor executor, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(e10, aVar, a10, cVar, (i10 & 16) != 0 ? null : aVar2, executor);
    }

    public final F0 a(CameraExtensionSession cameraExtensionSession, androidx.camera.camera2.pipe.internal.c cVar) {
        F0 f10 = this.f12988g.value;
        if (f10 != null) {
            return f10;
        }
        C1368f c1368f = new C1368f(this.f12982a, cameraExtensionSession, cVar, this.f12986e);
        if (this.f12988g.a(null, c1368f)) {
            return c1368f;
        }
        F0 f11 = this.f12988g.value;
        Intrinsics.c(f11);
        return f11;
    }

    public final void onClosed(@NotNull CameraExtensionSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        a(session, this.f12984c);
        this.f12983b.b(a(session, this.f12984c));
        A1 a1B = this.f12987f.b(null);
        if (a1B != null) {
            a1B.a();
        }
        this.f12983b.a();
        androidx.camera.camera2.pipe.f.a aVar = this.f12985d;
        if (aVar != null) {
            aVar.d(this.f12982a.getF12853c());
        }
    }

    public final void onConfigureFailed(@NotNull CameraExtensionSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.f12983b.f(a(session, this.f12984c));
        A1 a1B = this.f12987f.b(null);
        if (a1B != null) {
            a1B.a();
        }
        this.f12983b.a();
        androidx.camera.camera2.pipe.f.a aVar = this.f12985d;
        if (aVar != null) {
            aVar.b(this.f12982a.getF12853c());
        }
    }

    public final void onConfigured(@NotNull CameraExtensionSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.f12983b.j(a(session, this.f12984c));
        A1 a1B = this.f12987f.b(null);
        if (a1B != null) {
            a1B.a();
        }
        androidx.camera.camera2.pipe.f.a aVar = this.f12985d;
        if (aVar != null) {
            aVar.a(this.f12982a.getF12853c());
        }
    }
}
