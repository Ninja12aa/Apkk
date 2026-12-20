package androidx.camera.camera2.pipe.compat;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.Surface;
import java.util.concurrent.CountDownLatch;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2DeviceCloser.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/camera/camera2/pipe/compat/r0;", "Landroidx/camera/camera2/pipe/compat/C0$a;", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1394r0 implements C0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f13045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p300se.a f13046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Surface f13047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f13048d;

    public C1394r0(CountDownLatch countDownLatch, p300se.a aVar, Surface surface, SurfaceTexture surfaceTexture) {
        this.f13045a = countDownLatch;
        this.f13046b = aVar;
        this.f13047c = surface;
        this.f13048d = surfaceTexture;
    }

    @Override // androidx.camera.camera2.pipe.compat.A1
    public final void a() {
    }

    @Override // androidx.camera.camera2.pipe.compat.A1
    public final void c() {
    }

    @Override // androidx.camera.camera2.pipe.compat.C0.a
    public final void d(C0 session) {
        Intrinsics.checkNotNullParameter(session, "session");
    }

    @Override // androidx.camera.camera2.pipe.compat.C0.a
    public final void e(C0 session) {
        Intrinsics.checkNotNullParameter(session, "session");
    }

    @Override // androidx.camera.camera2.pipe.compat.C0.a
    public final void g(C0 session) {
        Intrinsics.checkNotNullParameter(session, "session");
    }

    @Override // androidx.camera.camera2.pipe.compat.C0.a
    public final void h(C0 session) {
        Intrinsics.checkNotNullParameter(session, "session");
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", "Empty capture session configure failed");
        }
        if (this.f13046b.a()) {
            this.f13047c.release();
            this.f13048d.release();
        }
        this.f13045a.countDown();
    }

    @Override // androidx.camera.camera2.pipe.compat.C0.a
    public final void i(C0 session) throws Exception {
        Intrinsics.checkNotNullParameter(session, "session");
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", "Empty capture session configured. Closing it");
        }
        session.close();
        this.f13045a.countDown();
    }

    @Override // androidx.camera.camera2.pipe.compat.C0.a
    public final void k(C0 session) {
        Intrinsics.checkNotNullParameter(session, "session");
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", "Empty capture session closed");
        }
        if (this.f13046b.a()) {
            this.f13047c.release();
            this.f13048d.release();
        }
    }
}
