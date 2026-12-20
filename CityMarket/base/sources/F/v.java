package F;

import E.C0564e;
import E.InterfaceC0563d;
import E.InterfaceC0565f;
import E.InterfaceC0569j;
import androidx.camera.camera2.pipe.CameraGraph;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InternalCameraGraphModules_Companion_ProvideCameraBackendFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class v implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<InterfaceC0565f> f1924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dagger.internal.d<CameraGraph.a> f1925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.d<InterfaceC0569j> f1926c;

    private v(dagger.internal.d<InterfaceC0565f> dVar, dagger.internal.d<CameraGraph.a> dVar2, dagger.internal.d<InterfaceC0569j> dVar3) {
        this.f1924a = dVar;
        this.f1925b = dVar2;
        this.f1926c = dVar3;
    }

    public static androidx.camera.camera2.pipe.b a(InterfaceC0565f cameraBackends, CameraGraph.a graphConfig, InterfaceC0569j cameraContext) {
        androidx.camera.camera2.pipe.b f13195f;
        u.f1923a.getClass();
        Intrinsics.checkNotNullParameter(cameraBackends, "cameraBackends");
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        Intrinsics.checkNotNullParameter(cameraContext, "cameraContext");
        InterfaceC0563d interfaceC0563d = graphConfig.f12456o;
        if (interfaceC0563d != null) {
            f13195f = interfaceC0563d.a(cameraContext);
        } else {
            String str = graphConfig.f12455n;
            if (str != null) {
                f13195f = cameraBackends.b(str);
                if (f13195f == null) {
                    throw new IllegalStateException(("Failed to initialize " + ((Object) C0564e.b(str)) + " from " + graphConfig).toString());
                }
            } else {
                f13195f = cameraBackends.getF13195f();
            }
        }
        dagger.internal.c.b(f13195f);
        return f13195f;
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f1924a.get(), this.f1925b.get(), this.f1926c.get());
    }
}
