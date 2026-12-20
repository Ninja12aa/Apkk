package E9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;

/* JADX INFO: compiled from: OperationMetadata.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LE9/d;", "LE9/f;", "", "onesignalId", "emailSubscriptionId", "smsSubscriptionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f1682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f1683c;

    public d(@NotNull String onesignalId, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(onesignalId, "onesignalId");
        this.f1681a = onesignalId;
        this.f1682b = str;
        this.f1683c = str2;
    }

    public /* synthetic */ d(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.a(this.f1681a, dVar.f1681a) && Intrinsics.a(this.f1682b, dVar.f1682b) && Intrinsics.a(this.f1683c, dVar.f1683c);
    }

    public final int hashCode() {
        int iHashCode = this.f1681a.hashCode() * 31;
        String str = this.f1682b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f1683c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LoginWaitMetadata(onesignalId=");
        sb2.append(this.f1681a);
        sb2.append(", emailSubscriptionId=");
        sb2.append(this.f1682b);
        sb2.append(", smsSubscriptionId=");
        return h.h(sb2, this.f1683c, ')');
    }
}
