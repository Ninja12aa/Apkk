package androidx.camera.camera2.pipe.compat;

import android.util.Log;
import android.view.Surface;
import androidx.camera.camera2.pipe.CameraGraph;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaptureSessionFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/compat/r;", "Landroidx/camera/camera2/pipe/compat/R0;", "LG/y;", "threads", "LH/y;", "streamGraph", "Landroidx/camera/camera2/pipe/CameraGraph$a;", "graphConfig", "<init>", "(LG/y;LH/y;Landroidx/camera/camera2/pipe/CameraGraph$a;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r implements R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final H.y f13043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CameraGraph.a f13044b;

    public r(@NotNull G.y threads, @NotNull H.y streamGraph, @NotNull CameraGraph.a graphConfig) {
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(streamGraph, "streamGraph");
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        this.f13043a = streamGraph;
        this.f13044b = graphConfig;
    }

    @Override // androidx.camera.camera2.pipe.compat.R0
    @NotNull
    public final R0.a a(@NotNull E0 cameraDevice, @NotNull Map<E.Q, ? extends Surface> surfaces, @NotNull CaptureSessionState captureSessionState) throws Exception {
        boolean zP0;
        Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
        Intrinsics.checkNotNullParameter(surfaces, "surfaces");
        Intrinsics.checkNotNullParameter(captureSessionState, "captureSessionState");
        CameraGraph.a aVar = this.f13044b;
        C1373g1 c1373g1B = S0.b(aVar, this.f13043a, surfaces);
        List<InterfaceC1370f1> list = c1373g1B.f12903a;
        if (list.isEmpty()) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Failed to create OutputConfigurations for " + aVar);
            }
            captureSessionState.a();
            return R0.a.C0168a.f12722a;
        }
        List<androidx.camera.camera2.pipe.p.a> list2 = aVar.f12445d;
        if (list2 == null) {
            zP0 = cameraDevice.k(list, captureSessionState);
        } else {
            androidx.camera.camera2.pipe.s.a aVar2 = (androidx.camera.camera2.pipe.s.a) CollectionsKt.Z(((androidx.camera.camera2.pipe.p.a) CollectionsKt.Z(list2)).f13356a.f13292a);
            zP0 = cameraDevice.P0(new C1361c1(aVar2.f13367a.getWidth(), aVar2.f13367a.getHeight(), aVar2.f13368b), list, captureSessionState);
        }
        if (zP0) {
            return new R0.a.b(p174kotlin.collections.I.f(), c1373g1B.f12906d);
        }
        G.i.f2339a.getClass();
        if (G.i.f2342d) {
            Log.w("CXCP", "Failed to create capture session from " + cameraDevice + " for " + captureSessionState + '!');
        }
        captureSessionState.a();
        return R0.a.C0168a.f12722a;
    }
}
