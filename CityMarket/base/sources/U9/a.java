package U9;

import io.flutter.plugins.firebase.crashlytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LU9/a;", "", "", Constants.KEY, "", "desiredEnabled", "latchedEnabled", "<init>", "(Ljava/lang/String;ZZ)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f8343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8345c;

    public a(@NotNull String key, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f8343a = key;
        this.f8344b = z10;
        this.f8345c = z11;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f8343a, aVar.f8343a) && this.f8344b == aVar.f8344b && this.f8345c == aVar.f8345c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8345c) + p183l7.h.f(this.f8343a.hashCode() * 31, 31, this.f8344b);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeferredFeatureActivation(key=");
        sb2.append(this.f8343a);
        sb2.append(", desiredEnabled=");
        sb2.append(this.f8344b);
        sb2.append(", latchedEnabled=");
        return p183l7.i.j(sb2, this.f8345c, ')');
    }
}
