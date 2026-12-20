package p364x;

import E.K;
import E.L;
import androidx.camera.camera2.pipe.compat.C1386n;
import androidx.camera.camera2.pipe.t;
import androidx.camera.core.InterfaceC1414b0;
import java.util.concurrent.atomic.AtomicReference;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaptureConfigAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lx/p;", "Landroidx/camera/camera2/pipe/t$a;", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p implements t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference<InterfaceC1414b0> f37272a;

    public p(AtomicReference<InterfaceC1414b0> atomicReference) {
        this.f37272a = atomicReference;
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void D(L requestMetadata, long j10, C1386n result) throws Exception {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(result, "result");
        o.a aVar = o.f37266f;
        InterfaceC1414b0 andSet = this.f37272a.getAndSet(null);
        if (andSet != null) {
            andSet.close();
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void M(t request) throws Exception {
        Intrinsics.checkNotNullParameter(request, "request");
        o.a aVar = o.f37266f;
        InterfaceC1414b0 andSet = this.f37272a.getAndSet(null);
        if (andSet != null) {
            andSet.close();
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void e(L requestMetadata, long j10, K requestFailure) throws Exception {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(requestFailure, "requestFailure");
        o.a aVar = o.f37266f;
        InterfaceC1414b0 andSet = this.f37272a.getAndSet(null);
        if (andSet != null) {
            andSet.close();
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void u(L requestMetadata, long j10, C1386n totalCaptureResult) throws Exception {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(totalCaptureResult, "totalCaptureResult");
        o.a aVar = o.f37266f;
        InterfaceC1414b0 andSet = this.f37272a.getAndSet(null);
        if (andSet != null) {
            andSet.close();
        }
    }
}
