package O;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurfaceStreamSpecQueryResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0016\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LO/p0;", "", "", "Landroidx/camera/core/impl/v;", "Landroidx/camera/core/impl/u;", "useCaseStreamSpecs", "Landroidx/camera/core/impl/b;", "attachedSurfaceStreamSpecs", "", "maxSupportedFrameRate", "<init>", "(Ljava/util/Map;Ljava/util/Map;I)V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<androidx.camera.core.impl.v<?>, androidx.camera.core.impl.u> f5399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<androidx.camera.core.impl.b, androidx.camera.core.impl.u> f5400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5401c;

    /* JADX WARN: Multi-variable type inference failed */
    public p0(@NotNull Map<androidx.camera.core.impl.v<?>, ? extends androidx.camera.core.impl.u> useCaseStreamSpecs, @NotNull Map<androidx.camera.core.impl.b, ? extends androidx.camera.core.impl.u> attachedSurfaceStreamSpecs, int i10) {
        Intrinsics.checkNotNullParameter(useCaseStreamSpecs, "useCaseStreamSpecs");
        Intrinsics.checkNotNullParameter(attachedSurfaceStreamSpecs, "attachedSurfaceStreamSpecs");
        this.f5399a = useCaseStreamSpecs;
        this.f5400b = attachedSurfaceStreamSpecs;
        this.f5401c = i10;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return Intrinsics.a(this.f5399a, p0Var.f5399a) && Intrinsics.a(this.f5400b, p0Var.f5400b) && this.f5401c == p0Var.f5401c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5401c) + E.z.c(this.f5400b, this.f5399a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SurfaceStreamSpecQueryResult(useCaseStreamSpecs=");
        sb2.append(this.f5399a);
        sb2.append(", attachedSurfaceStreamSpecs=");
        sb2.append(this.f5400b);
        sb2.append(", maxSupportedFrameRate=");
        return androidx.camera.camera2.pipe.internal.j.o(sb2, this.f5401c, ')');
    }
}
