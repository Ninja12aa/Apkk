package F;

import E.C0564e;
import E.InterfaceC0563d;
import E.InterfaceC0569j;
import G.C0628f;
import android.content.Context;
import android.os.Trace;
import androidx.camera.camera2.pipe.internal.CameraPipeLifetime;
import java.util.Map;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraPipeModule_Companion_ProvideCameraBackendsFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class m implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.h.e> f1849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.b> f1850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.d<Context> f1851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.d<G.y> f1852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.d<CameraPipeLifetime> f1853e;

    private m(dagger.internal.d<androidx.camera.camera2.pipe.h.e> dVar, dagger.internal.d<androidx.camera.camera2.pipe.b> dVar2, dagger.internal.d<Context> dVar3, dagger.internal.d<G.y> dVar4, dagger.internal.d<CameraPipeLifetime> dVar5) {
        this.f1849a = dVar;
        this.f1850b = dVar2;
        this.f1851c = dVar3;
        this.f1852d = dVar4;
        this.f1853e = dVar5;
    }

    public static androidx.camera.camera2.pipe.internal.a a(androidx.camera.camera2.pipe.h.e config, Yc.a defaultCameraBackend, Context cameraPipeContext, G.y threads, CameraPipeLifetime cameraPipeLifetime) {
        String str;
        l.f1848a.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(defaultCameraBackend, "defaultCameraBackend");
        Intrinsics.checkNotNullParameter(cameraPipeContext, "cameraPipeContext");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(cameraPipeLifetime, "cameraPipeLifetime");
        final androidx.camera.camera2.pipe.b bVar = config.f13147d.f13135a;
        if (bVar == null) {
            C0628f c0628f = C0628f.f2334a;
            try {
                Trace.beginSection("Initialize defaultCameraBackend");
                bVar = (androidx.camera.camera2.pipe.b) defaultCameraBackend.get();
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        androidx.camera.camera2.pipe.h.a aVar = config.f13147d;
        Map<C0564e, InterfaceC0563d> map = aVar.f13137c;
        bVar.d();
        if (map.containsKey(C0564e.a("CXCP-Camera2"))) {
            StringBuilder sb2 = new StringBuilder("CameraBackendConfig#cameraBackends should not contain a backend with ");
            bVar.d();
            sb2.append((Object) C0564e.b("CXCP-Camera2"));
            sb2.append(". Use CameraBackendConfig#internalBackend field instead.");
            throw new IllegalStateException(sb2.toString().toString());
        }
        bVar.d();
        Map mapK = I.k(aVar.f13137c, new Pair(C0564e.a("CXCP-Camera2"), new InterfaceC0563d() { // from class: F.j
            @Override // E.InterfaceC0563d
            public final androidx.camera.camera2.pipe.b a(InterfaceC0569j it) {
                Intrinsics.checkNotNullParameter(it, "it");
                androidx.camera.camera2.pipe.b bVar2 = bVar;
                Intrinsics.c(bVar2);
                return bVar2;
            }
        }));
        String str2 = aVar.f13136b;
        if (str2 == null) {
            bVar.d();
            str = "CXCP-Camera2";
        } else {
            str = str2;
        }
        if (mapK.containsKey(C0564e.a(str))) {
            return new androidx.camera.camera2.pipe.internal.a(str, mapK, cameraPipeContext, threads, cameraPipeLifetime, null);
        }
        throw new IllegalStateException(("Failed to find " + ((Object) C0564e.b(str)) + " in the list of available CameraPipe backends! Available values are " + mapK.keySet()).toString());
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f1849a.get(), this.f1850b, this.f1851c.get(), this.f1852d.get(), this.f1853e.get());
    }
}
