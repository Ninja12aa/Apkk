package q2;

import J2.AbstractC0082i;
import J2.N;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.regex.Pattern;
import org.apache.tika.utils.StringUtils;
import org.json.JSONObject;
import p7.C1073K;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: j, reason: collision with root package name */
    public static final String f15587j;

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f15588k;
    public static volatile String l;

    /* renamed from: a, reason: collision with root package name */
    public final C1156a f15589a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15590b;

    /* renamed from: c, reason: collision with root package name */
    public JSONObject f15591c;

    /* renamed from: d, reason: collision with root package name */
    public Bundle f15592d;

    /* renamed from: e, reason: collision with root package name */
    public String f15593e;

    /* renamed from: f, reason: collision with root package name */
    public final String f15594f;

    /* renamed from: g, reason: collision with root package name */
    public w f15595g;

    /* renamed from: h, reason: collision with root package name */
    public D f15596h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f15597i;

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        kotlin.jvm.internal.k.e(charArray, "this as java.lang.String).toCharArray()");
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int nextInt = secureRandom.nextInt(11) + 30;
        for (int i9 = 0; i9 < nextInt; i9++) {
            sb.append(charArray[secureRandom.nextInt(charArray.length)]);
        }
        String sb2 = sb.toString();
        kotlin.jvm.internal.k.e(sb2, "buffer.toString()");
        f15587j = sb2;
        f15588k = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    public z(C1156a c1156a, String str, Bundle bundle, D d4, w wVar) {
        this.f15589a = c1156a;
        this.f15590b = str;
        this.f15594f = null;
        j(wVar);
        this.f15596h = d4 == null ? D.f15447a : d4;
        if (bundle != null) {
            this.f15592d = new Bundle(bundle);
        } else {
            this.f15592d = new Bundle();
        }
        this.f15594f = s.d();
    }

    public static String f() {
        String b9 = s.b();
        AbstractC0082i.k();
        String str = s.f15570f;
        if (str == null) {
            throw new m("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
        }
        if (b9.length() <= 0 || str.length() <= 0) {
            return null;
        }
        return b9 + '|' + str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        HashSet hashSet;
        Bundle bundle = this.f15592d;
        String e9 = e();
        boolean E8 = e9 != null ? P7.h.E(e9, "|") : false;
        if (e9 == null || !P7.p.D(e9, "IG") || E8 || !i()) {
            if ((kotlin.jvm.internal.k.a(s.e(), "instagram.com") ? true ^ i() : true) || E8) {
                String e10 = e();
                if (e10 != null) {
                    bundle.putString("access_token", e10);
                }
                if (!bundle.containsKey("access_token")) {
                    s sVar = s.f15565a;
                    AbstractC0082i.k();
                    String str = s.f15570f;
                    if (str == null) {
                        throw new m("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
                    }
                    if (N.C(str)) {
                        Log.w("z", "Starting with v13 of the SDK, a client token must be embedded in your client code before making Graph API calls. Visit https://developers.facebook.com/docs/android/getting-started#client-token to learn how to implement this change.");
                    }
                }
                bundle.putString("sdk", "android");
                bundle.putString("format", "json");
                hashSet = s.f15566b;
                synchronized (hashSet) {
                }
                synchronized (hashSet) {
                }
                return;
            }
        }
        bundle.putString("access_token", f());
        if (!bundle.containsKey("access_token")) {
        }
        bundle.putString("sdk", "android");
        bundle.putString("format", "json");
        hashSet = s.f15566b;
        synchronized (hashSet) {
        }
    }

    public final String b(String str, boolean z8) {
        if (!z8 && this.f15596h == D.f15448b) {
            return str;
        }
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        for (String str2 : this.f15592d.keySet()) {
            Object obj = this.f15592d.get(str2);
            if (obj == null) {
                obj = StringUtils.EMPTY;
            }
            if (C1073K.t(obj)) {
                buildUpon.appendQueryParameter(str2, C1073K.i(obj).toString());
            } else if (this.f15596h != D.f15447a) {
                throw new IllegalArgumentException(String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName()}, 1)));
            }
        }
        String builder = buildUpon.toString();
        kotlin.jvm.internal.k.e(builder, "uriBuilder.toString()");
        return builder;
    }

    public final C c() {
        ArrayList m = C1073K.m(new B(y7.f.K(new z[]{this})));
        if (m.size() == 1) {
            return (C) m.get(0);
        }
        throw new m("invalid state: expected a single response");
    }

    public final AsyncTaskC1155A d() {
        B b9 = new B(y7.f.K(new z[]{this}));
        AbstractC0082i.i(b9);
        AsyncTaskC1155A asyncTaskC1155A = new AsyncTaskC1155A(b9);
        asyncTaskC1155A.executeOnExecutor(s.c(), new Void[0]);
        return asyncTaskC1155A;
    }

    public final String e() {
        C1156a c1156a = this.f15589a;
        if (c1156a != null) {
            if (!this.f15592d.containsKey("access_token")) {
                i4.e eVar = J2.B.f3472c;
                String str = c1156a.f15483e;
                eVar.o(str);
                return str;
            }
        } else if (!this.f15592d.containsKey("access_token")) {
            return f();
        }
        return this.f15592d.getString("access_token");
    }

    public final String g() {
        String format;
        String str;
        if (this.f15596h == D.f15448b && (str = this.f15590b) != null && str.endsWith("/videos")) {
            format = String.format("https://graph-video.%s", Arrays.copyOf(new Object[]{s.e()}, 1));
        } else {
            String subdomain = s.e();
            kotlin.jvm.internal.k.f(subdomain, "subdomain");
            format = String.format("https://graph.%s", Arrays.copyOf(new Object[]{subdomain}, 1));
        }
        String h9 = h(format);
        a();
        return b(h9, false);
    }

    public final String h(String str) {
        if (!(!kotlin.jvm.internal.k.a(s.e(), "instagram.com") ? true : !i())) {
            str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{s.f15579q}, 1));
        }
        Pattern pattern = f15588k;
        String str2 = this.f15590b;
        if (!pattern.matcher(str2).matches()) {
            str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{this.f15594f, str2}, 2));
        }
        return String.format("%s/%s", Arrays.copyOf(new Object[]{str, str2}, 2));
    }

    public final boolean i() {
        String str = this.f15590b;
        if (str == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder("^/?");
        sb.append(s.b());
        sb.append("/?.*");
        return this.f15597i || Pattern.matches(sb.toString(), str) || Pattern.matches("^/?app/?.*", str);
    }

    public final void j(w wVar) {
        HashSet hashSet = s.f15566b;
        synchronized (hashSet) {
        }
        synchronized (hashSet) {
        }
        this.f15595g = wVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{Request:  accessToken: ");
        Object obj = this.f15589a;
        if (obj == null) {
            obj = "null";
        }
        sb.append(obj);
        sb.append(", graphPath: ");
        sb.append(this.f15590b);
        sb.append(", graphObject: ");
        sb.append(this.f15591c);
        sb.append(", httpMethod: ");
        sb.append(this.f15596h);
        sb.append(", parameters: ");
        sb.append(this.f15592d);
        sb.append("}");
        String sb2 = sb.toString();
        kotlin.jvm.internal.k.e(sb2, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return sb2;
    }
}
