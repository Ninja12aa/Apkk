package t1;

import B.AbstractC0025m0;
import io.sentry.SentryBaseEvent;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f12892e = 0;

    /* renamed from: a, reason: collision with root package name */
    public final HttpURLConnection f12893a;

    /* renamed from: b, reason: collision with root package name */
    public final JSONObject f12894b;

    /* renamed from: c, reason: collision with root package name */
    public final r f12895c;

    /* renamed from: d, reason: collision with root package name */
    public final JSONObject f12896d;

    public D(C1693A c1693a, HttpURLConnection httpURLConnection, JSONObject jSONObject, JSONArray jSONArray, r rVar) {
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, c1693a);
        this.f12893a = httpURLConnection;
        this.f12894b = jSONObject;
        this.f12895c = rVar;
        this.f12896d = jSONObject;
    }

    public final String toString() {
        String str;
        int i6;
        try {
            Locale locale = Locale.US;
            HttpURLConnection httpURLConnection = this.f12893a;
            if (httpURLConnection != null) {
                i6 = httpURLConnection.getResponseCode();
            } else {
                i6 = 200;
            }
            str = String.format(locale, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(i6)}, 1));
        } catch (IOException unused) {
            str = "unknown";
        }
        StringBuilder q6 = AbstractC0025m0.q("{Response:  responseCode: ", str, ", graphObject: ");
        q6.append(this.f12894b);
        q6.append(", error: ");
        q6.append(this.f12895c);
        q6.append("}");
        String sb = q6.toString();
        G5.i.e("StringBuilder()\n        …(\"}\")\n        .toString()", sb);
        return sb;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public D(C1693A c1693a, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject) {
        this(c1693a, httpURLConnection, jSONObject, null, null);
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, c1693a);
        G5.i.f("rawResponse", str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public D(C1693A c1693a, HttpURLConnection httpURLConnection, r rVar) {
        this(c1693a, httpURLConnection, null, null, rVar);
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, c1693a);
    }
}
