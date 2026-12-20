package androidx.camera.camera2.pipe.compat;

import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureSessionFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/pipe/compat/p;", "Landroidx/camera/camera2/pipe/compat/R0;", "LH/y;", "streamGraph", "LG/y;", "threads", "<init>", "(LH/y;LG/y;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1390p implements R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final H.y f13033a;

    public C1390p(@NotNull H.y streamGraph, @NotNull G.y threads) {
        Intrinsics.checkNotNullParameter(streamGraph, "streamGraph");
        Intrinsics.checkNotNullParameter(threads, "threads");
        this.f13033a = streamGraph;
    }

    @Override // androidx.camera.camera2.pipe.compat.R0
    @NotNull
    public final R0.a a(@NotNull E0 cameraDevice, @NotNull Map<E.Q, ? extends Surface> surfaces, @NotNull CaptureSessionState captureSessionState) throws Exception {
        Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
        Intrinsics.checkNotNullParameter(surfaces, "surfaces");
        Intrinsics.checkNotNullParameter(captureSessionState, "captureSessionState");
        ArrayList arrayList = new ArrayList(surfaces.size());
        Iterator<Map.Entry<E.Q, ? extends Surface>> it = surfaces.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        if (cameraDevice.q0(arrayList, captureSessionState)) {
            return new R0.a.b(p174kotlin.collections.I.f(), S0.a(surfaces, this.f13033a));
        }
        G.i.f2339a.getClass();
        if (G.i.f2342d) {
            Log.w("CXCP", "Failed to create ConstrainedHighSpeedCaptureSession from " + cameraDevice + " for " + captureSessionState + '!');
        }
        captureSessionState.a();
        return R0.a.C0168a.f12722a;
    }
}
