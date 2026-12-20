package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
final class X0 implements InterfaceC2533g4 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static X0 f24431y;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f24433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f24434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f24435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f24436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f24437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Long f24438g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f24439h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private H1 f24443l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f24444m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f24445n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f24446o;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private g f24452u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f24454w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f24455x;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f24440i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f24441j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f24442k = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected LinkedHashMap<String, O0> f24447p = new LinkedHashMap<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected List<ResourceContract> f24448q = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected List<ResourceContract> f24449r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private HashMap<String, Boolean> f24450s = new HashMap<>();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private HashMap<String, M0> f24451t = new HashMap<>();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected LinkedHashMap<String, C2588q> f24453v = new LinkedHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Y0 f24432a = new Y0();

    public class a implements C2526f3.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f24456a;

        public a(f fVar) {
            this.f24456a = fVar;
        }

        @Override // com.medallia.digital.mobilesdk.C2526f3.b
        public void a(ResourceContract resourceContract) {
            f fVar;
            X0.this.f24449r.remove(resourceContract);
            if (X0.this.f24449r.isEmpty() && (fVar = this.f24456a) != null) {
                fVar.onSuccess(null);
            }
            J1.b("finished downloading localization resource");
        }

        @Override // com.medallia.digital.mobilesdk.C2526f3.b
        public void b(ResourceContract resourceContract) {
            f fVar;
            X0.this.f24449r.remove(resourceContract);
            if (!X0.this.f24449r.isEmpty() || (fVar = this.f24456a) == null) {
                return;
            }
            fVar.onSuccess(null);
        }
    }

    public class b extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f24458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24459b;

        public b(f fVar, String str) {
            this.f24458a = fVar;
            this.f24459b = str;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            boolean z10;
            L0.h(X0.this.f24444m);
            if (X0.this.f24443l == null) {
                f fVar = this.f24458a;
                if (fVar != null) {
                    fVar.a();
                }
                J1.e("UpdateCustomLocale = Missing localizationContract, isSuccess = false");
                return;
            }
            String strA = G1.e().a(this.f24459b, X0.this.f24443l.a());
            if (strA == null) {
                strA = X0.this.f24443l.b();
                z10 = false;
            } else {
                z10 = true;
            }
            X0 x10 = X0.this;
            String strA2 = x10.a(strA, x10.f24443l);
            String str = "";
            if (strA2 == null) {
                J1.c("");
                f fVar2 = this.f24458a;
                if (fVar2 != null) {
                    fVar2.a();
                }
                J1.e("UpdateCustomLocale = Failed unzip translation isSuccess = false");
                return;
            }
            String strG = L0.g(strA2);
            if (TextUtils.isEmpty(strG)) {
                f fVar3 = this.f24458a;
                if (fVar3 != null) {
                    fVar3.a();
                    return;
                }
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(strG);
                X0.this.b(new PropertyConfigurationContract(jSONObject));
                f fVar4 = this.f24458a;
                if (fVar4 != null) {
                    fVar4.onSuccess(jSONObject);
                }
                J1.e("updateCustomLocale = " + G1.e().b() + ", isSuccess = true");
                if (!z10) {
                    str = "Language not available. Language fallback logic applied";
                }
                Broadcasts.g.a(str);
            } catch (Exception e10) {
                f fVar5 = this.f24458a;
                if (fVar5 != null) {
                    fVar5.a();
                }
                J1.e("UpdateCustomLocale = Cant parse property configuration from localization:" + e10.getMessage() + ", isSuccess = false");
                Broadcasts.g.a(new MDExternalError(MDExternalError.ExternalError.TRANSLATION_INVALID_FORMAT));
            }
        }
    }

    public class c implements C2526f3.b {
        public c() {
        }

        @Override // com.medallia.digital.mobilesdk.C2526f3.b
        public void a(ResourceContract resourceContract) {
            X0.this.f24448q.remove(resourceContract);
            if (X0.this.h()) {
                X0.this.j();
            }
            J1.b("finished downloading global resources");
        }

        @Override // com.medallia.digital.mobilesdk.C2526f3.b
        public void b(ResourceContract resourceContract) {
            HashMap map = X0.this.f24451t;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    if (entry.getValue() != null) {
                        ((M0) entry.getValue()).a();
                        X0.this.f24451t.put((String) entry.getKey(), null);
                    }
                }
                X0.this.f24451t = null;
            }
        }
    }

    public class d implements U0 {
        public d() {
        }

        @Override // com.medallia.digital.mobilesdk.U0
        public void a(O0 o10) {
            M0 m1;
            if (o10 == null) {
                return;
            }
            X0.this.f24447p.put(o10.getFormId(), o10);
            if (o10.getFormType() == FormTriggerType.code) {
                J1.e("Code Form " + o10.getFormId() + " is ready to be shown");
                Broadcasts.e.a(Broadcasts.e.a.codeFormReady, o10.getFormId(), o10.getFormType(), o10.getFormViewType());
            }
            if (o10.getFormId().equals(X0.this.f24445n)) {
                X0.this.f24445n = null;
                s4.b().a(o10, null, o10.k() ? MedalliaWebView.f.preload : MedalliaWebView.f.showForm, Boolean.FALSE, Boolean.TRUE);
                AnalyticsBridge.getInstance().reportLoadingIndicatorCompletedEvent(o10.getFormId(), o10.getFormType(), o10.getFormViewType());
            }
            HashMap map = X0.this.f24451t;
            if (map == null || (m1 = (M0) map.get(o10.getFormId())) == null) {
                return;
            }
            m1.onSuccess();
            X0.this.f24451t.put(o10.getFormId(), null);
        }
    }

    public class e implements f<Void> {
        public e() {
        }

        @Override // com.medallia.digital.mobilesdk.X0.f
        public void a() {
            X0.this.k();
        }

        @Override // com.medallia.digital.mobilesdk.X0.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            X0.this.k();
        }
    }

    public interface f<T> {
        void a();

        void onSuccess(T t10);
    }

    public interface g {
        void a();
    }

    private X0() {
    }

    private O0 a(SDKConfigurationFormContract sDKConfigurationFormContract) {
        O0 o0E = e(sDKConfigurationFormContract.getFormId());
        if (o0E == null) {
            o0E = new O0(sDKConfigurationFormContract);
        } else {
            boolean zA = a(o0E, sDKConfigurationFormContract);
            i(o0E, sDKConfigurationFormContract);
            boolean z10 = false;
            boolean z11 = o0E.getUrlVersion().equals("V2") && o0E.m() != this.f24454w;
            if (o0E.getUrlVersion().equals("V2") && this.f24454w) {
                z10 = true;
            }
            o0E.d(z10);
            boolean zA2 = a(o0E.f(), sDKConfigurationFormContract.getResources());
            if (b(sDKConfigurationFormContract) && zA2 && zA && !z11) {
                o0E.a(O0.a.AVAILABLE);
            } else {
                o0E.a(O0.a.IN_PROGRESS);
                if (!zA2) {
                    o0E.a(sDKConfigurationFormContract.getResources());
                }
                o0E.d(sDKConfigurationFormContract.getTemplateRemoteUrl());
                o0E.c(sDKConfigurationFormContract.getTemplateLocalUrl());
            }
        }
        ConfigurationContract configurationContractA = V.c().a();
        if (configurationContractA != null && configurationContractA.sdkConfiguration.getFormConfigurations().getRedirectLinks() != null) {
            o0E.a(configurationContractA.sdkConfiguration.getFormConfigurations().getRedirectLinks());
        }
        if (configurationContractA != null && configurationContractA.sdkConfiguration.getMedalliaDigitalClientConfig().getBlockNetworkInForm() != null) {
            o0E.a(configurationContractA.sdkConfiguration.getMedalliaDigitalClientConfig().getBlockNetworkInForm().booleanValue());
        }
        return o0E;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit a(G0 g10) {
        J0.f23869a.a(g10);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit a(Boolean bool) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit a(String str, O0 o10) {
        J0.f23869a.a(str, o10.getFormType(), o10.getFormViewType());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit a(JSONObject jSONObject, String str) {
        J0.f23869a.a(jSONObject, str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit a(JSONObject jSONObject, String str, FormTriggerType formTriggerType) {
        J0.f23869a.a(jSONObject, str, formTriggerType);
        return null;
    }

    private void a() {
        int i10 = 0;
        ArrayList<? extends A> arrayListC = C2541i0.a().c(A.a.Template, new Object[0]);
        if (arrayListC != null) {
            int size = arrayListC.size();
            int i11 = 0;
            while (i11 < size) {
                A a10 = arrayListC.get(i11);
                i11++;
                L3 l9 = (L3) a10;
                C2541i0.a().a(l9);
                a(l9.a());
            }
        }
        ArrayList<? extends A> arrayListC2 = C2541i0.a().c(A.a.Resource, new Object[0]);
        if (arrayListC2 != null) {
            int size2 = arrayListC2.size();
            int i12 = 0;
            while (i12 < size2) {
                A a11 = arrayListC2.get(i12);
                i12++;
                ResourceContract resourceContract = (ResourceContract) a11;
                if (C2541i0.a().a(resourceContract)) {
                    a(resourceContract.getLocalUrl());
                }
            }
        }
        ArrayList<? extends A> arrayListC3 = C2541i0.a().c(A.a.FormData, new Object[0]);
        if (arrayListC3 != null) {
            int size3 = arrayListC3.size();
            while (i10 < size3) {
                A a12 = arrayListC3.get(i10);
                i10++;
                C2541i0.a().a((O0) a12);
            }
        }
        L0.b("localization.zip");
    }

    private void a(MDExternalError.ExternalError externalError, MDResultCallback mDResultCallback) {
        if (externalError != null) {
            J1.c(externalError.getMessage());
            if (mDResultCallback != null) {
                mDResultCallback.onError(new MDExternalError(externalError));
            }
            AnalyticsBridge.getInstance().reportShowFormCallbackEvent(AnalyticsBridge.b.failure, Integer.valueOf(externalError.getErrorCode()), externalError.getMessage());
        }
    }

    private void a(final O0 o10, MDResultCallback mDResultCallback) {
        long loadingIndicatorTimeout;
        boolean zIsShowUnavailableForms;
        ConfigurationContract configurationContractA = V.c().a();
        if (configurationContractA == null || configurationContractA.getSdkConfiguration() == null || configurationContractA.getSdkConfiguration().getFormConfigurations() == null) {
            loadingIndicatorTimeout = 0;
            zIsShowUnavailableForms = false;
        } else {
            zIsShowUnavailableForms = configurationContractA.getSdkConfiguration().getFormConfigurations().isShowUnavailableForms();
            loadingIndicatorTimeout = configurationContractA.getSdkConfiguration().getFormConfigurations().getLoadingIndicatorTimeout();
        }
        if (!zIsShowUnavailableForms) {
            a(MDExternalError.ExternalError.FORM_IS_NOT_AVAILABLE, mDResultCallback);
            return;
        }
        this.f24445n = o10.getFormId();
        a(o10, false, mDResultCallback);
        AnalyticsBridge.getInstance().reportLoadingIndicatorShownEvent(o10.getFormId(), o10.getFormType(), o10.getFormViewType());
        new Handler().postDelayed(new Runnable() { // from class: com.medallia.digital.mobilesdk.z4
            @Override // java.lang.Runnable
            public final void run() {
                this.f25595a.d(o10);
            }
        }, loadingIndicatorTimeout);
    }

    private void a(O0 o10, boolean z10, MDResultCallback mDResultCallback) {
        if (!c(o10) && A1.b().e()) {
            a(MDExternalError.ExternalError.FORM_IS_ALREADY_DISPLAYED, mDResultCallback);
            return;
        }
        e(o10);
        if (o10.k() && s4.b().c(MedalliaWebView.f.preload) == null) {
            J1.c("Preload form wasn't loaded yet");
        }
        s4.b().a(o10, null, o10.k() ? MedalliaWebView.f.preload : MedalliaWebView.f.showForm, Boolean.TRUE, Boolean.valueOf(z10));
        Intent intent = new Intent(S1.c().b(), (Class<?>) (o10.getFormViewType() == FormViewType.modal ? MedalliaModalFormActivity.class : MedalliaFullFormActivity.class));
        intent.addFlags(268435456);
        intent.putExtra("com.medallia.digital.mobilesdk.form_id", o10.getFormId());
        intent.putExtra("com.medallia.digital.mobilesdk.is_show_form", true);
        intent.putExtra("com.medallia.digital.mobilesdk.is_form_available", z10);
        intent.putExtra("com.medallia.digital.mobilesdk.spinner_delay", this.f24438g);
        intent.putExtra("com.medallia.digital.mobilesdk.vuln_enabled", this.f24439h);
        intent.putExtra("com.medallia.digital.mobilesdk.inherit_orientation", this.f24441j);
        intent.putExtra("com.medallia.digital.mobilesdk.remove_task", this.f24442k);
        S1.c().b().startActivity(intent);
        J1.e("Form shown successfully");
        if (mDResultCallback != null) {
            mDResultCallback.onSuccess();
        }
        AnalyticsBridge.getInstance().reportShowFormCallbackEvent(AnalyticsBridge.b.success, null, null);
    }

    private void a(String str) {
        Boolean boolB = L0.b(str);
        if (boolB != null) {
            AnalyticsBridge.getInstance().reportDeleteStorageEvent(str, boolB.booleanValue());
        }
    }

    private boolean a(PropertyConfigurationContract propertyConfigurationContract) {
        if (propertyConfigurationContract == null) {
            return false;
        }
        List<AppRatingContract> appRatings = propertyConfigurationContract.getAppRatings();
        LinkedHashMap<String, C2588q> linkedHashMap = this.f24453v;
        if (linkedHashMap != null) {
            linkedHashMap.clear();
        } else {
            this.f24453v = new LinkedHashMap<>();
        }
        if (appRatings == null || appRatings.isEmpty()) {
            return false;
        }
        Iterator<AppRatingContract> it = appRatings.iterator();
        while (it.hasNext()) {
            C2588q c2588q = new C2588q(it.next());
            this.f24453v.put(c2588q.a(), c2588q);
        }
        return true;
    }

    private boolean a(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        return str != null && str.equals(str2);
    }

    private boolean b(O0 o10, SDKConfigurationFormContract sDKConfigurationFormContract) {
        if (o10.getInviteData() == null && sDKConfigurationFormContract.getInviteData() == null) {
            return true;
        }
        return (o10.getInviteData() == null || sDKConfigurationFormContract.getInviteData() == null || !o10.getInviteData().equals(sDKConfigurationFormContract.getInviteData())) ? false : true;
    }

    private boolean c(O0 o10, SDKConfigurationFormContract sDKConfigurationFormContract) {
        if (o10.a() == null && sDKConfigurationFormContract.getFormJson() == null) {
            return true;
        }
        if (TextUtils.isEmpty(o10.a()) && sDKConfigurationFormContract.getFormJson() != null && sDKConfigurationFormContract.getFormJson().length() == 0) {
            return true;
        }
        return (o10.a() == null || sDKConfigurationFormContract.getFormJson() == null || o10.a().compareTo(sDKConfigurationFormContract.getFormJson().toString()) != 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(O0 o10) {
        if (this.f24445n != null) {
            this.f24445n = null;
            a(false);
            AnalyticsBridge.getInstance().reportLoadingIndicatorTimeoutEvent(o10.getFormId(), o10.getFormType(), o10.getFormViewType());
        }
    }

    private boolean d(O0 o10, SDKConfigurationFormContract sDKConfigurationFormContract) {
        if (o10.getFormType() == null && sDKConfigurationFormContract.getFormType() == null) {
            return true;
        }
        return o10.getFormType() != null && o10.getFormType().equals(sDKConfigurationFormContract.getFormType());
    }

    public static X0 e() {
        if (f24431y == null) {
            f24431y = new X0();
        }
        return f24431y;
    }

    private boolean e(O0 o10, SDKConfigurationFormContract sDKConfigurationFormContract) {
        if ((o10.getFormViewType() == null || o10.getFormViewType() == FormViewType.none) && sDKConfigurationFormContract.getFormViewType() == null) {
            return true;
        }
        return o10.getFormViewType() != null && o10.getFormViewType().equals(sDKConfigurationFormContract.getFormViewType());
    }

    private boolean f(O0 o10, SDKConfigurationFormContract sDKConfigurationFormContract) {
        return o10.isPoweredByVisible() == sDKConfigurationFormContract.isPoweredByVisible();
    }

    private boolean g(O0 o10, SDKConfigurationFormContract sDKConfigurationFormContract) {
        return o10.k() == sDKConfigurationFormContract.isPreloaded();
    }

    private boolean h(O0 o10, SDKConfigurationFormContract sDKConfigurationFormContract) {
        if (o10.g() == null && sDKConfigurationFormContract.getTemplateLocalUrl() == null) {
            return true;
        }
        return (o10.g() == null || TextUtils.isEmpty(sDKConfigurationFormContract.getTemplateLocalUrl()) || !o10.g().contains(sDKConfigurationFormContract.getTemplateLocalUrl())) ? false : true;
    }

    private void i(O0 o10, SDKConfigurationFormContract sDKConfigurationFormContract) {
        if (o10 == null || sDKConfigurationFormContract == null) {
            return;
        }
        o10.a(sDKConfigurationFormContract);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        this.f24432a.a(this.f24446o);
        this.f24432a.a(this.f24447p, new d());
        g gVar = this.f24452u;
        if (gVar != null) {
            gVar.a();
        }
    }

    public String a(String str, H1 h10) {
        if (str == null || h10 == null) {
            return null;
        }
        return h10.c().replace(h10.d(), str);
    }

    public void a(ConfigurationContract configurationContract) {
        a(configurationContract, true, false, null);
    }

    public void a(ConfigurationContract configurationContract, boolean z10, boolean z11, g gVar) {
        this.f24452u = gVar;
        this.f24454w = z11;
        b(configurationContract);
    }

    public void a(O0 o10) {
        AnalyticsBridge.getInstance().reportCustomFormCompleteDeclineEvent(o10.getFormId());
        Broadcasts.e.a(Broadcasts.e.a.formDismissed, o10.getFormId(), o10.getFormType(), o10.getFormViewType());
        Broadcasts.e.a(Broadcasts.e.a.formClosed, o10.getFormId(), o10.getFormType(), o10.getFormViewType());
        b(o10);
    }

    public void a(f<Void> fVar) {
        H1 h10 = this.f24443l;
        if (h10 == null || h10.e() == null || this.f24443l.e().getRemoteUrl() == null) {
            if (fVar != null) {
                fVar.a();
                return;
            }
            return;
        }
        this.f24449r = new ArrayList();
        if (this.f24443l.e() != null) {
            this.f24449r.add(this.f24443l.e());
            this.f24444m = this.f24443l.e().getLocalUrl();
        }
        if (this.f24443l.f() != null) {
            this.f24449r.add(this.f24443l.f());
        }
        if (!this.f24449r.isEmpty()) {
            new C2526f3(this.f24449r, new a(fVar));
        } else if (fVar != null) {
            fVar.a();
        }
    }

    public void a(String str, M0 m1) {
        if (!f(str)) {
            m1.onSuccess();
            return;
        }
        this.f24451t.put(str, m1);
        J1.e("Promoting form: " + str);
    }

    public void a(String str, MDResultCallback mDResultCallback) {
        LinkedHashMap<String, O0> linkedHashMap = this.f24447p;
        if (linkedHashMap == null || linkedHashMap.isEmpty()) {
            a(MDExternalError.ExternalError.FORM_NOT_EXISTS_OR_NOT_PUBLISH, mDResultCallback);
            return;
        }
        O0 o10 = this.f24447p.get(str);
        this.f24455x = str;
        if (o10 == null || o10.c() == O0.a.NOT_EXISTS) {
            a(MDExternalError.ExternalError.FORM_NOT_EXISTS_OR_NOT_PUBLISH, mDResultCallback);
            return;
        }
        if (o10.c() == O0.a.NOT_STARTED) {
            f(str);
            a(o10, mDResultCallback);
        } else if (o10.c() == O0.a.IN_PROGRESS) {
            a(o10, mDResultCallback);
        } else if (o10.c() == O0.a.FAILED) {
            a(MDExternalError.ExternalError.FORM_IS_NOT_AVAILABLE, mDResultCallback);
        } else if (o10.c() == O0.a.AVAILABLE) {
            a(o10, true, mDResultCallback);
        }
    }

    public void a(final String str, final O0 o10, List<MDFormComponent<?>> list) {
        AnalyticsBridge.getInstance().reportCustomFormCompleteSubmitEvent(str);
        if (o10.i() != null && !o10.i().r()) {
            Broadcasts.e.a(Broadcasts.e.a.formClosed, o10.getFormId(), o10.getFormType(), o10.getFormViewType());
        }
        boolean z10 = o10.isDarkModeEnabled() && R3.c().a() == MDAppearanceMode.dark;
        J0 j10 = J0.f23869a;
        j10.a(str, o10.getFormType(), o10, I0.a(str, o10.getFormType(), o10.getFormLanguage(), CollectorsInfrastructure.getInstance().deviceResolutionCollector.f(), CollectorsInfrastructure.getInstance().getCustomParameters(), list, j10.a(str, Boolean.valueOf(z10), CollectorsInfrastructure.getInstance().getSDKVersion())).toString(), null, false, null, false, new Function0() { // from class: com.medallia.digital.mobilesdk.A4
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                return X0.a(str, o10);
            }
        }, new B4(), new C4(), new D4(), new E4(0));
    }

    public void a(String str, f<JSONObject> fVar) {
        if (this.f24444m != null) {
            S3.b().a().execute(new b(fVar, str));
            return;
        }
        if (fVar != null) {
            fVar.a();
        }
        J1.e("UpdateCustomLocale = localizationFilePath is missing, isSuccess = false");
    }

    public boolean a(O0 o10, SDKConfigurationFormContract sDKConfigurationFormContract) {
        if (o10 != null && sDKConfigurationFormContract != null) {
            boolean zH = h(o10, sDKConfigurationFormContract);
            boolean zA = a(o10.getTitle(), sDKConfigurationFormContract.getTitle());
            boolean zA2 = a(o10.getTitleBackgroundColor(), sDKConfigurationFormContract.getTitleBackgroundColor());
            boolean zA3 = a(o10.getTitleTextColor(), sDKConfigurationFormContract.getTitleTextColor());
            boolean zC = c(o10, sDKConfigurationFormContract);
            boolean zD = d(o10, sDKConfigurationFormContract);
            boolean zE = e(o10, sDKConfigurationFormContract);
            boolean zB = b(o10, sDKConfigurationFormContract);
            boolean zG = g(o10, sDKConfigurationFormContract);
            boolean zF = f(o10, sDKConfigurationFormContract);
            if (zH && zA && zA2 && zA3 && zC && zD && zE && zB && zG && zF) {
                return true;
            }
        }
        return false;
    }

    public boolean a(List<ResourceContract> list, List<ResourceContract> list2) {
        if (list == null || list.isEmpty()) {
            return list2 == null || list2.isEmpty();
        }
        if (list2 == null) {
            for (ResourceContract resourceContract : list) {
                C2541i0.a().a(resourceContract);
                a(resourceContract.getLocalUrl());
            }
            return true;
        }
        if (list2.size() > list.size()) {
            return false;
        }
        HashMap map = new HashMap();
        for (ResourceContract resourceContract2 : list2) {
            map.put(resourceContract2.getRemoteUrl(), resourceContract2);
        }
        for (ResourceContract resourceContract3 : list) {
            ResourceContract resourceContract4 = (ResourceContract) map.get(resourceContract3.getRemoteUrl());
            if (resourceContract4 == null) {
                C2541i0.a().a(resourceContract3);
                a(resourceContract3.getLocalUrl());
            } else if (resourceContract4.getChecksum() != null && resourceContract4.getChecksum().equals(resourceContract3.getChecksum())) {
                map.remove(resourceContract3.getRemoteUrl());
            }
        }
        return map.isEmpty();
    }

    public boolean a(boolean z10) {
        try {
            Activity activity = (Activity) S1.c().d().getBaseContext();
            if (activity == null || (!activity.getClass().getName().equals("com.medallia.digital.mobilesdk.MedalliaModalFormActivity") && !activity.getClass().getName().equals("com.medallia.digital.mobilesdk.MedalliaFullFormActivity"))) {
                J1.e("Form activity is not opened");
                return false;
            }
            activity.finish();
            if (z10) {
                AnalyticsBridge.getInstance().reportCloseEngagementEvent(MDEngagementType.form.toString(), EnumC2536h1.FORM.toString(), this.f24455x);
            }
            J1.e("Form Closed successfully");
            return true;
        } catch (Exception e10) {
            J1.e(android.support.v4.media.session.c.i(e10, new StringBuilder("Unable to close form at this stage. Message: ")));
            return false;
        }
    }

    public C2588q b(String str) {
        LinkedHashMap<String, C2588q> linkedHashMap = this.f24453v;
        if (linkedHashMap == null || str == null) {
            return null;
        }
        return linkedHashMap.get(str);
    }

    public void b() {
        LinkedHashMap<String, O0> linkedHashMap = this.f24447p;
        if (linkedHashMap != null) {
            linkedHashMap.clear();
        }
        LinkedHashMap<String, C2588q> linkedHashMap2 = this.f24453v;
        if (linkedHashMap2 != null) {
            linkedHashMap2.clear();
        }
        List<ResourceContract> list = this.f24448q;
        if (list != null) {
            list.clear();
        }
        List<ResourceContract> list2 = this.f24449r;
        if (list2 != null) {
            list2.clear();
        }
    }

    public void b(ConfigurationContract configurationContract) {
        J1.b("LoadForms - start updating forms");
        if (configurationContract == null || configurationContract.getPropertyConfiguration() == null) {
            return;
        }
        s4.b().a(configurationContract);
        if (configurationContract.getSdkConfiguration() != null) {
            SDKConfigurationContract sdkConfiguration = configurationContract.getSdkConfiguration();
            if (sdkConfiguration.getFormConfigurations() != null) {
                this.f24438g = sdkConfiguration.getFormConfigurations().getLoadFormIndicatorDelay();
                this.f24439h = sdkConfiguration.getFormConfigurations().isVulnEnabled();
                this.f24441j = sdkConfiguration.getFormConfigurations().isInheritOrientation();
                this.f24446o = sdkConfiguration.getFormConfigurations().isFormsIterativeLoadingEnabled();
            }
            if (sdkConfiguration.getMedalliaDigitalBrain() != null) {
                this.f24442k = sdkConfiguration.getMedalliaDigitalBrain().isRemoveTaskContainingFormActivityOnly();
            }
            if (sdkConfiguration.getMedalliaDigitalClientConfig() != null) {
                MedalliaDigitalClientConfigurationContract medalliaDigitalClientConfig = sdkConfiguration.getMedalliaDigitalClientConfig();
                this.f24437f = medalliaDigitalClientConfig.getSubmitUrlSuffix();
                this.f24436e = medalliaDigitalClientConfig.getSubmitUrlPrefix();
            }
        }
        this.f24443l = configurationContract.getLocalization();
    }

    public void b(O0 o10) {
        if (o10 == null || o10.getInviteData() == null || o10.getInviteData().getType().equals(InviteData.a.PUSH_NOTIFICATION) || V.c().a() == null || V.c().a().getSdkConfiguration() == null || V.c().a().getSdkConfiguration().getFormConfigurations() == null || !V.c().a().getSdkConfiguration().getFormConfigurations().isCloseFormQuarantine()) {
            return;
        }
        J1.b("Form closed - updating quarantine");
        Intent intent = new Intent("com.medallia.digital.mobilesdk.LastDeclineTimestampCollectorFilter");
        intent.putExtra("com.medallia.digital.mobilesdk.LastDeclineTimestampCollector", System.currentTimeMillis());
        C2543i2.a(S1.c().b()).a(intent);
        Intent intent2 = new Intent("com.medallia.digital.mobilesdk.EvaluateReceiverFilter");
        intent2.putExtra("com.medallia.digital.mobilesdk.EvaluateReceiverInitiator", C2630y0.b.declineInvitation);
        C2543i2.a(S1.c().b()).a(intent2);
    }

    public void b(PropertyConfigurationContract propertyConfigurationContract) {
        boolean zC = c(propertyConfigurationContract);
        boolean zA = a(propertyConfigurationContract);
        if (zC || zA) {
            a(new e());
        }
    }

    public boolean b(SDKConfigurationFormContract sDKConfigurationFormContract) {
        if (TextUtils.isEmpty(sDKConfigurationFormContract.getTemplateRemoteUrl()) || TextUtils.isEmpty(sDKConfigurationFormContract.getTemplateLocalUrl())) {
            return true;
        }
        L3 l9 = (L3) C2541i0.a().b(A.a.Template, sDKConfigurationFormContract.getTemplateRemoteUrl());
        return l9 != null && l9.b().equals(sDKConfigurationFormContract.getTemplateRemoteUrl());
    }

    public O0 c(String str) {
        LinkedHashMap<String, O0> linkedHashMap = this.f24447p;
        if (linkedHashMap == null || str == null) {
            return null;
        }
        return linkedHashMap.get(str);
    }

    public void c() {
        List<ResourceContract> list = this.f24448q;
        if (list == null || list.isEmpty()) {
            if (C2541i0.a().a(A.a.Resource, Boolean.TRUE)) {
                L0.a("resources");
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        for (ResourceContract resourceContract : this.f24448q) {
            map.put(resourceContract.getRemoteUrl(), resourceContract);
        }
        ArrayList<? extends A> arrayListC = C2541i0.a().c(A.a.Resource, Boolean.TRUE);
        if (arrayListC != null) {
            int size = arrayListC.size();
            int i10 = 0;
            while (i10 < size) {
                A a10 = arrayListC.get(i10);
                i10++;
                ResourceContract resourceContract2 = (ResourceContract) a10;
                if (map.get(resourceContract2.getRemoteUrl()) == null && C2541i0.a().a(resourceContract2)) {
                    a(resourceContract2.getLocalUrl());
                    J1.b("Cleaned global resource: " + resourceContract2.getLocalUrl());
                }
            }
        }
    }

    public boolean c(O0 o10) {
        if (o10.getFormType() != FormTriggerType.mobileInvitation || o10.getInviteData() == null) {
            return false;
        }
        return o10.getInviteData().getType() == InviteData.a.PUSH_NOTIFICATION || o10.getInviteData().getType() == InviteData.a.LOCAL_NOTIFICATION;
    }

    public boolean c(PropertyConfigurationContract propertyConfigurationContract) {
        LinkedHashMap<String, O0> linkedHashMap = this.f24447p;
        if (linkedHashMap != null) {
            linkedHashMap.clear();
        }
        LinkedHashMap<String, C2588q> linkedHashMap2 = this.f24453v;
        if (linkedHashMap2 != null) {
            linkedHashMap2.clear();
        }
        this.f24435d = propertyConfigurationContract.getGlobalConfigurationFileLocalUrl();
        this.f24433b = propertyConfigurationContract.getFormJsonFileLocalUrl();
        this.f24434c = propertyConfigurationContract.getPreloadFormJsonFileLocalUrl();
        this.f24450s = propertyConfigurationContract.getProvisions();
        this.f24448q = propertyConfigurationContract.getGlobalResources();
        if (G1.e().j()) {
            Broadcasts.g.a(G1.e().a(G1.e().c(), this.f24443l.a()) == null ? "PreInit Language not available. Language fallback logic applied" : "PreInit");
            J1.e(p246p8.a.h(G1.e().b(), ", isSuccess = true", new StringBuilder("pre init updateCustomLocale = ")));
        }
        List<SDKConfigurationFormContract> forms = propertyConfigurationContract.getForms();
        if (forms == null || forms.isEmpty()) {
            a();
            this.f24440i = true;
            return false;
        }
        Iterator<SDKConfigurationFormContract> it = forms.iterator();
        while (it.hasNext()) {
            O0 o0A = a(it.next());
            this.f24447p.put(o0A.getFormId(), o0A);
        }
        this.f24440i = true;
        return true;
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2533g4
    public void clearAndDisconnect() {
        J1.a("Forms");
        f24431y = null;
    }

    public String d(String str) {
        L3 l9 = (L3) C2541i0.a().b(A.a.Template, str);
        if (l9 == null) {
            return null;
        }
        return l9.b() + " : " + l9.a();
    }

    public ArrayList<ResourceContract> d() {
        int i10 = 0;
        ArrayList<? extends A> arrayListC = C2541i0.a().c(A.a.Resource, new Object[0]);
        ArrayList<ResourceContract> arrayList = new ArrayList<>();
        int size = arrayListC.size();
        while (i10 < size) {
            A a10 = arrayListC.get(i10);
            i10++;
            ResourceContract resourceContract = (ResourceContract) a10;
            if (TextUtils.isEmpty(resourceContract.getFormId())) {
                arrayList.add(resourceContract);
            }
        }
        return arrayList;
    }

    public O0 e(String str) {
        if (str == null) {
            return null;
        }
        return (O0) C2541i0.a().b(A.a.FormData, str);
    }

    public File e(O0 o10) {
        if (o10 == null) {
            return null;
        }
        String str = "var formJson = " + o10.a() + "; var kpl_formJson = formJson;";
        StringBuilder sb2 = new StringBuilder("kplConfig.submitUrlPrefix = \"");
        sb2.append(this.f24436e);
        sb2.append("\";kplConfig.submitUrlSuffix = \"");
        L0.a(this.f24435d, p246p8.a.h(this.f24437f, "\";", sb2));
        J1.b("Form data prepared");
        return o10.k() ? L0.a(this.f24434c, str) : L0.a(this.f24433b, str);
    }

    public ArrayList<O0> f() {
        if (this.f24447p == null) {
            return null;
        }
        ArrayList<O0> arrayList = new ArrayList<>();
        Iterator<Map.Entry<String, O0>> it = this.f24447p.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        return arrayList;
    }

    public boolean f(String str) {
        O0 o10 = this.f24447p.get(str);
        if (o10 != null && o10.c() == O0.a.AVAILABLE) {
            return false;
        }
        O0 o0C = c(str);
        Y0 y10 = this.f24432a;
        if (y10 == null || o0C == null) {
            return false;
        }
        return y10.b(o0C);
    }

    public HashMap<String, Boolean> g() {
        return this.f24450s;
    }

    public boolean h() {
        List<ResourceContract> list = this.f24448q;
        return list == null || list.isEmpty();
    }

    public boolean i() {
        return this.f24440i;
    }

    public void k() {
        c();
        List<ResourceContract> list = this.f24448q;
        if (list == null || list.isEmpty()) {
            j();
        } else {
            new C2526f3(this.f24448q, true, new c());
        }
    }
}
