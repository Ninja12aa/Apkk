package p057d9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RywData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ld9/b;", "", "", "rywToken", "", "rywDelay", "<init>", "(Ljava/lang/String;Ljava/lang/Long;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f26575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Long f26576b;

    public b(@NotNull String rywToken, @Nullable Long l9) {
        Intrinsics.checkNotNullParameter(rywToken, "rywToken");
        this.f26575a = rywToken;
        this.f26576b = l9;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.a(this.f26575a, bVar.f26575a) && Intrinsics.a(this.f26576b, bVar.f26576b);
    }

    public final int hashCode() {
        int iHashCode = this.f26575a.hashCode() * 31;
        Long l9 = this.f26576b;
        return iHashCode + (l9 == null ? 0 : l9.hashCode());
    }

    @NotNull
    public final String toString() {
        return "RywData(rywToken=" + this.f26575a + ", rywDelay=" + this.f26576b + ')';
    }
}
