package p282rc;

import Dc.a;
import E.z;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;
import p183l7.i;

/* JADX INFO: compiled from: ConstructorIoConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B£\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b0\u0006\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lrc/c;", "", "", "apiKey", "serviceUrl", "quizzesServiceUrl", "", "segments", "Lkotlin/Pair;", "testCells", "", "", "autocompleteResultCount", "defaultItemSection", "servicePort", "serviceScheme", "defaultAnalyticsTags", "mediaServiceUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;ILjava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f35690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f35691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f35692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<String> f35693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<Pair<String, String>> f35694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Map<String, Integer> f35695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f35696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f35697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final String f35698i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f35699j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final String f35700k;

    public c(@NotNull String apiKey, @NotNull String serviceUrl, @NotNull String quizzesServiceUrl, @NotNull List<String> segments, @NotNull List<Pair<String, String>> testCells, @NotNull Map<String, Integer> autocompleteResultCount, @NotNull String defaultItemSection, int i10, @NotNull String serviceScheme, @NotNull Map<String, String> defaultAnalyticsTags, @NotNull String mediaServiceUrl) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(serviceUrl, "serviceUrl");
        Intrinsics.checkNotNullParameter(quizzesServiceUrl, "quizzesServiceUrl");
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(testCells, "testCells");
        Intrinsics.checkNotNullParameter(autocompleteResultCount, "autocompleteResultCount");
        Intrinsics.checkNotNullParameter(defaultItemSection, "defaultItemSection");
        Intrinsics.checkNotNullParameter(serviceScheme, "serviceScheme");
        Intrinsics.checkNotNullParameter(defaultAnalyticsTags, "defaultAnalyticsTags");
        Intrinsics.checkNotNullParameter(mediaServiceUrl, "mediaServiceUrl");
        this.f35690a = apiKey;
        this.f35691b = serviceUrl;
        this.f35692c = quizzesServiceUrl;
        this.f35693d = segments;
        this.f35694e = testCells;
        this.f35695f = autocompleteResultCount;
        this.f35696g = defaultItemSection;
        this.f35697h = i10;
        this.f35698i = serviceScheme;
        this.f35699j = defaultAnalyticsTags;
        this.f35700k = mediaServiceUrl;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(String str, String str2, String str3, List list, List list2, Map map, String str4, int i10, String str5, Map map2, String str6, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        int i12;
        String str7 = (i11 & 2) != 0 ? "ac.cnstrc.com" : str2;
        String str8 = (i11 & 4) != 0 ? "quizzes.cnstrc.com" : str3;
        List list3 = (i11 & 8) != 0 ? EmptyList.f31207a : list;
        List list4 = (i11 & 16) != 0 ? EmptyList.f31207a : list2;
        Map mapH = (i11 & 32) != 0 ? I.h(new Pair("Search Suggestions", 10), new Pair("Products", 0)) : map;
        String str9 = (i11 & 64) == 0 ? str4 : "Products";
        if ((i11 & 128) != 0) {
            i12 = 443;
            Intrinsics.checkNotNullExpressionValue(443, "SERVICE_PORT");
        } else {
            i12 = i10;
        }
        this(str, str7, str8, list3, list4, mapH, str9, i12, (i11 & 256) != 0 ? "https" : str5, (i11 & 512) != 0 ? I.f() : map2, (i11 & 1024) != 0 ? "behavior.media-cnstrc.com" : str6);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.a(this.f35690a, cVar.f35690a) && Intrinsics.a(this.f35691b, cVar.f35691b) && Intrinsics.a(this.f35692c, cVar.f35692c) && Intrinsics.a(this.f35693d, cVar.f35693d) && Intrinsics.a(this.f35694e, cVar.f35694e) && Intrinsics.a(this.f35695f, cVar.f35695f) && Intrinsics.a(this.f35696g, cVar.f35696g) && this.f35697h == cVar.f35697h && Intrinsics.a(this.f35698i, cVar.f35698i) && Intrinsics.a(this.f35699j, cVar.f35699j) && Intrinsics.a(this.f35700k, cVar.f35700k);
    }

    public final int hashCode() {
        return this.f35700k.hashCode() + z.c(this.f35699j, i.a(h.e(this.f35697h, i.a(z.c(this.f35695f, a.h(a.h(i.a(i.a(this.f35690a.hashCode() * 31, 31, this.f35691b), 31, this.f35692c), 31, this.f35693d), 31, this.f35694e), 31), 31, this.f35696g), 31), 31, this.f35698i), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ConstructorIoConfig(apiKey=");
        sb2.append(this.f35690a);
        sb2.append(", serviceUrl=");
        sb2.append(this.f35691b);
        sb2.append(", quizzesServiceUrl=");
        sb2.append(this.f35692c);
        sb2.append(", segments=");
        sb2.append(this.f35693d);
        sb2.append(", testCells=");
        sb2.append(this.f35694e);
        sb2.append(", autocompleteResultCount=");
        sb2.append(this.f35695f);
        sb2.append(", defaultItemSection=");
        sb2.append(this.f35696g);
        sb2.append(", servicePort=");
        sb2.append(this.f35697h);
        sb2.append(", serviceScheme=");
        sb2.append(this.f35698i);
        sb2.append(", defaultAnalyticsTags=");
        sb2.append(this.f35699j);
        sb2.append(", mediaServiceUrl=");
        return p246p8.a.h(this.f35700k, ")", sb2);
    }
}
