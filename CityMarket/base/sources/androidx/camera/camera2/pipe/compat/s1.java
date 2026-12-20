package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Camera2DeviceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/camera/camera2/pipe/compat/s1;", "Landroidx/camera/camera2/pipe/compat/I0;", "Landroidx/camera/camera2/pipe/compat/G1;", "virtualCamera", "", "LE/p;", "sharedCameraIds", "LH/l;", "graphListener", "", "isPrewarm", "Lkotlin/Function1;", "", "isForegroundObserver", "<init>", "(Landroidx/camera/camera2/pipe/compat/G1;Ljava/util/List;LH/l;ZLkotlin/jvm/functions/Function1;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class s1 extends I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final G1 f13053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<C0575p> f13054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final H.l f13055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Function1<Unit, Boolean> f13057e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public s1(@NotNull G1 virtualCamera, @NotNull List<C0575p> sharedCameraIds, @NotNull H.l graphListener, boolean z10, @NotNull Function1<? super Unit, Boolean> isForegroundObserver) {
        super(null);
        Intrinsics.checkNotNullParameter(virtualCamera, "virtualCamera");
        Intrinsics.checkNotNullParameter(sharedCameraIds, "sharedCameraIds");
        Intrinsics.checkNotNullParameter(graphListener, "graphListener");
        Intrinsics.checkNotNullParameter(isForegroundObserver, "isForegroundObserver");
        this.f13053a = virtualCamera;
        this.f13054b = sharedCameraIds;
        this.f13055c = graphListener;
        this.f13056d = z10;
        this.f13057e = isForegroundObserver;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return Intrinsics.a(this.f13053a, s1Var.f13053a) && Intrinsics.a(this.f13054b, s1Var.f13054b) && Intrinsics.a(this.f13055c, s1Var.f13055c) && this.f13056d == s1Var.f13056d && Intrinsics.a(this.f13057e, s1Var.f13057e);
    }

    public final int hashCode() {
        return this.f13057e.hashCode() + p183l7.h.f((this.f13055c.hashCode() + Dc.a.h(this.f13053a.hashCode() * 31, 31, this.f13054b)) * 31, 31, this.f13056d);
    }

    @NotNull
    public final String toString() {
        return "RequestOpen(virtualCamera=" + this.f13053a + ", sharedCameraIds=" + this.f13054b + ", graphListener=" + this.f13055c + ", isPrewarm=" + this.f13056d + ", isForegroundObserver=" + this.f13057e + ')';
    }
}
