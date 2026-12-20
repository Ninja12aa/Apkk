package R3;

import B.l;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: Message.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\u000bHÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010!J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fHÆ\u0003J\u0017\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011HÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000fHÆ\u0003J¸\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00112\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020<HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b#\u0010!R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%¨\u0006>"}, d2 = {"Lcom/emarsys/mobileengage/api/inbox/Message;", "", "id", "", "campaignId", "collapseId", "title", "body", "imageUrl", "imageAltText", "receivedAt", "", "updatedAt", "expiresAt", "tags", "", "properties", "", "actions", "Lcom/emarsys/mobileengage/api/action/ActionModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/util/Map;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getCampaignId", "getCollapseId", "getTitle", "getBody", "getImageUrl", "getImageAltText", "getReceivedAt", "()J", "getUpdatedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getExpiresAt", "getTags", "()Ljava/util/List;", "getProperties", "()Ljava/util/Map;", "getActions", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/util/Map;Ljava/util/List;)Lcom/emarsys/mobileengage/api/inbox/Message;", "equals", "", "other", "hashCode", "", "toString", "mobile-engage-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f6468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f6469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f6470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f6471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f6472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f6473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f6474g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f6475h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final Long f6476i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final Long f6477j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final List<String> f6478k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final Map<String, String> f6479l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final List<O3.a> f6480m;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull String id2, @NotNull String campaignId, @Nullable String str, @NotNull String title, @NotNull String body, @Nullable String str2, @Nullable String str3, long j10, @Nullable Long l9, @Nullable Long l10, @Nullable List<String> list, @Nullable Map<String, String> map, @Nullable List<? extends O3.a> list2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        this.f6468a = id2;
        this.f6469b = campaignId;
        this.f6470c = str;
        this.f6471d = title;
        this.f6472e = body;
        this.f6473f = str2;
        this.f6474g = str3;
        this.f6475h = j10;
        this.f6476i = l9;
        this.f6477j = l10;
        this.f6478k = list;
        this.f6479l = map;
        this.f6480m = list2;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof b)) {
            return false;
        }
        b bVar = (b) other;
        return Intrinsics.a(this.f6468a, bVar.f6468a) && Intrinsics.a(this.f6469b, bVar.f6469b) && Intrinsics.a(this.f6470c, bVar.f6470c) && Intrinsics.a(this.f6471d, bVar.f6471d) && Intrinsics.a(this.f6472e, bVar.f6472e) && Intrinsics.a(this.f6473f, bVar.f6473f) && Intrinsics.a(this.f6474g, bVar.f6474g) && this.f6475h == bVar.f6475h && Intrinsics.a(this.f6476i, bVar.f6476i) && Intrinsics.a(this.f6477j, bVar.f6477j) && Intrinsics.a(this.f6478k, bVar.f6478k) && Intrinsics.a(this.f6479l, bVar.f6479l) && Intrinsics.a(this.f6480m, bVar.f6480m);
    }

    public final int hashCode() {
        int iA = i.a(this.f6468a.hashCode() * 31, 31, this.f6469b);
        String str = this.f6470c;
        int iA2 = i.a(i.a((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.f6471d), 31, this.f6472e);
        String str2 = this.f6473f;
        int iHashCode = (iA2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f6474g;
        int iH = l.h(this.f6475h, (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        Long l9 = this.f6476i;
        int iHashCode2 = (iH + (l9 == null ? 0 : l9.hashCode())) * 31;
        Long l10 = this.f6477j;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        List<String> list = this.f6478k;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, String> map = this.f6479l;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        List<O3.a> list2 = this.f6480m;
        return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "Message(id=" + this.f6468a + ", campaignId=" + this.f6469b + ", collapseId=" + this.f6470c + ", title=" + this.f6471d + ", body=" + this.f6472e + ", imageUrl=" + this.f6473f + ", imageAltText=" + this.f6474g + ", receivedAt=" + this.f6475h + ", updatedAt=" + this.f6476i + ", expiresAt=" + this.f6477j + ", tags=" + this.f6478k + ", properties=" + this.f6479l + ", actions=" + this.f6480m + ")";
    }
}
