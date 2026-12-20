package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.params.InputConfiguration;
import android.util.Log;
import android.view.Surface;
import androidx.camera.camera2.pipe.CameraGraph;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureSessionFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/compat/q;", "Landroidx/camera/camera2/pipe/compat/R0;", "LG/y;", "threads", "LH/y;", "streamGraph", "Landroidx/camera/camera2/pipe/CameraGraph$a;", "graphConfig", "<init>", "(LG/y;LH/y;Landroidx/camera/camera2/pipe/CameraGraph$a;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1392q implements R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final H.y f13035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CameraGraph.a f13036b;

    public C1392q(@NotNull G.y threads, @NotNull H.y streamGraph, @NotNull CameraGraph.a graphConfig) {
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(streamGraph, "streamGraph");
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        this.f13035a = streamGraph;
        this.f13036b = graphConfig;
    }

    @Override // androidx.camera.camera2.pipe.compat.R0
    @NotNull
    public final R0.a a(@NotNull E0 cameraDevice, @NotNull Map<E.Q, ? extends Surface> surfaces, @NotNull CaptureSessionState captureSessionState) throws Exception {
        Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
        Intrinsics.checkNotNullParameter(surfaces, "surfaces");
        Intrinsics.checkNotNullParameter(captureSessionState, "captureSessionState");
        List<androidx.camera.camera2.pipe.p.a> list = this.f13036b.f12445d;
        if (list != null) {
            androidx.camera.camera2.pipe.s.a aVar = (androidx.camera.camera2.pipe.s.a) CollectionsKt.Z(((androidx.camera.camera2.pipe.p.a) CollectionsKt.Z(list)).f13356a.f13292a);
            InputConfiguration inputConfiguration = new InputConfiguration(aVar.f13367a.getWidth(), aVar.f13367a.getHeight(), aVar.f13368b);
            ArrayList arrayList = new ArrayList(surfaces.size());
            Iterator<Map.Entry<E.Q, ? extends Surface>> it = surfaces.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getValue());
            }
            if (!cameraDevice.F0(inputConfiguration, arrayList, captureSessionState)) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to create reprocessable captures session from " + cameraDevice + " for " + captureSessionState + '!');
                }
                captureSessionState.a();
                return R0.a.C0168a.f12722a;
            }
        } else {
            ArrayList arrayList2 = new ArrayList(surfaces.size());
            Iterator<Map.Entry<E.Q, ? extends Surface>> it2 = surfaces.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next().getValue());
            }
            if (!cameraDevice.L(arrayList2, captureSessionState)) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to create captures session from " + cameraDevice + " for " + captureSessionState + '!');
                }
                captureSessionState.a();
                return R0.a.C0168a.f12722a;
            }
        }
        return new R0.a.b(p174kotlin.collections.I.f(), S0.a(surfaces, this.f13035a));
    }
}
