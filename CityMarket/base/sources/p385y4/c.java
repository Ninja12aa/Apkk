package p385y4;

import E.z;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: Product.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b:\b\u0086\b\u0018\u00002\u00020\u0001Bû\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\u0017\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\tHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010,J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010I\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u00100J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010O\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0002\u00109J\u008c\u0002\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÆ\u0001¢\u0006\u0002\u0010QJ\u0013\u0010R\u001a\u00020\u00112\b\u0010S\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010T\u001a\u00020\u001cHÖ\u0001J\t\u0010U\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u00101\u001a\u0004\b2\u00100R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010 R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010 R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010 R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010 R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010 R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\n\n\u0002\u0010:\u001a\u0004\b8\u00109¨\u0006V"}, d2 = {"Lcom/emarsys/predict/api/model/Product;", "", "productId", "", "title", "linkUrl", "feature", "cohort", "customFields", "", "imageUrlString", "imageUrl", "Ljava/net/URL;", "zoomImageUrlString", "zoomImageUrl", "categoryPath", "available", "", "productDescription", "price", "", "msrp", "album", "actor", "artist", "author", "brand", "year", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/net/URL;Ljava/lang/String;Ljava/net/URL;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getProductId", "()Ljava/lang/String;", "getTitle", "getLinkUrl", "getFeature", "getCohort", "getCustomFields", "()Ljava/util/Map;", "getImageUrl", "()Ljava/net/URL;", "getZoomImageUrl", "getCategoryPath", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getProductDescription", "getPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getMsrp", "getAlbum", "getActor", "getArtist", "getAuthor", "getBrand", "getYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/net/URL;Ljava/lang/String;Ljava/net/URL;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/emarsys/predict/api/model/Product;", "equals", "other", "hashCode", "toString", "predict-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f37806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f37807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f37808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f37809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f37810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f37811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f37812g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final URL f37813h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final String f37814i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final URL f37815j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final String f37816k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final Boolean f37817l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final String f37818m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public final Float f37819n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final Float f37820o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final String f37821p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final String f37822q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final String f37823r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public final String f37824s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public final String f37825t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public final Integer f37826u;

    public c(@NotNull String productId, @NotNull String title, @NotNull String linkUrl, @NotNull String feature, @NotNull String cohort, @NotNull Map<String, String> customFields, @Nullable String str, @Nullable URL url, @Nullable String str2, @Nullable URL url2, @Nullable String str3, @Nullable Boolean bool, @Nullable String str4, @Nullable Float f10, @Nullable Float f11, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(cohort, "cohort");
        Intrinsics.checkNotNullParameter(customFields, "customFields");
        this.f37806a = productId;
        this.f37807b = title;
        this.f37808c = linkUrl;
        this.f37809d = feature;
        this.f37810e = cohort;
        this.f37811f = customFields;
        this.f37812g = str;
        this.f37813h = url;
        this.f37814i = str2;
        this.f37815j = url2;
        this.f37816k = str3;
        this.f37817l = bool;
        this.f37818m = str4;
        this.f37819n = f10;
        this.f37820o = f11;
        this.f37821p = str5;
        this.f37822q = str6;
        this.f37823r = str7;
        this.f37824s = str8;
        this.f37825t = str9;
        this.f37826u = num;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ c(String str, String str2, String str3, String str4, String str5, Map map, String str6, URL url, String str7, URL url2, String str8, Boolean bool, String str9, Float f10, Float f11, String str10, String str11, String str12, String str13, String str14, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        URL url3;
        URL url4;
        Map linkedHashMap = (i10 & 32) != 0 ? new LinkedHashMap() : map;
        String str15 = (i10 & 64) != 0 ? null : str6;
        if ((i10 & 128) != 0) {
            url3 = str15 != null ? new URL(str15) : null;
        } else {
            url3 = url;
        }
        String str16 = (i10 & 256) != 0 ? null : str7;
        if ((i10 & 512) != 0) {
            url4 = str16 != null ? new URL(str16) : null;
        } else {
            url4 = url2;
        }
        this(str, str2, str3, str4, str5, linkedHashMap, str15, url3, str16, url4, (i10 & 1024) != 0 ? null : str8, (i10 & 2048) != 0 ? null : bool, (i10 & 4096) != 0 ? null : str9, (i10 & Segment.SIZE) != 0 ? null : f10, (i10 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : f11, (32768 & i10) != 0 ? null : str10, (65536 & i10) != 0 ? null : str11, (131072 & i10) != 0 ? null : str12, (262144 & i10) != 0 ? null : str13, (524288 & i10) != 0 ? null : str14, (i10 & 1048576) != 0 ? null : num);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof c)) {
            return false;
        }
        c cVar = (c) other;
        return Intrinsics.a(this.f37806a, cVar.f37806a) && Intrinsics.a(this.f37807b, cVar.f37807b) && Intrinsics.a(this.f37808c, cVar.f37808c) && Intrinsics.a(this.f37809d, cVar.f37809d) && Intrinsics.a(this.f37810e, cVar.f37810e) && Intrinsics.a(this.f37811f, cVar.f37811f) && Intrinsics.a(this.f37812g, cVar.f37812g) && Intrinsics.a(this.f37813h, cVar.f37813h) && Intrinsics.a(this.f37814i, cVar.f37814i) && Intrinsics.a(this.f37815j, cVar.f37815j) && Intrinsics.a(this.f37816k, cVar.f37816k) && Intrinsics.a(this.f37817l, cVar.f37817l) && Intrinsics.a(this.f37818m, cVar.f37818m) && Intrinsics.a(this.f37819n, cVar.f37819n) && Intrinsics.a(this.f37820o, cVar.f37820o) && Intrinsics.a(this.f37821p, cVar.f37821p) && Intrinsics.a(this.f37822q, cVar.f37822q) && Intrinsics.a(this.f37823r, cVar.f37823r) && Intrinsics.a(this.f37824s, cVar.f37824s) && Intrinsics.a(this.f37825t, cVar.f37825t) && Intrinsics.a(this.f37826u, cVar.f37826u);
    }

    public final int hashCode() {
        int iC = z.c(this.f37811f, i.a(i.a(i.a(i.a(this.f37806a.hashCode() * 31, 31, this.f37807b), 31, this.f37808c), 31, this.f37809d), 31, this.f37810e), 31);
        String str = this.f37812g;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        URL url = this.f37813h;
        int iHashCode2 = (iHashCode + (url == null ? 0 : url.hashCode())) * 31;
        String str2 = this.f37814i;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        URL url2 = this.f37815j;
        int iHashCode4 = (iHashCode3 + (url2 == null ? 0 : url2.hashCode())) * 31;
        String str3 = this.f37816k;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.f37817l;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.f37818m;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Float f10 = this.f37819n;
        int iHashCode8 = (iHashCode7 + (f10 == null ? 0 : f10.hashCode())) * 31;
        Float f11 = this.f37820o;
        int iHashCode9 = (iHashCode8 + (f11 == null ? 0 : f11.hashCode())) * 31;
        String str5 = this.f37821p;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f37822q;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f37823r;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f37824s;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f37825t;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num = this.f37826u;
        return iHashCode14 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "Product(productId=" + this.f37806a + ", title=" + this.f37807b + ", linkUrl=" + this.f37808c + ", feature=" + this.f37809d + ", cohort=" + this.f37810e + ", customFields=" + this.f37811f + ", imageUrlString=" + this.f37812g + ", imageUrl=" + this.f37813h + ", zoomImageUrlString=" + this.f37814i + ", zoomImageUrl=" + this.f37815j + ", categoryPath=" + this.f37816k + ", available=" + this.f37817l + ", productDescription=" + this.f37818m + ", price=" + this.f37819n + ", msrp=" + this.f37820o + ", album=" + this.f37821p + ", actor=" + this.f37822q + ", artist=" + this.f37823r + ", author=" + this.f37824s + ", brand=" + this.f37825t + ", year=" + this.f37826u + ")";
    }
}
