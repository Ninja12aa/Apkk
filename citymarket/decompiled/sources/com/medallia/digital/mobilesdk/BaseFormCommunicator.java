package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.accessibility.AccessibilityManager;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import com.google.firebase.messaging.Constants;
import com.medallia.digital.mobilesdk.a5;
import com.medallia.digital.mobilesdk.c7;
import com.medallia.digital.mobilesdk.q3;
import com.medallia.digital.mobilesdk.w3;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class BaseFormCommunicator implements q3.h {
    static final int DELAY = 500;
    h2 formData;
    String formId;
    FormTriggerType formTriggerType;
    FormViewType formViewType;
    private final boolean isFeedbackSubmitIndicatorEnabled;
    g2 listener;
    x3 localizationContract;
    c5 mediaData;
    e5 mediaDataFromJS;
    private final Integer textAreaLimit;
    ArrayList<String> unSupportedVideoFormats;
    Map<String, JSONObject> runAsyncResults = new ConcurrentHashMap();
    String uniqueFunctionResult = null;
    String feedbackClientCorrelationId = null;
    boolean audioRecording = false;
    boolean hasMediaData = false;
    final Handler handler = new Handler(Looper.getMainLooper());

    class a extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f22794a;

        a(String str) {
            this.f22794a = str;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            Toast.makeText(g4.c().b(), this.f22794a, 0).show();
        }
    }

    class b extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f22796a;

        b(ArrayList arrayList) {
            this.f22796a = arrayList;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            z3.e("List of Permissions Granted : " + this.f22796a);
            Activity activity = (Activity) g4.c().d().getBaseContext();
            String d10 = BaseFormCommunicator.this.mediaDataFromJS.d();
            if (this.f22796a.isEmpty() || d10 == null) {
                int i10 = c.f22799b[h5.a(d10).ordinal()];
                a5.b().b(i10 != 1 ? i10 != 2 ? null : "android.permission.RECORD_AUDIO" : "android.permission.CAMERA");
                BaseFormCommunicator.this.handlePermissionsDenied();
                return;
            }
            int i11 = c.f22799b[h5.a(d10).ordinal()];
            if (i11 == 1) {
                if (this.f22796a.contains("android.permission.CAMERA")) {
                    a5.b().a(activity, BaseFormCommunicator.this.mediaDataFromJS.e());
                }
            } else if (i11 == 2 && this.f22796a.contains("android.permission.RECORD_AUDIO")) {
                BaseFormCommunicator baseFormCommunicator = BaseFormCommunicator.this;
                a5 b10 = a5.b();
                BaseFormCommunicator baseFormCommunicator2 = BaseFormCommunicator.this;
                baseFormCommunicator.mediaData = b10.a(d10, baseFormCommunicator2.formId, baseFormCommunicator2.formData.b(), BaseFormCommunicator.this.mediaDataFromJS.c());
                BaseFormCommunicator baseFormCommunicator3 = BaseFormCommunicator.this;
                baseFormCommunicator3.handleResponse(baseFormCommunicator3.mediaData, a5.k.allowAudioPermission);
                BaseFormCommunicator.this.audioRecording = true;
            }
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22798a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f22799b;

        static {
            int[] iArr = new int[h5.values().length];
            f22799b = iArr;
            try {
                iArr[h5.video.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22799b[h5.audio.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[x4.values().length];
            f22798a = iArr2;
            try {
                iArr2[x4.select.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22798a[x4.end.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    class d extends t4 {
        d() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            z3.b("FormId: " + BaseFormCommunicator.this.formId + " ready");
            g2 g2Var = BaseFormCommunicator.this.listener;
            if (g2Var != null) {
                g2Var.onReady();
            }
        }
    }

    class e extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f22801a;

        e(String str) {
            this.f22801a = str;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            String str;
            if (c7.b().a(c7.a.SDK_STOPPED, false)) {
                str = "Feedback can’t be sent because of stop sdk";
            } else if (new k3().b()) {
                str = "Submit sdk was cancelled by sdk kill";
            } else {
                z3.e("FormId: " + BaseFormCommunicator.this.formId + " sendFeedbackToMobileSdk was called - feedbackData = " + this.f22801a);
                BaseFormCommunicator baseFormCommunicator = BaseFormCommunicator.this;
                if (baseFormCommunicator.mediaData != null) {
                    baseFormCommunicator.hasMediaData = true;
                }
                baseFormCommunicator.notifySendFeedback();
                r7.e().b(BaseFormCommunicator.this.formId);
                String str2 = this.f22801a;
                if (str2 != null && !str2.equals("undefined") && !this.f22801a.isEmpty()) {
                    try {
                        JSONObject jSONObject = new JSONObject(this.f22801a);
                        JSONObject jSONObject2 = new JSONObject();
                        if (jSONObject.has("uuid") && !jSONObject.isNull("uuid")) {
                            BaseFormCommunicator.this.feedbackClientCorrelationId = jSONObject.getString("uuid");
                            jSONObject2.put("uuid", j3.a((Object) BaseFormCommunicator.this.feedbackClientCorrelationId));
                        }
                        if (jSONObject.has("dynamicData") && !jSONObject.isNull("dynamicData")) {
                            jSONObject2.put("dynamicData", j3.a(jSONObject.getJSONObject("dynamicData")));
                        }
                        r4 f10 = r4.f();
                        c7.a aVar = c7.a.OCQ_USER_ID;
                        if (f10.a(aVar) != null && !r4.f().a(aVar).isEmpty()) {
                            jSONObject.put("cuid", r4.f().a(aVar));
                        }
                        BaseFormCommunicator.this.sendFeedbackPayloadAndUpdateRatingCollectors(jSONObject2);
                        BaseFormCommunicator.this.addMobileDeviceData(jSONObject);
                        BaseFormCommunicator.this.addFormMissingData(jSONObject);
                        BaseFormCommunicator.this.separateCustomParams(jSONObject);
                        jSONObject.put("appearanceMode", u7.c().a());
                        h2 h2Var = BaseFormCommunicator.this.formData;
                        if (h2Var != null && h2Var.getInviteData() != null) {
                            jSONObject.put("mobileInvitationType", BaseFormCommunicator.this.formData.getInviteData().getType());
                        }
                        BaseFormCommunicator baseFormCommunicator2 = BaseFormCommunicator.this;
                        String jSONObject3 = jSONObject.toString();
                        String string = jSONObject2.has("uuid") ? jSONObject2.getString("uuid") : null;
                        BaseFormCommunicator baseFormCommunicator3 = BaseFormCommunicator.this;
                        baseFormCommunicator2.sendFeedback(new a2(jSONObject3, string, baseFormCommunicator3.formId, baseFormCommunicator3.formTriggerType, System.currentTimeMillis(), 0));
                        BaseFormCommunicator baseFormCommunicator4 = BaseFormCommunicator.this;
                        c5 c5Var = baseFormCommunicator4.mediaData;
                        if (c5Var != null) {
                            if (baseFormCommunicator4.audioRecording) {
                                a5.b().a(BaseFormCommunicator.this.mediaData.e());
                                return;
                            }
                            c5Var.a(baseFormCommunicator4.feedbackClientCorrelationId);
                            n4 d10 = n4.d();
                            BaseFormCommunicator baseFormCommunicator5 = BaseFormCommunicator.this;
                            d10.a(baseFormCommunicator5.mediaData, baseFormCommunicator5.getMediaCapture(), Boolean.valueOf(BaseFormCommunicator.this.isPreviewApp()));
                            if (BaseFormCommunicator.this.isPreviewApp()) {
                                return;
                            }
                            AnalyticsBridge.getInstance().reportMediaCaptureCollectedEvent(BaseFormCommunicator.this.mediaData);
                            return;
                        }
                        return;
                    } catch (Exception e10) {
                        z3.c(e10.getMessage());
                        return;
                    }
                }
                str = "Submit feedback data - null";
            }
            z3.e(str);
        }
    }

    class f extends t4 {
        f() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            z3.e("FormId: " + BaseFormCommunicator.this.formId + " submitSuccess was called");
            BaseFormCommunicator.this.notifySendFeedback();
        }
    }

    class g extends t4 {
        g() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            g2 g2Var = BaseFormCommunicator.this.listener;
            if (g2Var != null) {
                g2Var.onClose();
                z3.e("FormId: " + BaseFormCommunicator.this.formId + " close was called");
            }
        }
    }

    class h implements y4<x4> {
        h() {
        }

        @Override // com.medallia.digital.mobilesdk.y4
        public void a(x4 x4Var) {
            BaseFormCommunicator.this.createMediaData();
        }
    }

    class i extends t4 {
        i() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            BaseFormCommunicator baseFormCommunicator = BaseFormCommunicator.this;
            a5 b10 = a5.b();
            BaseFormCommunicator baseFormCommunicator2 = BaseFormCommunicator.this;
            baseFormCommunicator.mediaData = b10.a(baseFormCommunicator2.mediaDataFromJS, baseFormCommunicator2.formData, baseFormCommunicator2.isPreviewApp());
            BaseFormCommunicator baseFormCommunicator3 = BaseFormCommunicator.this;
            if (baseFormCommunicator3.mediaData != null) {
                baseFormCommunicator3.handleResponse(null, a5.k.allowAudioPermission);
                BaseFormCommunicator.this.audioRecording = true;
            }
        }
    }

    class j implements y4<x4> {
        j() {
        }

        @Override // com.medallia.digital.mobilesdk.y4
        public void a(x4 x4Var) {
            try {
                BaseFormCommunicator baseFormCommunicator = BaseFormCommunicator.this;
                baseFormCommunicator.invokeJSResponse(baseFormCommunicator.uniqueFunctionResult, new JSONObject().put("response", x4Var));
                c5 c5Var = BaseFormCommunicator.this.mediaData;
                if (c5Var != null) {
                    e2.c(c5Var.e());
                    BaseFormCommunicator.this.mediaData = null;
                }
            } catch (JSONException e10) {
                z3.c("Message" + e10.getMessage());
            }
        }
    }

    class k extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ x4 f22808a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ y4 f22809b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ h2 f22810c;

        k(x4 x4Var, y4 y4Var, h2 h2Var) {
            this.f22808a = x4Var;
            this.f22809b = y4Var;
            this.f22810c = h2Var;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            a5.b().a(this.f22808a, this.f22809b, this.f22810c, BaseFormCommunicator.this.isPreviewApp());
        }
    }

    class l extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Intent f22812a;

        class a extends t4 {
            a() {
            }

            @Override // com.medallia.digital.mobilesdk.t4
            public void a() {
                a5.b().c();
            }
        }

        class b extends t4 {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f22815a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f22816b;

            class a implements y4<x4> {
                a() {
                }

                @Override // com.medallia.digital.mobilesdk.y4
                public void a(x4 x4Var) {
                    if (b.this.f22815a.equals(h5.upload.toString())) {
                        e2.c(b.this.f22816b);
                        a5.b().a((Activity) g4.c().d().getBaseContext());
                    } else {
                        e2.c(b.this.f22816b);
                        a5.b().a((Activity) g4.c().d().getBaseContext(), BaseFormCommunicator.this.mediaDataFromJS.e());
                    }
                }
            }

            b(String str, String str2) {
                this.f22815a = str;
                this.f22816b = str2;
            }

            @Override // com.medallia.digital.mobilesdk.t4
            public void a() {
                a5.b().a();
                BaseFormCommunicator baseFormCommunicator = BaseFormCommunicator.this;
                baseFormCommunicator.showCustomAlert(x4.videoTimeLimitation, baseFormCommunicator.formData, new a());
            }
        }

        l(Intent intent) {
            this.f22812a = intent;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            String uuid = UUID.randomUUID().toString();
            String d10 = BaseFormCommunicator.this.mediaDataFromJS.d();
            Intent intent = this.f22812a;
            if (intent == null || d10 == null || intent.getData() == null) {
                z3.c("Can not handle Video Media Capture");
                return;
            }
            BaseFormCommunicator.this.handler.postDelayed(new a(), 1L);
            try {
                boolean a10 = a5.b().a(this.f22812a.getData(), BaseFormCommunicator.this.unSupportedVideoFormats);
                String a11 = a5.b().a(this.f22812a.getData(), uuid, d10);
                if (a5.b().a(this.f22812a.getData(), BaseFormCommunicator.this.mediaDataFromJS.e())) {
                    BaseFormCommunicator.this.handler.postDelayed(new b(d10, a11), 500L);
                } else if (a11 != null) {
                    BaseFormCommunicator baseFormCommunicator = BaseFormCommunicator.this;
                    baseFormCommunicator.mediaData = new c5(uuid, null, a11, baseFormCommunicator.formId, baseFormCommunicator.formData.b(), h5.b(d10), System.currentTimeMillis(), BaseFormCommunicator.this.mediaDataFromJS.c(), 0);
                    BaseFormCommunicator baseFormCommunicator2 = BaseFormCommunicator.this;
                    baseFormCommunicator2.handleResponse(baseFormCommunicator2.mediaData, a10 ? a5.k.finishMediaRecording : a5.k.unSupportedMediaFormat);
                }
            } catch (Exception e10) {
                z3.c(e10.getMessage());
                BaseFormCommunicator.this.handleResponse(null, a5.k.finishMediaRecording);
            }
        }
    }

    public enum m {
        MOBILE_DEVICE_DATA("mobileDeviceData"),
        DEVICE_RESOLUTION("deviceResolution"),
        DEVICE_LOCALE("deviceLocale"),
        DEVICE_VENDOR("deviceVendor");


        /* renamed from: a, reason: collision with root package name */
        private final String f22824a;

        m(String str) {
            this.f22824a = str;
        }

        public String a() {
            return this.f22824a;
        }
    }

    public enum n {
        FORM_LANGUAGE("formLanguage");


        /* renamed from: a, reason: collision with root package name */
        private final String f22827a;

        n(String str) {
            this.f22827a = str;
        }

        public String a() {
            return this.f22827a;
        }
    }

    BaseFormCommunicator(h2 h2Var, g2 g2Var, FormTriggerType formTriggerType, FormViewType formViewType, x3 x3Var, boolean z10, Integer num) {
        this.listener = g2Var;
        this.formData = h2Var;
        if (h2Var != null) {
            this.formId = h2Var.getFormId();
        }
        this.formTriggerType = formTriggerType;
        this.formViewType = formViewType;
        this.localizationContract = x3Var;
        this.isFeedbackSubmitIndicatorEnabled = z10;
        this.textAreaLimit = num;
        q3.b().a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCustomAlert(x4 x4Var, h2 h2Var, y4<x4> y4Var) {
        v7.b().a().execute(new k(x4Var, y4Var, h2Var));
    }

    protected void addFormMissingData(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                h2 h2Var = this.formData;
                if (h2Var != null && h2Var.getFormLanguage() != null) {
                    jSONObject.put(n.FORM_LANGUAGE.a(), j3.a((Object) this.formData.getFormLanguage()));
                }
            } catch (Exception e10) {
                z3.b(e10.getMessage());
            }
        }
    }

    protected void addMobileDeviceData(JSONObject jSONObject) {
        try {
            m mVar = m.MOBILE_DEVICE_DATA;
            JSONObject jSONObject2 = (!jSONObject.has(mVar.a()) || jSONObject.isNull(mVar.a())) ? null : jSONObject.getJSONObject(mVar.a());
            if (jSONObject2 != null) {
                jSONObject2.put(m.DEVICE_RESOLUTION.a(), j3.a((Object) CollectorsInfrastructure.getInstance().getDeviceResolution()));
                jSONObject2.put(m.DEVICE_LOCALE.a(), j3.a((Object) CollectorsInfrastructure.getInstance().getLanguage()));
                jSONObject2.put(m.DEVICE_VENDOR.a(), j3.a((Object) CollectorsInfrastructure.getInstance().getDeviceVendor()));
                jSONObject.put(mVar.a(), jSONObject2);
            }
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    @JavascriptInterface
    public String asyncMediaAlertResponse(String str) {
        return asyncMediaResultResponse(str);
    }

    @JavascriptInterface
    public String asyncMediaCaptureResult(String str) {
        return asyncMediaResultResponse(str);
    }

    protected String asyncMediaResultResponse(String str) {
        JSONObject jSONObject = this.runAsyncResults.get(str);
        this.runAsyncResults.remove(str);
        a5.b().a();
        return jSONObject != null ? jSONObject.toString() : "";
    }

    protected void checkWhichPermissionsGranted(ArrayList<String> arrayList) {
        v7.b().a().execute(new b(arrayList));
    }

    @JavascriptInterface
    public void close() {
        v7.b().a().execute(new g());
    }

    protected void createMediaData() {
        v7.b().a().execute(new i());
    }

    @JavascriptInterface
    public String getCustomParams() {
        return getCustomParamsString();
    }

    abstract String getCustomParamsString();

    @JavascriptInterface
    public String getDeviceData() {
        return provideDeviceData();
    }

    protected boolean getHasMediaData() {
        return this.hasMediaData;
    }

    protected abstract z4 getMediaCapture();

    protected c5 getMediaData() {
        return this.mediaData;
    }

    @JavascriptInterface
    public String getProvisions() {
        return getProvisionsData();
    }

    abstract String getProvisionsData();

    @JavascriptInterface
    public String getSDKData() {
        return provideSdkData();
    }

    @JavascriptInterface
    public String getSecretToken() {
        com.medallia.digital.mobilesdk.b a10 = u2.c().a();
        z3.b("FormId: " + this.formId + " getSecretToken was called");
        if (a10 != null) {
            return a10.a();
        }
        return null;
    }

    @JavascriptInterface
    public int getTextAreaLimit() {
        return getTextAreaLimitInteger().intValue();
    }

    Integer getTextAreaLimitInteger() {
        return this.textAreaLimit;
    }

    protected void handlePermissionsDenied() {
        JSONObject jSONObject = new JSONObject();
        try {
            showCustomAlert(x4.permission, this.formData, null);
            jSONObject.put("action", a5.k.denyPermission.a());
            jSONObject.put("captureData", "");
            invokeJSResponse(this.uniqueFunctionResult, jSONObject);
            z3.e("No Permissions Granted - result: " + jSONObject);
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    void handleResponse(c5 c5Var, a5.k kVar) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        String b10 = getMediaCapture() == null ? "" : getMediaCapture().b();
        try {
            jSONObject.put("action", kVar.a());
            jSONObject.put("captureData", jSONObject2.put("path", c5Var != null ? c5Var.e() : "").put("mediaCaptureClientCorrelationId", c5Var != null ? c5Var.d() : "").put("llChannelId", b10));
            invokeJSResponse(this.uniqueFunctionResult, jSONObject);
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void handleStopAudioMediaCapture() {
        try {
            this.audioRecording = false;
            a5.b().d();
            handleResponse(this.mediaData, a5.k.finishMediaRecording);
        } catch (Exception e10) {
            z3.c("Failed to recording audio " + e10.getMessage());
            e2.c(this.mediaData.e());
            handleResponse(null, a5.k.allowAudioPermission);
        }
    }

    public void handleVideoMediaCapture(Intent intent) {
        v7.b().a().execute(new l(intent));
    }

    protected void invokeJSResponse(String str, JSONObject jSONObject) {
        try {
            jsResolve(str, true, jSONObject);
        } catch (Exception e10) {
            try {
                jsResolve(str, false, jSONObject.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, e10.toString()));
            } catch (JSONException unused) {
                z3.c(e10.getMessage());
            }
        }
    }

    protected abstract boolean isPreviewApp();

    protected void jsResolve(String str, boolean z10, JSONObject jSONObject) {
        this.runAsyncResults.put(str, jSONObject);
        this.listener.mediaCaptureResult("javascript:" + str + ".callback(" + z10 + ")");
    }

    @JavascriptInterface
    public void mediaCaptureDeleted(String str, String str2) {
        this.uniqueFunctionResult = str;
        try {
            e5 e5Var = new e5(new JSONObject(str2));
            this.mediaDataFromJS = e5Var;
            if (x4.valueOf(e5Var.a()) == x4.forceDelete) {
                e2.c(this.mediaData.e());
                this.mediaData = null;
            } else {
                showCustomAlert(x4.valueOf(this.mediaDataFromJS.a()), this.formData, new j());
            }
        } catch (Exception e10) {
            z3.c("Can not create response object " + e10.getMessage());
        }
    }

    @JavascriptInterface
    public void mediaCaptureSelected(String str, String str2) {
        z4 mediaCaptureConfiguration;
        this.uniqueFunctionResult = str;
        boolean a10 = u8.a();
        if (!isPreviewApp() && t0.c().a() != null && t0.c().a().getSdkConfiguration() != null) {
            boolean isRequestMediaCapturePermissions = t0.c().a().getSdkConfiguration().getMedalliaDigitalBrain() != null ? t0.c().a().getSdkConfiguration().getMedalliaDigitalBrain().isRequestMediaCapturePermissions() : true;
            if (t0.c().a().getSdkConfiguration().getMedalliaDigitalClientConfig() != null && (mediaCaptureConfiguration = t0.c().a().getSdkConfiguration().getMedalliaDigitalClientConfig().getMediaCaptureConfiguration()) != null) {
                this.unSupportedVideoFormats = mediaCaptureConfiguration.g();
            }
            if (!isRequestMediaCapturePermissions) {
                showCustomAlert(x4.permission, this.formData, null);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("action", a5.k.denyPermission.a());
                    jSONObject.put("captureData", "");
                    invokeJSResponse(this.uniqueFunctionResult, jSONObject);
                    z3.e("No Permissions Granted - result: " + jSONObject);
                    return;
                } catch (JSONException e10) {
                    z3.c(e10.getMessage());
                    return;
                }
            }
        }
        if (str2 == null || str2.equals("undefined") || str2.isEmpty()) {
            z3.e("Media Data is not valid");
            return;
        }
        z3.b("Media data: " + str2);
        try {
            e5 e5Var = new e5(new JSONObject(str2));
            this.mediaDataFromJS = e5Var;
            int i10 = c.f22798a[x4.valueOf(e5Var.a()).ordinal()];
            if (i10 == 1) {
                if (a10) {
                    showCustomAlert(x4.select, this.formData, new h());
                    return;
                } else {
                    createMediaData();
                    return;
                }
            }
            if (i10 != 2) {
                return;
            }
            if (this.audioRecording) {
                handleStopAudioMediaCapture();
            } else {
                handlePermissionsDenied();
            }
        } catch (Exception e11) {
            z3.c("Can not parse media data object " + e11.getMessage());
        }
    }

    abstract void notifySendFeedback();

    @Override // com.medallia.digital.mobilesdk.q3.h
    public void onBackground() {
        z3.e("From is in background");
        if (!this.audioRecording || this.mediaData == null) {
            return;
        }
        a5.b().a(this.mediaData.e());
    }

    @Override // com.medallia.digital.mobilesdk.q3.h
    public void onForeground() {
    }

    abstract String provideDeviceData();

    abstract String provideSdkData();

    @JavascriptInterface
    public void ready() {
        v7.b().a().execute(new d());
    }

    @JavascriptInterface
    public void sendErrorToMobileSdk(String str) {
        z3.c("Live Form Error: " + str);
    }

    abstract void sendFeedback(a2 a2Var);

    abstract void sendFeedbackPayloadAndUpdateRatingCollectors(JSONObject jSONObject);

    @JavascriptInterface
    public void sendFeedbackToMobileSdk(String str) {
        v7.b().a().execute(new e(str));
    }

    abstract void separateCustomParams(JSONObject jSONObject);

    protected void setListener(g2 g2Var) {
        this.listener = g2Var;
    }

    protected void showAccessibilityToastIfNeeded() {
        String str;
        x3 x3Var;
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) g4.c().b().getSystemService("accessibility");
            if (accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && this.isFeedbackSubmitIndicatorEnabled) {
                if (this.formData == null || (x3Var = this.localizationContract) == null) {
                    str = "Feedback Submitted Successfully";
                } else {
                    ResourceContract f10 = x3Var.f();
                    str = w3.d().a(f10 != null ? f10.getLocalUrl() : null, this.formData.getFormLanguage(), w3.c.SUBMIT, (w3.a) null);
                }
                if (this.formData != null) {
                    v7.b().c().execute(new a(str));
                }
            }
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    @JavascriptInterface
    public void submitFailed() {
        z3.e("FormId: " + this.formId + " submitFailed was called");
    }

    @JavascriptInterface
    public void submitPending() {
        submitPending(true);
    }

    @JavascriptInterface
    public void submitSuccess() {
        v7.b().a().execute(new f());
    }

    BaseFormCommunicator(String str, g2 g2Var, FormTriggerType formTriggerType, FormViewType formViewType, x3 x3Var, boolean z10, Integer num) {
        this.listener = g2Var;
        this.formId = str;
        this.formData = p2.f().c(str);
        this.formTriggerType = formTriggerType;
        this.formViewType = formViewType;
        this.localizationContract = x3Var;
        this.isFeedbackSubmitIndicatorEnabled = z10;
        this.textAreaLimit = num;
        q3.b().a(this);
    }

    @JavascriptInterface
    public void submitPending(boolean z10) {
        g2 g2Var;
        z3.e("FormId: " + this.formId + " submitPending was called - shouldClose = " + z10);
        if (z10 && (g2Var = this.listener) != null) {
            g2Var.onClose();
        }
        showAccessibilityToastIfNeeded();
    }
}
