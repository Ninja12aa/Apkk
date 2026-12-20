package p364x;

import E.B;
import E.C;
import androidx.camera.camera2.pipe.CameraGraph;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GraphStateToCameraStateAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lx/w;", "LE/C;", "Lx/l;", "cameraStateAdapter", "<init>", "(Lx/l;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final l f37289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CameraGraph f37290b;

    public w(@NotNull l cameraStateAdapter) {
        Intrinsics.checkNotNullParameter(cameraStateAdapter, "cameraStateAdapter");
        this.f37289a = cameraStateAdapter;
    }

    @Override // E.C
    public final void a() {
        this.f37289a.b(f(), B.d.f1324b);
    }

    @Override // E.C
    public final void b() {
        this.f37289a.b(f(), B.e.f1325b);
    }

    @Override // E.C
    public final void c(@NotNull B.a graphStateError) {
        Intrinsics.checkNotNullParameter(graphStateError, "graphStateError");
        this.f37289a.b(f(), graphStateError);
    }

    @Override // E.C
    public final void d() {
        this.f37289a.b(f(), B.c.f1323b);
    }

    @Override // E.C
    public final void e() {
        this.f37289a.b(f(), B.b.f1322b);
    }

    @NotNull
    public final CameraGraph f() {
        CameraGraph cameraGraph = this.f37290b;
        if (cameraGraph != null) {
            return cameraGraph;
        }
        Intrinsics.l("cameraGraph");
        throw null;
    }
}
