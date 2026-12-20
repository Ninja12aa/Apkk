package A;

import E.InterfaceC0572m;
import androidx.camera.camera2.compat.quirk.UseTorchAsFlashQuirk;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UseTorchAsFlash_Bindings_Companion_ProvideUseTorchAsFlashFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class Q implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.compat.quirk.a> f23a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dagger.internal.d<InterfaceC0572m> f24b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.d<C.h> f25c;

    private Q(dagger.internal.d<androidx.camera.camera2.compat.quirk.a> dVar, dagger.internal.d<InterfaceC0572m> dVar2, dagger.internal.d<C.h> dVar3) {
        this.f23a = dVar;
        this.f24b = dVar2;
        this.f25c = dVar3;
    }

    public static M a(androidx.camera.camera2.compat.quirk.a cameraQuirks, InterfaceC0572m cameraDevices, C.h intrinsicZoomCalculator) {
        M.a.f15a.getClass();
        Intrinsics.checkNotNullParameter(cameraQuirks, "cameraQuirks");
        Intrinsics.checkNotNullParameter(cameraDevices, "cameraDevices");
        Intrinsics.checkNotNullParameter(intrinsicZoomCalculator, "intrinsicZoomCalculator");
        M p10 = cameraQuirks.a().a(UseTorchAsFlashQuirk.class) ? new P(cameraQuirks, cameraDevices, intrinsicZoomCalculator) : z.f66a;
        dagger.internal.c.b(p10);
        return p10;
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f23a.get(), this.f24b.get(), this.f25c.get());
    }
}
