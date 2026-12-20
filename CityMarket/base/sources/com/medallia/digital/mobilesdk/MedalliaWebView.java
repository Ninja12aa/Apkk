package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.huawei.hms.framework.common.ContainerUtils;
import java.net.URLEncoder;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
class MedalliaWebView extends WebView implements N0 {
    protected static final int DEFAULT_FORM_FONT_ZOOM = 100;
    protected static final String JS_COMMUNICATOR_NAME = "NebulaAndroid";
    private boolean blockNetworkInForm;
    private BaseFormCommunicator formCommunicator;
    private N0 formCommunicatorListener;
    private O0 formData;
    private String formJsonFileLocalUrl;
    private String formJsonQueryParams;
    private V0 formPreviewData;
    private boolean isFeedbackSubmitIndicatorEnabled;
    private boolean isNewLiveFormEnable;
    private boolean isPinchGestureEnabled;
    private boolean isPreviewApp;
    private boolean isRenderFinished;
    private e listener;
    private long loadingTime;
    private H1 localizationContract;
    private int maxFontSize;
    private C2607t2 mediaCaptureConfiguration;
    private int minFontSize;
    private String preloadFormJsonFileLocalUrl;
    private ArrayList<String> redirectLinks;
    private int reloadingNumber;
    private Integer textAreaLimit;
    private f type;
    private final long webViewId;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24041a;

        public a(String str) {
            this.f24041a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            MedalliaWebView.this.loadUrl(this.f24041a);
        }
    }

    public class b extends C2591q2 {
        public b(O0 o10, boolean z10, ArrayList arrayList) {
            super(o10, z10, arrayList);
        }

        @Override // com.medallia.digital.mobilesdk.C2591q2, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (str != null) {
                try {
                    if (str.equals("about:blank")) {
                        return;
                    }
                    e eVar = MedalliaWebView.this.listener;
                    if (eVar != null) {
                        eVar.a();
                    }
                    MedalliaWebView.this.setVisibility(0);
                    MedalliaWebView medalliaWebView = MedalliaWebView.this;
                    medalliaWebView.isRenderFinished = true;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    MedalliaWebView medalliaWebView2 = MedalliaWebView.this;
                    medalliaWebView.loadingTime = jCurrentTimeMillis - medalliaWebView2.loadingTime;
                    if (!medalliaWebView2.isPreviewApp) {
                        AnalyticsBridge analyticsBridge = AnalyticsBridge.getInstance();
                        String formId = MedalliaWebView.this.formData.getFormId();
                        FormTriggerType formType = MedalliaWebView.this.formData.getFormType();
                        MedalliaWebView medalliaWebView3 = MedalliaWebView.this;
                        analyticsBridge.reportFormLoadedEvent(formId, formType, medalliaWebView3.loadingTime, medalliaWebView3.formData.getFormViewType(), MedalliaWebView.this.isPreload(), MedalliaWebView.this.reloadingNumber);
                    }
                    MedalliaWebView.this.reloadingNumber++;
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (renderProcessGoneDetail.didCrash()) {
                J1.c("Renderer crashed");
                return true;
            }
            J1.f("Renderer was killed to reclaim memory");
            return true;
        }
    }

    public class c extends WebChromeClient {
        public c() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return true;
        }
    }

    public class d extends RunnableC2573n2 {
        public d() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            if (MedalliaWebView.this.formData == null) {
                return;
            }
            MedalliaWebView.this.evaluateJavascript("(function(){NebulaForm.show({\"triggerType\": \"" + MedalliaWebView.this.formData.getFormType() + "\"}); })();", null);
        }
    }

    public interface e {
        void a();

        void b();
    }

    public enum f {
        showForm,
        invitationProducer,
        preload,
        preview
    }

    public MedalliaWebView(Context context, f fVar, O0 o10, long j10) {
        super(context);
        this.blockNetworkInForm = true;
        this.isRenderFinished = false;
        this.reloadingNumber = 1;
        this.redirectLinks = new ArrayList<>();
        this.isPinchGestureEnabled = false;
        this.isNewLiveFormEnable = false;
        this.type = fVar;
        this.webViewId = j10;
        this.formData = o10;
        this.blockNetworkInForm = o10.j();
        this.redirectLinks = o10.e();
    }

    public MedalliaWebView(Context context, boolean z10, V0 v10, f fVar, O0 o10, long j10, C2607t2 c2607t2, boolean z11, boolean z12, int i10, int i11, boolean z13, Integer num) {
        super(context);
        this.blockNetworkInForm = true;
        this.isRenderFinished = false;
        this.reloadingNumber = 1;
        this.redirectLinks = new ArrayList<>();
        this.isPinchGestureEnabled = false;
        this.isNewLiveFormEnable = false;
        this.type = fVar;
        this.webViewId = j10;
        this.formData = o10;
        this.isPreviewApp = z10;
        this.formPreviewData = v10;
        this.blockNetworkInForm = o10.j();
        this.redirectLinks = o10.e();
        this.mediaCaptureConfiguration = c2607t2;
        this.isPinchGestureEnabled = z11;
        this.isNewLiveFormEnable = z12;
        this.minFontSize = i10;
        this.maxFontSize = i11;
        this.isFeedbackSubmitIndicatorEnabled = z13;
        this.textAreaLimit = num;
    }

    private String appendQueryParams(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str);
        if (str.contains("?")) {
            try {
                sb2.append(str2);
                sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb2.append(URLEncoder.encode("../" + str3, "UTF-8"));
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        } else {
            try {
                sb2.append("?");
                sb2.append(str2);
                sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb2.append(URLEncoder.encode("../" + str3, "UTF-8"));
            } catch (Exception e11) {
                J1.c(e11.getMessage());
            }
        }
        return sb2.toString();
    }

    private void invokeFormShow() {
        d dVar = new d();
        try {
            ((Activity) S1.c().d().getBaseContext()).runOnUiThread(dVar);
        } catch (Exception e10) {
            J1.c("FormId: " + this.formData.getFormId() + " failed to showForm " + e10.getMessage());
            new Handler(Looper.getMainLooper()).post(dVar);
        }
    }

    public void clearAndDestroy() {
        removeJavascriptInterface(JS_COMMUNICATOR_NAME);
        loadUrl("about:blank");
        stopLoading();
        clearHistory();
        removeAllViews();
        destroyDrawingCache();
        destroy();
    }

    public BaseFormCommunicator getFormCommunicator() {
        return this.formCommunicator;
    }

    public O0 getFormData() {
        return this.formData;
    }

    public String getLoadedFormId() {
        O0 o10 = this.formData;
        if (o10 == null) {
            return null;
        }
        return o10.getFormId();
    }

    public long getLoadingTime() {
        return this.loadingTime;
    }

    public int getTextZoomFontSize() {
        int i10;
        int i11;
        if (!this.isNewLiveFormEnable || (i10 = this.minFontSize) <= 0 || (i11 = this.maxFontSize) <= 0) {
            return 100;
        }
        return Math.max(i10, Math.min(i11, getSettings().getTextZoom()));
    }

    public long getWebViewId() {
        return this.webViewId;
    }

    public f getWebViewType() {
        return this.type;
    }

    public boolean isPreload() {
        O0 o10 = this.formData;
        return o10 != null && o10.k();
    }

    public boolean isRenderFinished() {
        return this.isRenderFinished;
    }

    public void load(e eVar) {
        if (eVar != null) {
            this.listener = eVar;
        }
        if (this.formData != null) {
            this.isRenderFinished = false;
            setVisibility(8);
            clearCache(false);
            setWebChromeClient(new WebChromeClient());
            getSettings().setJavaScriptEnabled(true);
            getSettings().setNeedInitialFocus(false);
            getSettings().setAllowFileAccess(true);
            getSettings().setCacheMode(2);
            getSettings().setDomStorageEnabled(true);
            getSettings().setSupportZoom(false);
            getSettings().setTextZoom(getTextZoomFontSize());
            getSettings().setAllowContentAccess(false);
            if (this.isPinchGestureEnabled) {
                getSettings().setSupportZoom(true);
                getSettings().setBuiltInZoomControls(true);
                getSettings().setDisplayZoomControls(false);
            }
            getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
            setWebViewClient(new b(this.formData, this.blockNetworkInForm, this.redirectLinks));
            setWebChromeClient(new c());
            if (this.isPreviewApp) {
                this.formCommunicator = new FormCommunicatorPreviews(this.formData, null, this.formPreviewData, this, this.mediaCaptureConfiguration, this.isFeedbackSubmitIndicatorEnabled, this.textAreaLimit);
            } else {
                this.formCommunicator = new FormCommunicator(this.formData.getFormId(), this, this.formData.getFormType(), this.formData.getFormViewType(), this.localizationContract, this.isFeedbackSubmitIndicatorEnabled, this.textAreaLimit);
            }
            addJavascriptInterface(this.formCommunicator, JS_COMMUNICATOR_NAME);
            String strK = B.l.k("file:///", this.formData.g());
            if (!TextUtils.isEmpty(this.formJsonQueryParams)) {
                strK = appendQueryParams(strK, this.formJsonQueryParams, this.formData.k() ? this.preloadFormJsonFileLocalUrl : this.formJsonFileLocalUrl);
            }
            loadUrl(strK);
            this.loadingTime = System.currentTimeMillis();
        }
    }

    @Override // com.medallia.digital.mobilesdk.N0
    public void mediaCaptureResult(String str) {
        J1.e(B.l.k("Response from SDK to LiveForm ", str));
        post(new a(str));
    }

    @Override // com.medallia.digital.mobilesdk.N0
    public void onClose() {
        if (!isPreload()) {
            this.formData = null;
        }
        N0 n10 = this.formCommunicatorListener;
        if (n10 != null) {
            n10.onClose();
        }
    }

    @Override // com.medallia.digital.mobilesdk.N0
    public void onReady() {
        invokeFormShow();
        N0 n10 = this.formCommunicatorListener;
        if (n10 != null) {
            n10.onReady();
        }
        e eVar = this.listener;
        if (eVar != null) {
            eVar.b();
        }
    }

    public void reloadWebView() {
        if (isPreload()) {
            this.loadingTime = System.currentTimeMillis();
            setVisibility(8);
            clearCache(false);
            reload();
        }
    }

    public void setConfiguration(ConfigurationContract configurationContract) {
        if (configurationContract == null || configurationContract.getPropertyConfiguration() == null || configurationContract.getSdkConfiguration() == null) {
            return;
        }
        this.formJsonQueryParams = configurationContract.getPropertyConfiguration().getFormFileLocationQueryParam();
        this.preloadFormJsonFileLocalUrl = configurationContract.getPropertyConfiguration().getPreloadFormJsonFileLocalUrl();
        this.formJsonFileLocalUrl = configurationContract.getPropertyConfiguration().getFormJsonFileLocalUrl();
        this.localizationContract = configurationContract.getLocalization();
        this.isNewLiveFormEnable = configurationContract.getPropertyConfiguration().isNewLiveFormEnable();
        FormConfigurations formConfigurations = configurationContract.getSdkConfiguration().getFormConfigurations();
        if (formConfigurations != null) {
            if (formConfigurations.getRedirectLinks() != null) {
                this.redirectLinks = formConfigurations.getRedirectLinks();
            }
            this.isPinchGestureEnabled = formConfigurations.isPinchGestureEnabled();
            this.minFontSize = formConfigurations.getMinFontSize();
            this.maxFontSize = formConfigurations.getMaxFontSize();
        }
        MedalliaDigitalClientConfigurationContract medalliaDigitalClientConfig = configurationContract.getSdkConfiguration().getMedalliaDigitalClientConfig();
        if (medalliaDigitalClientConfig == null) {
            return;
        }
        if (medalliaDigitalClientConfig.getBlockNetworkInForm() != null) {
            this.blockNetworkInForm = medalliaDigitalClientConfig.getBlockNetworkInForm().booleanValue();
        }
        if (configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() != null) {
            this.isFeedbackSubmitIndicatorEnabled = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().isFeedbackSubmitIndicatorEnabled();
        }
        if (configurationContract.getPropertyConfiguration() == null || configurationContract.getPropertyConfiguration().getTextAreaLimit() == null) {
            return;
        }
        this.textAreaLimit = configurationContract.getPropertyConfiguration().getTextAreaLimit();
    }

    public void setFormCommunicatorListener(N0 n10) {
        this.formCommunicatorListener = n10;
    }

    public void setLoadingListener(e eVar) {
        this.listener = eVar;
    }

    public void setType(f fVar) {
        this.type = fVar;
    }
}
