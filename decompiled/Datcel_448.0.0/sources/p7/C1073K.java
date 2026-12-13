package p7;

import J2.AbstractC0082i;
import J2.C0091s;
import J2.EnumC0090q;
import Y4.C0327e;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.webkit.WebSettings;
import j2.C0857a;
import j5.C0867e;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.zip.GZIPOutputStream;
import org.apache.tika.metadata.HttpHeaders;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q2.C1156a;
import q2.C1159d;
import q2.C1164i;
import q2.InterfaceC1158c;
import r2.AbstractC1194h;
import r2.C1188b;
import r2.C1191e;
import r2.C1196j;
import r2.C1200n;
import s0.C1227b;
import v0.C1372o;
import x7.C1496e;
import y2.C1537b;
import z2.C1553b;

/* renamed from: p7.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1073K implements InterfaceC1158c, v1.f, x1.j {
    public static void A(HashMap hashMap, C0327e c0327e) {
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = q2.z.f15587j;
            if (s(((q2.v) entry.getValue()).f15584b)) {
                c0327e.g((String) entry.getKey(), ((q2.v) entry.getValue()).f15584b, ((q2.v) entry.getValue()).f15583a);
            }
        }
    }

    public static void B(HttpURLConnection httpURLConnection, q2.B requests) {
        boolean z8;
        Throwable th;
        kotlin.jvm.internal.k.f(requests, "requests");
        J2.B b9 = new J2.B();
        int size = requests.f15440c.size();
        Iterator<E> it = requests.iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                z8 = true;
                break;
            }
            q2.z zVar = (q2.z) it.next();
            Iterator<String> it2 = zVar.f15592d.keySet().iterator();
            while (it2.hasNext()) {
                if (s(zVar.f15592d.get(it2.next()))) {
                    z8 = false;
                    break loop0;
                }
            }
        }
        FilterOutputStream filterOutputStream = null;
        q2.D d4 = size == 1 ? ((q2.z) requests.f15440c.get(0)).f15596h : null;
        q2.D d7 = q2.D.f15448b;
        if (d4 == null) {
            d4 = d7;
        }
        httpURLConnection.setRequestMethod(d4.name());
        if (z8) {
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/x-www-form-urlencoded");
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_ENCODING, "gzip");
        } else {
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, String.format("multipart/form-data; boundary=%s", Arrays.copyOf(new Object[]{q2.z.f15587j}, 1)));
        }
        URL url = httpURLConnection.getURL();
        synchronized (q2.s.f15566b) {
        }
        b9.a(requests.f15439b, "Id");
        kotlin.jvm.internal.k.e(url, "url");
        b9.a(url, "URL");
        String requestMethod = httpURLConnection.getRequestMethod();
        kotlin.jvm.internal.k.e(requestMethod, "connection.requestMethod");
        b9.a(requestMethod, "Method");
        String requestProperty = httpURLConnection.getRequestProperty("User-Agent");
        kotlin.jvm.internal.k.e(requestProperty, "connection.getRequestProperty(\"User-Agent\")");
        b9.a(requestProperty, "User-Agent");
        String requestProperty2 = httpURLConnection.getRequestProperty(HttpHeaders.CONTENT_TYPE);
        kotlin.jvm.internal.k.e(requestProperty2, "connection.getRequestProperty(\"Content-Type\")");
        b9.a(requestProperty2, HttpHeaders.CONTENT_TYPE);
        httpURLConnection.setConnectTimeout(0);
        httpURLConnection.setReadTimeout(0);
        if (d4 != d7) {
            String sb = b9.f3475b.toString();
            kotlin.jvm.internal.k.e(sb, "contents.toString()");
            i4.e.n(q2.E.f15450a, b9.f3474a, sb);
            b9.f3475b = new StringBuilder();
            return;
        }
        httpURLConnection.setDoOutput(true);
        try {
            FilterOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            if (z8) {
                try {
                    bufferedOutputStream = new GZIPOutputStream(bufferedOutputStream);
                } catch (Throwable th2) {
                    th = th2;
                    filterOutputStream = bufferedOutputStream;
                    if (filterOutputStream == null) {
                        throw th;
                    }
                    filterOutputStream.close();
                    throw th;
                }
            }
            Iterator it3 = requests.f15441d.iterator();
            while (it3.hasNext()) {
            }
            Iterator<E> it4 = requests.iterator();
            while (it4.hasNext()) {
                q2.w wVar = ((q2.z) it4.next()).f15595g;
            }
            y(requests, b9, size, url, bufferedOutputStream, z8);
            bufferedOutputStream.close();
            String sb2 = b9.f3475b.toString();
            kotlin.jvm.internal.k.e(sb2, "contents.toString()");
            i4.e.n(q2.E.f15450a, b9.f3474a, sb2);
            b9.f3475b = new StringBuilder();
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static void C(WebSettings webSettings, boolean z8) {
        L5.c gVar;
        if (!W1.j.f7252b.b()) {
            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
        }
        try {
            gVar = new L5.c((WebSettingsBoundaryInterface) p8.a.a(WebSettingsBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) W1.k.f7253a.f2012b).convertSettings(webSettings)));
        } catch (ClassCastException e9) {
            if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e9;
            }
            Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e9);
            gVar = new W1.g(null);
        }
        gVar.W(z8);
    }

    public static HttpURLConnection D(q2.B requests) {
        kotlin.jvm.internal.k.f(requests, "requests");
        Iterator<E> it = requests.iterator();
        while (it.hasNext()) {
            q2.z zVar = (q2.z) it.next();
            if (q2.D.f15447a == zVar.f15596h && J2.N.C(zVar.f15592d.getString("fields"))) {
                i4.e eVar = J2.B.f3472c;
                q2.E e9 = q2.E.f15453d;
                StringBuilder sb = new StringBuilder("GET requests for /");
                String str = zVar.f15590b;
                if (str == null) {
                    str = StringUtils.EMPTY;
                }
                sb.append(str);
                sb.append(" should contain an explicit \"fields\" parameter.");
                i4.e.n(e9, "Request", sb.toString());
            }
        }
        try {
            HttpURLConnection httpURLConnection = null;
            try {
                httpURLConnection = l(requests.f15440c.size() == 1 ? new URL(((q2.z) requests.f15440c.get(0)).g()) : new URL(String.format("https://graph.%s", Arrays.copyOf(new Object[]{q2.s.e()}, 1))));
                B(httpURLConnection, requests);
                return httpURLConnection;
            } catch (IOException e10) {
                J2.N.k(httpURLConnection);
                throw new q2.m("could not construct request body", e10);
            } catch (JSONException e11) {
                J2.N.k(httpURLConnection);
                throw new q2.m("could not construct request body", e11);
            }
        } catch (MalformedURLException e12) {
            throw new q2.m("could not construct URL for request", e12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void g(C1191e c1191e, C1188b accessTokenAppId) {
        Object[] objArr;
        boolean z8 = false;
        z8 = false;
        String str = C1196j.f15690c;
        P6.c cVar = AbstractC1194h.f15686a;
        if (!O2.a.b(AbstractC1194h.class)) {
            try {
                kotlin.jvm.internal.k.f(accessTokenAppId, "accessTokenAppId");
                AbstractC1194h.f15687b.execute(new Z4.d(27, accessTokenAppId, c1191e));
            } catch (Throwable th) {
                O2.a.a(th, AbstractC1194h.class);
            }
        }
        boolean b9 = C0091s.b(EnumC0090q.OnDevicePostInstallEventProcessing);
        String str2 = c1191e.f15684e;
        boolean z9 = c1191e.f15682c;
        if (b9 && F2.c.a()) {
            String str3 = accessTokenAppId.f15670a;
            if (!O2.a.b(F2.c.class)) {
                try {
                    F2.c cVar2 = F2.c.f2240a;
                    if (!O2.a.b(cVar2)) {
                        if (z9) {
                            try {
                                if (F2.c.f2241b.contains(str2)) {
                                    objArr = true;
                                    if (z9 || objArr != false) {
                                        q2.s.c().execute(new F2.a(str3, c1191e, z8 ? 1 : 0));
                                    }
                                }
                            } catch (Throwable th2) {
                                O2.a.a(th2, cVar2);
                            }
                        }
                        objArr = false;
                        if (z9) {
                        }
                        q2.s.c().execute(new F2.a(str3, c1191e, z8 ? 1 : 0));
                    }
                } catch (Throwable th3) {
                    O2.a.a(th3, F2.c.class);
                }
            }
        }
        if (C0091s.b(EnumC0090q.GPSARATriggers)) {
            C1537b.f17826a.d(accessTokenAppId.f15670a, c1191e);
        }
        if (C0091s.b(EnumC0090q.GPSPACAProcessing)) {
            C1553b c1553b = C1553b.f18011a;
            String str4 = accessTokenAppId.f15670a;
            if (!O2.a.b(c1553b)) {
                try {
                    if (!C1553b.f18014d) {
                        C1553b.a();
                    }
                    if (C1553b.f18013c) {
                        String str5 = null;
                        try {
                            JSONObject jSONObject = c1191e.f15680a;
                            if (jSONObject != null) {
                                str5 = jSONObject.getString("_eventName");
                            }
                        } catch (JSONException unused) {
                            Log.w(C1553b.f18012b, "Failed to get event name from event.");
                        }
                        c1553b.b(str4, str5);
                    }
                } catch (Throwable th4) {
                    O2.a.a(th4, c1553b);
                }
            }
        }
        if (z9) {
            return;
        }
        if (!O2.a.b(C1196j.class)) {
            try {
                z8 = C1196j.f15694g;
            } catch (Throwable th5) {
                O2.a.a(th5, C1196j.class);
            }
        }
        if (z8) {
            return;
        }
        if (!kotlin.jvm.internal.k.a(str2, "fb_mobile_activate_app")) {
            i4.e eVar = J2.B.f3472c;
            i4.e.l(q2.E.f15452c, "AppEvents", "Warning: Please call AppEventsLogger.activateApp(...)from the long-lived activity's onResume() methodbefore logging other app events.");
        } else {
            if (O2.a.b(C1196j.class)) {
                return;
            }
            try {
                C1196j.f15694g = true;
            } catch (Throwable th6) {
                O2.a.a(th6, C1196j.class);
            }
        }
    }

    public static final String i(Object obj) {
        String str = q2.z.f15587j;
        if (obj instanceof String) {
            return (String) obj;
        }
        if ((obj instanceof Boolean) || (obj instanceof Number)) {
            return obj.toString();
        }
        if (!(obj instanceof Date)) {
            throw new IllegalArgumentException("Unsupported parameter type.");
        }
        String format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
        kotlin.jvm.internal.k.e(format, "iso8601DateFormat.format(value)");
        return format;
    }

    public static C1496e j(Bundle bundle, C1200n c1200n, boolean z8) {
        String str = D2.k.c() ? "1" : "0";
        Map map = C1200n.f15702b;
        C1496e c3 = u2.i.c("is_implicit_purchase_logging_enabled", str, bundle, c1200n);
        Object s5 = u2.i.s("fb_iap_product_id", bundle, c1200n);
        String str2 = s5 instanceof String ? (String) s5 : null;
        if (!z8) {
            if ((bundle != null ? bundle.getString("fb_content_id") : null) == null && str2 != null) {
                C1496e c9 = u2.i.c("fb_content_id", str2, bundle, c1200n);
                c3 = u2.i.c("android_dynamic_ads_content_id", "client_manual", (Bundle) c9.f17658a, (C1200n) c9.f17659b);
            }
        }
        C1496e c10 = u2.i.c("is_autolog_app_events_enabled", q2.I.c() ? "1" : "0", (Bundle) c3.f17658a, (C1200n) c3.f17659b);
        return new C1496e((Bundle) c10.f17658a, (C1200n) c10.f17659b);
    }

    public static HttpURLConnection l(URL url) {
        URLConnection openConnection = url.openConnection();
        kotlin.jvm.internal.k.d(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        if (q2.z.l == null) {
            q2.z.l = String.format("%s.%s", Arrays.copyOf(new Object[]{"FBAndroidSDK", "18.1.3"}, 2));
        }
        httpURLConnection.setRequestProperty("User-Agent", q2.z.l);
        httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
        httpURLConnection.setChunkedStreamingMode(0);
        return httpURLConnection;
    }

    public static ArrayList m(q2.B requests) {
        Exception exc;
        HttpURLConnection httpURLConnection;
        ArrayList arrayList;
        kotlin.jvm.internal.k.f(requests, "requests");
        AbstractC0082i.i(requests);
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = D(requests);
            exc = null;
        } catch (Exception e9) {
            exc = e9;
            httpURLConnection = null;
        } catch (Throwable th) {
            th = th;
            J2.N.k(httpURLConnection2);
            throw th;
        }
        try {
            if (httpURLConnection != null) {
                arrayList = n(httpURLConnection, requests);
            } else {
                ArrayList d4 = android.support.v4.media.session.b.d(requests.f15440c, null, new q2.m(exc));
                z(requests, d4);
                arrayList = d4;
            }
            J2.N.k(httpURLConnection);
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            J2.N.k(httpURLConnection2);
            throw th;
        }
    }

    public static ArrayList n(HttpURLConnection httpURLConnection, q2.B requests) {
        ArrayList d4;
        kotlin.jvm.internal.k.f(requests, "requests");
        q2.E e9 = q2.E.f15450a;
        InputStream inputStream = null;
        try {
            try {
            } catch (q2.m e10) {
                i4.e eVar = J2.B.f3472c;
                i4.e.m(e9, "Response", "Response <Error>: %s", e10);
                d4 = android.support.v4.media.session.b.d(requests, httpURLConnection, e10);
            } catch (Exception e11) {
                i4.e eVar2 = J2.B.f3472c;
                i4.e.m(e9, "Response", "Response <Error>: %s", e11);
                d4 = android.support.v4.media.session.b.d(requests, httpURLConnection, new q2.m(e11));
            }
            if (!q2.s.g()) {
                Log.e("q2.C", "GraphRequest can't be used when Facebook SDK isn't fully initialized");
                throw new q2.m("GraphRequest can't be used when Facebook SDK isn't fully initialized");
            }
            inputStream = httpURLConnection.getResponseCode() >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
            d4 = android.support.v4.media.session.b.h(inputStream, httpURLConnection, requests);
            J2.N.d(inputStream);
            httpURLConnection.disconnect();
            int size = requests.f15440c.size();
            if (size != d4.size()) {
                throw new q2.m(String.format(Locale.US, "Received %d responses while expecting %d", Arrays.copyOf(new Object[]{Integer.valueOf(d4.size()), Integer.valueOf(size)}, 2)));
            }
            z(requests, d4);
            C1159d n2 = C1159d.f15497f.n();
            C1156a c1156a = n2.f15501c;
            if (c1156a != null) {
                long time = new Date().getTime();
                if (c1156a.f15484f.f15513a && time - n2.f15503e.getTime() > 3600000 && time - c1156a.f15485t.getTime() > 86400000) {
                    if (kotlin.jvm.internal.k.a(Looper.getMainLooper(), Looper.myLooper())) {
                        n2.a();
                    } else {
                        new Handler(Looper.getMainLooper()).post(new com.google.android.material.timepicker.e(n2, 14));
                    }
                }
            }
            return d4;
        } catch (Throwable th) {
            J2.N.d(null);
            throw th;
        }
    }

    public static int o() {
        int i9;
        synchronized (C1196j.c()) {
            i9 = !O2.a.b(C1196j.class) ? 1 : 0;
        }
        return i9;
    }

    public static String p() {
        if (!q2.s.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false)) {
            C0857a c0857a = new C0857a(q2.s.a());
            L5.c cVar = new L5.c();
            cVar.f4340a = c0857a;
            try {
                c0857a.c(cVar);
            } catch (Exception unused) {
            }
        }
        return q2.s.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("install_referrer", null);
    }

    public static void r() {
        synchronized (C1196j.c()) {
            if (C1196j.b() != null) {
                return;
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
            if (!O2.a.b(C1196j.class)) {
                try {
                    C1196j.f15691d = scheduledThreadPoolExecutor;
                } catch (Throwable th) {
                    O2.a.a(th, C1196j.class);
                }
            }
            B2.c cVar = new B2.c(16);
            ScheduledThreadPoolExecutor b9 = C1196j.b();
            if (b9 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            b9.scheduleAtFixedRate(cVar, 0L, 86400L, TimeUnit.SECONDS);
        }
    }

    public static boolean s(Object obj) {
        return (obj instanceof Bitmap) || (obj instanceof byte[]) || (obj instanceof Uri) || (obj instanceof ParcelFileDescriptor) || (obj instanceof q2.y);
    }

    public static boolean t(Object obj) {
        return (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof Date);
    }

    public static q2.z u(C1156a c1156a, String str, q2.w wVar) {
        return new q2.z(c1156a, str, null, null, wVar);
    }

    public static q2.z v(C1156a c1156a, String str, JSONObject jSONObject, q2.w wVar) {
        q2.z zVar = new q2.z(c1156a, str, null, q2.D.f15448b, wVar);
        zVar.f15591c = jSONObject;
        return zVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void w(JSONObject jSONObject, String str, q2.x xVar) {
        String str2;
        boolean z8;
        Iterator<String> keys;
        boolean z9;
        Matcher matcher = q2.z.f15588k.matcher(str);
        if (matcher.matches()) {
            str2 = matcher.group(1);
            kotlin.jvm.internal.k.e(str2, "matcher.group(1)");
        } else {
            str2 = str;
        }
        if (P7.p.D(str2, "me/") || P7.p.D(str2, "/me/")) {
            int I8 = P7.h.I(str, TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER, 0, 6);
            int I9 = P7.h.I(str, "?", 0, 6);
            if (I8 > 3 && (I9 == -1 || I8 < I9)) {
                z8 = true;
                keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String key = keys.next();
                    Object value = jSONObject.opt(key);
                    if (z8) {
                        if (key == null ? false : key.equalsIgnoreCase("image")) {
                            z9 = true;
                            kotlin.jvm.internal.k.e(key, "key");
                            kotlin.jvm.internal.k.e(value, "value");
                            x(key, value, xVar, z9);
                        }
                    }
                    z9 = false;
                    kotlin.jvm.internal.k.e(key, "key");
                    kotlin.jvm.internal.k.e(value, "value");
                    x(key, value, xVar, z9);
                }
            }
        }
        z8 = false;
        keys = jSONObject.keys();
        while (keys.hasNext()) {
        }
    }

    public static void x(String str, Object obj, q2.x xVar, boolean z8) {
        Class<?> cls = obj.getClass();
        if (!JSONObject.class.isAssignableFrom(cls)) {
            if (JSONArray.class.isAssignableFrom(cls)) {
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                for (int i9 = 0; i9 < length; i9++) {
                    String format = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{str, Integer.valueOf(i9)}, 2));
                    Object opt = jSONArray.opt(i9);
                    kotlin.jvm.internal.k.e(opt, "jsonArray.opt(i)");
                    x(format, opt, xVar, z8);
                }
                return;
            }
            if (String.class.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls)) {
                xVar.a(str, obj.toString());
                return;
            }
            if (!Date.class.isAssignableFrom(cls)) {
                String str2 = q2.z.f15587j;
                q2.s sVar = q2.s.f15565a;
                return;
            } else {
                String format2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
                kotlin.jvm.internal.k.e(format2, "iso8601DateFormat.format(date)");
                xVar.a(str, format2);
                return;
            }
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (z8) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                String format3 = String.format("%s[%s]", Arrays.copyOf(new Object[]{str, next}, 2));
                Object opt2 = jSONObject.opt(next);
                kotlin.jvm.internal.k.e(opt2, "jsonObject.opt(propertyName)");
                x(format3, opt2, xVar, z8);
            }
            return;
        }
        if (jSONObject.has("id")) {
            String optString = jSONObject.optString("id");
            kotlin.jvm.internal.k.e(optString, "jsonObject.optString(\"id\")");
            x(str, optString, xVar, z8);
        } else if (jSONObject.has("url")) {
            String optString2 = jSONObject.optString("url");
            kotlin.jvm.internal.k.e(optString2, "jsonObject.optString(\"url\")");
            x(str, optString2, xVar, z8);
        } else if (jSONObject.has("fbsdk:create_object")) {
            String jSONObject2 = jSONObject.toString();
            kotlin.jvm.internal.k.e(jSONObject2, "jsonObject.toString()");
            x(str, jSONObject2, xVar, z8);
        }
    }

    public static void y(q2.B b9, J2.B b10, int i9, URL url, FilterOutputStream filterOutputStream, boolean z8) {
        String b11;
        C0327e c0327e = new C0327e();
        c0327e.f7963c = filterOutputStream;
        c0327e.f7964d = b10;
        c0327e.f7961a = true;
        c0327e.f7962b = z8;
        if (i9 == 1) {
            q2.z zVar = (q2.z) b9.f15440c.get(0);
            HashMap hashMap = new HashMap();
            for (String key : zVar.f15592d.keySet()) {
                Object obj = zVar.f15592d.get(key);
                if (s(obj)) {
                    kotlin.jvm.internal.k.e(key, "key");
                    hashMap.put(key, new q2.v(zVar, obj));
                }
            }
            synchronized (q2.s.f15566b) {
            }
            Bundle bundle = zVar.f15592d;
            for (String key2 : bundle.keySet()) {
                Object obj2 = bundle.get(key2);
                if (t(obj2)) {
                    kotlin.jvm.internal.k.e(key2, "key");
                    c0327e.g(key2, obj2, zVar);
                }
            }
            synchronized (q2.s.f15566b) {
            }
            A(hashMap, c0327e);
            JSONObject jSONObject = zVar.f15591c;
            if (jSONObject != null) {
                String path = url.getPath();
                kotlin.jvm.internal.k.e(path, "url.path");
                w(jSONObject, path, c0327e);
                return;
            }
            return;
        }
        b9.getClass();
        Iterator<E> it = b9.iterator();
        while (true) {
            if (it.hasNext()) {
                C1156a c1156a = ((q2.z) it.next()).f15589a;
                if (c1156a != null) {
                    b11 = c1156a.f15486u;
                    break;
                }
            } else {
                String str = q2.z.f15587j;
                b11 = q2.s.b();
                break;
            }
        }
        if (b11.length() == 0) {
            throw new q2.m("App ID was not specified at the request or Settings.");
        }
        c0327e.a("batch_app_id", b11);
        HashMap hashMap2 = new HashMap();
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = b9.iterator();
        while (it2.hasNext()) {
            q2.z zVar2 = (q2.z) it2.next();
            zVar2.getClass();
            JSONObject jSONObject2 = new JSONObject();
            String h9 = zVar2.h(String.format("https://graph.%s", Arrays.copyOf(new Object[]{q2.s.e()}, 1)));
            zVar2.a();
            Uri parse = Uri.parse(zVar2.b(h9, true));
            String format = String.format("%s?%s", Arrays.copyOf(new Object[]{parse.getPath(), parse.getQuery()}, 2));
            jSONObject2.put("relative_url", format);
            jSONObject2.put("method", zVar2.f15596h);
            C1156a c1156a2 = zVar2.f15589a;
            if (c1156a2 != null) {
                J2.B.f3472c.o(c1156a2.f15483e);
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> it3 = zVar2.f15592d.keySet().iterator();
            while (true) {
                boolean hasNext = it3.hasNext();
                String str2 = q2.z.f15587j;
                if (!hasNext) {
                    break;
                }
                Object obj3 = zVar2.f15592d.get(it3.next());
                if (s(obj3)) {
                    String format2 = String.format(Locale.ROOT, "%s%d", Arrays.copyOf(new Object[]{"file", Integer.valueOf(hashMap2.size())}, 2));
                    arrayList.add(format2);
                    hashMap2.put(format2, new q2.v(zVar2, obj3));
                }
            }
            if (!arrayList.isEmpty()) {
                jSONObject2.put("attached_files", TextUtils.join(",", arrayList));
            }
            JSONObject jSONObject3 = zVar2.f15591c;
            if (jSONObject3 != null) {
                ArrayList arrayList2 = new ArrayList();
                w(jSONObject3, format, new C0867e(arrayList2));
                jSONObject2.put("body", TextUtils.join("&", arrayList2));
            }
            jSONArray.put(jSONObject2);
        }
        String jSONArray2 = jSONArray.toString();
        kotlin.jvm.internal.k.e(jSONArray2, "requestJsonArray.toString()");
        c0327e.a("batch", jSONArray2);
        synchronized (q2.s.f15566b) {
        }
        A(hashMap2, c0327e);
    }

    public static void z(q2.B requests, ArrayList arrayList) {
        kotlin.jvm.internal.k.f(requests, "requests");
        int size = requests.f15440c.size();
        ArrayList arrayList2 = new ArrayList();
        for (int i9 = 0; i9 < size; i9++) {
            q2.z zVar = (q2.z) requests.f15440c.get(i9);
            if (zVar.f15595g != null) {
                arrayList2.add(new Pair(zVar.f15595g, arrayList.get(i9)));
            }
        }
        if (arrayList2.size() > 0) {
            Z4.d dVar = new Z4.d(26, arrayList2, requests);
            Handler handler = requests.f15438a;
            if (handler != null) {
                handler.post(dVar);
            } else {
                dVar.run();
            }
        }
    }

    @Override // v1.f
    public a1.C a() {
        return new a1.v(-9223372036854775807L);
    }

    @Override // v1.f
    public long b(a1.n nVar) {
        return -1L;
    }

    @Override // x1.j
    public int c(C1372o c1372o) {
        String str = c1372o.f16970n;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        throw new IllegalArgumentException(U4.e.h("Unsupported MIME type: ", str));
    }

    @Override // q2.InterfaceC1158c
    public String d() {
        return "oauth/access_token";
    }

    @Override // x1.j
    public boolean e(C1372o c1372o) {
        String str = c1372o.f16970n;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // x1.j
    public x1.l h(C1372o c1372o) {
        List list;
        String str = c1372o.f16970n;
        if (str != null) {
            list = c1372o.f16973q;
            switch (str) {
                case "application/dvbsubs":
                    return new z1.g(list);
                case "application/pgs":
                    return new J5.B(1);
                case "application/x-mp4-vtt":
                    return new D0.n(4);
                case "text/vtt":
                    return new A0.l(8);
                case "application/x-quicktime-tx3g":
                    return new E1.a(list);
                case "text/x-ssa":
                    return new B1.b(list);
                case "application/vobsub":
                    return new J5.B(list);
                case "application/x-subrip":
                    return new C1.a();
                case "application/ttml+xml":
                    return new D1.e();
            }
        }
        throw new IllegalArgumentException(U4.e.h("Unsupported MIME type: ", str));
    }

    @Override // q2.InterfaceC1158c
    public String k() {
        return "fb_extend_sso_token";
    }

    public synchronized C1164i q() {
        C1164i c1164i;
        try {
            if (C1164i.f15545g == null) {
                C1227b a2 = C1227b.a(q2.s.a());
                kotlin.jvm.internal.k.e(a2, "getInstance(applicationContext)");
                C1164i.f15545g = new C1164i(a2, new J5.D(2));
            }
            c1164i = C1164i.f15545g;
            if (c1164i == null) {
                kotlin.jvm.internal.k.k("instance");
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c1164i;
    }

    @Override // v1.f
    public void f(long j9) {
    }
}
