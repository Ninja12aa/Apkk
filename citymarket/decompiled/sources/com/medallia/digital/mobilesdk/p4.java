package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import com.medallia.digital.mobilesdk.AnalyticsBridge;
import com.medallia.digital.mobilesdk.MDExternalError;
import com.medallia.digital.mobilesdk.a0;
import com.medallia.digital.mobilesdk.c3;
import com.medallia.digital.mobilesdk.c7;
import com.medallia.digital.mobilesdk.d2;
import com.medallia.digital.mobilesdk.f4;
import com.medallia.digital.mobilesdk.i8;
import com.medallia.digital.mobilesdk.j0;
import com.medallia.digital.mobilesdk.p2;
import com.medallia.digital.mobilesdk.p6;
import com.medallia.digital.mobilesdk.q3;
import com.medallia.digital.mobilesdk.s1;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class p4 implements q3.g, l8, r8 {

    /* renamed from: s, reason: collision with root package name */
    private static final long f24048s = 2000;

    /* renamed from: t, reason: collision with root package name */
    private static final long f24049t = 6000;

    /* renamed from: e, reason: collision with root package name */
    private long f24054e;

    /* renamed from: i, reason: collision with root package name */
    private final g0 f24058i;

    /* renamed from: j, reason: collision with root package name */
    private final h0 f24059j;

    /* renamed from: n, reason: collision with root package name */
    private final MedalliaExceptionHandler f24063n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f24064o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f24065p;

    /* renamed from: q, reason: collision with root package name */
    private Boolean f24066q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f24067r;

    /* renamed from: a, reason: collision with root package name */
    private boolean f24050a = false;

    /* renamed from: b, reason: collision with root package name */
    private boolean f24051b = false;

    /* renamed from: c, reason: collision with root package name */
    private long f24052c = f24049t;

    /* renamed from: d, reason: collision with root package name */
    private MDSdkFrameworkType f24053d = MDSdkFrameworkType.Native;

    /* renamed from: f, reason: collision with root package name */
    private boolean f24055f = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f24056g = false;

    /* renamed from: h, reason: collision with root package name */
    private final j0 f24057h = new j0();

    /* renamed from: k, reason: collision with root package name */
    private x6 f24060k = new x6();

    /* renamed from: l, reason: collision with root package name */
    private final d2 f24061l = new d2();

    /* renamed from: m, reason: collision with root package name */
    private final k3 f24062m = new k3();

    class a extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDCallback f24068a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24069b;

        a(MDCallback mDCallback, String str) {
            this.f24068a = mDCallback;
            this.f24069b = str;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            this.f24068a.onSuccess(this.f24069b);
        }
    }

    class b extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f24071a;

        b(MDResultCallback mDResultCallback) {
            this.f24071a = mDResultCallback;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            this.f24071a.onSuccess();
        }
    }

    class c implements m6<u0> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f24073a;

        c(MDResultCallback mDResultCallback) {
            this.f24073a = mDResultCallback;
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            p4.this.a(f4Var, this.f24073a);
            p4.this.clearAndDisconnect();
            p4.this.f24055f = false;
            p4.this.f24058i.a(p4.this.f24050a, p4.this.f24055f);
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(u0 u0Var) {
            if (u0Var == null || u0Var.a() == null) {
                p4.this.a(new MDExternalError(MDExternalError.ExternalError.UNSPECIFIED_CONFIGURATION_ERROR_16), this.f24073a);
                return;
            }
            ConfigurationContract a10 = u0Var.a();
            z3.e("SDK init finished successfully");
            p4.this.f24055f = false;
            p4.this.f24050a = true;
            p4.this.f24058i.a(p4.this.f24050a, p4.this.f24055f);
            if (p4.this.a(a10)) {
                q3.b().l();
                p4.this.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED), this.f24073a);
            } else {
                p4.this.c(this.f24073a);
                p4.this.a(u0Var);
            }
        }
    }

    class d implements MDResultCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ConfigurationContract f24075a;

        class a extends t4 {

            /* renamed from: com.medallia.digital.mobilesdk.p4$d$a$a, reason: collision with other inner class name */
            class C0171a extends t4 {
                C0171a() {
                }

                @Override // com.medallia.digital.mobilesdk.t4
                public void a() {
                    j7.b().b(d.this.f24075a);
                }
            }

            a() {
            }

            @Override // com.medallia.digital.mobilesdk.t4
            public void a() {
                v7.b().a().execute(new C0171a());
            }
        }

        d(ConfigurationContract configurationContract) {
            this.f24075a = configurationContract;
        }

        @Override // com.medallia.digital.mobilesdk.MDResultCallback, com.medallia.digital.mobilesdk.MDCallback
        public void onError(MDExternalError mDExternalError) {
        }

        @Override // com.medallia.digital.mobilesdk.MDResultCallback
        public void onSuccess() {
            new Handler(Looper.getMainLooper()).postDelayed(new a(), p4.f24048s);
        }
    }

    class e implements m6<com.medallia.digital.mobilesdk.m> {
        e() {
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(com.medallia.digital.mobilesdk.m mVar) {
            q8.g().a(true, Long.valueOf(mVar.d()), mVar.a());
            if (mVar.e()) {
                p4.this.f24064o = true;
                p4.this.g();
            }
        }
    }

    class f implements d2.b {
        f() {
        }

        @Override // com.medallia.digital.mobilesdk.d2.b
        public void a() {
        }

        @Override // com.medallia.digital.mobilesdk.d2.b
        public void onSuccess() {
            p4.this.f24065p = true;
            p4.this.g();
        }
    }

    class g implements p2.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ConfigurationContract f24081a;

        g(ConfigurationContract configurationContract) {
            this.f24081a = configurationContract;
        }

        @Override // com.medallia.digital.mobilesdk.p2.g
        public void a() {
            p4.this.f24058i.a(this.f24081a);
            p4.this.f24058i.a(p2.f().g());
        }
    }

    class i implements m6<u0> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f24086a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f24087b;

        i(long j10, long j11) {
            this.f24086a = j10;
            this.f24087b = j11;
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            z3.c("Refresh session failed " + f4Var.getMessage());
            p4.this.a(AnalyticsBridge.c.failure, this.f24086a, this.f24087b);
            p4.this.i();
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(u0 u0Var) {
            ConfigurationContract a10 = u0Var.a();
            z3.e("Refresh session success");
            if (!p4.this.a(a10)) {
                p4.this.a(u0Var, this.f24086a, this.f24087b);
                return;
            }
            CollectorsInfrastructure.getInstance().stopCollectors();
            j7.b().a(false, true);
            q3.b().l();
            z3.c("SDK functionality has been turned off");
        }
    }

    class j implements m6<com.medallia.digital.mobilesdk.m> {
        j() {
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(com.medallia.digital.mobilesdk.m mVar) {
            q8.g().b(true, Long.valueOf(mVar.d()), mVar.a());
            if (mVar.e()) {
                p4.this.f24064o = true;
                p4.this.g();
            }
        }
    }

    class k extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f24090a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24091b;

        k(MDResultCallback mDResultCallback, String str) {
            this.f24090a = mDResultCallback;
            this.f24091b = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x00ab  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00d9  */
        @Override // com.medallia.digital.mobilesdk.t4
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a() {
            com.medallia.digital.mobilesdk.n createApiToken;
            String str;
            p4.this.f24054e = System.currentTimeMillis();
            if (p4.this.f24055f) {
                p4.this.c(new MDExternalError(MDExternalError.ExternalError.SDK_INITIALIZATION_IN_PROGRESS), this.f24090a);
                return;
            }
            if (p4.this.f24062m.b() && !p4.this.f24062m.a()) {
                p4.this.b(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED), this.f24090a);
                q3.b().clearAndDisconnect();
                return;
            }
            p4.this.f24063n.updateFilePath(g4.c().a());
            p4.this.f24055f = true;
            p4.this.f24058i.a(p4.this.f24050a, p4.this.f24055f);
            if (!r6.b()) {
                str = r6.a() ? "OS Upgrade - delete UUID and local configuration storage" : "SDK Upgrade - delete UUID and local configuration storage";
                r6.c();
                p4.this.d(this.f24090a);
                createApiToken = ModelFactory.getInstance().createApiToken(this.f24091b);
                if (createApiToken != null) {
                    p4.this.f24055f = false;
                    p4.this.f24058i.a(p4.this.f24050a, p4.this.f24055f);
                    p4.this.a(new q1(f4.a.f23382d), this.f24090a);
                    p4.this.clearAndDisconnect();
                    return;
                }
                if (p4.this.f24050a && u2.c().b() != null && u2.c().b().a().equals(createApiToken.a())) {
                    p4.this.f24055f = false;
                    p4.this.f24058i.a(p4.this.f24050a, p4.this.f24055f);
                    p4.this.b(new MDExternalError(MDExternalError.ExternalError.SDK_IS_ALREADY_INITIALIZED), this.f24090a);
                    return;
                }
                u2.c().a(createApiToken);
                String a10 = u2.c().b().a();
                r4 f10 = r4.f();
                c7.a aVar = c7.a.API_TOKEN;
                if (!a10.equals(f10.a(aVar))) {
                    r4.f().a(aVar, u2.c().b().a());
                    r4.f().a(c7.a.ACCESS_TOKEN, null);
                }
                z3.e("SDK init started");
                AnalyticsBridge.getInstance().reportInitEvent();
                c7.b().e();
                d1.b().a();
                q4.h().a(60000, 3, 60000L, 0L, 512, 3);
                p4.this.b(this.f24090a);
                return;
            }
            z3.e(str);
            p4.this.b();
            r6.c();
            p4.this.d(this.f24090a);
            createApiToken = ModelFactory.getInstance().createApiToken(this.f24091b);
            if (createApiToken != null) {
            }
        }
    }

    class l implements d2.b {
        l() {
        }

        @Override // com.medallia.digital.mobilesdk.d2.b
        public void a() {
        }

        @Override // com.medallia.digital.mobilesdk.d2.b
        public void onSuccess() {
            p4.this.f24065p = true;
            p4.this.g();
        }
    }

    class m implements p2.g {
        m() {
        }

        @Override // com.medallia.digital.mobilesdk.p2.g
        public void a() {
            p4.this.f24058i.a(p2.f().g());
        }
    }

    class o implements m6<com.medallia.digital.mobilesdk.m> {
        o() {
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(com.medallia.digital.mobilesdk.m mVar) {
            q8.g().a(Long.valueOf(mVar.d()), mVar.a());
        }
    }

    class p extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24099a;

        p(String str) {
            this.f24099a = str;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            p8 b10 = p8.b();
            String str = this.f24099a;
            boolean z10 = true;
            b10.a(str, str == null || str.isEmpty(), p4.this.f24050a);
            AnalyticsBridge analyticsBridge = AnalyticsBridge.getInstance();
            String str2 = this.f24099a;
            if (str2 != null && !str2.isEmpty()) {
                z10 = false;
            }
            analyticsBridge.reportSetUserIdEvent(Boolean.valueOf(z10));
        }
    }

    class q extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24101a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f24102b;

        q(String str, Object obj) {
            this.f24101a = str;
            this.f24102b = obj;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            d1.b().a(this.f24101a, this.f24102b, p4.this.f24050a);
            AnalyticsBridge.getInstance().reportSetCustomParameterEvent(this.f24101a);
        }
    }

    class r extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f24104a;

        r(HashMap hashMap) {
            this.f24104a = hashMap;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            d1.b().a(this.f24104a, p4.this.f24050a);
            AnalyticsBridge.getInstance().reportSetCustomParametersEvent(this.f24104a);
        }
    }

    class s extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f24106a;

        class a implements m6<com.medallia.digital.mobilesdk.m> {
            a() {
            }

            @Override // com.medallia.digital.mobilesdk.m6
            public void a(f4 f4Var) {
                s sVar = s.this;
                p4.this.e(sVar.f24106a);
            }

            @Override // com.medallia.digital.mobilesdk.m6
            public void a(com.medallia.digital.mobilesdk.m mVar) {
                q8.g().a(Long.valueOf(mVar.d()), mVar.a());
                if (mVar.c() >= q4.h().k().b().a().intValue() || mVar.b() < q4.h().e()) {
                    s sVar = s.this;
                    p4.this.e(sVar.f24106a);
                }
            }
        }

        s(boolean z10) {
            this.f24106a = z10;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            if (c7.b().a(c7.a.SDK_STOPPED, false)) {
                z3.e("SDK is already stopped");
                return;
            }
            AnalyticsBridge.getInstance().reportStopSDKEventImmediated(this.f24106a);
            new com.medallia.digital.mobilesdk.l(p4.this.f24052c, System.currentTimeMillis(), new a()).c();
            q8.g().a(Lifetime.Session);
            if (q4.h().d() == null || !q4.h().d().e()) {
                p4.this.e(this.f24106a);
            }
        }
    }

    class t extends t4 {
        t() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            c7 b10 = c7.b();
            c7.a aVar = c7.a.SDK_STOPPED;
            if (!b10.a(aVar, false)) {
                z3.e("SDK is not stopped");
                return;
            }
            if (p4.this.f24063n != null) {
                p4.this.f24063n.register();
            }
            z3.e("SDK stop is reverting");
            c7.b().b(aVar, false);
            q8.g().d(false);
            j7.b().a(false);
            AnalyticsBridge.getInstance().reportRevertStopSdkEvent();
            c7.b().b(c7.a.MISSING_EVENTS, AnalyticsBridge.getInstance().exportPendingEventsToJson());
            c7.b().b(c7.a.MISSING_EVENTS_V2, AnalyticsBridge.getInstance().exportPendingV2EventsToJson());
        }
    }

    class u extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f24110a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ MDExternalError f24111b;

        u(MDResultCallback mDResultCallback, MDExternalError mDExternalError) {
            this.f24110a = mDResultCallback;
            this.f24111b = mDExternalError;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            this.f24110a.onError(this.f24111b);
        }
    }

    class v extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDCallback f24113a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ MDExternalError f24114b;

        v(MDCallback mDCallback, MDExternalError mDExternalError) {
            this.f24113a = mDCallback;
            this.f24114b = mDExternalError;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            this.f24113a.onError(this.f24114b);
        }
    }

    class w extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDFailureCallback f24116a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ MDExternalError f24117b;

        w(MDFailureCallback mDFailureCallback, MDExternalError mDExternalError) {
            this.f24116a = mDFailureCallback;
            this.f24117b = mDExternalError;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            this.f24116a.onError(this.f24117b);
        }
    }

    private enum x {
        V1,
        V2
    }

    protected p4() {
        g0 g0Var = new g0();
        this.f24058i = g0Var;
        this.f24059j = new h0(g0Var);
        MedalliaExceptionHandler medalliaExceptionHandler = new MedalliaExceptionHandler(g4.c().a());
        this.f24063n = medalliaExceptionHandler;
        a(medalliaExceptionHandler);
    }

    private void j() {
        long d10 = u2.c().a().d();
        CollectorsInfrastructure.getInstance().setPropertyId(Long.valueOf(d10));
        c7.b().b(c7.a.PROPERTY_ID, d10);
    }

    protected d2 c() {
        return this.f24061l;
    }

    @Override // com.medallia.digital.mobilesdk.l8
    public void clearAndDisconnect() {
        if (this.f24050a || this.f24056g) {
            z3.a("Medallia SDK");
            this.f24050a = false;
            this.f24060k = null;
            this.f24055f = false;
            this.f24058i.a(false, false);
            if (!this.f24056g) {
                q3.b().clearAndDisconnect();
            }
            CollectorsInfrastructure.getInstance().clearAndDisconnect();
            e2.a();
            p2.f().clearAndDisconnect();
            d1.b().clearAndDisconnect();
            q8.g().clearAndDisconnect();
            q4.h().clearAndDisconnect();
            e1.a().clearAndDisconnect();
            c7.b().clearAndDisconnect();
            r4.f().clearAndDisconnect();
            AnalyticsBridge.getInstance().clearAndDisconnect();
            u2.c().clearAndDisconnect();
            p8.b().clearAndDisconnect();
            z3.e("Disconnected from Medallia SDK");
            z3.a().clearAndDisconnect();
        }
    }

    protected void h() {
        v7.b().a().execute(new t());
    }

    class h implements p2.f<Void> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24083a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ConfigurationContract f24084b;

        h(String str, ConfigurationContract configurationContract) {
            this.f24083a = str;
            this.f24084b = configurationContract;
        }

        @Override // com.medallia.digital.mobilesdk.p2.f
        public void a() {
            p2.f().b(this.f24084b.getPropertyConfiguration());
        }

        @Override // com.medallia.digital.mobilesdk.p2.f
        public void a(Void r22) {
            p4.this.f24059j.a(this.f24083a);
        }
    }

    class n implements p2.f<Void> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24095a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ConfigurationContract f24096b;

        n(String str, ConfigurationContract configurationContract) {
            this.f24095a = str;
            this.f24096b = configurationContract;
        }

        @Override // com.medallia.digital.mobilesdk.p2.f
        public void a() {
            p2.f().b(this.f24096b.getPropertyConfiguration());
        }

        @Override // com.medallia.digital.mobilesdk.p2.f
        public void a(Void r22) {
            p4.this.f24059j.a(this.f24095a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        i8.a(i8.b.CONFIGURATION_UUID);
        List<Pair<String, Boolean>> a10 = v0.a();
        if (a10 != null) {
            for (Pair<String, Boolean> pair : a10) {
                if (pair != null) {
                    AnalyticsBridge.getInstance().reportDeleteStorageEvent((String) pair.first, ((Boolean) pair.second).booleanValue());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(MDResultCallback mDResultCallback) {
        if (mDResultCallback == null) {
            z3.f("Missing listener, however, method will run regardless");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(boolean z10) {
        c7.b().b(c7.a.SDK_STOPPED, true);
        z3.e("SDK is stopped");
        j7.b().a(true);
        MedalliaExceptionHandler medalliaExceptionHandler = this.f24063n;
        if (medalliaExceptionHandler != null) {
            medalliaExceptionHandler.unregister();
        }
        if (z10) {
            q8.g().d(true);
            q8.g().a(Lifetime.Forever);
            d1.b().a();
            e1.a().a(a0.a.Feedback, Long.valueOf(System.currentTimeMillis()));
            a(new File(e2.f(".crashes/crash.txt")));
        }
        a3.d().a(c3.b.stopApi);
        r7.e().h();
    }

    private void f(boolean z10) {
        this.f24060k.c();
        j();
        CollectorsInfrastructure.getInstance().setSDKAnalyticsVersion(p6.a.valueOf(z10 ? "V2" : "V1"));
        CollectorsInfrastructure.getInstance().setSDKFramework(this.f24053d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f24064o && this.f24065p) {
            this.f24065p = false;
            this.f24064o = false;
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.f24051b = true;
        CollectorsInfrastructure.getInstance().stopCollectors();
        p2.f().b();
    }

    @Override // com.medallia.digital.mobilesdk.r8
    public void a() {
        new com.medallia.digital.mobilesdk.l(this.f24052c, System.currentTimeMillis(), new o()).c();
        q8.g().a();
    }

    protected void c(long j10) {
        try {
            if (f()) {
                return;
            }
            if (this.f24060k.a(j10)) {
                b(j10);
            } else if (this.f24059j.a()) {
                this.f24059j.a(Locale.getDefault(), e());
            }
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    private void b(long j10) {
        z3.e("Refresh session started");
        a3.d().a(c3.b.refreshSession);
        r7.e().h();
        q4.h().a("2.0.0", new i(System.currentTimeMillis(), j10));
    }

    private void c(ConfigurationContract configurationContract) {
        CollectorsConfigurationContract collectorsConfigurationContract;
        boolean z10;
        t0.c().a(configurationContract);
        ArrayList<b1> arrayList = new ArrayList<>();
        boolean z11 = false;
        if (configurationContract == null || configurationContract.getSdkConfiguration() == null) {
            collectorsConfigurationContract = null;
        } else {
            collectorsConfigurationContract = configurationContract.getSdkConfiguration().getCollectorsConfigurations();
            if (configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() != null) {
                z11 = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().isSessionPercentageSupportDouble();
                z10 = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().isSkipSetUnattachedCustomParams();
                if (configurationContract != null && configurationContract.getPropertyConfiguration() != null && configurationContract.getPropertyConfiguration().getCustomParameters() != null) {
                    arrayList = configurationContract.getPropertyConfiguration().getCustomParameters();
                }
                d1.b().a(z10, arrayList);
                this.f24060k.a(configurationContract);
                q8.g().a(configurationContract);
                CollectorsInfrastructure.getInstance().updateConfiguration(collectorsConfigurationContract, z11);
                CollectorsInfrastructure.getInstance().pollAll();
                n5.a().b(new d(configurationContract));
            }
        }
        z10 = false;
        if (configurationContract != null) {
            arrayList = configurationContract.getPropertyConfiguration().getCustomParameters();
        }
        d1.b().a(z10, arrayList);
        this.f24060k.a(configurationContract);
        q8.g().a(configurationContract);
        CollectorsInfrastructure.getInstance().updateConfiguration(collectorsConfigurationContract, z11);
        CollectorsInfrastructure.getInstance().pollAll();
        n5.a().b(new d(configurationContract));
    }

    private boolean f() {
        return c7.b().a(c7.a.SDK_STOPPED, false);
    }

    @Override // com.medallia.digital.mobilesdk.q3.g
    public void a(long j10) {
        c(j10);
        j7.b().a(s1.b.backToForeground);
    }

    protected void d(boolean z10) {
        v7.b().a().execute(new s(z10));
    }

    protected boolean e() {
        return this.f24050a;
    }

    private void b(ConfigurationContract configurationContract) {
        if (configurationContract == null || configurationContract.getSdkConfiguration() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() == null) {
            return;
        }
        this.f24052c = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().getMaxUserJourneyEventsSize();
        c7.b().b(c7.a.IS_BLACKBOX_ENABLED, configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().isBlackBoxEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(MDExternalError mDExternalError, MDResultCallback mDResultCallback) {
        z3.e("Failure");
        z3.f("End - " + mDExternalError.getMessage());
        a(mDExternalError, mDResultCallback);
    }

    protected void a(Activity activity) {
        if (d() || activity == null) {
            return;
        }
        try {
        } catch (Exception unused) {
            g4.a(activity.getApplication());
            g4.c().a(activity);
            q3.b().a(activity);
            AnalyticsBridge.getInstance().reportSetActivityEvent(activity);
        }
    }

    protected boolean d() {
        return this.f24051b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AnalyticsBridge.c cVar, long j10, long j11) {
        try {
        } catch (Exception e10) {
            e = e10;
        }
        try {
            AnalyticsBridge.getInstance().reportRefreshSessionEvent(j10, System.currentTimeMillis(), j11, this.f24060k.a(), c7.b().a(c7.a.PREVIOUS_SESSION_ID, (String) null), cVar);
        } catch (Exception e11) {
            e = e11;
            z3.c(e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(MDExternalError mDExternalError, MDResultCallback mDResultCallback) {
        z3.e("Failure");
        z3.c("End - " + mDExternalError.getMessage());
        a(mDExternalError, mDResultCallback);
        AnalyticsBridge.getInstance().reportInitCallbackEvent(AnalyticsBridge.c.failure, Integer.valueOf(mDExternalError.getErrorCode()), mDExternalError.getMessage(), System.currentTimeMillis() - this.f24054e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(MDResultCallback mDResultCallback) {
        if (mDResultCallback == null) {
            return;
        }
        v7.b().c().execute(new b(mDResultCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(MDResultCallback mDResultCallback) {
        q4.h().a("2.0.0", new c(mDResultCallback));
    }

    protected void a(MDAppearanceMode mDAppearanceMode) {
        if (d()) {
            return;
        }
        if (e() && !u7.c().a(mDAppearanceMode)) {
            z3.e("updateCustomAppearance = " + mDAppearanceMode.toString() + ", isSuccess = true");
        }
        AnalyticsBridge.getInstance().reportSetCustomAppearanceEvent(mDAppearanceMode);
        u7.c().b(mDAppearanceMode);
    }

    private void a(MDCallback mDCallback, String str) {
        if (mDCallback == null) {
            return;
        }
        v7.b().c().execute(new a(mDCallback, str));
    }

    protected void a(MDCustomInterceptListener mDCustomInterceptListener) {
        try {
            if (d()) {
                return;
            }
            this.f24057h.a(j0.a.CustomIntercept, mDCustomInterceptListener);
            z3.e("CustomInterceptListener was successfully set");
            AnalyticsBridge.getInstance().reportSetCustomInterceptListenerEvent();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    private void a(MDExternalError mDExternalError, MDCallback mDCallback) {
        if (mDCallback == null) {
            return;
        }
        v7.b().c().execute(new v(mDCallback, mDExternalError));
    }

    protected void c(String str, MDResultCallback mDResultCallback) {
        if (d()) {
            a(new MDExternalError(MDExternalError.ExternalError.SDK_NOT_INITIALIZED), mDResultCallback);
        } else {
            this.f24058i.a(FormDisplayType.CODE, str, mDResultCallback);
        }
    }

    private void a(MDExternalError mDExternalError, MDFailureCallback mDFailureCallback) {
        if (mDFailureCallback == null) {
            return;
        }
        v7.b().c().execute(new w(mDFailureCallback, mDExternalError));
    }

    protected void b(String str, MDResultCallback mDResultCallback) {
        if (!com.medallia.digital.mobilesdk.c.a(str)) {
            v7.b().a().execute(new k(mDResultCallback, str));
        } else {
            this.f24056g = true;
            com.medallia.digital.mobilesdk.c.a(str, mDResultCallback);
        }
    }

    protected void c(boolean z10) {
        if (d()) {
            return;
        }
        if (!e()) {
            this.f24066q = Boolean.valueOf(z10);
            return;
        }
        this.f24067r = true;
        c7 b10 = c7.b();
        c7.a aVar = c7.a.IS_DEBUG_FORM;
        if (b10.a(aVar, false) == z10) {
            return;
        }
        c7.b().b(aVar, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MDExternalError mDExternalError, MDResultCallback mDResultCallback) {
        if (mDResultCallback == null) {
            return;
        }
        v7.b().c().execute(new u(mDResultCallback, mDExternalError));
    }

    private void b(boolean z10) {
        try {
            File file = new File(e2.f(".crashes/crash.txt"));
            String e10 = e2.e(file);
            if (e10 != null) {
                if (e10.indexOf(BuildConfig.LIBRARY_PACKAGE_NAME) != -1) {
                    JSONObject jSONObject = new JSONObject(e10);
                    long j10 = jSONObject.getLong("timestamp");
                    String string = jSONObject.getString("stacktrace");
                    Long valueOf = Long.valueOf(c7.b().a(c7.a.PROPERTY_ID, -1L));
                    c7 b10 = c7.b();
                    c7.a aVar = c7.a.SESSION_ID;
                    String a10 = b10.a(aVar, (String) null);
                    boolean reportMedalliaCrashEventImmediate = AnalyticsBridge.getInstance().reportMedalliaCrashEventImmediate(string, j10, c7.b().a(aVar, UUID.randomUUID().toString()), valueOf);
                    if ((!z10 && (!u8.b() || a10 == null)) || !reportMedalliaCrashEventImmediate) {
                        return;
                    }
                }
                a(file);
            }
        } catch (Exception e11) {
            z3.c(e11.getMessage());
        }
    }

    protected void a(MDFeedbackListener mDFeedbackListener) {
        try {
            if (d()) {
                return;
            }
            this.f24057h.a(j0.a.Feedback, mDFeedbackListener);
            z3.e("FeedbackListener was successfully set");
            AnalyticsBridge.getInstance().reportSetFeedbackListenerEvent();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void a(MDFormListener mDFormListener) {
        try {
            if (d()) {
                return;
            }
            this.f24057h.a(j0.a.Form, mDFormListener);
            z3.e("FormListener was set successfully");
            AnalyticsBridge.getInstance().reportSetFormListenerEvent();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void a(MDInterceptListener mDInterceptListener) {
        try {
            if (d()) {
                return;
            }
            this.f24057h.a(j0.a.Intercept, mDInterceptListener);
            z3.e("InterceptListener was successfully set");
            AnalyticsBridge.getInstance().reportSetInterceptListenerEvent();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void a(MDLogLevel mDLogLevel) {
        try {
            if (d()) {
                return;
            }
            if (mDLogLevel != null) {
                if (!mDLogLevel.equals(MDLogLevel.OFF)) {
                    Log.w("com.medallia.digital", "setLogLevel method is to be used in integration stages only. Remove in app production rollout!");
                }
                z3.a().a(mDLogLevel);
                z3.e("Log level was set to " + mDLogLevel);
            }
            AnalyticsBridge.getInstance().reportLoggerEvent(mDLogLevel);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void a(MDResultCallback mDResultCallback) {
        if (this.f24055f) {
            mDResultCallback.onError(new MDExternalError(MDExternalError.ExternalError.SDK_INITIALIZATION_IN_PROGRESS));
            return;
        }
        if (q3.b().f()) {
            mDResultCallback.onError(new MDExternalError(MDExternalError.ExternalError.APP_IS_IN_BG));
            return;
        }
        if (a3.d().c()) {
            mDResultCallback.onSuccess();
            z3.e("Close Engagement Api completed");
        } else {
            if (p2.f().c()) {
                mDResultCallback.onSuccess();
                z3.e("Close Engagement Api completed");
                return;
            }
            boolean d10 = r7.e().d();
            mDResultCallback.onSuccess();
            if (d10) {
                z3.e("Close Engagement Api completed");
            } else {
                z3.e("Close Engagement Api completed - no engagement was open");
            }
        }
    }

    protected void a(MDSdkFrameworkType mDSdkFrameworkType) {
        if (d() || this.f24053d == null) {
            return;
        }
        this.f24053d = mDSdkFrameworkType;
        z3.e("SDK Framework was successfully set to " + this.f24053d.toString());
    }

    private void a(MedalliaExceptionHandler medalliaExceptionHandler) {
        if (c7.b().a(c7.a.IS_BLACKBOX_ENABLED, false) && medalliaExceptionHandler != null) {
            medalliaExceptionHandler.register();
            z3.e("Register to Blackbox");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x01a7, code lost:
    
        r7 = com.medallia.digital.mobilesdk.w3.d().f();
        com.medallia.digital.mobilesdk.w3.d().d(r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void a(u0 u0Var) {
        boolean z10;
        p2 f10;
        try {
            ConfigurationContract a10 = u0Var.a();
            b(a10);
            if (!this.f24063n.isRegistered()) {
                a(this.f24063n);
            }
            SharedPreferences c10 = c7.b().c();
            c7.a aVar = c7.a.PREVIOUS_ANALYTICS_V2;
            Boolean valueOf = c10.contains(aVar.toString()) ? Boolean.valueOf(c7.b().a(aVar, false)) : null;
            SharedPreferences c11 = c7.b().c();
            c7.a aVar2 = c7.a.PREVIOUS_SEND_USER_JOURNEY;
            Boolean valueOf2 = c11.contains(aVar2.toString()) ? Boolean.valueOf(c7.b().a(aVar2, false)) : null;
            q4.h().a(a10);
            AnalyticsBridge.getInstance().reportInitCallbackEvent(AnalyticsBridge.c.success, null, null, System.currentTimeMillis() - this.f24054e);
            boolean booleanValue = a10.getSdkConfiguration().getMedalliaDigitalClientConfig().isAnalyticsEnabled().booleanValue();
            if (a10.getSdkConfiguration() == null || a10.getSdkConfiguration().getMedalliaDigitalClientConfig() == null) {
                z10 = false;
            } else {
                z10 = a10.getSdkConfiguration().getMedalliaDigitalClientConfig().getAnalyticsV2ConfigurationContract() != null ? a10.getSdkConfiguration().getMedalliaDigitalClientConfig().getAnalyticsV2ConfigurationContract().e() : false;
                AnalyticsBridge.getInstance().initAnalytics(booleanValue, a10.getSdkConfiguration().getMedalliaDigitalClientConfig().getAnalyticsV2ConfigurationContract(), a10.getSdkConfiguration().getEventsConfigurations(), q8.g().d());
            }
            b(z10);
            long currentTimeMillis = System.currentTimeMillis();
            new com.medallia.digital.mobilesdk.l(this.f24052c, valueOf, valueOf2, currentTimeMillis, new e()).c();
            c7.b().b(c7.a.MISSING_EVENTS, (String) null);
            c7.b().b(c7.a.MISSING_EVENTS_V2, (String) null);
            this.f24060k.b();
            this.f24061l.a(new f());
            this.f24061l.a();
            Boolean bool = this.f24066q;
            if (bool != null) {
                c(bool.booleanValue());
            } else if (!this.f24067r && c7.b().a(c7.a.IS_DEBUG_FORM, false)) {
                c(false);
            }
            p2.f().a(a10, u0Var.b(), c7.b().a(c7.a.IS_DEBUG_FORM, false), new g(a10));
            boolean i10 = w3.d().i();
            boolean a11 = this.f24059j.a();
            if (!u0Var.b() || (!i10 && !a11)) {
                if (!i10 && !a11) {
                    f10 = p2.f();
                }
                String str = null;
                if (a11) {
                    if (!i10) {
                        str = Locale.getDefault().toString();
                    }
                    w3.d().a(Locale.getDefault());
                }
                p2.f().a(new h(str, a10));
                AnalyticsBridge.getInstance().reportPreInitEvents();
                CollectorsInfrastructure.getInstance().setInitialized(true);
                u3.f().h();
                j7.b().a(a10);
                w3.d().a(true);
                q8.g().a(false, (Long) null, currentTimeMillis);
                p8.b().a(this.f24050a, true);
                q3.b().a(this);
                c(a10);
                d1.b().a(this.f24050a);
                f(z10);
                AnalyticsBridge.getInstance().regeneratePreInitV2Events();
                this.f24057h.a(j0.a.UserJourneyAction, this);
                this.f24057h.a();
                u6.a(a10.getSdkConfiguration().getSdkVersionsContract());
            }
            if (i10) {
                w3.d().d(w3.d().f());
            }
            if (a11) {
                w3.d().a(Locale.getDefault());
            }
            f10 = p2.f();
            f10.b(a10.getPropertyConfiguration());
            AnalyticsBridge.getInstance().reportPreInitEvents();
            CollectorsInfrastructure.getInstance().setInitialized(true);
            u3.f().h();
            j7.b().a(a10);
            w3.d().a(true);
            q8.g().a(false, (Long) null, currentTimeMillis);
            p8.b().a(this.f24050a, true);
            q3.b().a(this);
            c(a10);
            d1.b().a(this.f24050a);
            f(z10);
            AnalyticsBridge.getInstance().regeneratePreInitV2Events();
            this.f24057h.a(j0.a.UserJourneyAction, this);
            this.f24057h.a();
            u6.a(a10.getSdkConfiguration().getSdkVersionsContract());
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(u0 u0Var, long j10, long j11) {
        p2 f10;
        try {
            ConfigurationContract a10 = u0Var.a();
            b(a10);
            SharedPreferences c10 = c7.b().c();
            c7.a aVar = c7.a.PREVIOUS_ANALYTICS_V2;
            Boolean valueOf = c10.contains(aVar.toString()) ? Boolean.valueOf(c7.b().a(aVar, false)) : null;
            SharedPreferences c11 = c7.b().c();
            c7.a aVar2 = c7.a.PREVIOUS_SEND_USER_JOURNEY;
            Boolean valueOf2 = c11.contains(aVar2.toString()) ? Boolean.valueOf(c7.b().a(aVar2, false)) : null;
            long currentTimeMillis = System.currentTimeMillis();
            new com.medallia.digital.mobilesdk.l(this.f24052c, valueOf, valueOf2, currentTimeMillis, new j()).c();
            q4.h().a(a10);
            if (a10.getSdkConfiguration() != null && a10.getSdkConfiguration().getMedalliaDigitalClientConfig() != null) {
                AnalyticsBridge.getInstance().initAnalytics(a10.getSdkConfiguration().getMedalliaDigitalClientConfig().isAnalyticsEnabled().booleanValue(), a10.getSdkConfiguration().getMedalliaDigitalClientConfig().getAnalyticsV2ConfigurationContract(), a10.getSdkConfiguration().getEventsConfigurations(), q8.g().d());
            }
            c7.b().b(c7.a.MISSING_EVENTS, (String) null);
            c7.b().b(c7.a.MISSING_EVENTS_V2, (String) null);
            this.f24060k.b();
            this.f24061l.a(new l());
            this.f24061l.a();
            p2.f().a(a10, u0Var.b(), c7.b().a(c7.a.IS_DEBUG_FORM, false), new m());
            boolean a11 = this.f24059j.a();
            if (u0Var.b() && a11) {
                w3.d().a(Locale.getDefault());
                f10 = p2.f();
            } else {
                if (a11) {
                    String locale = Locale.getDefault().toString();
                    w3.d().a(Locale.getDefault());
                    p2.f().a(new n(locale, a10));
                    q8.g().b(false, null, currentTimeMillis);
                    c(a10);
                    this.f24060k.c();
                    a(AnalyticsBridge.c.success, j10, j11);
                    z3.e("SDK refresh session finished successfully");
                }
                f10 = p2.f();
            }
            f10.b(a10.getPropertyConfiguration());
            q8.g().b(false, null, currentTimeMillis);
            c(a10);
            this.f24060k.c();
            a(AnalyticsBridge.c.success, j10, j11);
            z3.e("SDK refresh session finished successfully");
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(y2 y2Var, MDResultCallback mDResultCallback) {
        MDExternalError a10 = y2Var.a();
        z3.e("Failure");
        if (a10 == null || mDResultCallback == null) {
            return;
        }
        q3.b().l();
        z3.c(a10.getMessage());
        a(a10, mDResultCallback);
        AnalyticsBridge.getInstance().reportInitCallbackEvent(AnalyticsBridge.c.failure, Integer.valueOf(a10.getErrorCode()), a10.getMessage(), System.currentTimeMillis() - this.f24054e);
    }

    private void a(File file) {
        Boolean a10 = e2.a(file);
        if (a10 != null) {
            AnalyticsBridge.getInstance().reportDeleteStorageEvent(e2.f(".crashes/crash.txt"), a10.booleanValue());
        }
    }

    protected void a(String str) {
        if (d()) {
            return;
        }
        v7.b().a().execute(new p(str));
    }

    protected void a(String str, MDCallback mDCallback) {
        if (d()) {
            return;
        }
        if (e() && !w3.d().a(str)) {
            AnalyticsBridge.getInstance().updateCustomLocaleEvent(str, true);
            z3.e("updateCustomLocale = " + str + ", isSuccess = true");
            a(mDCallback, (String) null);
            return;
        }
        this.f24057h.a(j0.a.Localization, mDCallback);
        MDExternalError d10 = w3.d().d(str);
        if (d10 == null) {
            if (e()) {
                this.f24059j.a(str);
            }
            AnalyticsBridge.getInstance().updateCustomLocaleEvent(str, true);
            return;
        }
        AnalyticsBridge.getInstance().updateCustomLocaleEvent(str, false);
        z3.e("updateCustomLocale = " + str + ", isSuccess = false");
        a(d10, mDCallback);
    }

    protected void a(String str, MDInterceptActionType mDInterceptActionType, MDFailureCallback mDFailureCallback) {
        if (d()) {
            a(new MDExternalError(MDExternalError.ExternalError.SDK_NOT_INITIALIZED), mDFailureCallback);
        } else {
            a3.d().a(str, mDInterceptActionType, mDFailureCallback);
        }
    }

    protected void a(String str, MDResultCallback mDResultCallback) {
        if (d()) {
            a(new MDExternalError(MDExternalError.ExternalError.SDK_NOT_INITIALIZED), mDResultCallback);
        } else {
            this.f24058i.a(FormDisplayType.NOTIFICATION, str, mDResultCallback);
        }
    }

    protected void a(String str, Object obj) {
        if (d()) {
            return;
        }
        v7.b().a().execute(new q(str, obj));
    }

    protected void a(HashMap<String, Object> hashMap) {
        if (d()) {
            return;
        }
        v7.b().a().execute(new r(hashMap));
    }

    protected void a(boolean z10) {
        try {
            if (d()) {
                return;
            }
            j7.b().a(z10, this.f24050a);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected boolean a(ConfigurationContract configurationContract) {
        if (configurationContract != null && configurationContract.getKillStatus() != null) {
            if (this.f24062m.a(configurationContract.getKillStatus())) {
                this.f24062m.b(configurationContract.getKillStatus());
                List<Pair<String, Boolean>> a10 = v0.a();
                if (a10 == null) {
                    return true;
                }
                for (Pair<String, Boolean> pair : a10) {
                    if (pair != null) {
                        AnalyticsBridge.getInstance().reportDeleteStorageEvent((String) pair.first, ((Boolean) pair.second).booleanValue());
                    }
                }
                return true;
            }
            if (this.f24062m.c(configurationContract.getKillStatus())) {
                AnalyticsBridge.getInstance().reportRestoreFromKillSDKEvent(System.currentTimeMillis());
            }
        }
        this.f24062m.clear();
        return false;
    }
}
