package A;

import androidx.camera.camera2.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UseFlashModeTorchFor3aUpdate_Bindings_Companion_ProvideUseFlashModeTorchFor3aUpdateFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class L implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.compat.quirk.a> f14a;

    private L(dagger.internal.d<androidx.camera.camera2.compat.quirk.a> dVar) {
        this.f14a = dVar;
    }

    public static J a(androidx.camera.camera2.compat.quirk.a cameraQuirks) {
        J.a.f12a.getClass();
        Intrinsics.checkNotNullParameter(cameraQuirks, "cameraQuirks");
        J j10 = cameraQuirks.a().a(TorchFlashRequiredFor3aUpdateQuirk.class) ? K.f13a : y.f65a;
        dagger.internal.c.b(j10);
        return j10;
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f14a.get());
    }
}
