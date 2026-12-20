package A;

import O.i0;
import androidx.camera.camera2.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.compat.quirk.TextureViewIsClosedQuirk;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InactiveSurfaceCloser_Bindings_Companion_ProvideInactiveSurfaceCloserFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0531p implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.compat.quirk.a> f56a;

    private C0531p(dagger.internal.d<androidx.camera.camera2.compat.quirk.a> dVar) {
        this.f56a = dVar;
    }

    public static InterfaceC0529n a(androidx.camera.camera2.compat.quirk.a cameraQuirks) {
        InterfaceC0529n.a.f50a.getClass();
        Intrinsics.checkNotNullParameter(cameraQuirks, "cameraQuirks");
        i0 i0VarA = cameraQuirks.a();
        InterfaceC0529n c0530o = (i0VarA.a(ConfigureSurfaceToSecondarySessionFailQuirk.class) || i0VarA.a(PreviewOrientationIncorrectQuirk.class) || i0VarA.a(TextureViewIsClosedQuirk.class)) ? new C0530o() : v.f62a;
        dagger.internal.c.b(c0530o);
        return c0530o;
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f56a.get());
    }
}
