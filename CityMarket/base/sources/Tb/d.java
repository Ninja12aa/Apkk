package Tb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExecutorsIvExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001:\u0001\bB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"LTb/d;", "", "", "aliasLabel", "aliasValue", "jwt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f8065d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f8066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f8067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f8068c;

    /* JADX INFO: compiled from: ExecutorsIvExtensions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LTb/d$a;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public d(@NotNull String aliasLabel, @NotNull String aliasValue, @Nullable String str) {
        Intrinsics.checkNotNullParameter(aliasLabel, "aliasLabel");
        Intrinsics.checkNotNullParameter(aliasValue, "aliasValue");
        this.f8066a = aliasLabel;
        this.f8067b = aliasValue;
        this.f8068c = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.a(this.f8066a, dVar.f8066a) && Intrinsics.a(this.f8067b, dVar.f8067b) && Intrinsics.a(this.f8068c, dVar.f8068c);
    }

    public final int hashCode() {
        int iA = p183l7.i.a(this.f8066a.hashCode() * 31, 31, this.f8067b);
        String str = this.f8068c;
        return iA + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IvBackendParams(aliasLabel=");
        sb2.append(this.f8066a);
        sb2.append(", aliasValue=");
        sb2.append(this.f8067b);
        sb2.append(", jwt=");
        return p183l7.h.h(sb2, this.f8068c, ')');
    }
}
