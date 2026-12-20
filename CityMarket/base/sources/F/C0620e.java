package F;

import android.hardware.camera2.CameraManager;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.camera2.pipe.compat.C1354a0;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.InterfaceC3301r0;

/* JADX INFO: renamed from: F.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2ControllerModule_Companion_ProvideCameraStatusMonitorFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0620e implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<CameraManager> f1837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dagger.internal.d<G.y> f1838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.d<CameraGraph.a> f1839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.d<InterfaceC3301r0> f1840d;

    private C0620e(dagger.internal.d<CameraManager> dVar, dagger.internal.d<G.y> dVar2, dagger.internal.d<CameraGraph.a> dVar3, dagger.internal.d<InterfaceC3301r0> dVar4) {
        this.f1837a = dVar;
        this.f1838b = dVar2;
        this.f1839c = dVar3;
        this.f1840d = dVar4;
    }

    public static C1354a0 a(Yc.a cameraManager, G.y threads, CameraGraph.a graphConfig, InterfaceC3301r0 cameraPipeJob) {
        AbstractC0619d.f1836a.getClass();
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        Intrinsics.checkNotNullParameter(cameraPipeJob, "cameraPipeJob");
        return new C1354a0(cameraManager, threads, graphConfig.f12442a, cameraPipeJob, null);
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f1837a, this.f1838b.get(), this.f1839c.get(), this.f1840d.get());
    }
}
