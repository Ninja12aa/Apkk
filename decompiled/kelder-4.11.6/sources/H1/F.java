package H1;

import N1.AbstractC0166g;
import android.net.Uri;
import android.os.Bundle;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class F {
    public static final String j;

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f1835k;

    /* renamed from: l, reason: collision with root package name */
    public static volatile String f1836l;

    /* renamed from: a, reason: collision with root package name */
    public final C0144a f1837a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1838b;

    /* renamed from: c, reason: collision with root package name */
    public JSONObject f1839c;

    /* renamed from: d, reason: collision with root package name */
    public Bundle f1840d;

    /* renamed from: e, reason: collision with root package name */
    public String f1841e;

    /* renamed from: f, reason: collision with root package name */
    public final String f1842f;

    /* renamed from: g, reason: collision with root package name */
    public A f1843g;

    /* renamed from: h, reason: collision with root package name */
    public J f1844h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f1845i;

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        kotlin.jvm.internal.l.e(charArray, "this as java.lang.String).toCharArray()");
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int nextInt = secureRandom.nextInt(11) + 30;
        for (int i5 = 0; i5 < nextInt; i5++) {
            sb.append(charArray[secureRandom.nextInt(charArray.length)]);
        }
        String sb2 = sb.toString();
        kotlin.jvm.internal.l.e(sb2, "buffer.toString()");
        j = sb2;
        f1835k = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    public F(C0144a c0144a, String str, Bundle bundle, J j6, A a3) {
        this.f1837a = c0144a;
        this.f1838b = str;
        this.f1842f = null;
        j(a3);
        this.f1844h = j6 == null ? J.f1858S : j6;
        if (bundle != null) {
            this.f1840d = new Bundle(bundle);
        } else {
            this.f1840d = new Bundle();
        }
        this.f1842f = w.d();
    }

    public static String f() {
        String b2 = w.b();
        AbstractC0166g.o();
        String str = w.f1992f;
        if (str == null) {
            throw new q("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
        }
        if (b2.length() <= 0 || str.length() <= 0) {
            return null;
        }
        return b2 + '|' + str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r5 = this;
            android.os.Bundle r0 = r5.f1840d
            java.lang.String r1 = r5.e()
            if (r1 == 0) goto Lf
            java.lang.String r2 = "|"
            boolean r2 = a5.o.c(r1, r2)
            goto L10
        Lf:
            r2 = 0
        L10:
            java.lang.String r3 = "access_token"
            if (r1 == 0) goto L25
            java.lang.String r4 = "IG"
            boolean r1 = a5.o.o(r1, r4)
            if (r1 == 0) goto L25
            if (r2 != 0) goto L25
            boolean r1 = r5.i()
            if (r1 == 0) goto L25
            goto L3c
        L25:
            java.lang.String r1 = H1.w.e()
            java.lang.String r4 = "instagram.com"
            boolean r1 = kotlin.jvm.internal.l.a(r1, r4)
            r4 = 1
            if (r1 != 0) goto L33
            goto L38
        L33:
            boolean r1 = r5.i()
            r4 = r4 ^ r1
        L38:
            if (r4 != 0) goto L44
            if (r2 != 0) goto L44
        L3c:
            java.lang.String r1 = f()
            r0.putString(r3, r1)
            goto L4d
        L44:
            java.lang.String r1 = r5.e()
            if (r1 == 0) goto L4d
            r0.putString(r3, r1)
        L4d:
            boolean r1 = r0.containsKey(r3)
            if (r1 != 0) goto L72
            H1.w r1 = H1.w.f1987a
            N1.AbstractC0166g.o()
            java.lang.String r1 = H1.w.f1992f
            if (r1 == 0) goto L6a
            boolean r1 = N1.K.y(r1)
            if (r1 == 0) goto L72
            java.lang.String r1 = "F"
            java.lang.String r2 = "Starting with v13 of the SDK, a client token must be embedded in your client code before making Graph API calls. Visit https://developers.facebook.com/docs/android/getting-started#client-token to learn how to implement this change."
            android.util.Log.w(r1, r2)
            goto L72
        L6a:
            H1.q r0 = new H1.q
            java.lang.String r1 = "A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information."
            r0.<init>(r1)
            throw r0
        L72:
            java.lang.String r1 = "sdk"
            java.lang.String r2 = "android"
            r0.putString(r1, r2)
            java.lang.String r1 = "format"
            java.lang.String r2 = "json"
            r0.putString(r1, r2)
            java.util.HashSet r0 = H1.w.f1988b
            monitor-enter(r0)
            monitor-exit(r0)
            monitor-enter(r0)
            monitor-exit(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H1.F.a():void");
    }

    public final String b(String str, boolean z2) {
        if (!z2 && this.f1844h == J.f1859T) {
            return str;
        }
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        for (String str2 : this.f1840d.keySet()) {
            Object obj = this.f1840d.get(str2);
            if (obj == null) {
                obj = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            if (W2.u.o(obj)) {
                buildUpon.appendQueryParameter(str2, W2.u.a(obj).toString());
            } else if (this.f1844h != J.f1858S) {
                throw new IllegalArgumentException(String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName()}, 1)));
            }
        }
        String builder = buildUpon.toString();
        kotlin.jvm.internal.l.e(builder, "uriBuilder.toString()");
        return builder;
    }

    public final I c() {
        ArrayList g2 = W2.u.g(new H(G4.j.k(new F[]{this})));
        if (g2.size() == 1) {
            return (I) g2.get(0);
        }
        throw new q("invalid state: expected a single response");
    }

    public final G d() {
        H h6 = new H(G4.j.k(new F[]{this}));
        AbstractC0166g.m(h6);
        G g2 = new G(h6);
        g2.executeOnExecutor(w.c(), new Void[0]);
        return g2;
    }

    public final String e() {
        C0144a c0144a = this.f1837a;
        if (c0144a != null) {
            if (!this.f1840d.containsKey("access_token")) {
                L3.a aVar = N1.A.f2570c;
                String str = c0144a.f1899W;
                aVar.t(str);
                return str;
            }
        } else if (!this.f1840d.containsKey("access_token")) {
            return f();
        }
        return this.f1840d.getString("access_token");
    }

    public final String g() {
        String format;
        String str;
        if (this.f1844h == J.f1859T && (str = this.f1838b) != null && str.endsWith("/videos")) {
            format = String.format("https://graph-video.%s", Arrays.copyOf(new Object[]{w.e()}, 1));
        } else {
            String subdomain = w.e();
            kotlin.jvm.internal.l.f(subdomain, "subdomain");
            format = String.format("https://graph.%s", Arrays.copyOf(new Object[]{subdomain}, 1));
        }
        String h6 = h(format);
        a();
        return b(h6, false);
    }

    public final String h(String str) {
        if (!(!kotlin.jvm.internal.l.a(w.e(), "instagram.com") ? true : !i())) {
            str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{w.f2002q}, 1));
        }
        Pattern pattern = f1835k;
        String str2 = this.f1838b;
        if (!pattern.matcher(str2).matches()) {
            str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{this.f1842f, str2}, 2));
        }
        return String.format("%s/%s", Arrays.copyOf(new Object[]{str, str2}, 2));
    }

    public final boolean i() {
        String str = this.f1838b;
        if (str == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder("^/?");
        sb.append(w.b());
        sb.append("/?.*");
        return this.f1845i || Pattern.matches(sb.toString(), str) || Pattern.matches("^/?app/?.*", str);
    }

    public final void j(A a3) {
        HashSet hashSet = w.f1988b;
        synchronized (hashSet) {
        }
        synchronized (hashSet) {
        }
        this.f1843g = a3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{Request:  accessToken: ");
        Object obj = this.f1837a;
        if (obj == null) {
            obj = "null";
        }
        sb.append(obj);
        sb.append(", graphPath: ");
        sb.append(this.f1838b);
        sb.append(", graphObject: ");
        sb.append(this.f1839c);
        sb.append(", httpMethod: ");
        sb.append(this.f1844h);
        sb.append(", parameters: ");
        sb.append(this.f1840d);
        sb.append("}");
        String sb2 = sb.toString();
        kotlin.jvm.internal.l.e(sb2, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return sb2;
    }
}
