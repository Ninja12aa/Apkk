package t1;

import M1.AbstractC0138j;
import M1.T;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import io.sentry.SentryBaseEvent;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;
import o4.C1501b;
import org.json.JSONObject;
import t5.AbstractC1728g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t1.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1693A {
    public static final String j;

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f12874k;

    /* renamed from: l, reason: collision with root package name */
    public static volatile String f12875l;

    /* renamed from: a, reason: collision with root package name */
    public final C1696b f12876a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12877b;

    /* renamed from: c, reason: collision with root package name */
    public JSONObject f12878c;

    /* renamed from: d, reason: collision with root package name */
    public Bundle f12879d;

    /* renamed from: e, reason: collision with root package name */
    public String f12880e;

    /* renamed from: f, reason: collision with root package name */
    public final String f12881f;

    /* renamed from: g, reason: collision with root package name */
    public w f12882g;

    /* renamed from: h, reason: collision with root package name */
    public E f12883h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f12884i;

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        G5.i.e("this as java.lang.String).toCharArray()", charArray);
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int nextInt = secureRandom.nextInt(11) + 30;
        for (int i6 = 0; i6 < nextInt; i6++) {
            sb.append(charArray[secureRandom.nextInt(charArray.length)]);
        }
        String sb2 = sb.toString();
        G5.i.e("buffer.toString()", sb2);
        j = sb2;
        f12874k = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    public C1693A(C1696b c1696b, String str, Bundle bundle, E e5, w wVar) {
        this.f12876a = c1696b;
        this.f12877b = str;
        this.f12881f = null;
        j(wVar);
        k(e5);
        if (bundle != null) {
            this.f12879d = new Bundle(bundle);
        } else {
            this.f12879d = new Bundle();
        }
        this.f12881f = s.d();
    }

    public static String f() {
        String b6 = s.b();
        AbstractC0138j.m();
        String str = s.f13001f;
        if (str != null) {
            if (b6.length() > 0 && str.length() > 0) {
                return b6 + '|' + str;
            }
            return null;
        }
        throw new n("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        Bundle bundle = this.f12879d;
        String e5 = e();
        boolean z3 = false;
        if (e5 != null) {
            z3 = O5.h.h(e5, "|", false);
        }
        if (e5 == null || !O5.p.g(e5, "IG") || z3 || !i()) {
            boolean z4 = true;
            if (G5.i.a(s.e(), "instagram.com")) {
                z4 = true ^ i();
            }
            if (z4 || z3) {
                String e6 = e();
                if (e6 != null) {
                    bundle.putString("access_token", e6);
                }
                if (!bundle.containsKey("access_token")) {
                    s sVar = s.f12996a;
                    AbstractC0138j.m();
                    String str = s.f13001f;
                    if (str != null) {
                        if (T.y(str)) {
                            Log.w("A", "Starting with v13 of the SDK, a client token must be embedded in your client code before making Graph API calls. Visit https://developers.facebook.com/docs/android/getting-started#client-token to learn how to implement this change.");
                        }
                    } else {
                        throw new n("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
                    }
                }
                bundle.putString(SentryBaseEvent.JsonKeys.SDK, "android");
                bundle.putString("format", "json");
                s.h(F.GRAPH_API_DEBUG_INFO);
                s.h(F.GRAPH_API_DEBUG_WARNING);
            }
        }
        bundle.putString("access_token", f());
        if (!bundle.containsKey("access_token")) {
        }
        bundle.putString(SentryBaseEvent.JsonKeys.SDK, "android");
        bundle.putString("format", "json");
        s.h(F.GRAPH_API_DEBUG_INFO);
        s.h(F.GRAPH_API_DEBUG_WARNING);
    }

    public final String b(String str, boolean z3) {
        if (!z3 && this.f12883h == E.POST) {
            return str;
        }
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        for (String str2 : this.f12879d.keySet()) {
            Object obj = this.f12879d.get(str2);
            if (obj == null) {
                obj = "";
            }
            if (C1501b.r(obj)) {
                buildUpon.appendQueryParameter(str2, C1501b.d(obj).toString());
            } else if (this.f12883h != E.GET) {
                throw new IllegalArgumentException(String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName()}, 1)));
            }
        }
        String builder = buildUpon.toString();
        G5.i.e("uriBuilder.toString()", builder);
        return builder;
    }

    public final D c() {
        ArrayList h6 = C1501b.h(new C(AbstractC1728g.j(new C1693A[]{this})));
        if (h6.size() == 1) {
            return (D) h6.get(0);
        }
        throw new n("invalid state: expected a single response");
    }

    public final AsyncTaskC1694B d() {
        C c6 = new C(AbstractC1728g.j(new C1693A[]{this}));
        AbstractC0138j.k(c6);
        AsyncTaskC1694B asyncTaskC1694B = new AsyncTaskC1694B(c6);
        asyncTaskC1694B.executeOnExecutor(s.c(), new Void[0]);
        return asyncTaskC1694B;
    }

    public final String e() {
        C1696b c1696b = this.f12876a;
        if (c1696b != null) {
            if (!this.f12879d.containsKey("access_token")) {
                String str = c1696b.f12926X;
                M1.H.f1999d.A(str);
                return str;
            }
        } else if (!this.f12879d.containsKey("access_token")) {
            return f();
        }
        return this.f12879d.getString("access_token");
    }

    public final String g() {
        String format;
        String str;
        if (this.f12883h == E.POST && (str = this.f12877b) != null && str.endsWith("/videos")) {
            format = String.format("https://graph-video.%s", Arrays.copyOf(new Object[]{s.e()}, 1));
        } else {
            String e5 = s.e();
            G5.i.f("subdomain", e5);
            format = String.format("https://graph.%s", Arrays.copyOf(new Object[]{e5}, 1));
        }
        String h6 = h(format);
        a();
        return b(h6, false);
    }

    public final String h(String str) {
        boolean z3;
        if (!G5.i.a(s.e(), "instagram.com")) {
            z3 = true;
        } else {
            z3 = !i();
        }
        if (!z3) {
            str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{s.f13011q}, 1));
        }
        Pattern pattern = f12874k;
        String str2 = this.f12877b;
        if (!pattern.matcher(str2).matches()) {
            str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{this.f12881f, str2}, 2));
        }
        return String.format("%s/%s", Arrays.copyOf(new Object[]{str, str2}, 2));
    }

    public final boolean i() {
        String str = this.f12877b;
        if (str != null) {
            String str2 = "^/?" + s.b() + "/?.*";
            if (!this.f12884i && !Pattern.matches(str2, str) && !Pattern.matches("^/?app/?.*", str)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final void j(w wVar) {
        s.h(F.GRAPH_API_DEBUG_INFO);
        s.h(F.GRAPH_API_DEBUG_WARNING);
        this.f12882g = wVar;
    }

    public final void k(E e5) {
        if (e5 == null) {
            e5 = E.GET;
        }
        this.f12883h = e5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{Request:  accessToken: ");
        Object obj = this.f12876a;
        if (obj == null) {
            obj = "null";
        }
        sb.append(obj);
        sb.append(", graphPath: ");
        sb.append(this.f12877b);
        sb.append(", graphObject: ");
        sb.append(this.f12878c);
        sb.append(", httpMethod: ");
        sb.append(this.f12883h);
        sb.append(", parameters: ");
        sb.append(this.f12879d);
        sb.append("}");
        String sb2 = sb.toString();
        G5.i.e("StringBuilder()\n        …(\"}\")\n        .toString()", sb2);
        return sb2;
    }
}
