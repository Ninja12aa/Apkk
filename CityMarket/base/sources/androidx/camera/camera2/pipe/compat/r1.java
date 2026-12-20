package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;

/* JADX INFO: compiled from: Camera2DeviceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/compat/r1;", "Landroidx/camera/camera2/pipe/compat/I0;", "LE/p;", "activeCameraId", "<init>", "(Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r1 extends I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f13049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C3304t f13050b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private r1(String activeCameraId) {
        super(null);
        Intrinsics.checkNotNullParameter(activeCameraId, "activeCameraId");
        this.f13049a = activeCameraId;
        this.f13050b = C3279g.b();
    }

    public /* synthetic */ r1(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String toString() {
        return "RequestCloseById(" + ((Object) C0575p.c(this.f13049a)) + ')';
    }
}
