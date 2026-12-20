package Z2;

import B.l;
import E.z;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.net.HttpCookie;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: ResponseModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0097\b\u0018\u00002\u00020\u0001:\u00010B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0002\u001a\u00020\u0003H\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u0017\u0010%\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\u0015\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J\t\u0010)\u001a\u00020\u000eHÆ\u0003Jk\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00050\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u0004\u0018\u00010 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u00061"}, d2 = {"Lcom/emarsys/core/response/ResponseModel;", "", HiAnalyticsConstant.HaKey.BI_KEY_RESULT, "", "message", "", "headers", "", "cookies", "Ljava/net/HttpCookie;", "body", Constants.TIMESTAMP, "", "requestModel", "Lcom/emarsys/core/request/model/RequestModel;", "<init>", "(ILjava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;JLcom/emarsys/core/request/model/RequestModel;)V", "getStatusCode", "()I", "getMessage", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/Map;", "getCookies", "getBody", "getTimestamp", "()J", "getRequestModel", "()Lcom/emarsys/core/request/model/RequestModel;", "checkStatusCode", "", "parsedBody", "Lorg/json/JSONObject;", "getParsedBody", "()Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "Builder", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f10164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f10165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<String, HttpCookie> f10166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f10167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f10168f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final W2.b f10169g;

    /* JADX INFO: compiled from: ResponseModel.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\t\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\nJ\"\u0010\u000b\u001a\u00020\u00002\u001a\u0010\u000b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00120\fJ\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\nJ\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0013\u001a\u00020\u0014J2\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\n0\f2\u001c\u0010\u000b\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00120\fJ2\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\f2\u001c\u0010\u000b\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00120\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\n0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/emarsys/core/response/ResponseModel$Builder;", "", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "<init>", "(Lcom/emarsys/core/provider/timestamp/TimestampProvider;)V", HiAnalyticsConstant.HaKey.BI_KEY_RESULT, "", "Ljava/lang/Integer;", "message", "", "headers", "", "cookies", "Ljava/net/HttpCookie;", "body", "requestModel", "Lcom/emarsys/core/request/model/RequestModel;", "", "build", "Lcom/emarsys/core/response/ResponseModel;", "convertHeaders", "extractCookies", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Q2.a f10170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public Integer f10171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public String f10172c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public HashMap f10173d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public HashMap f10174e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public String f10175f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public W2.b f10176g;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public a(@NotNull Q2.a timestampProvider) {
            Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
            this.f10170a = timestampProvider;
            this.f10173d = new HashMap();
            this.f10174e = new HashMap();
        }

        public /* synthetic */ a(Q2.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? new Q2.a() : aVar);
        }
    }

    public c(int i10, @NotNull String message, @NotNull Map<String, String> headers, @NotNull Map<String, HttpCookie> cookies, @Nullable String str, long j10, @NotNull W2.b requestModel) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        this.f10163a = i10;
        this.f10164b = message;
        this.f10165c = headers;
        this.f10166d = cookies;
        this.f10167e = str;
        this.f10168f = j10;
        this.f10169g = requestModel;
        if (i10 < 200 || i10 >= 600) {
            throw new IllegalArgumentException("Status code must be between 2xx and 5xx!");
        }
    }

    public static c a(c cVar) {
        String message = cVar.f10164b;
        Map<String, String> headers = cVar.f10165c;
        Map<String, HttpCookie> cookies = cVar.f10166d;
        String str = cVar.f10167e;
        long j10 = cVar.f10168f;
        W2.b requestModel = cVar.f10169g;
        cVar.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        return new c(418, message, headers, cookies, str, j10, requestModel);
    }

    @Nullable
    public final JSONObject b() {
        try {
            String str = this.f10167e;
            if (str != null) {
                return new JSONObject(str);
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof c)) {
            return false;
        }
        c cVar = (c) other;
        return this.f10163a == cVar.f10163a && Intrinsics.a(this.f10164b, cVar.f10164b) && Intrinsics.a(this.f10165c, cVar.f10165c) && Intrinsics.a(this.f10166d, cVar.f10166d) && Intrinsics.a(this.f10167e, cVar.f10167e) && this.f10168f == cVar.f10168f && Intrinsics.a(this.f10169g, cVar.f10169g);
    }

    public final int hashCode() {
        int iC = z.c(this.f10166d, z.c(this.f10165c, i.a(Integer.hashCode(this.f10163a) * 31, 31, this.f10164b), 31), 31);
        String str = this.f10167e;
        return this.f10169g.hashCode() + l.h(this.f10168f, (iC + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "ResponseModel(statusCode=" + this.f10163a + ", message=" + this.f10164b + ", headers=" + this.f10165c + ", cookies=" + this.f10166d + ", body=" + this.f10167e + ", timestamp=" + this.f10168f + ", requestModel=" + this.f10169g + ")";
    }
}
