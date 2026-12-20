package com.medallia.digital.mobilesdk;

import android.os.Build;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C2555k2 implements InterfaceC2533g4 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f24980n = "tre-version";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f24981o = "deviceModel";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f24982p = "osVersion";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f24983q = "sdkVersion";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f24984r = "osType";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f24985s = "deviceVendor";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f24986t = "locale";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f24987u = "mimeType";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f24988v = "customDomain";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f24989w = "ttlMinutes";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f24990x = "60";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f24991y = "staticCollectors";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static C2555k2 f24992z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C2579o2 f24995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f24996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f24997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f24998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f24999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f25000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C2615v0 f25001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f25002j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private HashMap<String, String> f25003k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C2607t2 f25004l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f25005m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24994b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C2538h3 f24993a = new C2538h3(this.f24994b);

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k2$a */
    public class a implements T.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f25006a;

        public a(HashMap map) {
            this.f25006a = map;
        }

        @Override // com.medallia.digital.mobilesdk.T.b
        public K a() {
            return new K(C2518e1.c().a().c(), null, this.f25006a, null);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k2$b */
    public class b implements InterfaceC2532g3<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC2532g3 f25008a;

        public b(InterfaceC2532g3 interfaceC2532g3) {
            this.f25008a = interfaceC2532g3;
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            this.f25008a.a(r10);
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            this.f25008a.onSuccess(str);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k2$c */
    public enum c {
        API_TOKEN,
        ACCESS_TOKEN
    }

    private C2555k2() {
    }

    private String a() {
        return a(this.f25004l);
    }

    private JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("appId", CollectorsInfrastructure.getInstance().getAppId());
            jSONObject2.put("appName", CollectorsInfrastructure.getInstance().getAppName());
            jSONObject2.put(f24981o, CollectorsInfrastructure.getInstance().getDeviceModel());
            jSONObject2.put("sdkFramework", CollectorsInfrastructure.getInstance().getSDKFramework());
            jSONObject2.put("osName", CollectorsInfrastructure.getInstance().getOSName());
            jSONObject2.put("propertyId", CollectorsInfrastructure.getInstance().getPropertyId());
            jSONObject2.put("accountId", CollectorsInfrastructure.getInstance().getAccountId());
            jSONObject2.put("deviceId", CollectorsInfrastructure.getInstance().getDeviceId());
            jSONObject.put(f24991y, jSONObject2);
            return jSONObject;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return jSONObject;
        }
    }

    private void a(MedalliaDigitalClientConfigurationContract medalliaDigitalClientConfigurationContract) {
        if (medalliaDigitalClientConfigurationContract == null) {
            J1.f("MedalliaDigitalClientConfigurationContract is null");
            return;
        }
        if (medalliaDigitalClientConfigurationContract.getHttpRequestTimeout() != null) {
            this.f24994b = medalliaDigitalClientConfigurationContract.getHttpRequestTimeout().intValue();
        }
        if (medalliaDigitalClientConfigurationContract.getServerHttpRequestsConfiguration() != null) {
            this.f24995c = medalliaDigitalClientConfigurationContract.getServerHttpRequestsConfiguration();
        }
        if (medalliaDigitalClientConfigurationContract.getSubmitUrlPrefix() != null && medalliaDigitalClientConfigurationContract.getSubmitUrlSuffix() != null) {
            this.f24997e = androidx.camera.camera2.pipe.internal.j.l(medalliaDigitalClientConfigurationContract.getSubmitUrlPrefix(), medalliaDigitalClientConfigurationContract.getSubmitUrlSuffix());
        }
        if (medalliaDigitalClientConfigurationContract.getDigitalAnalyticsConfigurationContract() != null) {
            this.f25001i = medalliaDigitalClientConfigurationContract.getDigitalAnalyticsConfigurationContract();
        }
        if (medalliaDigitalClientConfigurationContract.getMediaCaptureConfiguration() != null) {
            this.f25004l = medalliaDigitalClientConfigurationContract.getMediaCaptureConfiguration();
            this.f24996d = a();
        }
        this.f25005m = medalliaDigitalClientConfigurationContract.getQuarantineValidationEndpoint();
        J1.b("MedalliaDigitalClientConfiguration updated");
    }

    private HashMap<String, String> d() {
        HashMap<String, String> map = new HashMap<>();
        try {
            map.put(f24983q, URLEncoder.encode("4.11.3", "UTF-8"));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
        try {
            map.put(f24984r, URLEncoder.encode("android", "UTF-8"));
        } catch (Exception e11) {
            J1.c(e11.getMessage());
        }
        return map;
    }

    public static C2555k2 f() {
        if (f24992z == null) {
            f24992z = new C2555k2();
        }
        return f24992z;
    }

    public String a(C2607t2 c2607t2) {
        return c2607t2.d() + c2607t2.c() + c2607t2.b() + c2607t2.f() + c2607t2.a();
    }

    public HashMap<String, String> a(C2622w2 c2622w2) {
        HashMap<String, String> map = new HashMap<>();
        try {
            map.put(f24987u, c2622w2.f());
            map.put(f24988v, "true");
            map.put(f24989w, f24990x);
            return map;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return map;
        }
    }

    public void a(int i10, int i11, long j10, long j11) {
        J1.b(f().getClass().getSimpleName().concat(" initialized"));
        a(i10, i11, (String) null, j10, j11, (String) null);
    }

    public void a(int i10, int i11, String str, long j10, long j11, String str2) {
        this.f24994b = i10;
        this.f24995c = new C2579o2(new C2567m2(i11));
        this.f24997e = str;
        this.f24998f = C2638z3.b().a(C2638z3.a.UUID_URL, (String) null);
        this.f25000h = j10;
        this.f24999g = j11;
        this.f24996d = str2;
        C2538h3 c2538h3 = this.f24993a;
        if (c2538h3 != null) {
            c2538h3.a(i10, j10);
        }
        J1.b("MedalliaDigitalClient updated configuration");
    }

    public void a(int i10, C2579o2 c2579o2, String str, long j10, long j11, String str2) {
        this.f24994b = i10;
        this.f24995c = c2579o2;
        this.f24997e = str;
        this.f24998f = C2638z3.b().a(C2638z3.a.UUID_URL, (String) null);
        this.f25000h = j10;
        this.f24999g = j11;
        this.f24996d = str2;
        C2538h3 c2538h3 = this.f24993a;
        if (c2538h3 != null) {
            c2538h3.a(i10, j10);
        }
        J1.b("MedalliaDigitalClient updated configuration");
    }

    public void a(ConfigurationContract configurationContract) {
        if (configurationContract == null || configurationContract.getSdkConfiguration() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalClientConfig() == null) {
            return;
        }
        if (configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().getSessionInactivityTime() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().getSessionInactivityTime().longValue() <= 0) {
            this.f25000h = C2527f4.b.f24736b;
        } else {
            this.f25000h = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().getSessionInactivityTime().longValue();
        }
        if (configurationContract.getPropertyConfiguration() != null) {
            this.f25002j = configurationContract.getPropertyConfiguration().isDigitalAnalyticsEnabled();
        }
        MedalliaDigitalClientConfigurationContract medalliaDigitalClientConfig = configurationContract.getSdkConfiguration().getMedalliaDigitalClientConfig();
        if (medalliaDigitalClientConfig.getHttpRequestTimeout() != null) {
            this.f24994b = medalliaDigitalClientConfig.getHttpRequestTimeout().intValue();
        }
        if (medalliaDigitalClientConfig.getServerHttpRequestsConfiguration() != null) {
            this.f24995c = medalliaDigitalClientConfig.getServerHttpRequestsConfiguration();
        }
        if (medalliaDigitalClientConfig.getSubmitUrlPrefix() != null && medalliaDigitalClientConfig.getSubmitUrlSuffix() != null) {
            this.f24997e = androidx.camera.camera2.pipe.internal.j.l(medalliaDigitalClientConfig.getSubmitUrlPrefix(), medalliaDigitalClientConfig.getSubmitUrlSuffix());
        }
        if (configurationContract.getConfigurationUUID() != null) {
            this.f24998f = configurationContract.getConfigurationUUID().getUrl();
        }
        this.f24999g = medalliaDigitalClientConfig.getAccessTokenValidationBufferTime();
        if (medalliaDigitalClientConfig.getMediaCaptureConfiguration() != null) {
            C2607t2 mediaCaptureConfiguration = medalliaDigitalClientConfig.getMediaCaptureConfiguration();
            this.f25004l = mediaCaptureConfiguration;
            if (mediaCaptureConfiguration.a() != null && this.f25004l.b() != null && this.f25004l.d() != null) {
                this.f24996d = a();
            }
        }
        if (medalliaDigitalClientConfig.getDigitalAnalyticsConfigurationContract() != null && medalliaDigitalClientConfig.getDigitalAnalyticsConfigurationContract().f() != null) {
            this.f25003k = medalliaDigitalClientConfig.getDigitalAnalyticsConfigurationContract().f();
        }
        a(this.f24994b, this.f24995c, this.f24997e, this.f25000h, this.f24999g, this.f24996d);
        a(medalliaDigitalClientConfig);
    }

    public void a(G0 g10, InterfaceC2532g3<String> interfaceC2532g3) {
        J1.b("Submit Feedback called with feedback: " + g10);
        new D3(this.f24993a, new K(this.f24997e, null, d(), null), g10, interfaceC2532g3).c();
    }

    public void a(InterfaceC2532g3<Void> interfaceC2532g3, JSONObject jSONObject) {
        J1.b("submitDigitalAnalytics was called");
        if (this.f25002j) {
            new C3(this.f24993a, new K(this.f25001i.g(), this.f25003k, null, a(jSONObject)), interfaceC2532g3).c();
        }
    }

    public void a(C2538h3.a aVar) {
        J1.b("getConfigurationUuid was called");
        String str = this.f24998f;
        if ((str == null || str.isEmpty()) && V.c() != null && V.c().a() != null && V.c().a().configurationUUID != null) {
            this.f24998f = V.c().a().configurationUUID.getUrl();
        }
        new C2521e4(this.f24993a, this.f24998f).a(aVar);
    }

    public void a(C2538h3 c2538h3) {
        this.f24993a = c2538h3;
    }

    public void a(C2622w2 c2622w2, C2607t2 c2607t2, Boolean bool, InterfaceC2532g3<String> interfaceC2532g3) {
        J1.b("LivingLens Submit Media Feedback called with: " + c2622w2.d());
        String strA = this.f24996d;
        if (c2607t2 == null) {
            c2607t2 = this.f25004l;
        }
        C2607t2 c2607t3 = c2607t2;
        if (bool.booleanValue()) {
            strA = a(c2607t3);
        }
        new E3(c2622w2, c2607t3, this.f24993a, new K(strA, null, a(c2622w2), null), new b(interfaceC2532g3)).c();
    }

    public void a(String str, InterfaceC2532g3<W> interfaceC2532g3) {
        J1.b(B.l.k("getConfiguration called with tre-version: ", str));
        HashMap map = new HashMap();
        try {
            map.put(f24980n, URLEncoder.encode(str, "UTF-8"));
        } catch (UnsupportedEncodingException e10) {
            J1.c(e10.getMessage());
        }
        String str2 = Build.MANUFACTURER;
        if (str2 != null) {
            try {
                map.put(f24985s, URLEncoder.encode(str2, "UTF-8"));
            } catch (UnsupportedEncodingException e11) {
                J1.c(e11.getMessage());
            }
        }
        String str3 = Build.MODEL;
        if (str3 != null) {
            try {
                map.put(f24981o, URLEncoder.encode(str3, "UTF-8"));
            } catch (Exception e12) {
                J1.c(e12.getMessage());
            }
        }
        String str4 = Build.VERSION.RELEASE;
        if (str4 != null) {
            try {
                map.put(f24982p, URLEncoder.encode(str4, "UTF-8"));
            } catch (Exception e13) {
                J1.c(e13.getMessage());
            }
        }
        try {
            map.put(f24983q, URLEncoder.encode("4.11.3", "UTF-8"));
        } catch (Exception e14) {
            J1.c(e14.getMessage());
        }
        try {
            String strC = G1.e().c();
            if (strC == null) {
                strC = G1.e().d();
            }
            map.put(f24986t, URLEncoder.encode(strC, "UTF-8"));
        } catch (UnsupportedEncodingException e15) {
            J1.c(e15.getMessage());
        }
        map.putAll(d());
        new T(this.f24993a, new K(this.f24998f, null, d(), null), new a(map), interfaceC2532g3).c();
    }

    public void a(String str, String str2, InterfaceC2532g3<File> interfaceC2532g3) {
        a(false, str, str2, interfaceC2532g3);
    }

    public void a(JSONObject jSONObject, InterfaceC2532g3<Y2> interfaceC2532g3) {
        J1.b("QuarantineValidationRules was called");
        new X2(this.f24993a, new K(this.f25005m, d(), jSONObject), interfaceC2532g3).c();
    }

    public void a(boolean z10, String str, String str2, InterfaceC2532g3<File> interfaceC2532g3) {
        J1.b(B.l.k("getResource called with url: ", str));
        new Z0(this.f24993a, new K(str), str2, interfaceC2532g3, z10).c();
    }

    public long b() {
        return this.f24999g;
    }

    public int c() {
        if (e() == null || e().a() == null) {
            return 512;
        }
        return e().a().intValue();
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2533g4
    public void clearAndDisconnect() {
        J1.a("k2");
        this.f24993a = null;
        f24992z = null;
    }

    public C2615v0 e() {
        return this.f25001i;
    }

    public long g() {
        return this.f25000h;
    }

    public C2538h3 h() {
        return this.f24993a;
    }

    public C2579o2 i() {
        return this.f24995c;
    }

    public String j() {
        return this.f24997e;
    }

    public String k() {
        return this.f24996d;
    }

    public int l() {
        return this.f24994b;
    }

    public String m() {
        return this.f24998f;
    }

    public boolean n() {
        return this.f25002j;
    }
}
