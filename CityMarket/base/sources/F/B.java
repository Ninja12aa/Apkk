package F;

import androidx.camera.camera2.pipe.CameraGraph;
import java.util.ArrayList;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedCameraGraphModules_Companion_ProvideRequestListenersFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class B implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<CameraGraph.a> f1813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dagger.internal.d<H.t> f1814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.internal.k> f1815c;

    private B(dagger.internal.d<CameraGraph.a> dVar, dagger.internal.d<H.t> dVar2, dagger.internal.d<androidx.camera.camera2.pipe.internal.k> dVar3) {
        this.f1813a = dVar;
        this.f1814b = dVar2;
        this.f1815c = dVar3;
    }

    public static ArrayList a(CameraGraph.a graphConfig, H.t listener3A, androidx.camera.camera2.pipe.internal.k frameDistributor) {
        y.f1936a.getClass();
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        Intrinsics.checkNotNullParameter(listener3A, "listener3A");
        Intrinsics.checkNotNullParameter(frameDistributor, "frameDistributor");
        ArrayList arrayListI = p174kotlin.collections.p.i(listener3A);
        arrayListI.add(listener3A);
        arrayListI.add(frameDistributor);
        arrayListI.addAll(graphConfig.f12452k);
        return arrayListI;
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f1813a.get(), this.f1814b.get(), this.f1815c.get());
    }
}
