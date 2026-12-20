package Ea;

import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CrashRetention.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LEa/a;", "", "", Constants.NAME, "", "lastModifiedMs", "lengthBytes", "<init>", "(Ljava/lang/String;Ljava/lang/Long;J)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Long f1688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1689c;

    public a(@NotNull String name, @Nullable Long l9, long j10) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f1687a = name;
        this.f1688b = l9;
        this.f1689c = j10;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f1687a, aVar.f1687a) && Intrinsics.a(this.f1688b, aVar.f1688b) && this.f1689c == aVar.f1689c;
    }

    public final int hashCode() {
        int iHashCode = this.f1687a.hashCode() * 31;
        Long l9 = this.f1688b;
        return Long.hashCode(this.f1689c) + ((iHashCode + (l9 == null ? 0 : l9.hashCode())) * 31);
    }

    @NotNull
    public final String toString() {
        return "CrashDirEntry(name=" + this.f1687a + ", lastModifiedMs=" + this.f1688b + ", lengthBytes=" + this.f1689c + ')';
    }
}
