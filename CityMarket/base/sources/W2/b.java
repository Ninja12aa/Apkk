package W2;

import B.l;
import E.z;
import android.net.Uri;
import com.emarsys.core.request.model.RequestMethod;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.Serializable;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: RequestModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001:\u0001#Bg\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\bH\u0096\u0002J\b\u0010!\u001a\u00020\"H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\f\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0014\u0010\r\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006$"}, d2 = {"Lcom/emarsys/core/request/model/RequestModel;", "Ljava/io/Serializable;", "urlStr", "", Constants.METHOD, "Lcom/emarsys/core/request/model/RequestMethod;", "payload", "", "", "headers", Constants.TIMESTAMP, "", "ttl", "id", "url", "Ljava/net/URL;", "<init>", "(Ljava/lang/String;Lcom/emarsys/core/request/model/RequestMethod;Ljava/util/Map;Ljava/util/Map;JJLjava/lang/String;Ljava/net/URL;)V", "getMethod", "()Lcom/emarsys/core/request/model/RequestMethod;", "getPayload", "()Ljava/util/Map;", "getHeaders", "getTimestamp", "()J", "getTtl", "getId", "()Ljava/lang/String;", "getUrl", "()Ljava/net/URL;", "equals", "", "other", "hashCode", "", "Builder", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final RequestMethod f8812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Map<String, Object> f8813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f8814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f8815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f8816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f8817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final URL f8818g;

    /* JADX INFO: compiled from: RequestModel.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0010\b\u0016\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010,\u001a\u00020\u00002\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0018H\u0016J\u0010\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001e\u0010\u0017\u001a\u00020\u00002\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0018H\u0016J\u001c\u0010\u001d\u001a\u00020\u00002\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0018H\u0016J\u0010\u0010&\u001a\u00020\u00002\u0006\u0010&\u001a\u00020!H\u0016J\b\u0010/\u001a\u00020\tH\u0016J\u0006\u00100\u001a\u00020\fR\u001a\u0010\u000b\u001a\u00020\fX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0018X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR&\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0018X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u001a\u0010 \u001a\u00020!X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020!X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R\u001a\u0010)\u001a\u00020\fX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u000e\"\u0004\b+\u0010\u0010R(\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0018X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001c¨\u00061"}, d2 = {"Lcom/emarsys/core/request/model/RequestModel$Builder;", "", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "uuidProvider", "Lcom/emarsys/core/provider/uuid/UUIDProvider;", "<init>", "(Lcom/emarsys/core/provider/timestamp/TimestampProvider;Lcom/emarsys/core/provider/uuid/UUIDProvider;)V", "requestModel", "Lcom/emarsys/core/request/model/RequestModel;", "(Lcom/emarsys/core/request/model/RequestModel;)V", "url", "", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", Constants.METHOD, "Lcom/emarsys/core/request/model/RequestMethod;", "getMethod", "()Lcom/emarsys/core/request/model/RequestMethod;", "setMethod", "(Lcom/emarsys/core/request/model/RequestMethod;)V", "payload", "", "getPayload", "()Ljava/util/Map;", "setPayload", "(Ljava/util/Map;)V", "headers", "getHeaders", "setHeaders", Constants.TIMESTAMP, "", "getTimestamp", "()J", "setTimestamp", "(J)V", "ttl", "getTtl", "setTtl", "id", "getId", "setId", "queryParams", "getQueryParams", "setQueryParams", "build", "buildUrl", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f8819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public RequestMethod f8820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public Map<String, ? extends Object> f8821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public Map<String, String> f8822d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f8823e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f8824f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public final String f8825g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public HashMap f8826h;

        public a(@NotNull Q2.a timestampProvider, @NotNull R2.a uuidProvider) {
            Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
            Intrinsics.checkNotNullParameter(uuidProvider, "uuidProvider");
            this.f8820b = RequestMethod.POST;
            this.f8822d = I.f();
            this.f8824f = Long.MAX_VALUE;
            timestampProvider.getClass();
            this.f8823e = System.currentTimeMillis();
            uuidProvider.getClass();
            String strA = R2.a.a();
            Intrinsics.checkNotNullExpressionValue(strA, "provideId(...)");
            this.f8825g = strA;
        }

        public a(@NotNull b requestModel) {
            Intrinsics.checkNotNullParameter(requestModel, "requestModel");
            this.f8820b = RequestMethod.POST;
            this.f8822d = I.f();
            this.f8824f = Long.MAX_VALUE;
            p051d3.b.b(requestModel, "RequestModel must not be null!");
            String string = requestModel.f8818g.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Intrinsics.checkNotNullParameter(string, "<set-?>");
            this.f8819a = string;
            this.f8820b = requestModel.f8812a;
            this.f8821c = requestModel.f8813b;
            this.f8822d = requestModel.f8814c;
            this.f8823e = requestModel.f8815d;
            this.f8824f = requestModel.f8816e;
            this.f8825g = requestModel.f8817f;
        }

        @NotNull
        public b a() {
            return new b(b(), this.f8820b, this.f8821c, this.f8822d, this.f8823e, this.f8824f, this.f8825g, null, 128, null);
        }

        @NotNull
        public final String b() {
            String str = this.f8819a;
            if (str == null) {
                Intrinsics.l("url");
                throw null;
            }
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            HashMap map = this.f8826h;
            if (map != null && !map.isEmpty()) {
                HashMap map2 = this.f8826h;
                Intrinsics.c(map2);
                for (String str2 : map2.keySet()) {
                    HashMap map3 = this.f8826h;
                    Intrinsics.c(map3);
                    builderBuildUpon.appendQueryParameter(str2, (String) map3.get(str2));
                }
            }
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        @NotNull
        public a c(@NotNull RequestMethod method) {
            Intrinsics.checkNotNullParameter(method, "method");
            this.f8820b = method;
            return this;
        }

        @NotNull
        public a d(@NotNull Map<String, ? extends Object> payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.f8821c = payload;
            return this;
        }

        @NotNull
        public a e(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(url, "<set-?>");
            this.f8819a = url;
            return this;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(@NotNull String urlStr, @NotNull RequestMethod method, @Nullable Map<String, ? extends Object> map, @NotNull Map<String, String> headers, long j10, long j11, @NotNull String id2) {
        this(urlStr, method, map, headers, j10, j11, id2, null, 128, null);
        Intrinsics.checkNotNullParameter(urlStr, "urlStr");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(id2, "id");
    }

    public b(@NotNull String urlStr, @NotNull RequestMethod method, @Nullable Map<String, ? extends Object> map, @NotNull Map<String, String> headers, long j10, long j11, @NotNull String id2, @NotNull URL url) {
        Intrinsics.checkNotNullParameter(urlStr, "urlStr");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f8812a = method;
        this.f8813b = map;
        this.f8814c = headers;
        this.f8815d = j10;
        this.f8816e = j11;
        this.f8817f = id2;
        this.f8818g = url;
    }

    public /* synthetic */ b(String str, RequestMethod requestMethod, Map map, Map map2, long j10, long j11, String str2, URL url, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, requestMethod, map, map2, j10, j11, str2, (i10 & 128) != 0 ? new URL(str) : url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!getClass().equals(other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.d(other, "null cannot be cast to non-null type com.emarsys.core.request.model.RequestModel");
        b bVar = (b) other;
        return this.f8812a == bVar.f8812a && Intrinsics.a(this.f8813b, bVar.f8813b) && Intrinsics.a(this.f8814c, bVar.f8814c) && this.f8815d == bVar.f8815d && this.f8816e == bVar.f8816e && Intrinsics.a(this.f8817f, bVar.f8817f) && Intrinsics.a(this.f8818g, bVar.f8818g);
    }

    public int hashCode() {
        int iHashCode = this.f8812a.hashCode() * 31;
        Map<String, Object> map = this.f8813b;
        return this.f8818g.hashCode() + i.a(l.h(this.f8816e, l.h(this.f8815d, z.c(this.f8814c, (iHashCode + (map != null ? map.hashCode() : 0)) * 31, 31), 31), 31), 31, this.f8817f);
    }
}
