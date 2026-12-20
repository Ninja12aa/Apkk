package F;

import E.InterfaceC0569j;
import E.InterfaceC0570k;
import E.T;
import androidx.camera.camera2.pipe.CameraGraph;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InternalCameraGraphModules_Companion_ProvideCameraControllerFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class w implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.e> f1927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dagger.internal.d<CameraGraph.a> f1928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.b> f1929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.d<InterfaceC0569j> f1930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.d<H.p> f1931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.v> f1932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.d<T> f1933g;

    private w(dagger.internal.d<androidx.camera.camera2.pipe.e> dVar, dagger.internal.d<CameraGraph.a> dVar2, dagger.internal.d<androidx.camera.camera2.pipe.b> dVar3, dagger.internal.d<InterfaceC0569j> dVar4, dagger.internal.d<H.p> dVar5, dagger.internal.d<androidx.camera.camera2.pipe.v> dVar6, dagger.internal.d<T> dVar7) {
        this.f1927a = dVar;
        this.f1928b = dVar2;
        this.f1929c = dVar3;
        this.f1930d = dVar4;
        this.f1931e = dVar5;
        this.f1932f = dVar6;
        this.f1933g = dVar7;
    }

    public static InterfaceC0570k a(androidx.camera.camera2.pipe.e graphId, CameraGraph.a graphConfig, androidx.camera.camera2.pipe.b cameraBackend, InterfaceC0569j cameraContext, H.p graphProcessor, androidx.camera.camera2.pipe.v streamGraph, T surfaceTracker) {
        u.f1923a.getClass();
        Intrinsics.checkNotNullParameter(graphId, "graphId");
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        Intrinsics.checkNotNullParameter(cameraBackend, "cameraBackend");
        Intrinsics.checkNotNullParameter(cameraContext, "cameraContext");
        Intrinsics.checkNotNullParameter(graphProcessor, "graphProcessor");
        Intrinsics.checkNotNullParameter(streamGraph, "streamGraph");
        Intrinsics.checkNotNullParameter(surfaceTracker, "surfaceTracker");
        InterfaceC0570k interfaceC0570kE = cameraBackend.e(cameraContext, graphId, graphConfig, graphProcessor, streamGraph, surfaceTracker);
        dagger.internal.c.b(interfaceC0570kE);
        return interfaceC0570kE;
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f1927a.get(), this.f1928b.get(), this.f1929c.get(), this.f1930d.get(), this.f1931e.get(), this.f1932f.get(), this.f1933g.get());
    }
}
