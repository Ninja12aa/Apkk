package androidx.camera.camera2.pipe;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Frames.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\tB%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/r;", "", "", "past", "future", "Landroidx/camera/camera2/pipe/r$b;", "transformFn", "<init>", "(IILandroidx/camera/camera2/pipe/r$b;)V", "b", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final b f13365c;

    /* JADX INFO: compiled from: Frames.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/camera/camera2/pipe/r$a", "Landroidx/camera/camera2/pipe/r$b;", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements b {
    }

    /* JADX INFO: compiled from: Frames.kt */
    public interface b {
    }

    public r() {
        this(0, 0, null, 7, null);
    }

    public r(int i10, int i11, @NotNull b transformFn) {
        Intrinsics.checkNotNullParameter(transformFn, "transformFn");
        this.f13363a = i10;
        this.f13364b = i11;
        this.f13365c = transformFn;
        if (i10 < 0) {
            throw new IllegalStateException("Check failed.");
        }
        if (i11 < 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public /* synthetic */ r(int i10, int i11, b bVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? new a() : bVar);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f13363a == rVar.f13363a && this.f13364b == rVar.f13364b && Intrinsics.a(this.f13365c, rVar.f13365c);
    }

    public final int hashCode() {
        return this.f13365c.hashCode() + p183l7.h.e(this.f13364b, Integer.hashCode(this.f13363a) * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "MetadataTransform(past=" + this.f13363a + ", future=" + this.f13364b + ", transformFn=" + this.f13365c + ')';
    }
}
