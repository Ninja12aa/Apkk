package A;

import androidx.camera.camera2.compat.quirk.AfRegionFlipHorizontallyQuirk;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeteringRegionCorrection_Bindings_Companion_ProvideMeteringRegionCorrectionFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class s implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.compat.quirk.a> f59a;

    private s(dagger.internal.d<androidx.camera.camera2.compat.quirk.a> dVar) {
        this.f59a = dVar;
    }

    public static r a(androidx.camera.camera2.compat.quirk.a cameraQuirks) {
        r.a.f58a.getClass();
        Intrinsics.checkNotNullParameter(cameraQuirks, "cameraQuirks");
        r rVar = cameraQuirks.a().a(AfRegionFlipHorizontallyQuirk.class) ? t.f60a : w.f63a;
        dagger.internal.c.b(rVar);
        return rVar;
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f59a.get());
    }
}
