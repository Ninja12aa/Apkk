package B;

import O.l0;
import androidx.camera.camera2.impl.C1326m;
import androidx.camera.camera2.pipe.CameraGraph;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p364x.C;

/* JADX INFO: compiled from: UseCaseCameraConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0011BC\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"LB/t;", "", "Lkotlin/Function1;", "Landroidx/camera/camera2/pipe/CameraGraph$a;", "Landroidx/camera/camera2/pipe/CameraGraph;", "cameraGraphFactory", "Lx/w;", "graphStateToCameraStateAdapter", "Lx/C;", "sessionConfigAdapter", "LO/l0;", "sessionProcessor", "LZc/l;", "Landroidx/camera/camera2/impl/m$a;", "lazyCreationResult", "<init>", "(Lkotlin/jvm/functions/Function1;Lx/w;Lx/C;LO/l0;LZc/l;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f292f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function1<CameraGraph.a, CameraGraph> f293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p364x.w f294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C f295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final l0 f296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final kotlin.l<C1326m.a> f297e;

    /* JADX INFO: compiled from: UseCaseCameraConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LB/t$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t(@NotNull Function1<? super CameraGraph.a, ? extends CameraGraph> cameraGraphFactory, @NotNull p364x.w graphStateToCameraStateAdapter, @NotNull C sessionConfigAdapter, @Nullable l0 l0Var, @NotNull kotlin.l<C1326m.a> lazyCreationResult) {
        Intrinsics.checkNotNullParameter(cameraGraphFactory, "cameraGraphFactory");
        Intrinsics.checkNotNullParameter(graphStateToCameraStateAdapter, "graphStateToCameraStateAdapter");
        Intrinsics.checkNotNullParameter(sessionConfigAdapter, "sessionConfigAdapter");
        Intrinsics.checkNotNullParameter(lazyCreationResult, "lazyCreationResult");
        this.f293a = cameraGraphFactory;
        this.f294b = graphStateToCameraStateAdapter;
        this.f295c = sessionConfigAdapter;
        this.f296d = l0Var;
        this.f297e = lazyCreationResult;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!t.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.d(obj, "null cannot be cast to non-null type androidx.camera.camera2.config.UseCaseCameraConfig");
        t tVar = (t) obj;
        return Intrinsics.a(this.f295c, tVar.f295c) && Intrinsics.a(this.f294b, tVar.f294b) && Intrinsics.a(this.f296d, tVar.f296d);
    }

    public final int hashCode() {
        int iHashCode = (this.f294b.hashCode() + (this.f295c.hashCode() * 31)) * 31;
        l0 l0Var = this.f296d;
        return iHashCode + (l0Var != null ? l0Var.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "UseCaseCameraConfig(cameraGraphFactory=" + this.f293a + ", graphStateToCameraStateAdapter=" + this.f294b + ", sessionConfigAdapter=" + this.f295c + ", sessionProcessor=" + this.f296d + ", lazyCreationResult=" + this.f297e + ')';
    }
}
