package F;

import androidx.camera.camera2.pipe.CameraGraph;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InternalCameraGraphModules_Companion_ProvideCameraMetadataFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class x implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<CameraGraph.a> f1934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.b> f1935b;

    private x(dagger.internal.d<CameraGraph.a> dVar, dagger.internal.d<androidx.camera.camera2.pipe.b> dVar2) {
        this.f1934a = dVar;
        this.f1935b = dVar2;
    }

    public static androidx.camera.camera2.pipe.g a(CameraGraph.a graphConfig, androidx.camera.camera2.pipe.b cameraBackend) {
        u.f1923a.getClass();
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        Intrinsics.checkNotNullParameter(cameraBackend, "cameraBackend");
        return cameraBackend.a(graphConfig.f12442a);
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f1934a.get(), this.f1935b.get());
    }
}
