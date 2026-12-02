package com.google.android.datatransport.cct;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.google.android.datatransport.cct.d;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.f;
import com.google.android.datatransport.runtime.retries.Function;
import com.google.android.datatransport.runtime.retries.RetryStrategy;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.firebase.encoders.DataEncoder;
import d1.j;
import d1.k;
import d1.l;
import d1.m;
import d1.n;
import d1.o;
import d1.p;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d implements TransportBackend {

    /* renamed from: a, reason: collision with root package name */
    private final DataEncoder f6728a;

    /* renamed from: b, reason: collision with root package name */
    private final ConnectivityManager f6729b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f6730c;

    /* renamed from: d, reason: collision with root package name */
    final URL f6731d;

    /* renamed from: e, reason: collision with root package name */
    private final Clock f6732e;

    /* renamed from: f, reason: collision with root package name */
    private final Clock f6733f;

    /* renamed from: g, reason: collision with root package name */
    private final int f6734g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        final URL f6735a;

        /* renamed from: b, reason: collision with root package name */
        final j f6736b;

        /* renamed from: c, reason: collision with root package name */
        final String f6737c;

        a(URL url, j jVar, String str) {
            this.f6735a = url;
            this.f6736b = jVar;
            this.f6737c = str;
        }

        a a(URL url) {
            return new a(url, this.f6736b, this.f6737c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        final int f6738a;

        /* renamed from: b, reason: collision with root package name */
        final URL f6739b;

        /* renamed from: c, reason: collision with root package name */
        final long f6740c;

        b(int i6, URL url, long j6) {
            this.f6738a = i6;
            this.f6739b = url;
            this.f6740c = j6;
        }
    }

    d(Context context, Clock clock, Clock clock2, int i6) {
        this.f6728a = j.b();
        this.f6730c = context;
        this.f6729b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f6731d = m(com.google.android.datatransport.cct.a.f6719c);
        this.f6732e = clock2;
        this.f6733f = clock;
        this.f6734g = i6;
    }

    public static /* synthetic */ a d(a aVar, b bVar) {
        URL url = bVar.f6739b;
        if (url != null) {
            f1.a.a("CctTransportBackend", "Following redirect to: %s", url);
            return aVar.a(bVar.f6739b);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b e(a aVar) {
        f1.a.a("CctTransportBackend", "Making request to: %s", aVar.f6735a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f6735a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.f6734g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.0.0"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.f6737c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f6728a.a(aVar.f6736b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    f1.a.e("CctTransportBackend", "Status Code: " + responseCode);
                    f1.a.e("CctTransportBackend", "Content-Type: " + httpURLConnection.getHeaderField("Content-Type"));
                    f1.a.e("CctTransportBackend", "Content-Encoding: " + httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                        if (responseCode != 200) {
                            return new b(responseCode, null, 0L);
                        }
                        InputStream inputStream = httpURLConnection.getInputStream();
                        try {
                            InputStream l6 = l(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                            try {
                                b bVar = new b(responseCode, null, n.b(new BufferedReader(new InputStreamReader(l6))).c());
                                if (l6 != null) {
                                    l6.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                return bVar;
                            } finally {
                            }
                        } catch (Throwable th) {
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    }
                    return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                } finally {
                }
            } catch (Throwable th3) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (com.google.firebase.encoders.a e6) {
            e = e6;
            f1.a.c("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        } catch (ConnectException e7) {
            e = e7;
            f1.a.c("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (UnknownHostException e8) {
            e = e8;
            f1.a.c("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (IOException e9) {
            e = e9;
            f1.a.c("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        }
    }

    private static int f(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return o.b.UNKNOWN_MOBILE_SUBTYPE.b();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return o.b.COMBINED.b();
        }
        if (o.b.a(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    private static int g(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return o.c.NONE.b();
        }
        return networkInfo.getType();
    }

    private static int h(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e6) {
            f1.a.c("CctTransportBackend", "Unable to find version code for package", e6);
            return -1;
        }
    }

    private j i(com.google.android.datatransport.runtime.backends.d dVar) {
        l.a j6;
        HashMap hashMap = new HashMap();
        for (f fVar : dVar.b()) {
            String j7 = fVar.j();
            if (!hashMap.containsKey(j7)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(fVar);
                hashMap.put(j7, arrayList);
            } else {
                ((List) hashMap.get(j7)).add(fVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            f fVar2 = (f) ((List) entry.getValue()).get(0);
            m.a b7 = m.a().f(p.DEFAULT).g(this.f6733f.a()).h(this.f6732e.a()).b(k.a().c(k.b.ANDROID_FIREBASE).b(d1.a.a().m(Integer.valueOf(fVar2.g("sdk-version"))).j(fVar2.b("model")).f(fVar2.b("hardware")).d(fVar2.b("device")).l(fVar2.b("product")).k(fVar2.b("os-uild")).h(fVar2.b("manufacturer")).e(fVar2.b("fingerprint")).c(fVar2.b("country")).g(fVar2.b("locale")).i(fVar2.b("mcc_mnc")).b(fVar2.b("application_build")).a()).a());
            try {
                b7.i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                b7.j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (f fVar3 : (List) entry.getValue()) {
                com.google.android.datatransport.runtime.e e6 = fVar3.e();
                c1.b b8 = e6.b();
                if (b8.equals(c1.b.b("proto"))) {
                    j6 = l.j(e6.a());
                } else if (b8.equals(c1.b.b("json"))) {
                    j6 = l.i(new String(e6.a(), Charset.forName("UTF-8")));
                } else {
                    f1.a.f("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", b8);
                }
                j6.c(fVar3.f()).d(fVar3.k()).h(fVar3.h("tz-offset")).e(o.a().c(o.c.a(fVar3.g("net-type"))).b(o.b.a(fVar3.g("mobile-subtype"))).a());
                if (fVar3.d() != null) {
                    j6.b(fVar3.d());
                }
                arrayList3.add(j6.a());
            }
            b7.c(arrayList3);
            arrayList2.add(b7.a());
        }
        return j.a(arrayList2);
    }

    private static TelephonyManager j(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    static long k() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    private static InputStream l(InputStream inputStream, String str) {
        if ("gzip".equals(str)) {
            return new GZIPInputStream(inputStream);
        }
        return inputStream;
    }

    private static URL m(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e6) {
            throw new IllegalArgumentException("Invalid url: " + str, e6);
        }
    }

    @Override // com.google.android.datatransport.runtime.backends.TransportBackend
    public com.google.android.datatransport.runtime.backends.e a(com.google.android.datatransport.runtime.backends.d dVar) {
        j i6 = i(dVar);
        URL url = this.f6731d;
        String str = null;
        if (dVar.c() != null) {
            try {
                com.google.android.datatransport.cct.a c7 = com.google.android.datatransport.cct.a.c(dVar.c());
                if (c7.d() != null) {
                    str = c7.d();
                }
                if (c7.e() != null) {
                    url = m(c7.e());
                }
            } catch (IllegalArgumentException unused) {
                return com.google.android.datatransport.runtime.backends.e.a();
            }
        }
        try {
            b bVar = (b) g1.a.a(5, new a(url, i6, str), new Function() { // from class: com.google.android.datatransport.cct.b
                @Override // com.google.android.datatransport.runtime.retries.Function
                public final Object apply(Object obj) {
                    d.b e6;
                    e6 = d.this.e((d.a) obj);
                    return e6;
                }
            }, new RetryStrategy() { // from class: com.google.android.datatransport.cct.c
                @Override // com.google.android.datatransport.runtime.retries.RetryStrategy
                public final Object a(Object obj, Object obj2) {
                    return d.d((d.a) obj, (d.b) obj2);
                }
            });
            int i7 = bVar.f6738a;
            if (i7 == 200) {
                return com.google.android.datatransport.runtime.backends.e.d(bVar.f6740c);
            }
            if (i7 < 500 && i7 != 404) {
                return com.google.android.datatransport.runtime.backends.e.a();
            }
            return com.google.android.datatransport.runtime.backends.e.e();
        } catch (IOException e6) {
            f1.a.c("CctTransportBackend", "Could not make request to the backend", e6);
            return com.google.android.datatransport.runtime.backends.e.e();
        }
    }

    @Override // com.google.android.datatransport.runtime.backends.TransportBackend
    public f b(f fVar) {
        NetworkInfo activeNetworkInfo = this.f6729b.getActiveNetworkInfo();
        return fVar.l().a("sdk-version", Build.VERSION.SDK_INT).c("model", Build.MODEL).c("hardware", Build.HARDWARE).c("device", Build.DEVICE).c("product", Build.PRODUCT).c("os-uild", Build.ID).c("manufacturer", Build.MANUFACTURER).c("fingerprint", Build.FINGERPRINT).b("tz-offset", k()).a("net-type", g(activeNetworkInfo)).a("mobile-subtype", f(activeNetworkInfo)).c("country", Locale.getDefault().getCountry()).c("locale", Locale.getDefault().getLanguage()).c("mcc_mnc", j(this.f6730c).getSimOperator()).c("application_build", Integer.toString(h(this.f6730c))).d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Context context, Clock clock, Clock clock2) {
        this(context, clock, clock2, 40000);
    }
}
