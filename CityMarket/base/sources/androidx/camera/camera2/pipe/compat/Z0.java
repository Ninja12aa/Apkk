package androidx.camera.camera2.pipe.compat;

import io.flutter.plugins.firebase.crashlytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtensionRequestFailure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/camera/camera2/pipe/compat/Z0;", "LE/K;", "LE/L;", "requestMetadata", "", "wasImageCaptured", "LE/A;", "frameNumber", "", Constants.REASON, "<init>", "(LE/L;ZJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Z0 implements E.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final E.L f12779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f12781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12782d;

    private Z0(E.L requestMetadata, boolean z10, long j10, int i10) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        this.f12779a = requestMetadata;
        this.f12780b = z10;
        this.f12781c = j10;
        this.f12782d = i10;
    }

    public /* synthetic */ Z0(E.L l9, boolean z10, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(l9, z10, j10, i10);
    }

    @Override // E.K
    /* JADX INFO: renamed from: E, reason: from getter */
    public final int getF12929c() {
        return this.f12782d;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z0)) {
            return false;
        }
        Z0 z10 = (Z0) obj;
        return Intrinsics.a(this.f12779a, z10.f12779a) && this.f12780b == z10.f12780b && this.f12781c == z10.f12781c && this.f12782d == z10.f12782d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12782d) + B.l.h(this.f12781c, p183l7.h.f(this.f12779a.hashCode() * 31, 31, this.f12780b), 31);
    }

    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return null;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ExtensionRequestFailure(requestMetadata=");
        sb2.append(this.f12779a);
        sb2.append(", wasImageCaptured=");
        sb2.append(this.f12780b);
        sb2.append(", frameNumber=");
        sb2.append((Object) E.A.b(this.f12781c));
        sb2.append(", reason=");
        return androidx.camera.camera2.pipe.internal.j.o(sb2, this.f12782d, ')');
    }

    @Override // E.K
    /* JADX INFO: renamed from: w, reason: from getter */
    public final boolean getF12930d() {
        return this.f12780b;
    }
}
