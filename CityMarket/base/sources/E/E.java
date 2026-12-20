package E;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Requests.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LE/E;", "", "Landroidx/camera/camera2/pipe/media/o;", "image", "LE/x;", "frameInfo", "<init>", "(Landroidx/camera/camera2/pipe/media/o;LE/x;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.media.o f1330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final x f1331b;

    public E(@NotNull androidx.camera.camera2.pipe.media.o image, @NotNull x frameInfo) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(frameInfo, "frameInfo");
        this.f1330a = image;
        this.f1331b = frameInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final androidx.camera.camera2.pipe.media.o getF1330a() {
        return this.f1330a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return Intrinsics.a(this.f1330a, e10.f1330a) && Intrinsics.a(this.f1331b, e10.f1331b);
    }

    public final int hashCode() {
        return this.f1331b.hashCode() + (this.f1330a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "InputRequest(image=" + this.f1330a + ", frameInfo=" + this.f1331b + ')';
    }
}
