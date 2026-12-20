package B;

import A.C0521f;
import E.Q;
import O.K;
import androidx.camera.camera2.pipe.CameraGraph;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UseCaseCameraConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BW\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0018\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\u0002\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LB/y;", "", "LYc/a;", "Landroidx/camera/camera2/pipe/CameraGraph;", "cameraGraphProvider", "Lx/l;", "cameraStateAdapter", "Lx/w;", "graphStateToCameraStateAdapter", "", "Landroidx/camera/camera2/pipe/k$a;", "LO/K;", "streamConfigMapProvider", "LE/Q;", "defaultSurfaceToStreamMap", "<init>", "(LYc/a;Lx/l;Lx/w;LYc/a;Ljava/util/Map;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Yc.a<CameraGraph> f306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p364x.l f307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p364x.w f308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Yc.a<Map<androidx.camera.camera2.pipe.k.a, K>> f309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f311f;

    public y(@NotNull Yc.a<CameraGraph> cameraGraphProvider, @NotNull p364x.l cameraStateAdapter, @NotNull p364x.w graphStateToCameraStateAdapter, @NotNull Yc.a<Map<androidx.camera.camera2.pipe.k.a, K>> streamConfigMapProvider, @Nullable Map<K, Q> map) {
        Intrinsics.checkNotNullParameter(cameraGraphProvider, "cameraGraphProvider");
        Intrinsics.checkNotNullParameter(cameraStateAdapter, "cameraStateAdapter");
        Intrinsics.checkNotNullParameter(graphStateToCameraStateAdapter, "graphStateToCameraStateAdapter");
        Intrinsics.checkNotNullParameter(streamConfigMapProvider, "streamConfigMapProvider");
        this.f306a = cameraGraphProvider;
        this.f307b = cameraStateAdapter;
        this.f308c = graphStateToCameraStateAdapter;
        this.f309d = streamConfigMapProvider;
        this.f310e = kotlin.m.b(new C0521f(this, 1));
        this.f311f = kotlin.m.b(new x(0, map, this));
    }

    public /* synthetic */ y(Yc.a aVar, p364x.l lVar, p364x.w wVar, Yc.a aVar2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, lVar, wVar, aVar2, (i10 & 16) != 0 ? null : map);
    }

    @NotNull
    public final CameraGraph a() {
        Object value = this.f310e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CameraGraph) value;
    }

    @NotNull
    public final LinkedHashSet b(@NotNull Collection deferrableSurfaces) {
        Intrinsics.checkNotNullParameter(deferrableSurfaces, "deferrableSurfaces");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = deferrableSurfaces.iterator();
        while (it.hasNext()) {
            Q q10 = (Q) ((Map) this.f311f.getValue()).get((K) it.next());
            if (q10 != null) {
                linkedHashSet.add(Q.a(q10.f1385a));
            }
        }
        return linkedHashSet;
    }
}
