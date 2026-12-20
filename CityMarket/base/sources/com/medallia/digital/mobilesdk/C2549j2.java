package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2549j2 implements A1.g, InterfaceC2533g4, InterfaceC2581o4 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f24882t = 2000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f24886d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final F f24890h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final G f24891i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final MedalliaExceptionHandler f24895m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f24896n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f24897o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Boolean f24898p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f24899q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f24900r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f24883a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f24884b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MDSdkFrameworkType f24885c = MDSdkFrameworkType.Native;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24887e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f24888f = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Function1<C2603s3.a, Unit> f24901s = new E4(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final I f24889g = new I();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C2608t3 f24892j = new C2608t3();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final K0 f24893k = new K0();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C2611u1 f24894l = new C2611u1();

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$a */
    public class a extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDCallback f24902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24903b;

        public a(MDCallback mDCallback, String str) {
            this.f24902a = mDCallback;
            this.f24903b = str;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            this.f24902a.onSuccess(this.f24903b);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$b */
    public class b extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f24905a;

        public b(MDResultCallback mDResultCallback) {
            this.f24905a = mDResultCallback;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            this.f24905a.onSuccess();
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$c */
    public class c implements InterfaceC2532g3<W> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f24907a;

        public c(MDResultCallback mDResultCallback) {
            this.f24907a = mDResultCallback;
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            C2549j2.this.a(r10, this.f24907a);
            C2549j2.this.clearAndDisconnect();
            C2549j2 c2549j2 = C2549j2.this;
            c2549j2.f24887e = false;
            c2549j2.f24890h.a(c2549j2.f24883a, false);
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(W w10) {
            if (w10 == null || w10.a() == null) {
                C2549j2.this.a(new MDExternalError(MDExternalError.ExternalError.UNSPECIFIED_CONFIGURATION_ERROR_16), this.f24907a);
                return;
            }
            ConfigurationContract configurationContractA = w10.a();
            PropertyConfigurationContract propertyConfigurationContract = configurationContractA.propertyConfiguration;
            if (propertyConfigurationContract != null && propertyConfigurationContract.getPropertyType() != null && !configurationContractA.propertyConfiguration.getPropertyType().equalsIgnoreCase("mobileAndroid")) {
                J1.e("SDK init failed, property type: " + configurationContractA.propertyConfiguration.getPropertyType());
                C2549j2.this.c(new MDExternalError(MDExternalError.ExternalError.WRONG_PROPERTY_TYPE), this.f24907a);
                return;
            }
            J1.e("SDK init finished successfully");
            C2549j2 c2549j2 = C2549j2.this;
            c2549j2.f24887e = false;
            c2549j2.f24883a = true;
            c2549j2.f24890h.a(true, false);
            if (C2549j2.this.b(configurationContractA)) {
                A1.b().k();
                C2549j2.this.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED), this.f24907a);
            } else {
                C2549j2.this.c(this.f24907a);
                C2549j2.this.a(w10);
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$d */
    public class d implements MDResultCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ConfigurationContract f24909a;

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$d$a */
        public class a extends RunnableC2573n2 {

            /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$d$a$a, reason: collision with other inner class name */
            public class C0290a extends RunnableC2573n2 {
                public C0290a() {
                }

                @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
                public void a() {
                    H3.b().b(d.this.f24909a);
                }
            }

            public a() {
            }

            @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
            public void a() {
                S3.b().a().execute(new C0290a());
            }
        }

        public d(ConfigurationContract configurationContract) {
            this.f24909a = configurationContract;
        }

        @Override // com.medallia.digital.mobilesdk.MDResultCallback
        public void onError(MDExternalError mDExternalError) {
        }

        @Override // com.medallia.digital.mobilesdk.MDResultCallback
        public void onSuccess() {
            new Handler(Looper.getMainLooper()).postDelayed(new a(), C2549j2.f24882t);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$e */
    public class e implements InterfaceC2532g3<C2564m> {
        public e() {
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(C2564m c2564m) {
            J1.b(p183l7.h.g(new StringBuilder("Analytics submission was successful - clearing "), c2564m.b(), " Analytics records"));
            C2575n4.g().a(true, Long.valueOf(c2564m.d()), c2564m.a());
            if (c2564m.e()) {
                C2549j2 c2549j2 = C2549j2.this;
                c2549j2.f24896n = true;
                c2549j2.h();
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$f */
    public class f implements K0.b {
        public f() {
        }

        @Override // com.medallia.digital.mobilesdk.K0.b
        public void a() {
        }

        @Override // com.medallia.digital.mobilesdk.K0.b
        public void onSuccess() {
            C2549j2 c2549j2 = C2549j2.this;
            c2549j2.f24897o = true;
            c2549j2.h();
            C2561l2.c().a();
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$g */
    public class g implements X0.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ConfigurationContract f24915a;

        public g(ConfigurationContract configurationContract) {
            this.f24915a = configurationContract;
        }

        @Override // com.medallia.digital.mobilesdk.X0.g
        public void a() {
            C2549j2.this.f24890h.a(this.f24915a);
            C2549j2.this.f24890h.a(X0.e().f());
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$h */
    public class h implements X0.f<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ConfigurationContract f24918b;

        public h(String str, ConfigurationContract configurationContract) {
            this.f24917a = str;
            this.f24918b = configurationContract;
        }

        @Override // com.medallia.digital.mobilesdk.X0.f
        public void a() {
            X0.e().b(this.f24918b.getPropertyConfiguration());
        }

        @Override // com.medallia.digital.mobilesdk.X0.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            C2549j2.this.f24891i.a(this.f24917a);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$i */
    public class i implements InterfaceC2532g3<W> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f24920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f24921b;

        public i(long j10, long j11) {
            this.f24920a = j10;
            this.f24921b = j11;
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            J1.c("Refresh session failed " + r10.getMessage());
            C2549j2.this.a(AnalyticsBridge.b.failure, this.f24920a, this.f24921b);
            C2549j2.this.j();
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(W w10) {
            ConfigurationContract configurationContractA = w10.a();
            J1.e("Refresh session success");
            if (!C2549j2.this.b(configurationContractA)) {
                C2549j2.this.a(w10, this.f24920a, this.f24921b);
                return;
            }
            CollectorsInfrastructure.getInstance().stopCollectors();
            H3.b().a(false, true);
            A1.b().k();
            J1.c("SDK functionality has been turned off");
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$j */
    public class j implements InterfaceC2532g3<C2564m> {
        public j() {
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(C2564m c2564m) {
            J1.b(p183l7.h.g(new StringBuilder("Analytics submission was successful - clearing "), c2564m.b(), " Analytics records"));
            C2575n4.g().b(true, Long.valueOf(c2564m.d()), c2564m.a());
            if (c2564m.e()) {
                C2549j2 c2549j2 = C2549j2.this;
                c2549j2.f24896n = true;
                c2549j2.h();
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$k */
    public class k extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f24925b;

        public k(String str, MDResultCallback mDResultCallback) {
            this.f24924a = str;
            this.f24925b = mDResultCallback;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            if (C2510d.a(this.f24924a)) {
                C2549j2.this.f24888f = true;
                C2510d.a(this.f24924a, this.f24925b);
                return;
            }
            C2549j2.this.f24886d = System.currentTimeMillis();
            C2549j2 c2549j2 = C2549j2.this;
            if (c2549j2.f24887e) {
                c2549j2.c(new MDExternalError(MDExternalError.ExternalError.SDK_INITIALIZATION_IN_PROGRESS), this.f24925b);
                return;
            }
            if (c2549j2.f24894l.a() && !C2549j2.this.f24894l.b()) {
                C2549j2.this.b(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED), this.f24925b);
                A1.b().clearAndDisconnect();
                return;
            }
            C2549j2.this.f24895m.updateFilePath(S1.c().a());
            C2549j2 c2549j3 = C2549j2.this;
            c2549j3.f24887e = true;
            c2549j3.f24890h.a(c2549j3.f24883a, true);
            if (C2568m3.b()) {
                J1.e("SDK Upgrade - delete UUID and local configuration storage");
                C2549j2.this.b();
            } else if (C2568m3.a()) {
                J1.e("OS Upgrade - delete UUID and local configuration storage");
                C2549j2.this.b();
            }
            C2568m3.c();
            C2549j2.this.d(this.f24925b);
            C2570n c2570nCreateApiToken = ModelFactory.getInstance().createApiToken(this.f24924a);
            if (c2570nCreateApiToken == null) {
                C2549j2 c2549j4 = C2549j2.this;
                c2549j4.f24887e = false;
                c2549j4.f24890h.a(c2549j4.f24883a, false);
                C2549j2.this.a(new C2620w0(R1.a.f24243a), this.f24925b);
                C2549j2.this.clearAndDisconnect();
                return;
            }
            if (C2549j2.this.f24883a && C2518e1.c().b() != null && C2518e1.c().b().a().equals(c2570nCreateApiToken.a())) {
                C2549j2 c2549j5 = C2549j2.this;
                c2549j5.f24887e = false;
                c2549j5.f24890h.a(c2549j5.f24883a, false);
                C2549j2.this.b(new MDExternalError(MDExternalError.ExternalError.SDK_IS_ALREADY_INITIALIZED), this.f24925b);
                return;
            }
            C2518e1.c().a(c2570nCreateApiToken);
            String strA = C2518e1.c().b().a();
            C2561l2 c2561l2C = C2561l2.c();
            C2638z3.a aVar = C2638z3.a.API_TOKEN;
            if (!strA.equals(c2561l2C.a(aVar))) {
                C2561l2.c().a(aVar, C2518e1.c().b().a());
                C2561l2.c().a(C2638z3.a.ACCESS_TOKEN, null);
            }
            J1.e("SDK init started");
            AnalyticsBridge.getInstance().reportInitEvent();
            C2638z3.b().e();
            C2535h0.b().a();
            C2555k2.f().a(60000, 3, C2527f4.b.f24736b, 0L);
            C2549j2.this.b(this.f24925b);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$l */
    public class l implements K0.b {
        public l() {
        }

        @Override // com.medallia.digital.mobilesdk.K0.b
        public void a() {
        }

        @Override // com.medallia.digital.mobilesdk.K0.b
        public void onSuccess() {
            C2549j2 c2549j2 = C2549j2.this;
            c2549j2.f24897o = true;
            c2549j2.h();
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$m */
    public class m implements X0.g {
        public m() {
        }

        @Override // com.medallia.digital.mobilesdk.X0.g
        public void a() {
            C2549j2.this.f24890h.a(X0.e().f());
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$n */
    public class n implements X0.f<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ConfigurationContract f24930b;

        public n(String str, ConfigurationContract configurationContract) {
            this.f24929a = str;
            this.f24930b = configurationContract;
        }

        @Override // com.medallia.digital.mobilesdk.X0.f
        public void a() {
            X0.e().b(this.f24930b.getPropertyConfiguration());
        }

        @Override // com.medallia.digital.mobilesdk.X0.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            C2549j2.this.f24891i.a(this.f24929a);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$o */
    public class o implements InterfaceC2532g3<C2564m> {
        public o() {
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            C2549j2.this.f24900r = false;
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(C2564m c2564m) {
            J1.b(p183l7.h.g(new StringBuilder("Analytics submission was successful - clearing "), c2564m.b(), " Analytics records"));
            C2575n4.g().a(Long.valueOf(c2564m.d()), c2564m.a());
            C2549j2.this.f24900r = false;
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$p */
    public static /* synthetic */ class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24933a;

        static {
            int[] iArr = new int[C2603s3.a.values().length];
            f24933a = iArr;
            try {
                iArr[C2603s3.a.DXA_SCREEN_NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24933a[C2603s3.a.MXO_INTERACTION_NAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24933a[C2603s3.a.MXO_WEBVIEW_URL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$q */
    public class q extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24934a;

        public q(String str) {
            this.f24934a = str;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            C2569m4 c2569m4B = C2569m4.b();
            String str = this.f24934a;
            boolean z10 = true;
            c2569m4B.a(str, str == null || str.isEmpty(), C2549j2.this.f24883a);
            AnalyticsBridge analyticsBridge = AnalyticsBridge.getInstance();
            String str2 = this.f24934a;
            if (str2 != null && !str2.isEmpty()) {
                z10 = false;
            }
            analyticsBridge.reportSetUserIdEvent(Boolean.valueOf(z10));
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$r */
    public class r extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f24937b;

        public r(String str, Object obj) {
            this.f24936a = str;
            this.f24937b = obj;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            C2535h0.b().a(this.f24936a, this.f24937b, C2549j2.this.f24883a);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$s */
    public class s extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f24939a;

        public s(HashMap map) {
            this.f24939a = map;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            C2535h0.b().a(this.f24939a, C2549j2.this.f24883a);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$t */
    public class t extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f24941a;

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$t$a */
        public class a implements InterfaceC2532g3<C2564m> {
            public a() {
            }

            @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
            public void a(R1 r10) {
                t tVar = t.this;
                C2549j2.this.d(tVar.f24941a);
            }

            @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(C2564m c2564m) {
                J1.b(p183l7.h.g(new StringBuilder("Analytics submission was successful - clearing "), c2564m.b(), " Analytics records"));
                C2575n4.g().a(Long.valueOf(c2564m.d()), c2564m.a());
                if (c2564m.c() >= C2555k2.f().i().b().a().intValue() || c2564m.b() < C2555k2.f().c()) {
                    t tVar = t.this;
                    C2549j2.this.d(tVar.f24941a);
                }
            }
        }

        public t(boolean z10) {
            this.f24941a = z10;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            if (C2638z3.b().a(C2638z3.a.SDK_STOPPED, false)) {
                J1.e("SDK is already stopped");
                return;
            }
            AnalyticsBridge.getInstance().reportStopSDKEventImmediated(this.f24941a);
            new C2558l(System.currentTimeMillis(), new a()).c();
            C2575n4.g().a(Lifetime.Session);
            C2603s3 c2603s3 = C2603s3.f25276a;
            if (c2603s3.m()) {
                c2603s3.o();
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$u */
    public class u extends RunnableC2573n2 {
        public u() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            C2638z3 c2638z3B = C2638z3.b();
            C2638z3.a aVar = C2638z3.a.SDK_STOPPED;
            if (!c2638z3B.a(aVar, false)) {
                J1.e("SDK is not stopped");
                return;
            }
            MedalliaExceptionHandler medalliaExceptionHandler = C2549j2.this.f24895m;
            if (medalliaExceptionHandler != null) {
                medalliaExceptionHandler.register();
            }
            J1.e("SDK stop is reverting");
            C2638z3.b().b(aVar, false);
            C2575n4.g().b(false);
            H3.b().a(false);
            AnalyticsBridge.getInstance().reportRevertStopSdkEvent();
            C2638z3.b().b(C2638z3.a.MISSING_EVENTS_V2, AnalyticsBridge.getInstance().exportPendingEventsToJson());
            if (C2549j2.this.f24883a) {
                C2603s3 c2603s3 = C2603s3.f25276a;
                if (c2603s3.m() && c2603s3.n()) {
                    c2603s3.a(C2549j2.this.f24901s);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$v */
    public class v extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f24945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MDExternalError f24946b;

        public v(MDResultCallback mDResultCallback, MDExternalError mDExternalError) {
            this.f24945a = mDResultCallback;
            this.f24946b = mDExternalError;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            this.f24945a.onError(this.f24946b);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$w */
    public class w extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDCallback f24948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MDExternalError f24949b;

        public w(MDCallback mDCallback, MDExternalError mDExternalError) {
            this.f24948a = mDCallback;
            this.f24949b = mDExternalError;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            this.f24948a.onError(this.f24949b);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j2$x */
    public class x extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDFailureCallback f24951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MDExternalError f24952b;

        public x(MDFailureCallback mDFailureCallback, MDExternalError mDExternalError) {
            this.f24951a = mDFailureCallback;
            this.f24952b = mDExternalError;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            this.f24951a.onError(this.f24952b);
        }
    }

    public C2549j2() {
        F f10 = new F();
        this.f24890h = f10;
        this.f24891i = new G(f10);
        MedalliaExceptionHandler medalliaExceptionHandler = new MedalliaExceptionHandler(S1.c().a());
        this.f24895m = medalliaExceptionHandler;
        a(medalliaExceptionHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit a(C2603s3.a aVar) {
        C2630y0.b bVar;
        int i10 = p.f24933a[aVar.ordinal()];
        if (i10 == 1) {
            bVar = C2630y0.b.dxaScreenName;
        } else if (i10 != 2) {
            bVar = i10 != 3 ? null : C2630y0.b.mxoWebviewUrl;
        } else {
            bVar = C2630y0.b.mxoInteractionName;
        }
        if (bVar != null) {
            H3.b().a(bVar);
        }
        return Unit.f31176a;
    }

    private void a() {
        SharedPreferences sharedPreferencesC = C2638z3.b().c();
        C2638z3.a aVar = C2638z3.a.PREVIOUS_ANALYTICS_V2;
        if (sharedPreferencesC.contains(aVar.toString())) {
            C2638z3.b().a(aVar);
            J1.e("PREVIOUS_ANALYTICS_V2 indication cleared from storage");
        }
        SharedPreferences sharedPreferencesC2 = C2638z3.b().c();
        C2638z3.a aVar2 = C2638z3.a.PREVIOUS_DIGITAL_ANALYTICS;
        if (sharedPreferencesC2.contains(aVar2.toString())) {
            C2638z3.b().a(aVar2);
            J1.e("PREVIOUS_DIGITAL_ANALYTICS indication cleared from storage");
        }
        SharedPreferences sharedPreferencesC3 = C2638z3.b().c();
        C2638z3.a aVar3 = C2638z3.a.PREVIOUS_SEND_USER_JOURNEY;
        if (sharedPreferencesC3.contains(aVar3.toString())) {
            C2638z3.b().a(aVar3);
            J1.e("PREVIOUS_SEND_USER_JOURNEY indication cleared from storage");
        }
        SharedPreferences sharedPreferencesC4 = C2638z3.b().c();
        C2638z3.a aVar4 = C2638z3.a.MISSING_EVENTS;
        if (sharedPreferencesC4.contains(aVar4.toString())) {
            C2638z3.b().a(aVar4);
            J1.e("MISSING_EVENTS indication cleared from storage");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AnalyticsBridge.b bVar, long j10, long j11) {
        try {
            try {
                AnalyticsBridge.getInstance().reportRefreshSessionEvent(j10, System.currentTimeMillis(), j11, this.f24892j.a(), C2638z3.b().a(C2638z3.a.PREVIOUS_SESSION_ID, (String) null), bVar);
            } catch (Exception e10) {
                e = e10;
                J1.c(e.getMessage());
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    private void a(MDCallback mDCallback, String str) {
        if (mDCallback == null) {
            return;
        }
        S3.b().c().execute(new a(mDCallback, str));
    }

    private void a(MDExternalError mDExternalError, MDCallback mDCallback) {
        if (mDCallback == null) {
            return;
        }
        S3.b().c().execute(new w(mDCallback, mDExternalError));
    }

    private void a(MDExternalError mDExternalError, MDFailureCallback mDFailureCallback) {
        if (mDFailureCallback == null) {
            return;
        }
        S3.b().c().execute(new x(mDFailureCallback, mDExternalError));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MDExternalError mDExternalError, MDResultCallback mDResultCallback) {
        if (mDResultCallback == null) {
            return;
        }
        S3.b().c().execute(new v(mDResultCallback, mDExternalError));
    }

    private void a(MedalliaExceptionHandler medalliaExceptionHandler) {
        if (C2638z3.b().a(C2638z3.a.IS_BLACKBOX_ENABLED, false) && medalliaExceptionHandler != null) {
            medalliaExceptionHandler.register();
            J1.e("Register to Blackbox");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(W w10, long j10, long j11) {
        try {
            ConfigurationContract configurationContractA = w10.a();
            c(configurationContractA);
            long jCurrentTimeMillis = System.currentTimeMillis();
            new C2558l(jCurrentTimeMillis, new j()).c();
            C2555k2.f().a(configurationContractA);
            if (configurationContractA.getSdkConfiguration() != null && configurationContractA.getSdkConfiguration().getMedalliaDigitalClientConfig() != null) {
                AnalyticsBridge.getInstance().initAnalytics(configurationContractA.getPropertyConfiguration() != null ? configurationContractA.getPropertyConfiguration().isDigitalAnalyticsEnabled() : false, configurationContractA.getSdkConfiguration().getMedalliaDigitalClientConfig().getDigitalAnalyticsConfigurationContract(), configurationContractA.getSdkConfiguration().getEventsConfigurations(), C2575n4.g().d());
            }
            C2638z3.b().b(C2638z3.a.MISSING_EVENTS_V2, (String) null);
            this.f24892j.b();
            this.f24893k.a(new l());
            this.f24893k.a();
            X0.e().a(configurationContractA, w10.b(), C2638z3.b().a(C2638z3.a.IS_DEBUG_FORM, false), new m());
            boolean zA = this.f24891i.a();
            if (w10.b() && zA) {
                G1.e().a(Locale.getDefault());
                X0.e().b(configurationContractA.getPropertyConfiguration());
            } else if (zA) {
                String string = Locale.getDefault().toString();
                G1.e().a(Locale.getDefault());
                X0.e().a(new n(string, configurationContractA));
            } else {
                X0.e().b(configurationContractA.getPropertyConfiguration());
            }
            C2575n4.g().b(false, null, jCurrentTimeMillis);
            d(configurationContractA);
            this.f24892j.c();
            a(AnalyticsBridge.b.success, j10, j11);
            C2603s3 c2603s3 = C2603s3.f25276a;
            if (c2603s3.m()) {
                if (a(configurationContractA)) {
                    c2603s3.a(true);
                    c2603s3.a(this.f24901s);
                } else {
                    c2603s3.a(false);
                    c2603s3.o();
                }
            }
            J1.e("SDK refresh session finished successfully");
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(C2542i1 c2542i1, MDResultCallback mDResultCallback) {
        MDExternalError mDExternalErrorA = c2542i1.a();
        J1.e("Failure");
        if (mDExternalErrorA == null || mDResultCallback == null) {
            return;
        }
        A1.b().k();
        J1.c(mDExternalErrorA.getMessage());
        a(mDExternalErrorA, mDResultCallback);
        AnalyticsBridge.getInstance().reportInitCallbackEvent(AnalyticsBridge.b.failure, Integer.valueOf(mDExternalErrorA.getErrorCode()), mDExternalErrorA.getMessage(), System.currentTimeMillis() - this.f24886d);
    }

    private void a(File file) {
        Boolean boolA = L0.a(file);
        if (boolA != null) {
            AnalyticsBridge.getInstance().reportDeleteStorageEvent(L0.f(".crashes/crash.txt"), boolA.booleanValue());
        }
    }

    private boolean a(ConfigurationContract configurationContract) {
        return (configurationContract.getSdkConfiguration() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() == null || !configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().isBridgeSDKIntegrationEnabled()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        C2515d4.a(C2515d4.a.CONFIGURATION_UUID);
        List<Pair<String, Boolean>> listA = X.a();
        if (listA != null) {
            for (Pair<String, Boolean> pair : listA) {
                if (pair != null) {
                    AnalyticsBridge.getInstance().reportDeleteStorageEvent((String) pair.first, ((Boolean) pair.second).booleanValue());
                }
            }
        }
    }

    private void b(long j10) {
        J1.e("Refresh session started");
        C2554k1.d().a(C2566m1.b.refreshSession);
        O3.e().j();
        C2555k2.f().a("2.0.0", new i(System.currentTimeMillis(), j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(MDExternalError mDExternalError, MDResultCallback mDResultCallback) {
        J1.e("Failure");
        J1.c("End - " + mDExternalError.getMessage());
        a(mDExternalError, mDResultCallback);
        AnalyticsBridge.getInstance().reportInitCallbackEvent(AnalyticsBridge.b.failure, Integer.valueOf(mDExternalError.getErrorCode()), mDExternalError.getMessage(), System.currentTimeMillis() - this.f24886d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(MDResultCallback mDResultCallback) {
        C2555k2.f().a("2.0.0", new c(mDResultCallback));
    }

    private void c(ConfigurationContract configurationContract) {
        if (configurationContract == null || configurationContract.getSdkConfiguration() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() == null) {
            return;
        }
        C2638z3.b().b(C2638z3.a.IS_BLACKBOX_ENABLED, configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().isBlackBoxEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(MDExternalError mDExternalError, MDResultCallback mDResultCallback) {
        J1.e("Failure");
        J1.f("End - " + mDExternalError.getMessage());
        a(mDExternalError, mDResultCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(MDResultCallback mDResultCallback) {
        if (mDResultCallback == null) {
            return;
        }
        S3.b().c().execute(new b(mDResultCallback));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0057  */
    /* JADX WARN: Code duplicated, block: B:19:0x0069  */
    /* JADX WARN: Code duplicated, block: B:22:0x0094  */
    private void d(ConfigurationContract configurationContract) {
        CollectorsConfigurationContract collectorsConfigurations;
        boolean zIsSkipSetUnattachedCustomParams;
        V.c().a(configurationContract);
        ArrayList<C2523f0> arrayList = new ArrayList<>();
        Integer accountId = null;
        boolean zIsSessionPercentageSupportDouble = false;
        if (configurationContract != null && configurationContract.getSdkConfiguration() != null) {
            collectorsConfigurations = configurationContract.getSdkConfiguration().getCollectorsConfigurations();
            if (configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() != null) {
                zIsSessionPercentageSupportDouble = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().isSessionPercentageSupportDouble();
                zIsSkipSetUnattachedCustomParams = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().isSkipSetUnattachedCustomParams();
            }
            if (configurationContract != null && configurationContract.getPropertyConfiguration() != null) {
                if (configurationContract.getPropertyConfiguration().getCustomParameters() != null) {
                    arrayList = configurationContract.getPropertyConfiguration().getCustomParameters();
                }
                if (configurationContract.getPropertyConfiguration().getAccountId() != null) {
                    accountId = configurationContract.getPropertyConfiguration().getAccountId();
                }
            }
            C2535h0.b().a(zIsSkipSetUnattachedCustomParams, arrayList);
            this.f24892j.a(configurationContract);
            C2575n4.g().a(configurationContract);
            CollectorsInfrastructure.getInstance().updateConfiguration(collectorsConfigurations, zIsSessionPercentageSupportDouble);
            CollectorsInfrastructure.getInstance().pollAll();
            if (accountId != null) {
                CollectorsInfrastructure.getInstance().setAccountId(accountId);
            }
            I2.a().b(new d(configurationContract));
        }
        collectorsConfigurations = null;
        zIsSkipSetUnattachedCustomParams = false;
        if (configurationContract != null) {
            if (configurationContract.getPropertyConfiguration().getCustomParameters() != null) {
                arrayList = configurationContract.getPropertyConfiguration().getCustomParameters();
            }
            if (configurationContract.getPropertyConfiguration().getAccountId() != null) {
                accountId = configurationContract.getPropertyConfiguration().getAccountId();
            }
        }
        C2535h0.b().a(zIsSkipSetUnattachedCustomParams, arrayList);
        this.f24892j.a(configurationContract);
        C2575n4.g().a(configurationContract);
        CollectorsInfrastructure.getInstance().updateConfiguration(collectorsConfigurations, zIsSessionPercentageSupportDouble);
        CollectorsInfrastructure.getInstance().pollAll();
        if (accountId != null) {
            CollectorsInfrastructure.getInstance().setAccountId(accountId);
        }
        I2.a().b(new d(configurationContract));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(MDResultCallback mDResultCallback) {
        if (mDResultCallback == null) {
            J1.f("Missing listener, however, method will run regardless");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(boolean z10) {
        C2638z3.b().b(C2638z3.a.SDK_STOPPED, true);
        J1.e("SDK is stopped");
        H3.b().a(true);
        MedalliaExceptionHandler medalliaExceptionHandler = this.f24895m;
        if (medalliaExceptionHandler != null) {
            medalliaExceptionHandler.unregister();
        }
        if (z10) {
            C2575n4.g().b(true);
            C2575n4.g().a(Lifetime.Forever);
            C2535h0.b().a();
            C2541i0.a().a(A.a.Feedback, Long.valueOf(System.currentTimeMillis()));
            a(new File(L0.f(".crashes/crash.txt")));
        }
        C2554k1.d().a(C2566m1.b.stopApi);
        O3.e().j();
    }

    private boolean f() {
        return C2638z3.b().a(C2638z3.a.SDK_STOPPED, false);
    }

    private void g() {
        try {
            File file = new File(L0.f(".crashes/crash.txt"));
            String strE = L0.e(file);
            if (strE != null) {
                if (strE.indexOf(BuildConfig.LIBRARY_PACKAGE_NAME) == -1) {
                    a(file);
                    return;
                }
                JSONObject jSONObject = new JSONObject(strE);
                long j10 = jSONObject.getLong(Constants.TIMESTAMP);
                if (AnalyticsBridge.getInstance().reportMedalliaCrashEventImmediate(jSONObject.getString("stacktrace"), j10, C2638z3.b().a(C2638z3.a.SESSION_ID, UUID.randomUUID().toString()), Long.valueOf(C2638z3.b().a(C2638z3.a.PROPERTY_ID, -1L)))) {
                    a(file);
                }
            }
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.f24896n && this.f24897o) {
            this.f24897o = false;
            this.f24896n = false;
            a((String) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        this.f24884b = true;
        CollectorsInfrastructure.getInstance().stopCollectors();
        X0.e().b();
    }

    private void k() {
        this.f24892j.c();
        l();
        CollectorsInfrastructure.getInstance().setSDKFramework(this.f24885c);
    }

    private void l() {
        long jD = C2518e1.c().a().d();
        CollectorsInfrastructure.getInstance().setPropertyId(Long.valueOf(jD));
        C2638z3.b().b(C2638z3.a.PROPERTY_ID, jD);
    }

    @Override // com.medallia.digital.mobilesdk.A1.g
    public void a(long j10) {
        c(j10);
        H3.b().a(C2630y0.b.backToForeground);
    }

    public void a(Activity activity) {
        if (d() || activity == null) {
            return;
        }
        try {
        } catch (Exception unused) {
            S1.a(activity.getApplication());
            S1.c().a(activity);
            A1.b().a(activity);
            AnalyticsBridge.getInstance().reportSetActivityEvent(activity);
        }
    }

    public void a(MDAppearanceMode mDAppearanceMode) {
        if (d()) {
            return;
        }
        if (e() && !R3.c().a(mDAppearanceMode)) {
            J1.e("updateCustomAppearance = " + mDAppearanceMode.toString() + ", isSuccess = true");
        }
        AnalyticsBridge.getInstance().reportSetCustomAppearanceEvent(mDAppearanceMode);
        R3.c().b(mDAppearanceMode);
    }

    public void a(MDCustomFormListener mDCustomFormListener) {
        try {
            if (d()) {
                return;
            }
            this.f24889g.a(I.a.CustomForm, mDCustomFormListener);
            J1.e("CustomFormListener was set successfully");
            AnalyticsBridge.getInstance().reportSetCustomFormListenerEvent();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void a(MDCustomInterceptListener mDCustomInterceptListener) {
        try {
            if (d()) {
                return;
            }
            this.f24889g.a(I.a.CustomIntercept, mDCustomInterceptListener);
            J1.e("CustomInterceptListener was successfully set");
            AnalyticsBridge.getInstance().reportSetCustomInterceptListenerEvent();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void a(MDFeedbackListener mDFeedbackListener) {
        try {
            if (d()) {
                return;
            }
            this.f24889g.a(I.a.Feedback, mDFeedbackListener);
            J1.e("FeedbackListener was successfully set");
            AnalyticsBridge.getInstance().reportSetFeedbackListenerEvent();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void a(MDFormListener mDFormListener) {
        try {
            if (d()) {
                return;
            }
            this.f24889g.a(I.a.Form, mDFormListener);
            J1.e("FormListener was set successfully");
            AnalyticsBridge.getInstance().reportSetFormListenerEvent();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void a(MDInterceptListener mDInterceptListener) {
        try {
            if (d()) {
                return;
            }
            this.f24889g.a(I.a.Intercept, mDInterceptListener);
            J1.e("InterceptListener was successfully set");
            AnalyticsBridge.getInstance().reportSetInterceptListenerEvent();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void a(MDLogLevel mDLogLevel) {
        try {
            if (d()) {
                return;
            }
            if (mDLogLevel != null) {
                if (!mDLogLevel.equals(MDLogLevel.OFF)) {
                    Log.w("com.medallia.digital", "setLogLevel method is to be used in integration stages only. Remove in app production rollout!");
                }
                J1.a().a(mDLogLevel);
                J1.e("Log level was set to " + mDLogLevel);
            }
            AnalyticsBridge.getInstance().reportLoggerEvent(mDLogLevel);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void a(MDResultCallback mDResultCallback) {
        if (this.f24887e) {
            mDResultCallback.onError(new MDExternalError(MDExternalError.ExternalError.SDK_INITIALIZATION_IN_PROGRESS));
            return;
        }
        if (A1.b().f()) {
            mDResultCallback.onError(new MDExternalError(MDExternalError.ExternalError.APP_IS_IN_BG));
            return;
        }
        if (C2554k1.d().c()) {
            mDResultCallback.onSuccess();
            J1.e("Close Engagement Api completed");
        } else if (X0.e().a(true)) {
            mDResultCallback.onSuccess();
            J1.e("Close Engagement Api completed");
        } else if (O3.e().d()) {
            mDResultCallback.onSuccess();
            J1.e("Close Engagement Api completed");
        } else {
            mDResultCallback.onSuccess();
            J1.e("Close Engagement Api completed - no engagement was open");
        }
    }

    public void a(MDSdkFrameworkType mDSdkFrameworkType) {
        if (d() || this.f24885c == null) {
            return;
        }
        this.f24885c = mDSdkFrameworkType;
        J1.e("SDK Framework was successfully set to " + this.f24885c.toString());
    }

    public void a(MDTouchListener mDTouchListener) {
        try {
            if (d()) {
                return;
            }
            this.f24889g.a(I.a.TouchEvent, mDTouchListener);
            J1.e("TouchEventListener was successfully set");
            AnalyticsBridge.getInstance().reportSetTouchEventListenerEvent();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void a(W w10) {
        String string;
        try {
            ConfigurationContract configurationContractA = w10.a();
            c(configurationContractA);
            if (!this.f24895m.isRegistered()) {
                a(this.f24895m);
            }
            C2555k2.f().a(configurationContractA);
            AnalyticsBridge.getInstance().reportInitCallbackEvent(AnalyticsBridge.b.success, null, null, System.currentTimeMillis() - this.f24886d);
            boolean zIsDigitalAnalyticsEnabled = configurationContractA.getPropertyConfiguration() != null ? configurationContractA.getPropertyConfiguration().isDigitalAnalyticsEnabled() : false;
            if (configurationContractA.getSdkConfiguration() != null && configurationContractA.getSdkConfiguration().getMedalliaDigitalClientConfig() != null) {
                AnalyticsBridge.getInstance().initAnalytics(zIsDigitalAnalyticsEnabled, configurationContractA.getSdkConfiguration().getMedalliaDigitalClientConfig().getDigitalAnalyticsConfigurationContract(), configurationContractA.getSdkConfiguration().getEventsConfigurations(), C2575n4.g().d());
            }
            g();
            long jCurrentTimeMillis = System.currentTimeMillis();
            C2558l c2558l = new C2558l(jCurrentTimeMillis, new e());
            C2638z3.b().b(C2638z3.a.MISSING_EVENTS_V2, (String) null);
            this.f24892j.b();
            this.f24893k.a(new f());
            this.f24893k.a();
            Boolean bool = this.f24898p;
            if (bool != null) {
                b(bool.booleanValue());
            } else if (!this.f24899q && C2638z3.b().a(C2638z3.a.IS_DEBUG_FORM, false)) {
                b(false);
            }
            X0.e().a(configurationContractA, w10.b(), C2638z3.b().a(C2638z3.a.IS_DEBUG_FORM, false), new g(configurationContractA));
            boolean zJ = G1.e().j();
            boolean zA = this.f24891i.a();
            if (w10.b() && (zJ || zA)) {
                if (zJ) {
                    G1.e().e(G1.e().g());
                }
                if (zA) {
                    G1.e().a(Locale.getDefault());
                }
                X0.e().b(configurationContractA.getPropertyConfiguration());
            } else if (zJ || zA) {
                if (zJ) {
                    string = G1.e().g();
                    G1.e().e(string);
                } else {
                    string = null;
                }
                if (zA) {
                    if (!zJ) {
                        string = Locale.getDefault().toString();
                    }
                    G1.e().a(Locale.getDefault());
                }
                X0.e().a(new h(string, configurationContractA));
            } else {
                X0.e().b(configurationContractA.getPropertyConfiguration());
            }
            CollectorsInfrastructure.getInstance().setInitialized(true);
            E1.f().h();
            H3.b().a(configurationContractA);
            G1.e().a(true);
            C2575n4.g().a(false, (Long) null, jCurrentTimeMillis);
            C2569m4.b().a(this.f24883a, true);
            A1.b().a(this);
            d(configurationContractA);
            C2535h0.b().a(this.f24883a, AbstractC2545i4.a.f24869a);
            k();
            if (configurationContractA.getSdkConfiguration() == null || configurationContractA.getSdkConfiguration().getMedalliaDigitalBrain() == null || !configurationContractA.getSdkConfiguration().getMedalliaDigitalBrain().isCrashlyticsInjectionCustomKeysEnabled()) {
                J1.b("Crashlytics custom keys injection is disabled");
            } else {
                C2499b0.a(C2638z3.b().a(C2638z3.a.SESSION_ID, (String) null));
            }
            AnalyticsBridge.getInstance().regeneratePreInitEvents();
            c2558l.c();
            this.f24889g.a(I.a.UserJourneyAction, this);
            this.f24889g.a();
            C2586p3.a(configurationContractA.getSdkConfiguration().getSdkVersionsContract());
            C2603s3 c2603s3 = C2603s3.f25276a;
            if (c2603s3.m()) {
                if (a(configurationContractA)) {
                    c2603s3.a(true);
                    c2603s3.a(this.f24901s);
                } else {
                    c2603s3.a(false);
                }
            }
            a();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2581o4
    public void a(String str) {
        if (this.f24900r) {
            AnalyticsBridge.getInstance().reportAnalyticsSubmissionBlockedEvent(str);
            return;
        }
        this.f24900r = true;
        new C2558l(System.currentTimeMillis(), new o()).c();
        C2575n4.g().a();
    }

    public void a(String str, MDCallback mDCallback) {
        if (d()) {
            return;
        }
        if (e() && !G1.e().a(str)) {
            AnalyticsBridge.getInstance().updateCustomLocaleEvent(str, true);
            J1.e(android.support.v4.media.session.c.k("updateCustomLocale = ", str, ", isSuccess = true"));
            a(mDCallback, (String) null);
            return;
        }
        this.f24889g.a(I.a.Localization, mDCallback);
        MDExternalError mDExternalErrorE = G1.e().e(str);
        if (mDExternalErrorE == null) {
            if (e()) {
                this.f24891i.a(str);
            }
            AnalyticsBridge.getInstance().updateCustomLocaleEvent(str, true);
        } else {
            AnalyticsBridge.getInstance().updateCustomLocaleEvent(str, false);
            J1.e(android.support.v4.media.session.c.k("updateCustomLocale = ", str, ", isSuccess = false"));
            a(mDExternalErrorE, mDCallback);
        }
    }

    public void a(String str, MDInterceptActionType mDInterceptActionType, MDFailureCallback mDFailureCallback) {
        if (d()) {
            a(new MDExternalError(MDExternalError.ExternalError.SDK_NOT_INITIALIZED), mDFailureCallback);
        } else {
            C2554k1.d().a(str, mDInterceptActionType, mDFailureCallback);
        }
    }

    public void a(String str, MDResultCallback mDResultCallback) {
        if (d()) {
            a(new MDExternalError(MDExternalError.ExternalError.SDK_NOT_INITIALIZED), mDResultCallback);
        } else {
            this.f24890h.a(FormDisplayType.NOTIFICATION, str, mDResultCallback);
        }
    }

    public void a(String str, Object obj) {
        if (d()) {
            return;
        }
        S3.b().a().execute(new r(str, obj));
    }

    public void a(HashMap<String, Object> map) {
        if (d()) {
            return;
        }
        S3.b().a().execute(new s(map));
    }

    public void a(boolean z10) {
        try {
            if (d()) {
                return;
            }
            H3.b().a(z10, this.f24883a);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public MDCustomFormData b(String str) {
        O0 o0C = X0.e().c(str);
        if (o0C == null) {
            J1.c(android.support.v4.media.session.c.k("formId ", str, " was not found"));
            return null;
        }
        J1.b(B.l.k("Creating MDCustomFormData for formId: ", str));
        return P0.a(o0C);
    }

    public void b(String str, MDResultCallback mDResultCallback) {
        S3.b().a().execute(new k(str, mDResultCallback));
    }

    public void b(boolean z10) {
        if (d()) {
            return;
        }
        if (!e()) {
            this.f24898p = Boolean.valueOf(z10);
            return;
        }
        this.f24899q = true;
        C2638z3 c2638z3B = C2638z3.b();
        C2638z3.a aVar = C2638z3.a.IS_DEBUG_FORM;
        if (c2638z3B.a(aVar, false) == z10) {
            return;
        }
        C2638z3.b().b(aVar, z10);
    }

    public boolean b(ConfigurationContract configurationContract) {
        if (configurationContract == null || configurationContract.getKillStatus() == null) {
            this.f24894l.clear();
            return false;
        }
        if (!this.f24894l.c(configurationContract.getKillStatus())) {
            if (this.f24894l.a(configurationContract.getKillStatus())) {
                AnalyticsBridge.getInstance().reportRestoreFromKillSDKEvent(System.currentTimeMillis());
            }
            this.f24894l.clear();
            return false;
        }
        this.f24894l.b(configurationContract.getKillStatus());
        List<Pair<String, Boolean>> listA = X.a();
        if (listA == null) {
            return true;
        }
        for (Pair<String, Boolean> pair : listA) {
            if (pair != null) {
                AnalyticsBridge.getInstance().reportDeleteStorageEvent((String) pair.first, ((Boolean) pair.second).booleanValue());
            }
        }
        return true;
    }

    public K0 c() {
        return this.f24893k;
    }

    public void c(long j10) {
        try {
            if (f()) {
                return;
            }
            if (this.f24892j.a(j10)) {
                b(j10);
            } else if (this.f24891i.a()) {
                this.f24891i.a(Locale.getDefault(), e());
            }
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void c(String str) {
        if (d()) {
            return;
        }
        S3.b().a().execute(new q(str));
    }

    public void c(String str, MDResultCallback mDResultCallback) {
        if (d()) {
            a(new MDExternalError(MDExternalError.ExternalError.SDK_NOT_INITIALIZED), mDResultCallback);
        } else {
            this.f24890h.a(FormDisplayType.CODE, str, mDResultCallback);
        }
    }

    public void c(boolean z10) {
        S3.b().a().execute(new t(z10));
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2533g4
    public void clearAndDisconnect() {
        if (this.f24883a || this.f24888f) {
            J1.a("Medallia SDK");
            this.f24883a = false;
            this.f24892j = null;
            this.f24887e = false;
            this.f24890h.a(false, false);
            if (!this.f24888f) {
                A1.b().clearAndDisconnect();
            }
            CollectorsInfrastructure.getInstance().clearAndDisconnect();
            L0.a();
            X0.e().clearAndDisconnect();
            C2535h0.b().clearAndDisconnect();
            C2575n4.g().clearAndDisconnect();
            C2555k2.f().clearAndDisconnect();
            C2541i0.a().clearAndDisconnect();
            C2638z3.b().clearAndDisconnect();
            C2561l2.c().clearAndDisconnect();
            AnalyticsBridge.getInstance().clearAndDisconnect();
            C2518e1.c().clearAndDisconnect();
            C2569m4.b().clearAndDisconnect();
            J1.e("Disconnected from Medallia SDK");
            J1.a().clearAndDisconnect();
        }
    }

    public boolean d() {
        return this.f24884b;
    }

    public boolean e() {
        return this.f24883a;
    }

    public void i() {
        S3.b().a().execute(new u());
    }
}
