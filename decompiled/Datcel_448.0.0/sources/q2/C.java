package q2;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f15442e = 0;

    /* renamed from: a, reason: collision with root package name */
    public final HttpURLConnection f15443a;

    /* renamed from: b, reason: collision with root package name */
    public final JSONObject f15444b;

    /* renamed from: c, reason: collision with root package name */
    public final p f15445c;

    /* renamed from: d, reason: collision with root package name */
    public final JSONObject f15446d;

    public C(z request, HttpURLConnection httpURLConnection, JSONObject jSONObject, JSONArray jSONArray, p pVar) {
        kotlin.jvm.internal.k.f(request, "request");
        this.f15443a = httpURLConnection;
        this.f15444b = jSONObject;
        this.f15445c = pVar;
        this.f15446d = jSONObject;
    }

    public final String toString() {
        String str;
        try {
            Locale locale = Locale.US;
            HttpURLConnection httpURLConnection = this.f15443a;
            str = String.format(locale, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(httpURLConnection != null ? httpURLConnection.getResponseCode() : 200)}, 1));
        } catch (IOException unused) {
            str = "unknown";
        }
        StringBuilder l = h.e.l("{Response:  responseCode: ", str, ", graphObject: ");
        l.append(this.f15444b);
        l.append(", error: ");
        l.append(this.f15445c);
        l.append("}");
        String sb = l.toString();
        kotlin.jvm.internal.k.e(sb, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return sb;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C(z request, HttpURLConnection httpURLConnection, String rawResponse, JSONObject jSONObject) {
        this(request, httpURLConnection, jSONObject, null, null);
        kotlin.jvm.internal.k.f(request, "request");
        kotlin.jvm.internal.k.f(rawResponse, "rawResponse");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C(z request, HttpURLConnection httpURLConnection, p pVar) {
        this(request, httpURLConnection, null, null, pVar);
        kotlin.jvm.internal.k.f(request, "request");
    }
}
