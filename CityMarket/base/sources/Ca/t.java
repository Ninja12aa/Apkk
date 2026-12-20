package Ca;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ILogFileStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LCa/t;", "", "", "id", "", "bytes", "<init>", "(Ljava/lang/String;[B)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final byte[] f1047b;

    public t(@NotNull String id2, @NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.f1046a = id2;
        this.f1047b = bytes;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Intrinsics.a(this.f1046a, tVar.f1046a) && Arrays.equals(this.f1047b, tVar.f1047b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f1047b) + (this.f1046a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "StoredLogFile(id=" + this.f1046a + ", bytes=" + Arrays.toString(this.f1047b) + ')';
    }
}
