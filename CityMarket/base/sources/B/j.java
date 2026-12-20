package B;

import E.InterfaceC0572m;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DaggerCameraAppComponent.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f221b = this;

    public j(b bVar) {
        this.f220a = bVar;
    }

    @Override // B.a
    public final androidx.camera.camera2.pipe.h a() {
        androidx.camera.camera2.pipe.h hVar = this.f220a.f208c;
        dagger.internal.c.b(hVar);
        return hVar;
    }

    @Override // B.a
    public final InterfaceC0572m b() {
        androidx.camera.camera2.pipe.h cameraPipe = this.f220a.f208c;
        dagger.internal.c.b(cameraPipe);
        c.f212a.getClass();
        Intrinsics.checkNotNullParameter(cameraPipe, "cameraPipe");
        InterfaceC0572m interfaceC0572mA = cameraPipe.a();
        dagger.internal.c.b(interfaceC0572mA);
        return interfaceC0572mA;
    }

    @Override // B.a
    public final k c() {
        return new k(this.f221b);
    }
}
