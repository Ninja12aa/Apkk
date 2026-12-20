package androidx.camera.camera2.impl;

import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/camera/camera2/impl/K;", "LE/x;", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class K implements E.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E.y f11809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E.y f11810b;

    public K(E.y yVar, CapturePipelineImpl capturePipelineImpl) {
        this.f11809a = yVar;
        this.f11810b = yVar;
        yVar.getClass();
        yVar.M0();
        CapturePipelineImpl.b bVar = capturePipelineImpl.f11723n;
    }

    @Override // E.x
    /* JADX INFO: renamed from: getMetadata, reason: from getter */
    public final E.y getF11810b() {
        return this.f11810b;
    }

    @Override // E.U
    public final <T> T l(p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return null;
    }
}
