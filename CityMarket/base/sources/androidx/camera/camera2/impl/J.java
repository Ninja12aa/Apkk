package androidx.camera.camera2.impl;

import androidx.camera.camera2.pipe.compat.C1386n;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.InterfaceC3302s;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/camera/camera2/impl/J;", "Landroidx/camera/camera2/pipe/t$a;", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class J implements androidx.camera.camera2.pipe.t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3302s<Void> f11799a;

    public J(InterfaceC3302s<Void> interfaceC3302s) {
        this.f11799a = interfaceC3302s;
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void M(androidx.camera.camera2.pipe.t request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f11799a.S(new androidx.camera.core.V(3, "Capture request is cancelled because camera is closed", null));
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void e(E.L requestMetadata, long j10, E.K requestFailure) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(requestFailure, "requestFailure");
        this.f11799a.S(new androidx.camera.core.V(2, "Capture request failed with reason " + requestFailure.getF12929c(), null));
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void u(E.L requestMetadata, long j10, C1386n totalCaptureResult) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(totalCaptureResult, "totalCaptureResult");
        this.f11799a.f0(null);
    }
}
