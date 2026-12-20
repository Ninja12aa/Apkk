package A;

import O.i0;
import androidx.camera.camera2.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TemplateParamsOverride_Bindings_Companion_ProvideTemplateParamsOverrideFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class H implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.compat.quirk.a> f9a;

    private H(dagger.internal.d<androidx.camera.camera2.compat.quirk.a> dVar) {
        this.f9a = dVar;
    }

    public static G a(androidx.camera.camera2.compat.quirk.a cameraQuirks) {
        G.a.f8a.getClass();
        Intrinsics.checkNotNullParameter(cameraQuirks, "cameraQuirks");
        i0 i0VarA = cameraQuirks.a();
        CaptureIntentPreviewQuirk.f11598a.getClass();
        G i10 = (CaptureIntentPreviewQuirk.a.a(i0VarA) || i0VarA.a(ImageCaptureFailedForVideoSnapshotQuirk.class)) ? new I(i0VarA) : x.f64a;
        dagger.internal.c.b(i10);
        return i10;
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f9a.get());
    }
}
