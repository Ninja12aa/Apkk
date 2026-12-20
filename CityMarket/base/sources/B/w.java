package B;

import A.C0522g;
import androidx.camera.camera2.impl.CapturePipelineImpl;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UseCaseCameraModule_Companion_ProvideCapturePipelineFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class w implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<CapturePipelineImpl> f301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dagger.internal.d<C0522g> f302b;

    private w(dagger.internal.d<CapturePipelineImpl> dVar, dagger.internal.d<C0522g> dVar2) {
        this.f301a = dVar;
        this.f302b = dVar2;
    }

    public static androidx.camera.camera2.impl.r a(Yc.a<CapturePipelineImpl> capturePipelineImplProvider, Yc.a<C0522g> capturePipelineTorchCorrectionProvider) {
        CapturePipelineImpl capturePipelineImpl;
        v.f300a.getClass();
        Intrinsics.checkNotNullParameter(capturePipelineImplProvider, "capturePipelineImplProvider");
        Intrinsics.checkNotNullParameter(capturePipelineTorchCorrectionProvider, "capturePipelineTorchCorrectionProvider");
        C0522g.f33f.getClass();
        if (C0522g.f34g) {
            C0522g c0522g = capturePipelineTorchCorrectionProvider.get();
            Intrinsics.checkNotNullExpressionValue(c0522g, "get(...)");
            capturePipelineImpl = c0522g;
        } else {
            CapturePipelineImpl capturePipelineImpl2 = capturePipelineImplProvider.get();
            Intrinsics.checkNotNullExpressionValue(capturePipelineImpl2, "get(...)");
            capturePipelineImpl = capturePipelineImpl2;
        }
        dagger.internal.c.b(capturePipelineImpl);
        return capturePipelineImpl;
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f301a, this.f302b);
    }
}
