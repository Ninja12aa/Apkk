package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.medallia.digital.mobilesdk.c7;
import com.medallia.digital.mobilesdk.q3;
import com.medallia.digital.mobilesdk.s1;
import com.medallia.digital.mobilesdk.w7;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes3.dex */
class l7 implements q3.h, l8, w7.b<s1.b>, i7 {

    /* renamed from: q, reason: collision with root package name */
    protected static final String f23840q = "2.0.0";

    /* renamed from: r, reason: collision with root package name */
    private static final String f23841r = "targetRuleEngine/tre-%s.js";

    /* renamed from: s, reason: collision with root package name */
    private static final String f23842s = "targetRuleEngine/index.html";

    /* renamed from: t, reason: collision with root package name */
    private static final String f23843t = "targetRuleEngine";

    /* renamed from: u, reason: collision with root package name */
    private static final String f23844u = "getFormToTrigger";

    /* renamed from: v, reason: collision with root package name */
    private static final String f23845v = "getFormToTriggerWithPath";

    /* renamed from: w, reason: collision with root package name */
    private static final String f23846w = "<html lang=\"en\"><body><script src=\"TRE_NAME_TEMP\"></script></body></html>";

    /* renamed from: x, reason: collision with root package name */
    private static final String f23847x = "TRE_NAME_TEMP";

    /* renamed from: y, reason: collision with root package name */
    private static final int f23848y = 2;

    /* renamed from: a, reason: collision with root package name */
    private long f23849a;

    /* renamed from: d, reason: collision with root package name */
    private String f23852d;

    /* renamed from: e, reason: collision with root package name */
    private Long f23853e;

    /* renamed from: f, reason: collision with root package name */
    protected String f23854f;

    /* renamed from: g, reason: collision with root package name */
    protected File f23855g;

    /* renamed from: j, reason: collision with root package name */
    private s1.b f23858j;

    /* renamed from: k, reason: collision with root package name */
    private WebView f23859k;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f23861m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f23862n;

    /* renamed from: b, reason: collision with root package name */
    protected w7 f23850b = new w7(500, this);

    /* renamed from: c, reason: collision with root package name */
    protected boolean f23851c = false;

    /* renamed from: h, reason: collision with root package name */
    private final ArrayList<r1> f23856h = new ArrayList<>();

    /* renamed from: i, reason: collision with root package name */
    protected boolean f23857i = true;

    /* renamed from: o, reason: collision with root package name */
    private final Handler f23863o = new Handler(Looper.getMainLooper());

    /* renamed from: p, reason: collision with root package name */
    private final t4 f23864p = new a();

    /* renamed from: l, reason: collision with root package name */
    protected boolean f23860l = c7.b().a(c7.a.SDK_STOPPED, false);

    class a extends t4 {

        /* renamed from: com.medallia.digital.mobilesdk.l7$a$a, reason: collision with other inner class name */
        class C0167a extends t4 {
            C0167a() {
            }

            @Override // com.medallia.digital.mobilesdk.t4
            public void a() {
                l7.this.a(s1.b.evaluationTimerFG);
            }
        }

        a() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            v7.b().a().execute(new C0167a());
        }
    }

    class b extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f23867a;

        class a extends WebViewClient {

            /* renamed from: com.medallia.digital.mobilesdk.l7$b$a$a, reason: collision with other inner class name */
            class C0168a implements ValueCallback<String> {

                /* renamed from: com.medallia.digital.mobilesdk.l7$b$a$a$a, reason: collision with other inner class name */
                class C0169a extends t4 {

                    /* renamed from: a, reason: collision with root package name */
                    final /* synthetic */ String f23871a;

                    C0169a(String str) {
                        this.f23871a = str;
                    }

                    @Override // com.medallia.digital.mobilesdk.t4
                    public void a() {
                        l7.this.a(this.f23871a);
                    }
                }

                C0168a() {
                }

                @Override // android.webkit.ValueCallback
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onReceiveValue(String str) {
                    v7.b().a().execute(new C0169a(str));
                }
            }

            a() {
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (l7.this.f23859k == null && webView != null) {
                    l7.this.f23859k = webView;
                }
                if (l7.this.f23859k == null) {
                    z3.c("targetEngineWebView is null");
                } else {
                    l7.this.f23859k.evaluateJavascript(l7.this.f23852d, new C0168a());
                    l7.this.f23852d = null;
                }
            }
        }

        b(File file) {
            this.f23867a = file;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            l7 l7Var = l7.this;
            l7Var.f23859k = l7Var.f();
            if (this.f23867a != null) {
                l7.this.f23859k.loadUrl(String.format("file://%s", this.f23867a.getPath()));
                l7.this.f23859k.setWebViewClient(new a());
            }
        }
    }

    class c extends t4 {
        c() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            if (l7.this.f23859k != null) {
                l7.this.f23859k.setWebChromeClient(null);
                l7.this.f23859k.setWebViewClient(null);
                l7.this.f23859k.stopLoading();
                l7.this.f23859k.clearHistory();
                l7.this.f23859k.removeAllViews();
                l7.this.f23859k.destroyDrawingCache();
                l7.this.f23859k.destroy();
                l7.this.f23859k = null;
            }
        }
    }

    class d implements m6<File> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ TargetRuleEngineContract f23874a;

        d(TargetRuleEngineContract targetRuleEngineContract) {
            this.f23874a = targetRuleEngineContract;
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            z3.c("Failed to download and store target engine " + f4Var.getMessage());
            if (e2.d(l7.this.f23855g)) {
                z3.f("Using previous TRE " + l7.this.f23855g.getName());
                l7.this.a(s1.b.sdkInit);
            }
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(File file) {
            z3.b("TRE download completed successfully");
            l7.this.a(file);
            l7 l7Var = l7.this;
            l7Var.f23855g = file;
            l7Var.a(s1.b.sdkInit);
            l7 l7Var2 = l7.this;
            l7Var2.a(l7Var2.f23855g, this.f23874a);
            l7.this.e();
        }
    }

    private void d() {
        try {
            ((Activity) g4.c().d().getBaseContext()).runOnUiThread(new c());
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        AnalyticsBridge.getInstance().setTreResourceReady(true);
        AnalyticsBridge.getInstance().reportResourcesSizeEvent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WebView f() {
        WebView webView = new WebView(g4.c().a().getApplicationContext());
        webView.setWillNotDraw(true);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setBlockNetworkLoads(true);
        webView.getSettings().setAllowFileAccess(true);
        webView.getSettings().setCacheMode(2);
        return webView;
    }

    private TargetRuleEngineContract h() {
        String a10 = c7.b().a(c7.a.TARGET_ENGINE, (String) null);
        if (a10 == null) {
            return null;
        }
        return ModelFactory.getInstance().createTargetRuleEngine(a10);
    }

    private void j() {
        l();
        k();
    }

    private void k() {
        Long l10 = this.f23853e;
        if (l10 != null) {
            this.f23863o.postDelayed(this.f23864p, l10.longValue());
        }
    }

    private void l() {
        z3.b("Evaluation timer stopped");
        this.f23863o.removeCallbacks(this.f23864p);
    }

    @Override // com.medallia.digital.mobilesdk.l8
    public void clearAndDisconnect() {
        z3.a("TargetEvaluator");
        l();
    }

    protected void g() {
        q3.b().a(this);
    }

    File i() {
        TargetRuleEngineContract h10 = h();
        if (h10 != null) {
            return e2.d(b(h10));
        }
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.q3.h
    public void onBackground() {
        l();
    }

    @Override // com.medallia.digital.mobilesdk.q3.h
    public void onForeground() {
        if (this.f23853e != null) {
            this.f23853e = Long.valueOf((CollectorsInfrastructure.getInstance() == null || CollectorsInfrastructure.getInstance().getTimeInBackground() == null || this.f23853e.longValue() <= CollectorsInfrastructure.getInstance().getTimeInBackground().longValue()) ? 1000L : this.f23853e.longValue() - CollectorsInfrastructure.getInstance().getTimeInBackground().longValue());
        }
        j();
    }

    String b(TargetRuleEngineContract targetRuleEngineContract) {
        return String.format(f23841r, targetRuleEngineContract.getVersion());
    }

    @Override // com.medallia.digital.mobilesdk.i7
    public boolean c() {
        return this.f23857i;
    }

    @Override // com.medallia.digital.mobilesdk.i7
    public h7 a() {
        return h7.V1;
    }

    @Override // com.medallia.digital.mobilesdk.i7
    public ArrayList<r1> b() {
        return this.f23856h;
    }

    boolean c(TargetRuleEngineContract targetRuleEngineContract) {
        TargetRuleEngineContract h10;
        if (!e2.d(this.f23855g) || (h10 = h()) == null || h10.getVersion() == null) {
            return false;
        }
        return h10.getVersion().equals(targetRuleEngineContract.getVersion());
    }

    private String a(String str, String str2) {
        return String.format("%s.%s(%s,%s,%s)", f23843t, str, q8.g().b(), str2, Long.valueOf(System.currentTimeMillis()));
    }

    @Override // com.medallia.digital.mobilesdk.w7.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(s1.b bVar) {
        String str;
        String str2;
        if (this.f23860l) {
            z3.e("Evaluate can’t be trigger because of stop sdk");
            return;
        }
        if (this.f23857i) {
            this.f23858j = bVar;
            q8.g().a(CollectorsInfrastructure.getInstance().timeInForegroundCollector.o());
            this.f23849a = System.currentTimeMillis();
            z3.e("Evaluate with TRE " + this.f23855g.getName());
            File a10 = e2.a(f23842s, f23846w.replace(f23847x, this.f23855g.getName()));
            this.f23852d = "";
            if (this.f23862n) {
                File c10 = v0.c();
                if (c10 == null) {
                    z3.c("Can't evaluate with TE configuration file is null");
                    return;
                } else {
                    str = j3.c(c10.getPath());
                    str2 = f23845v;
                }
            } else {
                str = this.f23854f;
                str2 = f23844u;
            }
            this.f23852d = a(str2, str);
            try {
                ((Activity) g4.c().d().getBaseContext()).runOnUiThread(new b(a10));
            } catch (Exception e10) {
                z3.c(e10.getMessage());
            }
        }
    }

    @Override // com.medallia.digital.mobilesdk.i7
    public void a(ConfigurationContract configurationContract) {
        if (configurationContract == null || configurationContract.getTargetRuleEngine() == null) {
            return;
        }
        if (configurationContract.getTargetRuleEngine().getUrl() == null && configurationContract.getTargetRuleEngine().getVersion() == null) {
            return;
        }
        this.f23851c = false;
        if (configurationContract.getSdkConfiguration() != null && configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() != null) {
            this.f23861m = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().isCanBlockAfterOneSuccess();
            this.f23862n = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().isEvaluateWithConfigurationFile();
        }
        if (!this.f23862n) {
            this.f23854f = configurationContract.toJsonString();
        }
        if (c(configurationContract.getTargetRuleEngine())) {
            a(s1.b.updateConfiguration);
            e();
            return;
        }
        this.f23855g = i();
        if (!c(configurationContract.getTargetRuleEngine())) {
            a(configurationContract.getTargetRuleEngine());
        } else {
            e();
            a(s1.b.updateConfiguration);
        }
    }

    @Override // com.medallia.digital.mobilesdk.i7
    public void b(boolean z10) {
        b(z10, true);
    }

    void a(TargetRuleEngineContract targetRuleEngineContract) {
        if (targetRuleEngineContract == null) {
            return;
        }
        q4.h().a(true, targetRuleEngineContract.getUrl(), b(targetRuleEngineContract), (m6<File>) new d(targetRuleEngineContract));
    }

    protected void b(boolean z10, boolean z11) {
        boolean z12 = this.f23857i;
        if (z12 == z10) {
            z3.e("Intercept already " + (z12 ? "enabled" : "disabled"));
            return;
        }
        this.f23857i = z10;
        if (z10) {
            z3.e("Intercept enabled");
            CollectorsInfrastructure.getInstance().interceptEnabledCollector.a(Boolean.TRUE);
            AnalyticsBridge.getInstance().reportEnableInterceptEvent();
        } else {
            z3.e("Intercept disabled");
            CollectorsInfrastructure.getInstance().interceptDisabledCollector.a(Boolean.TRUE);
            AnalyticsBridge.getInstance().reportDisableInterceptEvent();
        }
        if (z11) {
            if (!z12 || this.f23857i) {
                a(s1.b.enableIntercept);
            } else {
                l();
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.medallia.digital.mobilesdk.i7
    public synchronized void a(s1.b bVar) {
        if (s1.a(bVar).contains(s1.d.FOREGROUND)) {
            if (!this.f23857i) {
                z3.b("Intercept is not enabled, evaluate won't run");
                return;
            }
            if (this.f23861m && this.f23851c) {
                z3.b("Skip evaluation intercept was already shown in session");
                return;
            }
            if (!e2.d(this.f23855g)) {
                z3.c("Target engine is missing");
                return;
            }
            w7 w7Var = this.f23850b;
            if (w7Var == null) {
                z3.c("Throttle is null");
                return;
            }
            w7Var.a((w7) bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        ArrayList<Pair<String, Boolean>> a10 = e2.a(f23843t, file);
        if (a10 != null) {
            Iterator<Pair<String, Boolean>> it = a10.iterator();
            while (it.hasNext()) {
                Pair<String, Boolean> next = it.next();
                if (next != null) {
                    AnalyticsBridge.getInstance().reportDeleteStorageEvent((String) next.first, ((Boolean) next.second).booleanValue());
                }
            }
        }
        c7.b().b(c7.a.TARGET_ENGINE, (String) null);
    }

    void a(File file, TargetRuleEngineContract targetRuleEngineContract) {
        if (targetRuleEngineContract == null || !e2.d(file)) {
            return;
        }
        c7.b().b(c7.a.TARGET_ENGINE, targetRuleEngineContract.toJsonString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        EvaluationResult createEvaluationResult;
        z3.b(str);
        r1 r1Var = new r1(Long.valueOf(System.currentTimeMillis()), new Throwable().getStackTrace()[2].getMethodName());
        try {
            try {
                createEvaluationResult = ModelFactory.getInstance().createEvaluationResult(str);
            } catch (Exception e10) {
                r1Var.f24242b = System.currentTimeMillis();
                r1Var.f24244d = e10.getMessage();
                z3.c(String.format(Locale.US, "[%d] - [%d] failure: Evaluate crashed with exception. Message : %s", Long.valueOf(r1Var.f24241a), Long.valueOf(r1Var.f24242b), r1Var.f24244d));
            }
            if (createEvaluationResult == null) {
                throw new Exception("Parsing result failed");
            }
            r1Var.f24242b = System.currentTimeMillis();
            r1Var.f24244d = str;
            this.f23853e = createEvaluationResult.getNextEvaluationTime();
            if (createEvaluationResult.getEngagementId() != null) {
                z3.b(String.format(Locale.US, "[%d] - [%d] success: Calling InterceptProducer - with engagement id: %s", Long.valueOf(r1Var.f24241a), Long.valueOf(r1Var.f24242b), createEvaluationResult.getEngagementId()));
                this.f23851c = true;
                a3.d().b(createEvaluationResult.getEngagementId(), createEvaluationResult.getEngagementType(), System.currentTimeMillis());
            } else if (this.f23853e != null) {
                z3.b(String.format(Locale.US, "[%d] - [%d] success: Calling evaluate with timestamp %d", Long.valueOf(r1Var.f24241a), Long.valueOf(r1Var.f24242b), this.f23853e));
                j();
            }
            a(createEvaluationResult.getEngagementId(), str, this.f23858j);
            this.f23856h.add(r1Var);
            d();
        } catch (Throwable th) {
            this.f23856h.add(r1Var);
            d();
            throw th;
        }
    }

    private void a(String str, String str2, s1.b bVar) {
        h2 c10 = p2.f().c(str);
        AnalyticsBridge analyticsBridge = AnalyticsBridge.getInstance();
        long j10 = this.f23849a;
        long currentTimeMillis = System.currentTimeMillis();
        if (c10 == null) {
            str = null;
        }
        analyticsBridge.reportTargetEvaluatorEvent(j10, currentTimeMillis, str, c10 != null ? c10.c() : null, str2, bVar.name());
    }

    @Override // com.medallia.digital.mobilesdk.i7
    public void a(boolean z10) {
        this.f23860l = z10;
    }

    @Override // com.medallia.digital.mobilesdk.i7
    public void a(boolean z10, boolean z11) {
        this.f23857i = z10;
        this.f23860l = z11;
    }
}
