package A;

import androidx.camera.camera2.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoFlashAEModeDisabler_Bindings_Companion_ProvideAEModeDisablerFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0518c implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.compat.quirk.a> f28a;

    private C0518c(dagger.internal.d<androidx.camera.camera2.compat.quirk.a> dVar) {
        this.f28a = dVar;
    }

    public static InterfaceC0516a a(androidx.camera.camera2.compat.quirk.a cameraQuirks) {
        InterfaceC0516a.AbstractC0003a.f26a.getClass();
        Intrinsics.checkNotNullParameter(cameraQuirks, "cameraQuirks");
        boolean zA = cameraQuirks.a().a(ImageCaptureFailWithAutoFlashQuirk.class);
        p396z.c.f38130a.getClass();
        InterfaceC0516a interfaceC0516a = (p396z.c.a(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) == null && !zA) ? u.f61a : C0517b.f27a;
        dagger.internal.c.b(interfaceC0516a);
        return interfaceC0516a;
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f28a.get());
    }
}
