package W2;

import B.RunnableC0008c;
import H1.A;
import H1.C;
import H1.C0144a;
import H1.D;
import H1.E;
import H1.F;
import H1.H;
import H1.w;
import H1.z;
import N1.AbstractC0166g;
import N1.K;
import U2.AbstractC0183c;
import X2.AbstractC0357y3;
import X2.D3;
import X2.E3;
import X2.J;
import Y2.M3;
import Y2.Q7;
import Y2.f8;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.Rect;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.internal.measurement.C0824f1;
import com.google.android.gms.internal.measurement.C0844h1;
import com.google.android.gms.internal.measurement.C0913o1;
import com.google.android.gms.internal.measurement.R1;
import com.google.android.gms.internal.measurement.T1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1031b4;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.InterfaceC1094j3;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import g3.G;
import g3.InterfaceC1412w;
import io.flutter.Build;
import io.flutter.plugins.firebase.crashlytics.Constants;
import j2.InterfaceC1469e;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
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
import java.util.zip.GZIPOutputStream;
import k3.C1498k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class u implements Q7, P2.e, InterfaceC1094j3, E2.i, InterfaceC1469e, Z3.c, InterfaceC1412w {

    /* renamed from: T, reason: collision with root package name */
    public static u f3610T;

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ u f3611U = new u(11);

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ u f3612V = new u(18);

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ u f3613W = new u(19);

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ u f3614X = new u(20);

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ u f3615Y = new u(21);

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ u f3616Z = new u(22);

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ u f3617a0 = new u(23);

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ u f3618b0 = new u(24);

    /* renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ u f3619c0 = new u(25);

    /* renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ u f3620d0 = new u(26);

    /* renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ u f3621e0 = new u(27);

    /* renamed from: f0, reason: collision with root package name */
    public static final /* synthetic */ u f3622f0 = new u(28);

    /* renamed from: g0, reason: collision with root package name */
    public static final /* synthetic */ u f3623g0 = new u(29);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f3624S;

    public /* synthetic */ u(int i5) {
        this.f3624S = i5;
    }

    public static final String a(Object obj) {
        String str = F.j;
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
        kotlin.jvm.internal.l.e(format, "iso8601DateFormat.format(value)");
        return format;
    }

    public static HttpURLConnection b(URL url) {
        URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
        kotlin.jvm.internal.l.d(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
        if (F.f1836l == null) {
            F.f1836l = String.format("%s.%s", Arrays.copyOf(new Object[]{"FBAndroidSDK", "18.3.0"}, 2));
        }
        httpURLConnection.setRequestProperty("User-Agent", F.f1836l);
        httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
        httpURLConnection.setChunkedStreamingMode(0);
        return httpURLConnection;
    }

    public static ArrayList g(H requests) {
        Exception exc;
        HttpURLConnection httpURLConnection;
        ArrayList arrayList;
        kotlin.jvm.internal.l.f(requests, "requests");
        AbstractC0166g.m(requests);
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = y(requests);
            exc = null;
        } catch (Exception e6) {
            exc = e6;
            httpURLConnection = null;
        } catch (Throwable th) {
            th = th;
            K.j(httpURLConnection2);
            throw th;
        }
        try {
            if (httpURLConnection != null) {
                arrayList = h(requests, httpURLConnection);
            } else {
                ArrayList a3 = J.a(requests.f1851U, null, new H1.q(exc));
                u(requests, a3);
                arrayList = a3;
            }
            K.j(httpURLConnection);
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            K.j(httpURLConnection2);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0063, code lost:
    
        if (0 == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002e, code lost:
    
        if (r3 != null) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList h(H1.H r7, java.net.HttpURLConnection r8) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W2.u.h(H1.H, java.net.HttpURLConnection):java.util.ArrayList");
    }

    public static Path k(float f6, float f7, float f8, float f9) {
        Path path = new Path();
        path.moveTo(f6, f7);
        path.lineTo(f8, f9);
        return path;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0045, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0082, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0075, code lost:
    
        if (r11 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00a2, code lost:
    
        if (r10 != (-1)) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean l(J0.b r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W2.u.l(J0.b, android.text.Editable, int, int, boolean):boolean");
    }

    public static boolean n(Object obj) {
        return (obj instanceof Bitmap) || (obj instanceof byte[]) || (obj instanceof Uri) || (obj instanceof ParcelFileDescriptor) || (obj instanceof D);
    }

    public static boolean o(Object obj) {
        return (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof Date);
    }

    public static F p(C0144a c0144a, String str, A a3) {
        return new F(c0144a, str, null, null, a3);
    }

    public static F q(C0144a c0144a, String str, JSONObject jSONObject, A a3) {
        F f6 = new F(c0144a, str, null, H1.J.f1859T, a3);
        f6.f1839c = jSONObject;
        return f6;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void r(org.json.JSONObject r7, java.lang.String r8, H1.C r9) {
        /*
            java.util.regex.Pattern r0 = H1.F.f1835k
            java.util.regex.Matcher r0 = r0.matcher(r8)
            boolean r1 = r0.matches()
            r2 = 1
            if (r1 == 0) goto L17
            java.lang.String r0 = r0.group(r2)
            java.lang.String r1 = "matcher.group(1)"
            kotlin.jvm.internal.l.e(r0, r1)
            goto L18
        L17:
            r0 = r8
        L18:
            java.lang.String r1 = "me/"
            boolean r1 = a5.o.o(r0, r1)
            r3 = 0
            if (r1 != 0) goto L2c
            java.lang.String r1 = "/me/"
            boolean r0 = a5.o.o(r0, r1)
            if (r0 == 0) goto L2a
            goto L2c
        L2a:
            r8 = r3
            goto L42
        L2c:
            java.lang.String r0 = ":"
            r1 = 6
            int r0 = a5.o.g(r8, r0, r3, r1)
            java.lang.String r4 = "?"
            int r8 = a5.o.g(r8, r4, r3, r1)
            r1 = 3
            if (r0 <= r1) goto L2a
            r1 = -1
            if (r8 == r1) goto L41
            if (r0 >= r8) goto L2a
        L41:
            r8 = r2
        L42:
            java.util.Iterator r0 = r7.keys()
        L46:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L75
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r4 = r7.opt(r1)
            if (r8 == 0) goto L66
            java.lang.String r5 = "image"
            if (r1 != 0) goto L5e
            r5 = 0
            goto L62
        L5e:
            boolean r5 = r1.equalsIgnoreCase(r5)
        L62:
            if (r5 == 0) goto L66
            r5 = r2
            goto L67
        L66:
            r5 = r3
        L67:
            java.lang.String r6 = "key"
            kotlin.jvm.internal.l.e(r1, r6)
            java.lang.String r6 = "value"
            kotlin.jvm.internal.l.e(r4, r6)
            s(r1, r4, r9, r5)
            goto L46
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: W2.u.r(org.json.JSONObject, java.lang.String, H1.C):void");
    }

    public static void s(String str, Object obj, C c6, boolean z2) {
        Class<?> cls = obj.getClass();
        if (!JSONObject.class.isAssignableFrom(cls)) {
            if (JSONArray.class.isAssignableFrom(cls)) {
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                for (int i5 = 0; i5 < length; i5++) {
                    String format = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{str, Integer.valueOf(i5)}, 2));
                    Object opt = jSONArray.opt(i5);
                    kotlin.jvm.internal.l.e(opt, "jsonArray.opt(i)");
                    s(format, opt, c6, z2);
                }
                return;
            }
            if (String.class.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls)) {
                c6.a(str, obj.toString());
                return;
            }
            if (!Date.class.isAssignableFrom(cls)) {
                String str2 = F.j;
                w wVar = w.f1987a;
                return;
            } else {
                String format2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
                kotlin.jvm.internal.l.e(format2, "iso8601DateFormat.format(date)");
                c6.a(str, format2);
                return;
            }
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (z2) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                String format3 = String.format("%s[%s]", Arrays.copyOf(new Object[]{str, next}, 2));
                Object opt2 = jSONObject.opt(next);
                kotlin.jvm.internal.l.e(opt2, "jsonObject.opt(propertyName)");
                s(format3, opt2, c6, z2);
            }
            return;
        }
        if (jSONObject.has(ViewHierarchyConstants.ID_KEY)) {
            String optString = jSONObject.optString(ViewHierarchyConstants.ID_KEY);
            kotlin.jvm.internal.l.e(optString, "jsonObject.optString(\"id\")");
            s(str, optString, c6, z2);
        } else if (jSONObject.has("url")) {
            String optString2 = jSONObject.optString("url");
            kotlin.jvm.internal.l.e(optString2, "jsonObject.optString(\"url\")");
            s(str, optString2, c6, z2);
        } else if (jSONObject.has("fbsdk:create_object")) {
            String jSONObject2 = jSONObject.toString();
            kotlin.jvm.internal.l.e(jSONObject2, "jsonObject.toString()");
            s(str, jSONObject2, c6, z2);
        }
    }

    public static void t(H h6, N1.A a3, int i5, URL url, FilterOutputStream filterOutputStream, boolean z2) {
        String b2;
        E e6 = new E();
        e6.f1833c = filterOutputStream;
        e6.f1834d = a3;
        e6.f1831a = true;
        e6.f1832b = z2;
        if (i5 == 1) {
            F f6 = (F) h6.f1851U.get(0);
            HashMap hashMap = new HashMap();
            for (String key : f6.f1840d.keySet()) {
                Object obj = f6.f1840d.get(key);
                if (n(obj)) {
                    kotlin.jvm.internal.l.e(key, "key");
                    hashMap.put(key, new z(f6, obj));
                }
            }
            synchronized (w.f1988b) {
            }
            Bundle bundle = f6.f1840d;
            for (String key2 : bundle.keySet()) {
                Object obj2 = bundle.get(key2);
                if (o(obj2)) {
                    kotlin.jvm.internal.l.e(key2, "key");
                    e6.g(key2, obj2, f6);
                }
            }
            synchronized (w.f1988b) {
            }
            w(hashMap, e6);
            JSONObject jSONObject = f6.f1839c;
            if (jSONObject != null) {
                String path = url.getPath();
                kotlin.jvm.internal.l.e(path, "url.path");
                r(jSONObject, path, e6);
                return;
            }
            return;
        }
        h6.getClass();
        Iterator<E> it = h6.iterator();
        while (true) {
            if (it.hasNext()) {
                C0144a c0144a = ((F) it.next()).f1837a;
                if (c0144a != null) {
                    b2 = c0144a.f1902Z;
                    break;
                }
            } else {
                String str = F.j;
                b2 = w.b();
                break;
            }
        }
        if (b2.length() == 0) {
            throw new H1.q("App ID was not specified at the request or Settings.");
        }
        e6.a("batch_app_id", b2);
        HashMap hashMap2 = new HashMap();
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = h6.iterator();
        while (it2.hasNext()) {
            F f7 = (F) it2.next();
            f7.getClass();
            JSONObject jSONObject2 = new JSONObject();
            String h7 = f7.h(String.format("https://graph.%s", Arrays.copyOf(new Object[]{w.e()}, 1)));
            f7.a();
            Uri parse = Uri.parse(f7.b(h7, true));
            String format = String.format("%s?%s", Arrays.copyOf(new Object[]{parse.getPath(), parse.getQuery()}, 2));
            jSONObject2.put("relative_url", format);
            jSONObject2.put("method", f7.f1844h);
            C0144a c0144a2 = f7.f1837a;
            if (c0144a2 != null) {
                N1.A.f2570c.t(c0144a2.f1899W);
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> it3 = f7.f1840d.keySet().iterator();
            while (true) {
                boolean hasNext = it3.hasNext();
                String str2 = F.j;
                if (!hasNext) {
                    break;
                }
                Object obj3 = f7.f1840d.get(it3.next());
                if (n(obj3)) {
                    String format2 = String.format(Locale.ROOT, "%s%d", Arrays.copyOf(new Object[]{Constants.FILE, Integer.valueOf(hashMap2.size())}, 2));
                    arrayList.add(format2);
                    hashMap2.put(format2, new z(f7, obj3));
                }
            }
            if (!arrayList.isEmpty()) {
                jSONObject2.put("attached_files", TextUtils.join(",", arrayList));
            }
            JSONObject jSONObject3 = f7.f1839c;
            if (jSONObject3 != null) {
                ArrayList arrayList2 = new ArrayList();
                B.D d4 = new B.D();
                d4.f69a = arrayList2;
                r(jSONObject3, format, d4);
                jSONObject2.put("body", TextUtils.join("&", arrayList2));
            }
            jSONArray.put(jSONObject2);
        }
        String jSONArray2 = jSONArray.toString();
        kotlin.jvm.internal.l.e(jSONArray2, "requestJsonArray.toString()");
        e6.a("batch", jSONArray2);
        synchronized (w.f1988b) {
        }
        w(hashMap2, e6);
    }

    public static void u(H requests, ArrayList arrayList) {
        kotlin.jvm.internal.l.f(requests, "requests");
        int size = requests.f1851U.size();
        ArrayList arrayList2 = new ArrayList();
        for (int i5 = 0; i5 < size; i5++) {
            F f6 = (F) requests.f1851U.get(i5);
            if (f6.f1843g != null) {
                arrayList2.add(new Pair(f6.f1843g, arrayList.get(i5)));
            }
        }
        if (arrayList2.size() > 0) {
            RunnableC0008c runnableC0008c = new RunnableC0008c(18, arrayList2, requests);
            Handler handler = requests.f1849S;
            if (handler != null) {
                handler.post(runnableC0008c);
            } else {
                runnableC0008c.run();
            }
        }
    }

    public static void w(HashMap hashMap, E e6) {
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = F.j;
            if (n(((z) entry.getValue()).f2007b)) {
                e6.g((String) entry.getKey(), ((z) entry.getValue()).f2007b, ((z) entry.getValue()).f2006a);
            }
        }
    }

    public static void x(H requests, HttpURLConnection httpURLConnection) {
        boolean z2;
        Throwable th;
        kotlin.jvm.internal.l.f(requests, "requests");
        N1.A a3 = new N1.A();
        int size = requests.f1851U.size();
        Iterator<E> it = requests.iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                z2 = true;
                break;
            }
            F f6 = (F) it.next();
            Iterator<String> it2 = f6.f1840d.keySet().iterator();
            while (it2.hasNext()) {
                if (n(f6.f1840d.get(it2.next()))) {
                    z2 = false;
                    break loop0;
                }
            }
        }
        FilterOutputStream filterOutputStream = null;
        H1.J j = size == 1 ? ((F) requests.f1851U.get(0)).f1844h : null;
        H1.J j6 = H1.J.f1859T;
        if (j == null) {
            j = j6;
        }
        httpURLConnection.setRequestMethod(j.name());
        if (z2) {
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        } else {
            httpURLConnection.setRequestProperty("Content-Type", String.format("multipart/form-data; boundary=%s", Arrays.copyOf(new Object[]{F.j}, 1)));
        }
        URL url = httpURLConnection.getURL();
        synchronized (w.f1988b) {
        }
        a3.a(requests.f1850T, "Id");
        kotlin.jvm.internal.l.e(url, "url");
        a3.a(url, "URL");
        String requestMethod = httpURLConnection.getRequestMethod();
        kotlin.jvm.internal.l.e(requestMethod, "connection.requestMethod");
        a3.a(requestMethod, "Method");
        String requestProperty = httpURLConnection.getRequestProperty("User-Agent");
        kotlin.jvm.internal.l.e(requestProperty, "connection.getRequestProperty(\"User-Agent\")");
        a3.a(requestProperty, "User-Agent");
        String requestProperty2 = httpURLConnection.getRequestProperty("Content-Type");
        kotlin.jvm.internal.l.e(requestProperty2, "connection.getRequestProperty(\"Content-Type\")");
        a3.a(requestProperty2, "Content-Type");
        httpURLConnection.setConnectTimeout(0);
        httpURLConnection.setReadTimeout(0);
        if (j != j6) {
            String sb = a3.f2573b.toString();
            kotlin.jvm.internal.l.e(sb, "contents.toString()");
            L3.a.s(H1.K.f1861S, a3.f2572a, sb);
            a3.f2573b = new StringBuilder();
            return;
        }
        httpURLConnection.setDoOutput(true);
        try {
            FilterOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            if (z2) {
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
            Iterator it3 = requests.f1852V.iterator();
            while (it3.hasNext()) {
            }
            Iterator<E> it4 = requests.iterator();
            while (it4.hasNext()) {
                A a6 = ((F) it4.next()).f1843g;
            }
            t(requests, a3, size, url, bufferedOutputStream, z2);
            bufferedOutputStream.close();
            String sb2 = a3.f2573b.toString();
            kotlin.jvm.internal.l.e(sb2, "contents.toString()");
            L3.a.s(H1.K.f1861S, a3.f2572a, sb2);
            a3.f2573b = new StringBuilder();
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static HttpURLConnection y(H requests) {
        kotlin.jvm.internal.l.f(requests, "requests");
        Iterator<E> it = requests.iterator();
        while (it.hasNext()) {
            F f6 = (F) it.next();
            if (H1.J.f1858S == f6.f1844h && K.y(f6.f1840d.getString("fields"))) {
                L3.a aVar = N1.A.f2570c;
                H1.K k6 = H1.K.f1864V;
                StringBuilder sb = new StringBuilder("GET requests for /");
                String str = f6.f1838b;
                if (str == null) {
                    str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                }
                sb.append(str);
                sb.append(" should contain an explicit \"fields\" parameter.");
                L3.a.s(k6, "Request", sb.toString());
            }
        }
        try {
            HttpURLConnection httpURLConnection = null;
            try {
                httpURLConnection = b(requests.f1851U.size() == 1 ? new URL(((F) requests.f1851U.get(0)).g()) : new URL(String.format("https://graph.%s", Arrays.copyOf(new Object[]{w.e()}, 1))));
                x(requests, httpURLConnection);
                return httpURLConnection;
            } catch (IOException e6) {
                K.j(httpURLConnection);
                throw new H1.q("could not construct request body", e6);
            } catch (JSONException e7) {
                K.j(httpURLConnection);
                throw new H1.q("could not construct request body", e7);
            }
        } catch (MalformedURLException e8) {
            throw new H1.q("could not construct URL for request", e8);
        }
    }

    public static void z(Z3.d dVar, StringBuilder sb) {
        int charAt = (sb.charAt(1) * '(') + (sb.charAt(0) * 1600) + sb.charAt(2) + 1;
        dVar.f5078c.append(new String(new char[]{(char) (charAt / 256), (char) (charAt % 256)}));
        sb.delete(0, 3);
    }

    @Override // j2.InterfaceC1469e
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.InterfaceC1094j3
    public String c(Object obj) {
        return ((C1031b4) obj).f7833S;
    }

    public int d(char c6, StringBuilder sb) {
        if (c6 == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c6 >= '0' && c6 <= '9') {
            sb.append((char) (c6 - ','));
            return 1;
        }
        if (c6 >= 'A' && c6 <= 'Z') {
            sb.append((char) (c6 - '3'));
            return 1;
        }
        if (c6 < ' ') {
            sb.append((char) 0);
            sb.append(c6);
            return 2;
        }
        if (c6 >= '!' && c6 <= '/') {
            sb.append((char) 1);
            sb.append((char) (c6 - '!'));
            return 2;
        }
        if (c6 >= ':' && c6 <= '@') {
            sb.append((char) 1);
            sb.append((char) (c6 - '+'));
            return 2;
        }
        if (c6 >= '[' && c6 <= '_') {
            sb.append((char) 1);
            sb.append((char) (c6 - 'E'));
            return 2;
        }
        if (c6 < '`' || c6 > 127) {
            sb.append("\u0001\u001e");
            return d((char) (c6 - 128), sb) + 2;
        }
        sb.append((char) 2);
        sb.append((char) (c6 - '`'));
        return 2;
    }

    @Override // Z3.c
    public void e(Z3.d dVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!dVar.b()) {
                break;
            }
            char a3 = dVar.a();
            dVar.f5079d++;
            int d4 = d(a3, sb);
            int length = dVar.f5078c.length() + ((sb.length() / 3) << 1);
            dVar.c(length);
            int i5 = dVar.f5081f.f5089b - length;
            if (!dVar.b()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && (i5 < 2 || i5 > 2)) {
                    int length2 = sb.length();
                    sb.delete(length2 - d4, length2);
                    dVar.f5079d--;
                    d4 = d(dVar.a(), sb2);
                    dVar.f5081f = null;
                }
                while (sb.length() % 3 == 1 && ((d4 <= 3 && i5 != 1) || d4 > 3)) {
                    int length3 = sb.length();
                    sb.delete(length3 - d4, length3);
                    dVar.f5079d--;
                    d4 = d(dVar.a(), sb2);
                    dVar.f5081f = null;
                }
            } else if (sb.length() % 3 == 0) {
                if (E3.f(dVar.f5076a, dVar.f5079d, i()) != i()) {
                    dVar.f5080e = 0;
                    break;
                }
            }
        }
        m(dVar, sb);
    }

    @Override // Y2.Q7
    public Object f(Object obj) {
        switch (this.f3624S) {
            case 7:
                return new O3.e((f8) obj);
            default:
                M3 m32 = (M3) obj;
                List d4 = Q3.e.d(m32.f4536T);
                String str = m32.f4539W;
                if (D3.b(str)) {
                    str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                }
                String str2 = str;
                Rect b2 = Q3.e.b(d4);
                String str3 = m32.f4541Y;
                if (D3.b(str3)) {
                    str3 = "und";
                }
                return new O3.b(str2, b2, d4, str3, AbstractC0357y3.a(Arrays.asList(m32.f4535S), new I3.a(10)), m32.f4540X, m32.f4536T.f4491W);
        }
    }

    public int i() {
        return 1;
    }

    @Override // P2.e
    public P2.d j(Context context, String str, P2.c cVar) {
        P2.d dVar = new P2.d();
        int a3 = cVar.a(context, str, true);
        dVar.f2856b = a3;
        if (a3 != 0) {
            dVar.f2857c = 1;
            return dVar;
        }
        int b2 = cVar.b(context, str);
        dVar.f2855a = b2;
        if (b2 != 0) {
            dVar.f2857c = -1;
        }
        return dVar;
    }

    public void m(Z3.d dVar, StringBuilder sb) {
        int length = (sb.length() / 3) << 1;
        int length2 = sb.length() % 3;
        int length3 = dVar.f5078c.length() + length;
        dVar.c(length3);
        int i5 = dVar.f5081f.f5089b - length3;
        if (length2 == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                z(dVar, sb);
            }
            if (dVar.b()) {
                dVar.d((char) 254);
            }
        } else if (i5 == 1 && length2 == 1) {
            while (sb.length() >= 3) {
                z(dVar, sb);
            }
            if (dVar.b()) {
                dVar.d((char) 254);
            }
            dVar.f5079d--;
        } else {
            if (length2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }
            while (sb.length() >= 3) {
                z(dVar, sb);
            }
            if (i5 > 0 || dVar.b()) {
                dVar.d((char) 254);
            }
        }
        dVar.f5080e = 0;
    }

    @Override // E2.i
    public void v(Object obj, Object obj2) {
        C2.d dVar;
        C1498k c1498k = (C1498k) obj2;
        U2.l lVar = (U2.l) obj;
        b3.b bVar = new b3.b(Long.MAX_VALUE, 0, false, null);
        C2.d[] i5 = lVar.i();
        C2.d dVar2 = null;
        int i6 = 0;
        if (i5 != null) {
            int i7 = 0;
            while (true) {
                if (i7 >= i5.length) {
                    dVar = null;
                    break;
                }
                dVar = i5[i7];
                if ("location_updates_with_callback".equals(dVar.f814S)) {
                    break;
                } else {
                    i7++;
                }
            }
            if (dVar != null && dVar.a() >= 1) {
                U2.D d4 = (U2.D) lVar.n();
                U2.o oVar = new U2.o(4, null, new U2.f(1, c1498k), null, null);
                Parcel K5 = d4.K();
                AbstractC0183c.b(K5, bVar);
                AbstractC0183c.b(K5, oVar);
                d4.M(K5, 90);
                return;
            }
        }
        C2.d[] i8 = lVar.i();
        if (i8 != null) {
            while (true) {
                if (i6 >= i8.length) {
                    break;
                }
                C2.d dVar3 = i8[i6];
                if ("get_last_location_with_request".equals(dVar3.f814S)) {
                    dVar2 = dVar3;
                    break;
                }
                i6++;
            }
            if (dVar2 != null && dVar2.a() >= 1) {
                U2.D d6 = (U2.D) lVar.n();
                U2.f fVar = new U2.f(1, c1498k);
                Parcel K6 = d6.K();
                AbstractC0183c.b(K6, bVar);
                K6.writeStrongBinder(fVar);
                d6.M(K6, 82);
                return;
            }
        }
        U2.D d7 = (U2.D) lVar.n();
        Parcel L5 = d7.L(d7.K(), 7);
        Location location = (Location) AbstractC0183c.a(L5, Location.CREATOR);
        L5.recycle();
        c1498k.b(location);
    }

    @Override // g3.InterfaceC1412w
    public Object zza() {
        switch (this.f3624S) {
            case IWLAN_VALUE:
                return new Boolean(((Boolean) C0913o1.f7471b.get()).booleanValue());
            case LTE_CA_VALUE:
                List list = G.f9110a;
                C0824f1.f7316T.get();
                return (String) C0844h1.f7349a.i(4, "measurement.gbraid_campaign.campaign_params_triggering_info_update", "gclid,gbraid,gad_campaignid").get();
            case 20:
                List list2 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(1000L, "measurement.upload.max_error_events_per_day", 69).get()).longValue());
            case Build.API_LEVELS.API_21 /* 21 */:
                List list3 = G.f9110a;
                C0824f1.f7316T.get();
                return (String) C0844h1.f7349a.i(78, "measurement.upload.url", "https://app-measurement.com/a").get();
            case Build.API_LEVELS.API_22 /* 22 */:
                List list4 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(86400000L, "measurement.monitoring.sample_period_millis", 29).get();
            case Build.API_LEVELS.API_23 /* 23 */:
                List list5 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(5000L, "measurement.sgtm.upload.max_queued_batches", 47).get()).longValue());
            case 24:
                List list6 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(240000L, "measurement.sgtm.batch.long_queuing_threshold", 40).get();
            case 25:
                List list7 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(10000L, "measurement.upload.realtime_upload_interval", 33).get();
            case Build.API_LEVELS.API_26 /* 26 */:
                List list8 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(604800000L, "measurement.upload.refresh_blacklisted_config_interval", 34).get();
            case Build.API_LEVELS.API_27 /* 27 */:
                List list9 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(518400000L, "measurement.upload.max_queue_time", 73).get();
            case Build.API_LEVELS.API_28 /* 28 */:
                List list10 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(1000L, "measurement.service_client.reconnect_millis", 38).get();
            default:
                List list11 = G.f9110a;
                R1.f7106T.get();
                return (Long) T1.f7127a.f(-1L, "measurement.test.cached_long_flag", 1).get();
        }
    }
}
