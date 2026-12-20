package androidx.camera.camera2.pipe.compat;

import androidx.camera.camera2.pipe.CameraGraph;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Camera2CaptureSequenceProcessor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/camera/camera2/pipe/compat/B1;", "Landroidx/camera/camera2/pipe/compat/f0;", "LG/y;", "threads", "Landroidx/camera/camera2/pipe/CameraGraph$a;", "graphConfig", "LH/y;", "streamGraph", "Landroidx/camera/camera2/pipe/compat/z0;", "quirks", "LE/S;", "strictMode", "<init>", "(LG/y;Landroidx/camera/camera2/pipe/CameraGraph$a;LH/y;Landroidx/camera/camera2/pipe/compat/z0;LE/S;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class B1 implements InterfaceC1369f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final G.y f12492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CameraGraph.a f12493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final H.y f12494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C1410z0 f12495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final E.S f12496e;

    public B1(@NotNull G.y threads, @NotNull CameraGraph.a graphConfig, @NotNull H.y streamGraph, @NotNull C1410z0 quirks, @NotNull E.S strictMode) {
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        Intrinsics.checkNotNullParameter(streamGraph, "streamGraph");
        Intrinsics.checkNotNullParameter(quirks, "quirks");
        Intrinsics.checkNotNullParameter(strictMode, "strictMode");
        this.f12492a = threads;
        this.f12493b = graphConfig;
        this.f12494c = streamGraph;
        this.f12495d = quirks;
        this.f12496e = strictMode;
    }

    @NotNull
    public final C1363d0 a(@NotNull C0 session, @NotNull Map streamToSurfaceMap, @NotNull Map outputToSurfaceMap) {
        boolean zC;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(streamToSurfaceMap, "streamToSurfaceMap");
        Intrinsics.checkNotNullParameter(outputToSurfaceMap, "outputToSurfaceMap");
        CameraGraph.a graphConfig = this.f12493b;
        int i10 = graphConfig.f12450i;
        C1410z0 c1410z0 = this.f12495d;
        c1410z0.getClass();
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        if (c1410z0.f13122b.f1386a) {
            zC = false;
        } else {
            Boolean bool = graphConfig.f12458q.f12465d;
            if (bool != null) {
                zC = bool.booleanValue();
            } else {
                androidx.camera.camera2.pipe.g.a aVar = androidx.camera.camera2.pipe.g.f13131T2;
                androidx.camera.camera2.pipe.g gVarA = c1410z0.f13121a.a(graphConfig.f12442a);
                aVar.getClass();
                zC = androidx.camera.camera2.pipe.g.a.c(gVarA);
            }
        }
        boolean z10 = zC;
        return new C1363d0(session, this.f12492a, i10, streamToSurfaceMap, outputToSurfaceMap, this.f12494c, this.f12496e, z10, null);
    }
}
