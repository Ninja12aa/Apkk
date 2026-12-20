package Y7;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionEvent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LY7/z;", "", "", "processName", "", "pid", "importance", "", "isDefaultProcess", "<init>", "(Ljava/lang/String;IIZ)V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f10093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f10096d;

    public z(@NotNull String processName, int i10, int i11, boolean z10) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        this.f10093a = processName;
        this.f10094b = i10;
        this.f10095c = i11;
        this.f10096d = z10;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.a(this.f10093a, zVar.f10093a) && this.f10094b == zVar.f10094b && this.f10095c == zVar.f10095c && this.f10096d == zVar.f10096d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f10096d) + p183l7.h.e(this.f10095c, p183l7.h.e(this.f10094b, this.f10093a.hashCode() * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessDetails(processName=");
        sb2.append(this.f10093a);
        sb2.append(", pid=");
        sb2.append(this.f10094b);
        sb2.append(", importance=");
        sb2.append(this.f10095c);
        sb2.append(", isDefaultProcess=");
        return p183l7.i.j(sb2, this.f10096d, ')');
    }
}
