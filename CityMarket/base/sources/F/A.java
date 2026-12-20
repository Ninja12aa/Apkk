package F;

import android.hardware.camera2.CameraCharacteristics;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedCameraGraphModules_Companion_ProvideFrameDistributorFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class A implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<H.y> f1809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.internal.h> f1810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.g> f1811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.d<G.v> f1812d;

    private A(dagger.internal.d<H.y> dVar, dagger.internal.d<androidx.camera.camera2.pipe.internal.h> dVar2, dagger.internal.d<androidx.camera.camera2.pipe.g> dVar3, dagger.internal.d<G.v> dVar4) {
        this.f1809a = dVar;
        this.f1810b = dVar2;
        this.f1811c = dVar3;
        this.f1812d = dVar4;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0032  */
    public static androidx.camera.camera2.pipe.internal.k a(H.y streamGraphImpl, androidx.camera.camera2.pipe.internal.h frameCaptureQueue, androidx.camera.camera2.pipe.g cameraMetadata, G.v systemClockOffsets) {
        boolean z10;
        y.f1936a.getClass();
        Intrinsics.checkNotNullParameter(streamGraphImpl, "streamGraphImpl");
        Intrinsics.checkNotNullParameter(frameCaptureQueue, "frameCaptureQueue");
        Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
        Intrinsics.checkNotNullParameter(systemClockOffsets, "systemClockOffsets");
        CameraCharacteristics.Key SENSOR_INFO_TIMESTAMP_SOURCE = CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE;
        Intrinsics.checkNotNullExpressionValue(SENSOR_INFO_TIMESTAMP_SOURCE, "SENSOR_INFO_TIMESTAMP_SOURCE");
        Integer num = (Integer) cameraMetadata.l0(SENSOR_INFO_TIMESTAMP_SOURCE);
        if (num != null) {
            z10 = num.intValue() == 1;
        }
        return new androidx.camera.camera2.pipe.internal.k(streamGraphImpl, frameCaptureQueue, z10, systemClockOffsets.f2387a);
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f1809a.get(), this.f1810b.get(), this.f1811c.get(), this.f1812d.get());
    }
}
