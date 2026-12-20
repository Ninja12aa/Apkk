package U9;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteFeatureFlags.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\bB\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"LU9/q;", "", "", "", "enabledKeys", "metadataJson", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "a", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<String> f8378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f8379b;

    /* JADX INFO: compiled from: RemoteFeatureFlags.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LU9/q$a;", "", "<init>", "()V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
        new q(EmptyList.f31207a, null);
    }

    public q(@NotNull List<String> enabledKeys, @Nullable String str) {
        Intrinsics.checkNotNullParameter(enabledKeys, "enabledKeys");
        this.f8378a = enabledKeys;
        this.f8379b = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.a(this.f8378a, qVar.f8378a) && Intrinsics.a(this.f8379b, qVar.f8379b);
    }

    public final int hashCode() {
        int iHashCode = this.f8378a.hashCode() * 31;
        String str = this.f8379b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RemoteFeatureFlagsResult(enabledKeys=");
        sb2.append(this.f8378a);
        sb2.append(", metadataJson=");
        return p183l7.h.h(sb2, this.f8379b, ')');
    }
}
