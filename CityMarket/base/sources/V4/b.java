package V4;

import B.l;
import B.q;
import I7.d;
import I7.e;
import W4.f;
import W4.g;
import W4.h;
import W4.j;
import X4.i;
import Y4.k;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Base64;
import com.appsflyer.AdRevenueScheme;
import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.ComplianceData;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;

/* JADX INFO: compiled from: CctTransportBackend.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f8505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConnectivityManager f8506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f8507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final URL f8508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p100g5.a f8509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p100g5.a f8510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8511g;

    /* JADX INFO: compiled from: CctTransportBackend.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final URL f8512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j f8513b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f8514c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f8515d;

        public a(URL url, j jVar, String str, String str2) {
            this.f8512a = url;
            this.f8513b = jVar;
            this.f8515d = str;
            this.f8514c = str2;
        }
    }

    /* JADX INFO: renamed from: V4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CctTransportBackend.java */
    public static final class C0113b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f8516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final URL f8517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f8518c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f8519d;

        public C0113b(int i10, URL url, long j10, String str) {
            this.f8516a = i10;
            this.f8517b = url;
            this.f8518c = j10;
            this.f8519d = str;
        }
    }

    public b(Context context, p100g5.a aVar, p100g5.a aVar2) {
        this(context, aVar, aVar2, 130000);
    }

    public b(Context context, p100g5.a aVar, p100g5.a aVar2, int i10) {
        e eVar = new e();
        com.google.android.datatransport.cct.internal.a.f17024a.configure(eVar);
        eVar.f2936d = true;
        this.f8505a = new d(eVar);
        this.f8507c = context;
        this.f8506b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f8508d = c(V4.a.f8499c);
        this.f8509e = aVar2;
        this.f8510f = aVar;
        this.f8511g = i10;
    }

    public static URL c(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException(l.k("Invalid url: ", str), e10);
        }
    }

    @Override // Y4.k
    public final com.google.android.datatransport.runtime.backends.a a(Y4.a aVar) {
        String str;
        String strK;
        C0113b c0113bE;
        ArrayList arrayList;
        Iterator it;
        String strConcat;
        g.b bVar;
        HashMap map = new HashMap();
        Iterable<i> iterable = aVar.f9882a;
        for (i iVar : iterable) {
            String strM = iVar.m();
            if (map.containsKey(strM)) {
                ((List) map.get(strM)).add(iVar);
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(iVar);
                map.put(strM, arrayList2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            i iVar2 = (i) ((List) entry.getValue()).get(0);
            h.b bVar2 = new h.b();
            bVar2.f8891g = QosTier.DEFAULT;
            bVar2.f8885a = Long.valueOf(this.f8510f.a());
            bVar2.f8886b = Long.valueOf(this.f8509e.a());
            com.google.android.datatransport.cct.internal.b.C0222b c0222b = new com.google.android.datatransport.cct.internal.b.C0222b();
            c0222b.f17076a = ClientInfo.ClientType.ANDROID_FIREBASE;
            W4.b.C0121b c0121b = new W4.b.C0121b();
            c0121b.f8842a = Integer.valueOf(iVar2.i("sdk-version"));
            c0121b.f8843b = iVar2.a("model");
            c0121b.f8844c = iVar2.a("hardware");
            c0121b.f8845d = iVar2.a("device");
            c0121b.f8846e = iVar2.a("product");
            c0121b.f8847f = iVar2.a("os-uild");
            c0121b.f8848g = iVar2.a("manufacturer");
            c0121b.f8849h = iVar2.a(HiAnalyticsConstant.HaKey.BI_KEY_FINGERPRINT);
            c0121b.f8851j = iVar2.a(AdRevenueScheme.COUNTRY);
            c0121b.f8850i = iVar2.a("locale");
            c0121b.f8852k = iVar2.a("mcc_mnc");
            Iterator it3 = it2;
            Iterable<i> iterable2 = iterable;
            ArrayList arrayList4 = arrayList3;
            bVar2.f8887c = new com.google.android.datatransport.cct.internal.b(c0222b.f17076a, new W4.b(c0121b.f8842a, c0121b.f8843b, c0121b.f8844c, c0121b.f8845d, c0121b.f8846e, c0121b.f8847f, c0121b.f8848g, c0121b.f8849h, c0121b.f8850i, c0121b.f8851j, c0121b.f8852k, iVar2.a("application_build")));
            try {
                bVar2.f8888d = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                while (true) {
                    if (it.hasNext()) {
                        i iVar3 = (i) it.next();
                        X4.h hVarD = iVar3.d();
                        U4.c cVar = hVarD.f9405a;
                        boolean zEquals = cVar.equals(U4.c.a("proto"));
                        byte[] bArr = hVarD.f9406b;
                        if (zEquals) {
                            bVar = new g.b();
                            bVar.f8873e = bArr;
                        } else if (cVar.equals(U4.c.a("json"))) {
                            String str2 = new String(bArr, Charset.forName("UTF-8"));
                            g.b bVar3 = new g.b();
                            bVar3.f8874f = str2;
                            bVar = bVar3;
                        } else {
                            p021b5.a.d("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", cVar);
                        }
                        bVar.f8869a = Long.valueOf(iVar3.e());
                        bVar.f8872d = Long.valueOf(iVar3.n());
                        String str3 = iVar3.b().get("tz-offset");
                        bVar.f8875g = Long.valueOf(str3 == null ? 0L : Long.valueOf(str3).longValue());
                        com.google.android.datatransport.cct.internal.d.b bVar4 = new com.google.android.datatransport.cct.internal.d.b();
                        bVar4.f17081a = NetworkConnectionInfo.NetworkType.forNumber(iVar3.i("net-type"));
                        bVar.f8876h = new com.google.android.datatransport.cct.internal.d(bVar4.f17081a, NetworkConnectionInfo.MobileSubtype.forNumber(iVar3.i("mobile-subtype")));
                        if (iVar3.c() != null) {
                            bVar.f8870b = iVar3.c();
                        }
                        if (iVar3.j() != null) {
                            new com.google.android.datatransport.cct.internal.c.b();
                            new f.b();
                            new W4.e.b();
                            bVar.f8871c = new com.google.android.datatransport.cct.internal.c(new f(new W4.e(iVar3.j())), ComplianceData.ProductIdOrigin.EVENT_OVERRIDE);
                        }
                        if (iVar3.f() != null || iVar3.g() != null || iVar3.h() != null) {
                            W4.d.b bVar5 = new W4.d.b();
                            if (iVar3.f() != null) {
                                bVar5.f8856a = iVar3.f();
                            }
                            ArrayList arrayList5 = new ArrayList();
                            if (iVar3.h() != null) {
                                List<byte[]> listH = iVar3.h();
                                ArrayList arrayList6 = new ArrayList(listH.size());
                                Iterator<byte[]> it4 = listH.iterator();
                                while (it4.hasNext()) {
                                    arrayList6.add(Base64.encodeToString(it4.next(), 2));
                                }
                                arrayList5.addAll(arrayList6);
                            }
                            if (iVar3.g() != null) {
                                arrayList5.add(Base64.encodeToString(iVar3.g(), 2));
                            }
                            if (!arrayList5.isEmpty()) {
                                bVar5.f8857b = arrayList5;
                            }
                            bVar.f8877i = new W4.d(bVar5.f8856a, bVar5.f8857b);
                        }
                        strConcat = bVar.f8869a == null ? " eventTimeMs" : "";
                        if (bVar.f8872d == null) {
                            strConcat = strConcat.concat(" eventUptimeMs");
                        }
                        if (bVar.f8875g == null) {
                            strConcat = androidx.camera.camera2.pipe.internal.j.l(strConcat, " timezoneOffsetSeconds");
                        }
                        if (!strConcat.isEmpty()) {
                            throw new IllegalStateException("Missing required properties:".concat(strConcat));
                        }
                        arrayList.add(new g(bVar.f8869a.longValue(), bVar.f8870b, bVar.f8871c, bVar.f8872d.longValue(), bVar.f8873e, bVar.f8874f, bVar.f8875g.longValue(), bVar.f8876h, bVar.f8877i));
                    }
                }
            } catch (NumberFormatException unused) {
                bVar2.f8889e = (String) entry.getKey();
            }
            arrayList = new ArrayList();
            it = ((List) entry.getValue()).iterator();
            bVar2.f8890f = arrayList;
            strConcat = bVar2.f8885a == null ? " requestTimeMs" : "";
            if (bVar2.f8886b == null) {
                strConcat = strConcat.concat(" requestUptimeMs");
            }
            if (!strConcat.isEmpty()) {
                throw new IllegalStateException("Missing required properties:".concat(strConcat));
            }
            arrayList4.add(new h(bVar2.f8885a.longValue(), bVar2.f8886b.longValue(), bVar2.f8887c, bVar2.f8888d, bVar2.f8889e, bVar2.f8890f, bVar2.f8891g));
            arrayList3 = arrayList4;
            it2 = it3;
            iterable = iterable2;
        }
        Iterable<i> iterable3 = iterable;
        W4.c cVar2 = new W4.c(arrayList3);
        byte[] bArr2 = aVar.f9883b;
        URL urlC = this.f8508d;
        if (bArr2 != null) {
            try {
                V4.a aVarA = V4.a.a(bArr2);
                str = aVarA.f8504b;
                if (str == null) {
                    str = null;
                }
                String str4 = aVarA.f8503a;
                if (str4 != null) {
                    urlC = c(str4);
                }
            } catch (IllegalArgumentException unused2) {
                return new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.FATAL_ERROR, -1L, null);
            }
        } else {
            str = null;
        }
        Iterator<i> it5 = iterable3.iterator();
        if (!it5.hasNext()) {
            strK = null;
            break;
        }
        strK = it5.next().k();
        Iterator<i> it6 = iterable3.iterator();
        while (it6.hasNext()) {
            String strK2 = it6.next().k();
            if (!Objects.equals(strK, strK2)) {
                p021b5.a.d("CctTransportBackend", "Invalid pseudonymous id event found: %s", strK2);
                strK = null;
                break;
            }
        }
        try {
            a aVar2 = new a(urlC, cVar2, str, strK);
            q qVar = new q(this, 12);
            int i10 = 5;
            do {
                c0113bE = qVar.e(aVar2);
                URL url = c0113bE.f8517b;
                if (url != null) {
                    p021b5.a.a("CctTransportBackend", "Following redirect to: %s", url);
                    aVar2 = new a(url, aVar2.f8513b, aVar2.f8515d, aVar2.f8514c);
                } else {
                    aVar2 = null;
                }
                if (aVar2 == null) {
                    break;
                }
                i10--;
            } while (i10 >= 1);
            int i11 = c0113bE.f8516a;
            if (i11 == 200) {
                return new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.OK, c0113bE.f8518c, c0113bE.f8519d);
            }
            if (i11 < 500 && i11 != 404) {
                return i11 == 400 ? new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.INVALID_PAYLOAD, -1L, null) : new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.FATAL_ERROR, -1L, null);
            }
            return new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.TRANSIENT_ERROR, -1L, null);
        } catch (IOException e10) {
            p021b5.a.c("CctTransportBackend", "Could not make request to the backend", e10);
            return new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.TRANSIENT_ERROR, -1L, null);
        }
    }

    @Override // Y4.k
    public final i b(i iVar) {
        int subtype;
        NetworkInfo activeNetworkInfo = this.f8506b.getActiveNetworkInfo();
        X4.b.C0127b c0127bO = iVar.o();
        ((HashMap) c0127bO.b()).put("sdk-version", String.valueOf(Build.VERSION.SDK_INT));
        c0127bO.a("model", Build.MODEL);
        c0127bO.a("hardware", Build.HARDWARE);
        c0127bO.a("device", Build.DEVICE);
        c0127bO.a("product", Build.PRODUCT);
        c0127bO.a("os-uild", Build.ID);
        c0127bO.a("manufacturer", Build.MANUFACTURER);
        c0127bO.a(HiAnalyticsConstant.HaKey.BI_KEY_FINGERPRINT, Build.FINGERPRINT);
        ((HashMap) c0127bO.b()).put("tz-offset", String.valueOf(TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000));
        ((HashMap) c0127bO.b()).put("net-type", String.valueOf(activeNetworkInfo == null ? NetworkConnectionInfo.NetworkType.NONE.getValue() : activeNetworkInfo.getType()));
        int i10 = -1;
        if (activeNetworkInfo == null) {
            subtype = NetworkConnectionInfo.MobileSubtype.UNKNOWN_MOBILE_SUBTYPE.getValue();
        } else {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                subtype = NetworkConnectionInfo.MobileSubtype.COMBINED.getValue();
            } else if (NetworkConnectionInfo.MobileSubtype.forNumber(subtype) == null) {
                subtype = 0;
            }
        }
        ((HashMap) c0127bO.b()).put("mobile-subtype", String.valueOf(subtype));
        c0127bO.a(AdRevenueScheme.COUNTRY, Locale.getDefault().getCountry());
        c0127bO.a("locale", Locale.getDefault().getLanguage());
        Context context = this.f8507c;
        String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
        if (simOperator == null) {
            simOperator = "";
        }
        c0127bO.a("mcc_mnc", simOperator);
        try {
            i10 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e10) {
            p021b5.a.c("CctTransportBackend", "Unable to find version code for package", e10);
        }
        c0127bO.a("application_build", Integer.toString(i10));
        return c0127bO.c();
    }
}
