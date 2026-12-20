package com.onesignal;

import android.net.TrafficStats;
import android.os.Build;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.api.client.http.HttpMethods;
import com.google.api.client.json.Json;
import com.google.common.net.HttpHeaders;
import com.onesignal.w3;
import java.io.InputStream;
import java.lang.Thread;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Scanner;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* loaded from: classes3.dex */
abstract class j4 {

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25245a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f25246b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ g f25247c;

        a(String str, JSONObject jSONObject, g gVar) {
            this.f25245a = str;
            this.f25246b = jSONObject;
            this.f25247c = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            j4.h(this.f25245a, HttpMethods.PUT, this.f25246b, this.f25247c, 120000, null);
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25248a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f25249b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ g f25250c;

        b(String str, JSONObject jSONObject, g gVar) {
            this.f25248a = str;
            this.f25249b = jSONObject;
            this.f25250c = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            j4.h(this.f25248a, HttpMethods.POST, this.f25249b, this.f25250c, 120000, null);
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25251a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ g f25252b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25253c;

        c(String str, g gVar, String str2) {
            this.f25251a = str;
            this.f25252b = gVar;
            this.f25253c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            j4.h(this.f25251a, null, null, this.f25252b, 60000, this.f25253c);
        }
    }

    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Thread[] f25254a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25255b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25256c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ JSONObject f25257d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ g f25258e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f25259f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f25260g;

        d(Thread[] threadArr, String str, String str2, JSONObject jSONObject, g gVar, int i10, String str3) {
            this.f25254a = threadArr;
            this.f25255b = str;
            this.f25256c = str2;
            this.f25257d = jSONObject;
            this.f25258e = gVar;
            this.f25259f = i10;
            this.f25260g = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f25254a[0] = j4.n(this.f25255b, this.f25256c, this.f25257d, this.f25258e, this.f25259f, this.f25260g);
        }
    }

    class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f25261a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25262b;

        e(g gVar, String str) {
            this.f25261a = gVar;
            this.f25262b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f25261a.b(this.f25262b);
        }
    }

    class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f25263a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f25264b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25265c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Throwable f25266d;

        f(g gVar, int i10, String str, Throwable th) {
            this.f25263a = gVar;
            this.f25264b = i10;
            this.f25265c = str;
            this.f25266d = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f25263a.a(this.f25264b, this.f25265c, this.f25266d);
        }
    }

    static abstract class g {
        g() {
        }

        void a(int i10, String str, Throwable th) {
        }

        void b(String str) {
        }
    }

    private static Thread c(g gVar, int i10, String str, Throwable th) {
        if (gVar == null) {
            return null;
        }
        Thread thread = new Thread(new f(gVar, i10, str, th), "OS_REST_FAILURE_CALLBACK");
        thread.start();
        return thread;
    }

    private static Thread d(g gVar, String str) {
        if (gVar == null) {
            return null;
        }
        Thread thread = new Thread(new e(gVar, str), "OS_REST_SUCCESS_CALLBACK");
        thread.start();
        return thread;
    }

    public static void e(String str, g gVar, String str2) {
        new Thread(new c(str, gVar, str2), "OS_REST_ASYNC_GET").start();
    }

    public static void f(String str, g gVar, String str2) {
        h(str, null, null, gVar, 60000, str2);
    }

    private static int g(int i10) {
        return i10 + 5000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(String str, String str2, JSONObject jSONObject, g gVar, int i10, String str3) {
        if (OSUtils.H()) {
            throw new i3("Method: " + str2 + " was called from the Main Thread!");
        }
        if (str2 == null || !w3.P1(null)) {
            Thread[] threadArr = new Thread[1];
            Thread thread = new Thread(new d(threadArr, str, str2, jSONObject, gVar, i10, str3), "OS_HTTPConnection");
            thread.start();
            try {
                thread.join(g(i10));
                if (thread.getState() != Thread.State.TERMINATED) {
                    thread.interrupt();
                }
                Thread thread2 = threadArr[0];
                if (thread2 != null) {
                    thread2.join();
                }
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
    }

    private static HttpURLConnection i(String str) {
        return (HttpURLConnection) new URL("https://api.onesignal.com/" + str).openConnection();
    }

    public static void j(String str, JSONObject jSONObject, g gVar) {
        new Thread(new b(str, jSONObject, gVar), "OS_REST_ASYNC_POST").start();
    }

    public static void k(String str, JSONObject jSONObject, g gVar) {
        h(str, HttpMethods.POST, jSONObject, gVar, 120000, null);
    }

    public static void l(String str, JSONObject jSONObject, g gVar) {
        new Thread(new a(str, jSONObject, gVar), "OS_REST_ASYNC_PUT").start();
    }

    public static void m(String str, JSONObject jSONObject, g gVar) {
        h(str, HttpMethods.PUT, jSONObject, gVar, 120000, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x02ca, code lost:
    
        if (r10 != null) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Thread n(String str, String str2, JSONObject jSONObject, g gVar, int i10, String str3) {
        HttpURLConnection httpURLConnection;
        Thread c10;
        String next;
        String headerField;
        Throwable th;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 26) {
            TrafficStats.setThreadStatsTag(ModuleDescriptor.MODULE_VERSION);
        }
        int i12 = -1;
        try {
            w3.w wVar = w3.w.DEBUG;
            w3.a(wVar, "OneSignalRestClient: Making request to: https://api.onesignal.com/" + str);
            httpURLConnection = i(str);
            if (i11 < 22) {
                try {
                    if (httpURLConnection instanceof HttpsURLConnection) {
                        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
                        httpsURLConnection.setSSLSocketFactory(new x4(httpsURLConnection.getSSLSocketFactory()));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        if (!(th instanceof ConnectException)) {
                            w3.b(w3.w.WARN, "OneSignalRestClient: " + str2 + " Error thrown from network stack. ", th);
                            c10 = c(gVar, i12, null, th);
                        }
                        w3.a(w3.w.INFO, "OneSignalRestClient: Could not send last request, device is offline. Throwable: " + th.getClass().getName());
                        c10 = c(gVar, i12, null, th);
                    } catch (Throwable th3) {
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th3;
                    }
                }
            }
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setConnectTimeout(i10);
            httpURLConnection.setReadTimeout(i10);
            httpURLConnection.setRequestProperty("SDK-Version", "onesignal/android/" + w3.u0());
            httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT, "application/vnd.onesignal.v1+json");
            if (jSONObject != null) {
                httpURLConnection.setDoInput(true);
            }
            if (str2 != null) {
                httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, Json.MEDIA_TYPE);
                httpURLConnection.setRequestMethod(str2);
                httpURLConnection.setDoOutput(true);
            }
            if (jSONObject != null) {
                String g10 = d0.g(jSONObject);
                w3.a(wVar, "OneSignalRestClient: " + str2 + " SEND JSON: " + g10);
                byte[] bytes = g10.getBytes("UTF-8");
                httpURLConnection.setFixedLengthStreamingMode(bytes.length);
                httpURLConnection.getOutputStream().write(bytes);
            }
            if (str3 != null) {
                String f10 = h4.f(h4.f25168a, "PREFS_OS_ETAG_PREFIX_" + str3, null);
                if (f10 != null) {
                    httpURLConnection.setRequestProperty("if-none-match", f10);
                    w3.a(wVar, "OneSignalRestClient: Adding header if-none-match: " + f10);
                }
            }
            i12 = httpURLConnection.getResponseCode();
            try {
                w3.a(w3.w.VERBOSE, "OneSignalRestClient: After con.getResponseCode to: https://api.onesignal.com/" + str);
                String str4 = HttpMethods.GET;
                if (i12 == 200 || i12 == 202) {
                    StringBuilder sb2 = new StringBuilder();
                    try {
                        sb2.append("OneSignalRestClient: Successfully finished request to: https://api.onesignal.com/");
                        sb2.append(str);
                        w3.a(wVar, sb2.toString());
                        Scanner scanner = new Scanner(httpURLConnection.getInputStream(), "UTF-8");
                        next = scanner.useDelimiter("\\A").hasNext() ? scanner.next() : "";
                        scanner.close();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("OneSignalRestClient: ");
                        if (str2 != null) {
                            str4 = str2;
                        }
                        sb3.append(str4);
                        sb3.append(" RECEIVED JSON: ");
                        sb3.append(next);
                        w3.a(wVar, sb3.toString());
                        if (str3 != null && (headerField = httpURLConnection.getHeaderField("etag")) != null) {
                            w3.a(wVar, "OneSignalRestClient: Response has etag of " + headerField + " so caching the response.");
                            String str5 = h4.f25168a;
                            h4.m(str5, "PREFS_OS_ETAG_PREFIX_" + str3, headerField);
                            h4.m(str5, "PREFS_OS_HTTP_CACHE_PREFIX_" + str3, next);
                        }
                        c10 = d(gVar, next);
                    } catch (Throwable th4) {
                        th = th4;
                        i12 = i12;
                        if (!(th instanceof ConnectException) && !(th instanceof UnknownHostException)) {
                            w3.b(w3.w.WARN, "OneSignalRestClient: " + str2 + " Error thrown from network stack. ", th);
                            c10 = c(gVar, i12, null, th);
                        }
                        w3.a(w3.w.INFO, "OneSignalRestClient: Could not send last request, device is offline. Throwable: " + th.getClass().getName());
                        c10 = c(gVar, i12, null, th);
                    }
                } else if (i12 != 304) {
                    w3.a(wVar, "OneSignalRestClient: Failed request to: https://api.onesignal.com/" + str);
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    if (errorStream == null) {
                        errorStream = httpURLConnection.getInputStream();
                    }
                    if (errorStream != null) {
                        Scanner scanner2 = new Scanner(errorStream, "UTF-8");
                        next = scanner2.useDelimiter("\\A").hasNext() ? scanner2.next() : "";
                        scanner2.close();
                        w3.a(w3.w.WARN, "OneSignalRestClient: " + str2 + " RECEIVED JSON: " + next);
                        th = null;
                    } else {
                        w3.a(w3.w.WARN, "OneSignalRestClient: " + str2 + " HTTP Code: " + i12 + " No response body!");
                        th = null;
                        next = null;
                    }
                    c10 = c(gVar, i12, next, th);
                } else {
                    String f11 = h4.f(h4.f25168a, "PREFS_OS_HTTP_CACHE_PREFIX_" + str3, null);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("OneSignalRestClient: ");
                    if (str2 != null) {
                        str4 = str2;
                    }
                    sb4.append(str4);
                    sb4.append(" - Using Cached response due to 304: ");
                    sb4.append(f11);
                    w3.a(wVar, sb4.toString());
                    c10 = d(gVar, f11);
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            httpURLConnection = null;
        }
        httpURLConnection.disconnect();
        return c10;
    }
}
