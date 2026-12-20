package androidx.camera.camera2.impl;

import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class N implements Function1<E.x, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f11847a;

    public N(CapturePipelineImpl capturePipelineImpl) {
        this.f11847a = capturePipelineImpl;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Boolean invoke(E.x xVar) {
        E.x it = xVar;
        Intrinsics.checkNotNullParameter(it, "it");
        E.y metadata = it.getF11810b();
        CapturePipelineImpl capturePipelineImpl = this.f11847a;
        capturePipelineImpl.getClass();
        K k10 = new K(metadata, capturePipelineImpl);
        return Boolean.valueOf(O.J.a(new p364x.q(capturePipelineImpl.f11723n, metadata.M0(), k10, null), true));
    }
}
