package H1;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class I {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f1853e = 0;

    /* renamed from: a, reason: collision with root package name */
    public final HttpURLConnection f1854a;

    /* renamed from: b, reason: collision with root package name */
    public final JSONObject f1855b;

    /* renamed from: c, reason: collision with root package name */
    public final t f1856c;

    /* renamed from: d, reason: collision with root package name */
    public final JSONObject f1857d;

    public I(F request, HttpURLConnection httpURLConnection, JSONObject jSONObject, JSONArray jSONArray, t tVar) {
        kotlin.jvm.internal.l.f(request, "request");
        this.f1854a = httpURLConnection;
        this.f1855b = jSONObject;
        this.f1856c = tVar;
        this.f1857d = jSONObject;
    }

    public final String toString() {
        String str;
        try {
            Locale locale = Locale.US;
            HttpURLConnection httpURLConnection = this.f1854a;
            str = String.format(locale, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(httpURLConnection != null ? httpURLConnection.getResponseCode() : 200)}, 1));
        } catch (IOException unused) {
            str = "unknown";
        }
        String str2 = "{Response:  responseCode: " + str + ", graphObject: " + this.f1855b + ", error: " + this.f1856c + "}";
        kotlin.jvm.internal.l.e(str2, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public I(F request, HttpURLConnection httpURLConnection, String rawResponse, JSONObject jSONObject) {
        this(request, httpURLConnection, jSONObject, null, null);
        kotlin.jvm.internal.l.f(request, "request");
        kotlin.jvm.internal.l.f(rawResponse, "rawResponse");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public I(F request, HttpURLConnection httpURLConnection, t tVar) {
        this(request, httpURLConnection, null, null, tVar);
        kotlin.jvm.internal.l.f(request, "request");
    }
}
