package com.medallia.digital.mobilesdk;

import android.os.Build;
import com.medallia.digital.mobilesdk.c7;
import com.medallia.digital.mobilesdk.n6;
import com.medallia.digital.mobilesdk.r0;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes3.dex */
final class q4 implements l8 {
    private static final String A = "60";
    private static q4 B = null;

    /* renamed from: q, reason: collision with root package name */
    private static final String f24165q = "tre-version";

    /* renamed from: r, reason: collision with root package name */
    private static final String f24166r = "deviceModel";

    /* renamed from: s, reason: collision with root package name */
    private static final String f24167s = "osVersion";

    /* renamed from: t, reason: collision with root package name */
    private static final String f24168t = "sdkVersion";

    /* renamed from: u, reason: collision with root package name */
    private static final String f24169u = "osType";

    /* renamed from: v, reason: collision with root package name */
    private static final String f24170v = "deviceVendor";

    /* renamed from: w, reason: collision with root package name */
    private static final String f24171w = "locale";

    /* renamed from: x, reason: collision with root package name */
    private static final String f24172x = "mimeType";

    /* renamed from: y, reason: collision with root package name */
    private static final String f24173y = "customDomain";

    /* renamed from: z, reason: collision with root package name */
    private static final String f24174z = "ttlMinutes";

    /* renamed from: c, reason: collision with root package name */
    private u4 f24177c;

    /* renamed from: d, reason: collision with root package name */
    private String f24178d;

    /* renamed from: e, reason: collision with root package name */
    private String f24179e;

    /* renamed from: f, reason: collision with root package name */
    private String f24180f;

    /* renamed from: g, reason: collision with root package name */
    private String f24181g;

    /* renamed from: h, reason: collision with root package name */
    private long f24182h;

    /* renamed from: i, reason: collision with root package name */
    private long f24183i;

    /* renamed from: k, reason: collision with root package name */
    private g f24185k;

    /* renamed from: l, reason: collision with root package name */
    private Boolean f24186l;

    /* renamed from: m, reason: collision with root package name */
    private int f24187m;

    /* renamed from: n, reason: collision with root package name */
    private int f24188n;

    /* renamed from: o, reason: collision with root package name */
    private z4 f24189o;

    /* renamed from: p, reason: collision with root package name */
    private String f24190p;

    /* renamed from: b, reason: collision with root package name */
    private int f24176b;

    /* renamed from: a, reason: collision with root package name */
    private n6 f24175a = new n6(this.f24176b);

    /* renamed from: j, reason: collision with root package name */
    private j f24184j = new j(c7.b().a(c7.a.PREVIOUS_ANALYTICS_V2, false), c7.b().a(c7.a.PREVIOUS_SEND_USER_JOURNEY, false));

    class a implements r0.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f24191a;

        a(HashMap hashMap) {
            this.f24191a = hashMap;
        }

        @Override // com.medallia.digital.mobilesdk.r0.b
        public l0 a() {
            return new l0(u2.c().a().c(), null, this.f24191a, null);
        }
    }

    enum c {
        API_TOKEN,
        ACCESS_TOKEN
    }

    private q4() {
    }

    private String a() {
        return a(this.f24189o);
    }

    private HashMap<String, String> g() {
        HashMap<String, String> hashMap = new HashMap<>();
        try {
            hashMap.put(f24168t, URLEncoder.encode("4.4.0", "UTF-8"));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        try {
            hashMap.put(f24169u, URLEncoder.encode("android", "UTF-8"));
        } catch (Exception e11) {
            z3.c(e11.getMessage());
        }
        return hashMap;
    }

    protected static q4 h() {
        if (B == null) {
            B = new q4();
        }
        return B;
    }

    protected long b() {
        return this.f24182h;
    }

    String c() {
        return this.f24180f;
    }

    @Override // com.medallia.digital.mobilesdk.l8
    public void clearAndDisconnect() {
        z3.a(q4.class.getSimpleName());
        this.f24175a = null;
        B = null;
    }

    j d() {
        return this.f24184j;
    }

    int e() {
        return this.f24187m;
    }

    int f() {
        return this.f24188n;
    }

    long i() {
        return this.f24183i;
    }

    n6 j() {
        return this.f24175a;
    }

    u4 k() {
        return this.f24177c;
    }

    String l() {
        return this.f24179e;
    }

    String m() {
        return this.f24178d;
    }

    int n() {
        return this.f24176b;
    }

    String o() {
        return this.f24181g;
    }

    class b implements m6<String> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ m6 f24193a;

        b(m6 m6Var) {
            this.f24193a = m6Var;
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            this.f24193a.a(f4Var);
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(String str) {
            this.f24193a.a((m6) str);
        }
    }

    protected String a(z4 z4Var) {
        return z4Var.d() + z4Var.c() + z4Var.b() + z4Var.f() + z4Var.a();
    }

    protected void b(m6<Void> m6Var, JSONObject jSONObject) {
        z3.b("submitAnalytics V2 was called");
        Boolean bool = this.f24186l;
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        new e7(this.f24175a, new l0(this.f24185k.c(), this.f24185k.a(), this.f24185k.b()), jSONObject, m6Var, true).c();
    }

    protected HashMap<String, String> a(c5 c5Var) {
        HashMap<String, String> hashMap = new HashMap<>();
        try {
            hashMap.put(f24172x, c5Var.f());
            hashMap.put(f24173y, "true");
            hashMap.put(f24174z, A);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        return hashMap;
    }

    protected void a(int i10, int i11, long j10, long j11, int i12, int i13) {
        z3.b(h().getClass().getSimpleName() + " initialized");
        a(i10, i11, (String) null, j10, j11, i12, i13, (String) null);
    }

    protected void a(int i10, int i11, String str, long j10, long j11, int i12, int i13, String str2) {
        this.f24176b = i10;
        this.f24177c = new u4(new s4(i11));
        this.f24179e = str;
        this.f24181g = c7.b().a(c7.a.UUID_URL, (String) null);
        this.f24183i = j10;
        this.f24182h = j11;
        this.f24187m = i12;
        this.f24188n = i13;
        this.f24178d = str2;
        n6 n6Var = this.f24175a;
        if (n6Var != null) {
            n6Var.a(i10, j10);
        }
        z3.b("MedalliaDigitalClient updated configuration");
    }

    protected void a(int i10, u4 u4Var, String str, long j10, long j11, int i11, int i12, String str2) {
        this.f24176b = i10;
        this.f24177c = u4Var;
        this.f24179e = str;
        this.f24181g = c7.b().a(c7.a.UUID_URL, (String) null);
        this.f24183i = j10;
        this.f24182h = j11;
        this.f24187m = i11;
        this.f24188n = i12;
        this.f24178d = str2;
        n6 n6Var = this.f24175a;
        if (n6Var != null) {
            n6Var.a(i10, j10);
        }
        z3.b("MedalliaDigitalClient updated configuration");
    }

    protected void a(ConfigurationContract configurationContract) {
        if (configurationContract == null || configurationContract.getSdkConfiguration() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalClientConfig() == null) {
            return;
        }
        this.f24183i = (configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().getSessionInactivityTime() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().getSessionInactivityTime().longValue() <= 0) ? 60000L : configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().getSessionInactivityTime().longValue();
        MedalliaDigitalClientConfigurationContract medalliaDigitalClientConfig = configurationContract.getSdkConfiguration().getMedalliaDigitalClientConfig();
        if (medalliaDigitalClientConfig.getHttpRequestTimeout() != null) {
            this.f24176b = medalliaDigitalClientConfig.getHttpRequestTimeout().intValue();
        }
        if (medalliaDigitalClientConfig.getServerHttpRequestsConfiguration() != null) {
            this.f24177c = medalliaDigitalClientConfig.getServerHttpRequestsConfiguration();
        }
        if (medalliaDigitalClientConfig.getSubmitUrlPrefix() != null && medalliaDigitalClientConfig.getSubmitUrlSuffix() != null) {
            this.f24179e = String.format("%s%s", medalliaDigitalClientConfig.getSubmitUrlPrefix(), medalliaDigitalClientConfig.getSubmitUrlSuffix());
        }
        if (configurationContract.getConfigurationUUID() != null) {
            this.f24181g = configurationContract.getConfigurationUUID().getUrl();
        }
        this.f24182h = medalliaDigitalClientConfig.getAccessTokenValidationBufferTime();
        if (medalliaDigitalClientConfig.getAnalyticsV2ConfigurationContract() != null && medalliaDigitalClientConfig.getAnalyticsV2ConfigurationContract().b() != null) {
            this.f24187m = medalliaDigitalClientConfig.getAnalyticsV2ConfigurationContract().b().intValue();
        }
        if (medalliaDigitalClientConfig.getAnalyticsV2ConfigurationContract() != null && medalliaDigitalClientConfig.getAnalyticsV2ConfigurationContract().c() != null) {
            this.f24188n = medalliaDigitalClientConfig.getAnalyticsV2ConfigurationContract().c().intValue();
        }
        if (medalliaDigitalClientConfig.getMediaCaptureConfiguration() != null) {
            z4 mediaCaptureConfiguration = medalliaDigitalClientConfig.getMediaCaptureConfiguration();
            this.f24189o = mediaCaptureConfiguration;
            if (mediaCaptureConfiguration.a() != null && this.f24189o.b() != null && this.f24189o.d() != null) {
                this.f24178d = a();
            }
        }
        a(this.f24176b, this.f24177c, this.f24179e, this.f24183i, this.f24182h, this.f24187m, this.f24188n, this.f24178d);
        a(medalliaDigitalClientConfig);
    }

    private void a(MedalliaDigitalClientConfigurationContract medalliaDigitalClientConfigurationContract) {
        if (medalliaDigitalClientConfigurationContract == null) {
            z3.f("MedalliaDigitalClientConfigurationContract is null");
            return;
        }
        if (medalliaDigitalClientConfigurationContract.getHttpRequestTimeout() != null) {
            this.f24176b = medalliaDigitalClientConfigurationContract.getHttpRequestTimeout().intValue();
        }
        if (medalliaDigitalClientConfigurationContract.getServerHttpRequestsConfiguration() != null) {
            this.f24177c = medalliaDigitalClientConfigurationContract.getServerHttpRequestsConfiguration();
        }
        if (medalliaDigitalClientConfigurationContract.getSubmitUrlPrefix() != null && medalliaDigitalClientConfigurationContract.getSubmitUrlSuffix() != null) {
            this.f24179e = String.format("%s%s", medalliaDigitalClientConfigurationContract.getSubmitUrlPrefix(), medalliaDigitalClientConfigurationContract.getSubmitUrlSuffix());
        }
        Boolean isAnalyticsEnabled = medalliaDigitalClientConfigurationContract.isAnalyticsEnabled();
        this.f24186l = isAnalyticsEnabled;
        Boolean valueOf = Boolean.valueOf(isAnalyticsEnabled != null ? isAnalyticsEnabled.booleanValue() : true);
        this.f24186l = valueOf;
        g gVar = null;
        this.f24180f = valueOf.booleanValue() ? medalliaDigitalClientConfigurationContract.getAnalyticsEndPoint() : null;
        if (this.f24186l.booleanValue() && medalliaDigitalClientConfigurationContract.getAnalyticsV2ConfigurationContract() != null) {
            gVar = medalliaDigitalClientConfigurationContract.getAnalyticsV2ConfigurationContract().a();
        }
        this.f24185k = gVar;
        if (medalliaDigitalClientConfigurationContract.getAnalyticsV2ConfigurationContract() != null) {
            this.f24184j = medalliaDigitalClientConfigurationContract.getAnalyticsV2ConfigurationContract();
            c7.b().b(c7.a.PREVIOUS_ANALYTICS_V2, this.f24184j.e());
            c7.b().b(c7.a.PREVIOUS_SEND_USER_JOURNEY, this.f24184j.g());
        }
        if (medalliaDigitalClientConfigurationContract.getMediaCaptureConfiguration() != null) {
            this.f24189o = medalliaDigitalClientConfigurationContract.getMediaCaptureConfiguration();
            this.f24178d = a();
        }
        this.f24190p = medalliaDigitalClientConfigurationContract.getQuarantineValidationEndpoint();
        z3.b("MedalliaDigitalClientConfiguration updated");
    }

    protected void a(a2 a2Var, m6<Void> m6Var) {
        z3.b("Submit Feedback called with feedback: " + a2Var);
        new f7(this.f24175a, new l0(this.f24179e, null, g(), null), a2Var, m6Var).c();
    }

    protected void a(c5 c5Var, z4 z4Var, Boolean bool, m6<String> m6Var) {
        z3.b("LivingLens Submit Media Feedback called with: " + c5Var.d());
        String str = this.f24178d;
        if (z4Var == null) {
            z4Var = this.f24189o;
        }
        z4 z4Var2 = z4Var;
        if (bool.booleanValue()) {
            str = a(z4Var2);
        }
        new g7(c5Var, z4Var2, this.f24175a, new l0(str, null, a(c5Var), null), new b(m6Var)).c();
    }

    protected void a(m6<Void> m6Var, JSONObject jSONObject) {
        z3.b("submitAnalytics was called");
        Boolean bool = this.f24186l;
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        new e7(this.f24175a, new l0(this.f24180f, null, g(), null), jSONObject, m6Var).c();
    }

    protected void a(n6.a aVar) {
        z3.b("getConfigurationUuid was called");
        String str = this.f24181g;
        if ((str == null || str.isEmpty()) && t0.c() != null && t0.c().a() != null && t0.c().a().configurationUUID != null) {
            this.f24181g = t0.c().a().configurationUUID.getUrl();
        }
        new j8(this.f24175a, this.f24181g).a(aVar);
    }

    protected void a(n6 n6Var) {
        this.f24175a = n6Var;
    }

    protected void a(String str, m6<u0> m6Var) {
        z3.b("getConfiguration called with tre-version: " + str);
        HashMap hashMap = new HashMap();
        try {
            hashMap.put(f24165q, URLEncoder.encode(str, "UTF-8"));
        } catch (UnsupportedEncodingException e10) {
            z3.c(e10.getMessage());
        }
        String str2 = Build.MANUFACTURER;
        if (str2 != null) {
            try {
                hashMap.put(f24170v, URLEncoder.encode(str2, "UTF-8"));
            } catch (UnsupportedEncodingException e11) {
                z3.c(e11.getMessage());
            }
        }
        String str3 = Build.MODEL;
        if (str3 != null) {
            try {
                hashMap.put(f24166r, URLEncoder.encode(str3, "UTF-8"));
            } catch (Exception e12) {
                z3.c(e12.getMessage());
            }
        }
        String str4 = Build.VERSION.RELEASE;
        if (str4 != null) {
            try {
                hashMap.put(f24167s, URLEncoder.encode(str4, "UTF-8"));
            } catch (Exception e13) {
                z3.c(e13.getMessage());
            }
        }
        try {
            hashMap.put(f24168t, URLEncoder.encode("4.4.0", "UTF-8"));
        } catch (Exception e14) {
            z3.c(e14.getMessage());
        }
        try {
            String c10 = w3.d().c();
            if (c10 == null) {
                c10 = Locale.getDefault().toString();
            }
            hashMap.put(f24171w, URLEncoder.encode(c10, "UTF-8"));
        } catch (UnsupportedEncodingException e15) {
            z3.c(e15.getMessage());
        }
        hashMap.putAll(g());
        new r0(this.f24175a, new l0(this.f24181g, null, g(), null), new a(hashMap), m6Var).c();
    }

    protected void a(String str, String str2, m6<File> m6Var) {
        a(false, str, str2, m6Var);
    }

    protected void a(JSONObject jSONObject, m6<e6> m6Var) {
        z3.b("QuarantineValidationRules was called");
        new d6(this.f24175a, new l0(this.f24190p, g(), jSONObject), m6Var).c();
    }

    protected void a(boolean z10, String str, String str2, m6<File> m6Var) {
        z3.b("getResource called with url: " + str);
        new r2(this.f24175a, new l0(str), str2, m6Var, z10).c();
    }
}
