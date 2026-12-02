package o4;

import B.C0003b0;
import B.L0;
import B.n0;
import B.t0;
import E1.x;
import H.C;
import M1.AbstractC0138j;
import M1.C0150w;
import M1.EnumC0147t;
import M1.H;
import M1.T;
import O2.AbstractC0233h8;
import O2.N7;
import O2.RunnableC0225h0;
import U1.y;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.lifecycle.G;
import com.google.crypto.tink.shaded.protobuf.D;
import d2.InterfaceC0907b;
import h2.C1030a;
import h2.C1031b;
import h2.EnumC1032c;
import io.sentry.protocol.User;
import io.sentry.rrweb.RRWebEvent;
import j1.C1359a;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.ReferenceQueue;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.security.Provider;
import java.security.Signature;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.zip.GZIPOutputStream;
import l0.AbstractC1379b;
import n4.C1488c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s5.C1677e;
import s5.C1678f;
import t1.C1693A;
import t1.C1696b;
import t1.C1699e;
import t1.E;
import t1.F;
import t1.J;
import t1.s;
import t1.v;
import t1.w;
import t1.z;
import u.RunnableC1758s;
import u1.AbstractC1773h;
import u1.C1767b;
import u1.C1770e;
import u1.C1776k;
import u1.C1783r;
import u1.EnumC1775j;
import u1.EnumC1784s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1501b implements G2.e, J0.e, U3.p, InterfaceC0907b, w3.c, b3.e, D, r3.k {
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ee, code lost:
    
        r11 = new F.d(D.g.PREVIEW + " or " + D.g.VIDEO_CAPTURE, r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static D.c B(n0 n0Var, C c6) {
        boolean z3;
        boolean z4;
        F.e U6;
        boolean z6;
        A.j jVar = new A.j(6, c6);
        List list = (List) n0Var.f274c;
        x.a("ResolvedFeatureGroup", "resolveFeatureGroup: sessionConfig = " + n0Var + ", lensFacing = " + c6.c());
        Set set = (Set) n0Var.f277f;
        if (set.isEmpty() && list.isEmpty()) {
            return null;
        }
        List<L0> list2 = (List) n0Var.f275d;
        if (set.isEmpty() && list.isEmpty()) {
            throw new IllegalArgumentException("Must have at least one required or preferred feature");
        }
        if (list2 == null || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((L0) it.next()) instanceof C0003b0) {
                    z3 = true;
                    break;
                }
            }
        }
        z3 = false;
        if (list2 == null || !list2.isEmpty()) {
            for (L0 l02 : list2) {
                if ((l02 instanceof t0) || L.g.z(l02)) {
                    z4 = true;
                    break;
                }
            }
        }
        z4 = false;
        Iterator it2 = list2.iterator();
        while (true) {
            if (it2.hasNext()) {
                L0 l03 = (L0) it2.next();
                D.g.Companion.getClass();
                if (D.e.a(l03) == D.g.UNDEFINED) {
                    U6 = new F.c(l03);
                    break;
                }
            } else {
                Iterator it3 = set.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        C.c cVar = (C.c) it3.next();
                        if (cVar instanceof E.d) {
                            if (!z3) {
                                U6 = new F.d(D.g.IMAGE_CAPTURE.toString(), cVar);
                                break;
                            }
                        } else if ((cVar instanceof E.a) || (cVar instanceof E.c) || (cVar instanceof E.f)) {
                        }
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            if (((C.c) obj) instanceof E.d) {
                                z6 = z3;
                            } else {
                                z6 = true;
                            }
                            if (z6) {
                                arrayList.add(obj);
                            }
                        }
                        U6 = jVar.U(n0Var, arrayList, 0, t5.p.f13078H);
                    }
                }
            }
        }
        if (U6 instanceof F.a) {
            D.c cVar2 = ((F.a) U6).f928a;
            x.a("ResolvedFeatureGroup", "resolvedFeatureGroup = " + cVar2);
            return cVar2;
        }
        if (!(U6 instanceof F.b)) {
            if (!(U6 instanceof F.c)) {
                if (U6 instanceof F.d) {
                    StringBuilder sb = new StringBuilder();
                    F.d dVar = (F.d) U6;
                    sb.append(dVar.f931a);
                    sb.append(" must be added for ");
                    sb.append(dVar.f932b);
                    throw new IllegalArgumentException(sb.toString());
                }
                throw new C1677e();
            }
            throw new IllegalArgumentException(((F.c) U6).f930a + " is not supported");
        }
        throw new IllegalArgumentException("Feature group is not supported");
    }

    public static void C(t1.C c6, ArrayList arrayList) {
        G5.i.f("requests", c6);
        ArrayList arrayList2 = c6.f12890M;
        int size = arrayList2.size();
        ArrayList arrayList3 = new ArrayList();
        for (int i6 = 0; i6 < size; i6++) {
            C1693A c1693a = (C1693A) arrayList2.get(i6);
            if (c1693a.f12882g != null) {
                arrayList3.add(new Pair(c1693a.f12882g, arrayList.get(i6)));
            }
        }
        if (arrayList3.size() > 0) {
            y yVar = new y(arrayList3, 26, c6);
            Handler handler = c6.f12888H;
            if (handler != null) {
                handler.post(yVar);
            } else {
                yVar.run();
            }
        }
    }

    public static void D(HashMap hashMap, n.t0 t0Var) {
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = C1693A.j;
            if (q(((v) entry.getValue()).f13016b)) {
                t0Var.g((String) entry.getKey(), ((v) entry.getValue()).f13016b, ((v) entry.getValue()).f13015a);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void E(HttpURLConnection httpURLConnection, t1.C c6) {
        boolean z3;
        int i6;
        E e5;
        Throwable th;
        FilterOutputStream filterOutputStream;
        FilterOutputStream gZIPOutputStream;
        G5.i.f("requests", c6);
        H h6 = new H(F.REQUESTS);
        ArrayList arrayList = c6.f12890M;
        int size = arrayList.size();
        Iterator<E> it = c6.iterator();
        loop0: while (true) {
            z3 = false;
            if (it.hasNext()) {
                C1693A c1693a = (C1693A) it.next();
                Iterator<String> it2 = c1693a.f12879d.keySet().iterator();
                while (it2.hasNext()) {
                    if (q(c1693a.f12879d.get(it2.next()))) {
                        i6 = 0;
                        break loop0;
                    }
                }
            } else {
                i6 = 0;
                z3 = true;
                break;
            }
        }
        if (size == 1) {
            e5 = ((C1693A) arrayList.get(i6)).f12883h;
        } else {
            e5 = null;
        }
        if (e5 == null) {
            e5 = E.POST;
        }
        httpURLConnection.setRequestMethod(e5.name());
        if (z3) {
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        } else {
            httpURLConnection.setRequestProperty("Content-Type", String.format("multipart/form-data; boundary=%s", Arrays.copyOf(new Object[]{C1693A.j}, 1)));
        }
        URL url = httpURLConnection.getURL();
        h6.b();
        h6.a("Id", c6.f12889L);
        G5.i.e("url", url);
        h6.a("URL", url);
        String requestMethod = httpURLConnection.getRequestMethod();
        G5.i.e("connection.requestMethod", requestMethod);
        h6.a("Method", requestMethod);
        String requestProperty = httpURLConnection.getRequestProperty("User-Agent");
        G5.i.e("connection.getRequestProperty(\"User-Agent\")", requestProperty);
        h6.a("User-Agent", requestProperty);
        String requestProperty2 = httpURLConnection.getRequestProperty("Content-Type");
        G5.i.e("connection.getRequestProperty(\"Content-Type\")", requestProperty2);
        h6.a("Content-Type", requestProperty2);
        httpURLConnection.setConnectTimeout(i6);
        httpURLConnection.setReadTimeout(i6);
        E e6 = E.POST;
        String str = h6.f2002b;
        F f2 = h6.f2001a;
        if (e5 == e6) {
            httpURLConnection.setDoOutput(true);
            try {
                FilterOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                if (z3) {
                    try {
                        gZIPOutputStream = new GZIPOutputStream(bufferedOutputStream);
                    } catch (Throwable th2) {
                        th = th2;
                        filterOutputStream = bufferedOutputStream;
                        if (filterOutputStream == null) {
                        }
                    }
                } else {
                    gZIPOutputStream = bufferedOutputStream;
                }
                try {
                    Iterator it3 = c6.f12891Q.iterator();
                    while (it3.hasNext()) {
                    }
                    Iterator<E> it4 = c6.iterator();
                    while (it4.hasNext()) {
                        w wVar = ((C1693A) it4.next()).f12882g;
                    }
                    z(c6, h6, size, url, gZIPOutputStream, z3);
                    gZIPOutputStream.close();
                    String sb = h6.f2003c.toString();
                    G5.i.e("contents.toString()", sb);
                    u(f2, str, sb);
                    h6.f2003c = new StringBuilder();
                } catch (Throwable th3) {
                    th = th3;
                    filterOutputStream = gZIPOutputStream;
                    if (filterOutputStream == null) {
                        filterOutputStream.close();
                        throw th;
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                filterOutputStream = null;
            }
        } else {
            String sb2 = h6.f2003c.toString();
            G5.i.e("contents.toString()", sb2);
            u(f2, str, sb2);
            h6.f2003c = new StringBuilder();
        }
    }

    public static HttpURLConnection F(t1.C c6) {
        URL url;
        G5.i.f("requests", c6);
        ArrayList arrayList = c6.f12890M;
        Iterator<E> it = c6.iterator();
        while (it.hasNext()) {
            C1693A c1693a = (C1693A) it.next();
            if (E.GET == c1693a.f12883h && T.y(c1693a.f12879d.getString("fields"))) {
                C1501b c1501b = H.f1999d;
                F f2 = F.DEVELOPER_ERRORS;
                StringBuilder sb = new StringBuilder("GET requests for /");
                String str = c1693a.f12877b;
                if (str == null) {
                    str = "";
                }
                sb.append(str);
                sb.append(" should contain an explicit \"fields\" parameter.");
                u(f2, "Request", sb.toString());
            }
        }
        try {
            if (arrayList.size() == 1) {
                url = new URL(((C1693A) arrayList.get(0)).g());
            } else {
                url = new URL(String.format("https://graph.%s", Arrays.copyOf(new Object[]{s.e()}, 1)));
            }
            HttpURLConnection httpURLConnection = null;
            try {
                httpURLConnection = f(url);
                E(httpURLConnection, c6);
                return httpURLConnection;
            } catch (IOException e5) {
                T.k(httpURLConnection);
                throw new RuntimeException("could not construct request body", e5);
            } catch (JSONException e6) {
                T.k(httpURLConnection);
                throw new RuntimeException("could not construct request body", e6);
            }
        } catch (MalformedURLException e7) {
            throw new RuntimeException("could not construct URL for request", e7);
        }
    }

    public static final void a(C1770e c1770e, C1767b c1767b) {
        boolean z3;
        String str = c1770e.f13447X;
        boolean z4 = c1770e.f13445M;
        String str2 = C1776k.f13454c;
        C1488c c1488c = AbstractC1773h.f13450a;
        if (!R1.a.b(AbstractC1773h.class)) {
            try {
                G5.i.f("accessTokenAppId", c1767b);
                AbstractC1773h.f13451b.execute(new RunnableC1758s(c1767b, 3, c1770e));
            } catch (Throwable th) {
                R1.a.a(th, AbstractC1773h.class);
            }
        }
        boolean z6 = false;
        int i6 = 1;
        if (C0150w.b(EnumC0147t.OnDevicePostInstallEventProcessing) && I1.b.a()) {
            String str3 = c1767b.f13433H;
            if (!R1.a.b(I1.b.class)) {
                try {
                    I1.b bVar = I1.b.f1462a;
                    if (!R1.a.b(bVar)) {
                        if (z4) {
                            try {
                                if (I1.b.f1463b.contains(str)) {
                                    z3 = true;
                                    if (z4 || z3) {
                                        s.c().execute(new B1.b(str3, c1770e, i6));
                                    }
                                }
                            } catch (Throwable th2) {
                                R1.a.a(th2, bVar);
                            }
                        }
                        z3 = false;
                        if (z4) {
                        }
                        s.c().execute(new B1.b(str3, c1770e, i6));
                    }
                } catch (Throwable th3) {
                    R1.a.a(th3, I1.b.class);
                }
            }
        }
        if (C0150w.b(EnumC0147t.GPSARATriggers)) {
            B1.e.f655a.d(c1767b.f13433H, c1770e);
        }
        if (C0150w.b(EnumC0147t.GPSPACAProcessing)) {
            C1.a aVar = C1.a.f676a;
            String str4 = c1767b.f13433H;
            if (!R1.a.b(aVar)) {
                try {
                    if (!C1.a.f679d) {
                        C1.a.a();
                    }
                    if (C1.a.f678c) {
                        String str5 = null;
                        try {
                            JSONObject jSONObject = c1770e.f13443H;
                            if (jSONObject != null) {
                                str5 = jSONObject.getString("_eventName");
                            }
                        } catch (JSONException unused) {
                            Log.w(C1.a.f677b, "Failed to get event name from event.");
                        }
                        aVar.b(str4, str5);
                    }
                } catch (Throwable th4) {
                    R1.a.a(th4, aVar);
                }
            }
        }
        if (!z4) {
            if (!R1.a.b(C1776k.class)) {
                try {
                    z6 = C1776k.f13459h;
                } catch (Throwable th5) {
                    R1.a.a(th5, C1776k.class);
                }
            }
            if (!z6) {
                if (G5.i.a(str, "fb_mobile_activate_app")) {
                    if (!R1.a.b(C1776k.class)) {
                        try {
                            C1776k.f13459h = true;
                            return;
                        } catch (Throwable th6) {
                            R1.a.a(th6, C1776k.class);
                            return;
                        }
                    }
                    return;
                }
                C1501b c1501b = H.f1999d;
                s(F.APP_EVENTS, "AppEvents", "Warning: Please call AppEventsLogger.activateApp(...)from the long-lived activity's onResume() methodbefore logging other app events.");
            }
        }
    }

    public static final String d(Object obj) {
        String str = C1693A.j;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof Boolean) && !(obj instanceof Number)) {
            if (obj instanceof Date) {
                String format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
                G5.i.e("iso8601DateFormat.format(value)", format);
                return format;
            }
            throw new IllegalArgumentException("Unsupported parameter type.");
        }
        return obj.toString();
    }

    public static C1678f e(Bundle bundle, C1783r c1783r, boolean z3) {
        String str;
        String str2;
        String str3 = "0";
        if (!G1.k.c()) {
            str = "0";
        } else {
            str = "1";
        }
        Map map = C1783r.f13464b;
        EnumC1784s enumC1784s = EnumC1784s.IAPParameters;
        C1678f b6 = AbstractC0233h8.b(enumC1784s, "is_implicit_purchase_logging_enabled", str, bundle, c1783r);
        Object c6 = AbstractC0233h8.c(enumC1784s, "fb_iap_product_id", bundle, c1783r);
        String str4 = null;
        if (c6 instanceof String) {
            str2 = (String) c6;
        } else {
            str2 = null;
        }
        if (!z3) {
            if (bundle != null) {
                str4 = bundle.getString("fb_content_id");
            }
            if (str4 == null && str2 != null) {
                C1678f b7 = AbstractC0233h8.b(enumC1784s, "fb_content_id", str2, bundle, c1783r);
                b6 = AbstractC0233h8.b(enumC1784s, "android_dynamic_ads_content_id", "client_manual", (Bundle) b7.f12839H, (C1783r) b7.f12840L);
            }
        }
        Bundle bundle2 = (Bundle) b6.f12839H;
        C1783r c1783r2 = (C1783r) b6.f12840L;
        if (J.c()) {
            str3 = "1";
        }
        C1678f b8 = AbstractC0233h8.b(enumC1784s, "is_autolog_app_events_enabled", str3, bundle2, c1783r2);
        return new C1678f((Bundle) b8.f12839H, (C1783r) b8.f12840L);
    }

    public static HttpURLConnection f(URL url) {
        URLConnection openConnection = url.openConnection();
        G5.i.d("null cannot be cast to non-null type java.net.HttpURLConnection", openConnection);
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        if (C1693A.f12875l == null) {
            C1693A.f12875l = String.format("%s.%s", Arrays.copyOf(new Object[]{"FBAndroidSDK", "18.1.3"}, 2));
        }
        httpURLConnection.setRequestProperty("User-Agent", C1693A.f12875l);
        httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
        httpURLConnection.setChunkedStreamingMode(0);
        return httpURLConnection;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [t1.n, java.lang.RuntimeException] */
    public static ArrayList h(t1.C c6) {
        Exception exc;
        HttpURLConnection httpURLConnection;
        ArrayList arrayList;
        G5.i.f("requests", c6);
        AbstractC0138j.k(c6);
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = F(c6);
            exc = null;
        } catch (Exception e5) {
            exc = e5;
            httpURLConnection = null;
        } catch (Throwable th) {
            th = th;
            T.k(httpURLConnection2);
            throw th;
        }
        try {
            if (httpURLConnection != null) {
                arrayList = i(httpURLConnection, c6);
            } else {
                ArrayList a6 = N7.a(c6.f12890M, null, new RuntimeException(exc));
                C(c6, a6);
                arrayList = a6;
            }
            T.k(httpURLConnection);
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            T.k(httpURLConnection2);
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [t1.n, java.lang.RuntimeException] */
    public static ArrayList i(HttpURLConnection httpURLConnection, t1.C c6) {
        ArrayList a6;
        G5.i.f("requests", c6);
        InputStream inputStream = null;
        try {
            try {
            } catch (t1.n e5) {
                C1501b c1501b = H.f1999d;
                t(F.REQUESTS, "Response", "Response <Error>: %s", e5);
                a6 = N7.a(c6, httpURLConnection, e5);
            } catch (Exception e6) {
                C1501b c1501b2 = H.f1999d;
                t(F.REQUESTS, "Response", "Response <Error>: %s", e6);
                a6 = N7.a(c6, httpURLConnection, new RuntimeException(e6));
            }
            if (s.g()) {
                if (httpURLConnection.getResponseCode() >= 400) {
                    inputStream = httpURLConnection.getErrorStream();
                } else {
                    inputStream = httpURLConnection.getInputStream();
                }
                a6 = N7.c(inputStream, httpURLConnection, c6);
                T.d(inputStream);
                httpURLConnection.disconnect();
                int size = c6.f12890M.size();
                if (size == a6.size()) {
                    C(c6, a6);
                    C1699e d6 = C1699e.f12940f.d();
                    C1696b c1696b = d6.f12944c;
                    if (c1696b != null) {
                        long time = new Date().getTime();
                        if (c1696b.f12927Y.a() && time - d6.f12946e.getTime() > 3600000 && time - c1696b.f12928Z.getTime() > 86400000) {
                            if (G5.i.a(Looper.getMainLooper(), Looper.myLooper())) {
                                d6.a();
                            } else {
                                new Handler(Looper.getMainLooper()).post(new G(25, d6));
                            }
                        }
                    }
                    return a6;
                }
                throw new t1.n(String.format(Locale.US, "Received %d responses while expecting %d", Arrays.copyOf(new Object[]{Integer.valueOf(a6.size()), Integer.valueOf(size)}, 2)));
            }
            Log.e("t1.D", "GraphRequest can't be used when Facebook SDK isn't fully initialized");
            throw new t1.n("GraphRequest can't be used when Facebook SDK isn't fully initialized");
        } catch (Throwable th) {
            T.d(null);
            throw th;
        }
    }

    public static EnumC1775j l() {
        EnumC1775j enumC1775j;
        synchronized (C1776k.c()) {
            enumC1775j = null;
            if (!R1.a.b(C1776k.class)) {
                try {
                    enumC1775j = C1776k.f13456e;
                } catch (Throwable th) {
                    R1.a.a(th, C1776k.class);
                }
            }
        }
        return enumC1775j;
    }

    public static String m() {
        n1.h hVar = new n1.h(17);
        if (!s.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false)) {
            C1359a c1359a = new C1359a(s.a());
            try {
                c1359a.c(new Q3.c(c1359a, hVar));
            } catch (Exception unused) {
            }
        }
        return s.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("install_referrer", null);
    }

    public static void o() {
        synchronized (C1776k.c()) {
            if (C1776k.b() != null) {
                return;
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
            if (!R1.a.b(C1776k.class)) {
                try {
                    C1776k.f13455d = scheduledThreadPoolExecutor;
                } catch (Throwable th) {
                    R1.a.a(th, C1776k.class);
                }
            }
            E1.c cVar = new E1.c(17);
            ScheduledThreadPoolExecutor b6 = C1776k.b();
            if (b6 != null) {
                b6.scheduleAtFixedRate(cVar, 0L, 86400L, TimeUnit.SECONDS);
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
    }

    public static boolean q(Object obj) {
        if (!(obj instanceof Bitmap) && !(obj instanceof byte[]) && !(obj instanceof Uri) && !(obj instanceof ParcelFileDescriptor) && !(obj instanceof z)) {
            return false;
        }
        return true;
    }

    public static boolean r(Object obj) {
        if (!(obj instanceof String) && !(obj instanceof Boolean) && !(obj instanceof Number) && !(obj instanceof Date)) {
            return false;
        }
        return true;
    }

    public static void s(F f2, String str, String str2) {
        G5.i.f("behavior", f2);
        G5.i.f(RRWebEvent.JsonKeys.TAG, str);
        G5.i.f("string", str2);
        u(f2, str, str2);
    }

    public static void t(F f2, String str, String str2, Object... objArr) {
        G5.i.f("behavior", f2);
        G5.i.f(RRWebEvent.JsonKeys.TAG, str);
        s.h(f2);
    }

    public static void u(F f2, String str, String str2) {
        G5.i.f("behavior", f2);
        G5.i.f(RRWebEvent.JsonKeys.TAG, str);
        G5.i.f("string", str2);
        s.h(f2);
    }

    public static C1693A v(C1696b c1696b, String str, w wVar) {
        return new C1693A(c1696b, str, null, null, wVar);
    }

    public static C1693A w(C1696b c1696b, String str, JSONObject jSONObject, w wVar) {
        C1693A c1693a = new C1693A(c1696b, str, null, E.POST, wVar);
        c1693a.f12878c = jSONObject;
        return c1693a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void x(JSONObject jSONObject, String str, t1.y yVar) {
        String str2;
        boolean z3;
        Iterator<String> keys;
        boolean z4;
        Matcher matcher = C1693A.f12874k.matcher(str);
        if (matcher.matches()) {
            str2 = matcher.group(1);
            G5.i.e("matcher.group(1)", str2);
        } else {
            str2 = str;
        }
        if (O5.p.g(str2, "me/") || O5.p.g(str2, "/me/")) {
            int l4 = O5.h.l(str, ":", 0, false, 6);
            int l6 = O5.h.l(str, "?", 0, false, 6);
            if (l4 > 3 && (l6 == -1 || l4 < l6)) {
                z3 = true;
                keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object opt = jSONObject.opt(next);
                    if (z3 && O5.p.d(next, "image")) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    G5.i.e("key", next);
                    G5.i.e("value", opt);
                    y(next, opt, yVar, z4);
                }
            }
        }
        z3 = false;
        keys = jSONObject.keys();
        while (keys.hasNext()) {
        }
    }

    public static void y(String str, Object obj, t1.y yVar, boolean z3) {
        Class<?> cls = obj.getClass();
        if (JSONObject.class.isAssignableFrom(cls)) {
            JSONObject jSONObject = (JSONObject) obj;
            if (z3) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    String format = String.format("%s[%s]", Arrays.copyOf(new Object[]{str, next}, 2));
                    Object opt = jSONObject.opt(next);
                    G5.i.e("jsonObject.opt(propertyName)", opt);
                    y(format, opt, yVar, z3);
                }
                return;
            }
            if (jSONObject.has(User.JsonKeys.ID)) {
                String optString = jSONObject.optString(User.JsonKeys.ID);
                G5.i.e("jsonObject.optString(\"id\")", optString);
                y(str, optString, yVar, z3);
                return;
            } else if (jSONObject.has("url")) {
                String optString2 = jSONObject.optString("url");
                G5.i.e("jsonObject.optString(\"url\")", optString2);
                y(str, optString2, yVar, z3);
                return;
            } else {
                if (jSONObject.has("fbsdk:create_object")) {
                    String jSONObject2 = jSONObject.toString();
                    G5.i.e("jsonObject.toString()", jSONObject2);
                    y(str, jSONObject2, yVar, z3);
                    return;
                }
                return;
            }
        }
        if (JSONArray.class.isAssignableFrom(cls)) {
            JSONArray jSONArray = (JSONArray) obj;
            int length = jSONArray.length();
            for (int i6 = 0; i6 < length; i6++) {
                String format2 = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{str, Integer.valueOf(i6)}, 2));
                Object opt2 = jSONArray.opt(i6);
                G5.i.e("jsonArray.opt(i)", opt2);
                y(format2, opt2, yVar, z3);
            }
            return;
        }
        if (!String.class.isAssignableFrom(cls) && !Number.class.isAssignableFrom(cls) && !Boolean.class.isAssignableFrom(cls)) {
            if (Date.class.isAssignableFrom(cls)) {
                String format3 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
                G5.i.e("iso8601DateFormat.format(date)", format3);
                yVar.a(str, format3);
                return;
            }
            String str2 = C1693A.j;
            s sVar = s.f12996a;
            return;
        }
        yVar.a(str, obj.toString());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, t1.y, n.t0] */
    /* JADX WARN: Type inference failed for: r4v5, types: [L0.J, java.lang.Object, t1.y] */
    public static void z(t1.C c6, H h6, int i6, URL url, FilterOutputStream filterOutputStream, boolean z3) {
        String b6;
        ?? obj = new Object();
        obj.f12009c = filterOutputStream;
        obj.f12010d = h6;
        obj.f12007a = true;
        obj.f12008b = z3;
        if (i6 == 1) {
            C1693A c1693a = (C1693A) c6.f12890M.get(0);
            HashMap hashMap = new HashMap();
            for (String str : c1693a.f12879d.keySet()) {
                Object obj2 = c1693a.f12879d.get(str);
                if (q(obj2)) {
                    G5.i.e("key", str);
                    hashMap.put(str, new v(c1693a, obj2));
                }
            }
            h6.b();
            Bundle bundle = c1693a.f12879d;
            for (String str2 : bundle.keySet()) {
                Object obj3 = bundle.get(str2);
                if (r(obj3)) {
                    G5.i.e("key", str2);
                    obj.g(str2, obj3, c1693a);
                }
            }
            h6.b();
            D(hashMap, obj);
            JSONObject jSONObject = c1693a.f12878c;
            if (jSONObject != null) {
                String path = url.getPath();
                G5.i.e("url.path", path);
                x(jSONObject, path, obj);
                return;
            }
            return;
        }
        c6.getClass();
        Iterator<E> it = c6.iterator();
        while (true) {
            if (it.hasNext()) {
                C1696b c1696b = ((C1693A) it.next()).f12876a;
                if (c1696b != null) {
                    b6 = c1696b.f12929a0;
                    break;
                }
            } else {
                String str3 = C1693A.j;
                b6 = s.b();
                break;
            }
        }
        if (b6.length() != 0) {
            obj.a("batch_app_id", b6);
            HashMap hashMap2 = new HashMap();
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = c6.iterator();
            while (it2.hasNext()) {
                C1693A c1693a2 = (C1693A) it2.next();
                c1693a2.getClass();
                String str4 = C1693A.j;
                JSONObject jSONObject2 = new JSONObject();
                String h7 = c1693a2.h(String.format("https://graph.%s", Arrays.copyOf(new Object[]{s.e()}, 1)));
                c1693a2.a();
                Uri parse = Uri.parse(c1693a2.b(h7, true));
                String format = String.format("%s?%s", Arrays.copyOf(new Object[]{parse.getPath(), parse.getQuery()}, 2));
                jSONObject2.put("relative_url", format);
                jSONObject2.put("method", c1693a2.f12883h);
                C1696b c1696b2 = c1693a2.f12876a;
                if (c1696b2 != null) {
                    H.f1999d.A(c1696b2.f12926X);
                }
                ArrayList arrayList = new ArrayList();
                Iterator<String> it3 = c1693a2.f12879d.keySet().iterator();
                while (it3.hasNext()) {
                    Object obj4 = c1693a2.f12879d.get(it3.next());
                    if (q(obj4)) {
                        String format2 = String.format(Locale.ROOT, "%s%d", Arrays.copyOf(new Object[]{"file", Integer.valueOf(hashMap2.size())}, 2));
                        arrayList.add(format2);
                        hashMap2.put(format2, new v(c1693a2, obj4));
                    }
                }
                if (!arrayList.isEmpty()) {
                    jSONObject2.put("attached_files", TextUtils.join(",", arrayList));
                }
                JSONObject jSONObject3 = c1693a2.f12878c;
                if (jSONObject3 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ?? obj5 = new Object();
                    obj5.f1764a = arrayList2;
                    x(jSONObject3, format, obj5);
                    jSONObject2.put("body", TextUtils.join("&", arrayList2));
                }
                jSONArray.put(jSONObject2);
            }
            String jSONArray2 = jSONArray.toString();
            G5.i.e("requestJsonArray.toString()", jSONArray2);
            obj.a("batch", jSONArray2);
            h6.b();
            D(hashMap2, obj);
            return;
        }
        throw new t1.n("App ID was not specified at the request or Settings.");
    }

    public synchronized void A(String str) {
        G5.i.f("accessToken", str);
        s.h(F.INCLUDE_ACCESS_TOKENS);
        synchronized (this) {
            H.f2000e.put(str, "ACCESS_TOKEN_REMOVED");
        }
    }

    @Override // b3.e
    public void P(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to check feature availability", exc);
    }

    @Override // G2.e
    public G2.d b(Context context, String str, G2.c cVar) {
        G2.d dVar = new G2.d();
        int a6 = cVar.a(context, str, true);
        dVar.f1091b = a6;
        if (a6 != 0) {
            dVar.f1092c = 1;
            return dVar;
        }
        int d6 = cVar.d(context, str);
        dVar.f1090a = d6;
        if (d6 != 0) {
            dVar.f1092c = -1;
        }
        return dVar;
    }

    @Override // r3.k
    public Object c(String str, Provider provider) {
        if (provider == null) {
            return Signature.getInstance(str);
        }
        return Signature.getInstance(str, provider);
    }

    @Override // r5.InterfaceC1637a
    public Object get() {
        F3.f fVar = new F3.f(12);
        HashMap hashMap = new HashMap();
        Y1.d dVar = Y1.d.DEFAULT;
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(dVar, new C1031b(30000L, 86400000L, set));
            Y1.d dVar2 = Y1.d.HIGHEST;
            if (set != null) {
                hashMap.put(dVar2, new C1031b(1000L, 86400000L, set));
                Y1.d dVar3 = Y1.d.VERY_LOW;
                if (set != null) {
                    Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(EnumC1032c.DEVICE_IDLE)));
                    if (unmodifiableSet != null) {
                        hashMap.put(dVar3, new C1031b(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= Y1.d.values().length) {
                            new HashMap();
                            return new C1030a(fVar, hashMap);
                        }
                        throw new IllegalStateException("Not all priorities have been configured");
                    }
                    throw new NullPointerException("Null flags");
                }
                throw new NullPointerException("Null flags");
            }
            throw new NullPointerException("Null flags");
        }
        throw new NullPointerException("Null flags");
    }

    @Override // w3.c
    public Object j(l3.q qVar) {
        C1500a c1500a = new C1500a();
        j jVar = new j(0);
        ReferenceQueue referenceQueue = c1500a.f12194a;
        Set set = c1500a.f12195b;
        set.add(new k(c1500a, referenceQueue, set, jVar));
        Thread thread = new Thread(new RunnableC0225h0(referenceQueue, 7, set), "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return c1500a;
    }

    @Override // U3.p
    public Object n() {
        return new ConcurrentSkipListMap();
    }

    public boolean p(CharSequence charSequence) {
        return charSequence instanceof AbstractC1379b;
    }

    @Override // J0.e
    public void g() {
    }

    @Override // J0.e
    public void k(int i6, Object obj) {
    }
}
