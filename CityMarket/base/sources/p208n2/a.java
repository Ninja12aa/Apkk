package p208n2;

import com.emarsys.common.feature.InnerFeature;
import com.emarsys.core.util.log.LogLevel;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0017\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rHÆ\u0003J\u0081\u0001\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rHÆ\u0001J\u0013\u0010(\u001a\u00020\u000f2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/emarsys/config/model/RemoteConfig;", "", "eventServiceUrl", "", "clientServiceUrl", "predictServiceUrl", "mobileEngageV2ServiceUrl", "deepLinkServiceUrl", "inboxServiceUrl", "messageInboxServiceUrl", "logLevel", "Lcom/emarsys/core/util/log/LogLevel;", "features", "", "Lcom/emarsys/common/feature/InnerFeature;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/emarsys/core/util/log/LogLevel;Ljava/util/Map;)V", "getEventServiceUrl", "()Ljava/lang/String;", "getClientServiceUrl", "getPredictServiceUrl", "getMobileEngageV2ServiceUrl", "getDeepLinkServiceUrl", "getInboxServiceUrl", "getMessageInboxServiceUrl", "getLogLevel", "()Lcom/emarsys/core/util/log/LogLevel;", "getFeatures", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "emarsys_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f33557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f33558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f33559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f33560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f33561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f33562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f33563g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final LogLevel f33564h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final Map<InnerFeature, Boolean> f33565i;

    public a() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable LogLevel logLevel, @Nullable Map<InnerFeature, Boolean> map) {
        this.f33557a = str;
        this.f33558b = str2;
        this.f33559c = str3;
        this.f33560d = str4;
        this.f33561e = str5;
        this.f33562f = str6;
        this.f33563g = str7;
        this.f33564h = logLevel;
        this.f33565i = map;
    }

    public /* synthetic */ a(String str, String str2, String str3, String str4, String str5, String str6, String str7, LogLevel logLevel, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : logLevel, (i10 & 256) == 0 ? map : null);
    }

    public static a a(a aVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, LogLevel logLevel, HashMap map, int i10) {
        return new a((i10 & 1) != 0 ? aVar.f33557a : str, (i10 & 2) != 0 ? aVar.f33558b : str2, (i10 & 4) != 0 ? aVar.f33559c : str3, (i10 & 8) != 0 ? aVar.f33560d : str4, (i10 & 16) != 0 ? aVar.f33561e : str5, (i10 & 32) != 0 ? aVar.f33562f : str6, (i10 & 64) != 0 ? aVar.f33563g : str7, (i10 & 128) != 0 ? aVar.f33564h : logLevel, (i10 & 256) != 0 ? aVar.f33565i : map);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof a)) {
            return false;
        }
        a aVar = (a) other;
        return Intrinsics.a(this.f33557a, aVar.f33557a) && Intrinsics.a(this.f33558b, aVar.f33558b) && Intrinsics.a(this.f33559c, aVar.f33559c) && Intrinsics.a(this.f33560d, aVar.f33560d) && Intrinsics.a(this.f33561e, aVar.f33561e) && Intrinsics.a(this.f33562f, aVar.f33562f) && Intrinsics.a(this.f33563g, aVar.f33563g) && this.f33564h == aVar.f33564h && Intrinsics.a(this.f33565i, aVar.f33565i);
    }

    public final int hashCode() {
        String str = this.f33557a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f33558b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f33559c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f33560d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f33561e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f33562f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f33563g;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        LogLevel logLevel = this.f33564h;
        int iHashCode8 = (iHashCode7 + (logLevel == null ? 0 : logLevel.hashCode())) * 31;
        Map<InnerFeature, Boolean> map = this.f33565i;
        return iHashCode8 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "RemoteConfig(eventServiceUrl=" + this.f33557a + ", clientServiceUrl=" + this.f33558b + ", predictServiceUrl=" + this.f33559c + ", mobileEngageV2ServiceUrl=" + this.f33560d + ", deepLinkServiceUrl=" + this.f33561e + ", inboxServiceUrl=" + this.f33562f + ", messageInboxServiceUrl=" + this.f33563g + ", logLevel=" + this.f33564h + ", features=" + this.f33565i + ")";
    }
}
