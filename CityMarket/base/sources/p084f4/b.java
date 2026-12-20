package p084f4;

import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p246p8.a;

/* JADX INFO: compiled from: InAppMetaData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/emarsys/mobileengage/iam/model/InAppMetaData;", "Ljava/io/Serializable;", "campaignId", "", "sid", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCampaignId", "()Ljava/lang/String;", "getSid", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f27266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f27267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f27268c;

    public b(@NotNull String campaignId, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        this.f27266a = campaignId;
        this.f27267b = str;
        this.f27268c = str2;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof b)) {
            return false;
        }
        b bVar = (b) other;
        return Intrinsics.a(this.f27266a, bVar.f27266a) && Intrinsics.a(this.f27267b, bVar.f27267b) && Intrinsics.a(this.f27268c, bVar.f27268c);
    }

    public final int hashCode() {
        int iHashCode = this.f27266a.hashCode() * 31;
        String str = this.f27267b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f27268c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InAppMetaData(campaignId=");
        sb2.append(this.f27266a);
        sb2.append(", sid=");
        sb2.append(this.f27267b);
        sb2.append(", url=");
        return a.h(this.f27268c, ")", sb2);
    }
}
