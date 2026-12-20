package androidx.camera.camera2.pipe.compat;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtensionSessionState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/compat/b1;", "Landroidx/camera/camera2/pipe/compat/F0$a;", "Landroidx/camera/camera2/pipe/compat/CaptureSessionState;", "captureSessionState", "<init>", "(Landroidx/camera/camera2/pipe/compat/CaptureSessionState;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1358b1 implements F0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CaptureSessionState f12816a;

    public C1358b1(@NotNull CaptureSessionState captureSessionState) {
        Intrinsics.checkNotNullParameter(captureSessionState, "captureSessionState");
        this.f12816a = captureSessionState;
    }

    @Override // androidx.camera.camera2.pipe.compat.A1
    public final void a() throws Exception {
        this.f12816a.a();
    }

    @Override // androidx.camera.camera2.pipe.compat.F0.a
    public final void b(@NotNull F0 session) throws Exception {
        Intrinsics.checkNotNullParameter(session, "session");
        this.f12816a.k(session);
    }

    @Override // androidx.camera.camera2.pipe.compat.A1
    public final void c() {
        this.f12816a.c();
    }

    @Override // androidx.camera.camera2.pipe.compat.F0.a
    public final void f(@NotNull F0 session) throws Exception {
        Intrinsics.checkNotNullParameter(session, "session");
        this.f12816a.h(session);
    }

    @Override // androidx.camera.camera2.pipe.compat.F0.a
    public final void j(@NotNull F0 session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.f12816a.i(session);
    }
}
