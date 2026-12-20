package V1;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemIdInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LV1/h;", "", "", "workSpecId", "", "generation", "systemId", "<init>", "(Ljava/lang/String;II)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f8429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8431c;

    public h(@NotNull String workSpecId, int i10, int i11) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        this.f8429a = workSpecId;
        this.f8430b = i10;
        this.f8431c = i11;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.a(this.f8429a, hVar.f8429a) && this.f8430b == hVar.f8430b && this.f8431c == hVar.f8431c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8431c) + p183l7.h.e(this.f8430b, this.f8429a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SystemIdInfo(workSpecId=");
        sb2.append(this.f8429a);
        sb2.append(", generation=");
        sb2.append(this.f8430b);
        sb2.append(", systemId=");
        return androidx.camera.camera2.pipe.internal.j.o(sb2, this.f8431c, ')');
    }
}
