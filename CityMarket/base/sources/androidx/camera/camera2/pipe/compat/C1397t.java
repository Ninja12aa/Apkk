package androidx.camera.camera2.pipe.compat;

import android.util.Log;
import android.view.Surface;
import androidx.camera.camera2.pipe.CameraGraph;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureSessionFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/compat/t;", "Landroidx/camera/camera2/pipe/compat/R0;", "LG/y;", "threads", "Landroidx/camera/camera2/pipe/CameraGraph$a;", "graphConfig", "LH/y;", "streamGraph", "<init>", "(LG/y;Landroidx/camera/camera2/pipe/CameraGraph$a;LH/y;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1397t implements R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final G.y f13058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CameraGraph.a f13059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final H.y f13060c;

    public C1397t(@NotNull G.y threads, @NotNull CameraGraph.a graphConfig, @NotNull H.y streamGraph) {
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        Intrinsics.checkNotNullParameter(streamGraph, "streamGraph");
        this.f13058a = threads;
        this.f13059b = graphConfig;
        this.f13060c = streamGraph;
    }

    @Override // androidx.camera.camera2.pipe.compat.R0
    @NotNull
    public final R0.a a(@NotNull E0 cameraDevice, @NotNull Map<E.Q, ? extends Surface> surfaces, @NotNull CaptureSessionState captureSessionState) throws Exception {
        int i10;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
        Intrinsics.checkNotNullParameter(surfaces, "surfaces");
        Intrinsics.checkNotNullParameter(captureSessionState, "captureSessionState");
        CameraGraph.a aVar = this.f13059b;
        int i11 = aVar.f12449h;
        CameraGraph.d.f12474b.getClass();
        if (CameraGraph.d.a(i11, 0)) {
            i10 = 0;
        } else if (CameraGraph.d.a(i11, CameraGraph.d.f12475c)) {
            i10 = 1;
        } else {
            boolean zA = CameraGraph.d.a(i11, CameraGraph.d.f12476d);
            int i12 = aVar.f12449h;
            if (zA) {
                throw new IllegalArgumentException("Unsupported session mode: " + ((Object) CameraGraph.d.b(i12)));
            }
            i10 = i12;
        }
        C1373g1 c1373g1B = S0.b(aVar, this.f13060c, surfaces);
        if (c1373g1B.f12903a.isEmpty()) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Failed to create OutputConfigurations for " + aVar);
            }
            captureSessionState.a();
            return R0.a.C0168a.f12722a;
        }
        List<androidx.camera.camera2.pipe.p.a> list = aVar.f12445d;
        if (list != null) {
            List<androidx.camera.camera2.pipe.p.a> list2 = list;
            arrayList = new ArrayList(p174kotlin.collections.q.m(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                androidx.camera.camera2.pipe.s.a aVar2 = (androidx.camera.camera2.pipe.s.a) CollectionsKt.Z(((androidx.camera.camera2.pipe.p.a) it.next()).f13356a.f13292a);
                arrayList.add(new C1361c1(aVar2.f13367a.getWidth(), aVar2.f13367a.getHeight(), aVar2.f13368b));
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((C1361c1) it2.next()).f12836c != ((C1361c1) arrayList.get(0)).f12836c) {
                    throw new IllegalStateException("All InputStream.Config objects must have the same format for multi resolution");
                }
            }
        }
        if (cameraDevice.g0(new y1(i10, arrayList, c1373g1B.f12903a, (Executor) this.f13058a.f2399j.getValue(), captureSessionState, aVar.f12447f, aVar.f12448g, aVar.f12459r, null))) {
            return new R0.a.b(c1373g1B.f12904b, c1373g1B.f12906d);
        }
        G.i.f2339a.getClass();
        if (G.i.f2342d) {
            Log.w("CXCP", "Failed to create capture session from " + cameraDevice + " for " + captureSessionState + '!');
        }
        captureSessionState.a();
        return R0.a.C0168a.f12722a;
    }
}
