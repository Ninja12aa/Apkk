package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.accessibility.AccessibilityManager;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseFormCommunicator implements A1.h {
    public static final String DEFAULT_FONT_SCALE = "1.0";
    static final int DELAY = 500;
    O0 formData;
    String formId;
    FormTriggerType formTriggerType;
    FormViewType formViewType;
    private final boolean isFeedbackSubmitIndicatorEnabled;
    N0 listener;
    H1 localizationContract;
    C2622w2 mediaData;
    C2632y2 mediaDataFromJS;
    private final Integer textAreaLimit;
    ArrayList<String> unSupportedVideoFormats;
    Map<String, JSONObject> runAsyncResults = new ConcurrentHashMap();
    String uniqueFunctionResult = null;
    String feedbackClientCorrelationId = null;
    boolean audioRecording = false;
    boolean hasMediaData = false;
    final Handler handler = new Handler(Looper.getMainLooper());

    public class a extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f23196a;

        public a(ArrayList arrayList) {
            this.f23196a = arrayList;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            J1.e("List of Permissions Granted : " + this.f23196a);
            Activity activity = (Activity) S1.c().d().getBaseContext();
            String strD = BaseFormCommunicator.this.mediaDataFromJS.d();
            String str = "android.permission.CAMERA";
            if (this.f23196a.isEmpty() || strD == null) {
                int i10 = b.f23199b[B2.a(strD).ordinal()];
                if (i10 != 1) {
                    str = i10 != 2 ? null : "android.permission.RECORD_AUDIO";
                }
                C2612u2.b().b(str);
                BaseFormCommunicator.this.handlePermissionsDenied();
                return;
            }
            int i11 = b.f23199b[B2.a(strD).ordinal()];
            if (i11 == 1) {
                if (this.f23196a.contains("android.permission.CAMERA")) {
                    C2612u2.b().a(activity, BaseFormCommunicator.this.mediaDataFromJS.e());
                }
            } else if (i11 == 2 && this.f23196a.contains("android.permission.RECORD_AUDIO")) {
                BaseFormCommunicator baseFormCommunicator = BaseFormCommunicator.this;
                C2612u2 c2612u2B = C2612u2.b();
                BaseFormCommunicator baseFormCommunicator2 = BaseFormCommunicator.this;
                baseFormCommunicator.mediaData = c2612u2B.a(strD, baseFormCommunicator2.formId, baseFormCommunicator2.formData.b(), BaseFormCommunicator.this.mediaDataFromJS.c());
                BaseFormCommunicator baseFormCommunicator3 = BaseFormCommunicator.this;
                baseFormCommunicator3.handleResponse(baseFormCommunicator3.mediaData, C2612u2.k.allowAudioPermission);
                BaseFormCommunicator.this.audioRecording = true;
            }
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f23199b;

        static {
            int[] iArr = new int[B2.values().length];
            f23199b = iArr;
            try {
                iArr[B2.video.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23199b[B2.audio.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC2597r2.values().length];
            f23198a = iArr2;
            try {
                iArr2[EnumC2597r2.select.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23198a[EnumC2597r2.end.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class c extends RunnableC2573n2 {
        public c() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            J1.b(p246p8.a.h(BaseFormCommunicator.this.formId, " ready", new StringBuilder("FormId: ")));
            N0 n10 = BaseFormCommunicator.this.listener;
            if (n10 != null) {
                n10.onReady();
            }
        }
    }

    public class d extends RunnableC2573n2 {
        public d() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            J1.e(p246p8.a.h(BaseFormCommunicator.this.formId, " submitSuccess was called", new StringBuilder("FormId: ")));
            BaseFormCommunicator.this.notifySendFeedback();
        }
    }

    public class e extends RunnableC2573n2 {
        public e() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            N0 n10 = BaseFormCommunicator.this.listener;
            if (n10 != null) {
                n10.onClose();
                J1.e(p246p8.a.h(BaseFormCommunicator.this.formId, " close was called", new StringBuilder("FormId: ")));
            }
        }
    }

    public class f implements InterfaceC2602s2<EnumC2597r2> {
        public f() {
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2602s2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(EnumC2597r2 enumC2597r2) {
            BaseFormCommunicator.this.createMediaData();
        }
    }

    public class g extends RunnableC2573n2 {
        public g() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            BaseFormCommunicator baseFormCommunicator = BaseFormCommunicator.this;
            C2612u2 c2612u2B = C2612u2.b();
            BaseFormCommunicator baseFormCommunicator2 = BaseFormCommunicator.this;
            baseFormCommunicator.mediaData = c2612u2B.a(baseFormCommunicator2.mediaDataFromJS, baseFormCommunicator2.formData, baseFormCommunicator2.isPreviewApp());
            BaseFormCommunicator baseFormCommunicator3 = BaseFormCommunicator.this;
            if (baseFormCommunicator3.mediaData != null) {
                baseFormCommunicator3.handleResponse(null, C2612u2.k.allowAudioPermission);
                BaseFormCommunicator.this.audioRecording = true;
            }
        }
    }

    public class h implements InterfaceC2602s2<EnumC2597r2> {
        public h() {
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2602s2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(EnumC2597r2 enumC2597r2) {
            try {
                BaseFormCommunicator baseFormCommunicator = BaseFormCommunicator.this;
                baseFormCommunicator.invokeJSResponse(baseFormCommunicator.uniqueFunctionResult, new JSONObject().put("response", enumC2597r2));
                C2622w2 c2622w2 = BaseFormCommunicator.this.mediaData;
                if (c2622w2 != null) {
                    L0.c(c2622w2.e());
                    BaseFormCommunicator.this.mediaData = null;
                }
            } catch (JSONException e10) {
                J1.c("Message" + e10.getMessage());
            }
        }
    }

    public class i extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ EnumC2597r2 f23206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC2602s2 f23207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ O0 f23208c;

        public i(EnumC2597r2 enumC2597r2, InterfaceC2602s2 interfaceC2602s2, O0 o10) {
            this.f23206a = enumC2597r2;
            this.f23207b = interfaceC2602s2;
            this.f23208c = o10;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            C2612u2.b().a(this.f23206a, this.f23207b, this.f23208c, BaseFormCommunicator.this.isPreviewApp());
        }
    }

    public class j extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Intent f23210a;

        public class a extends RunnableC2573n2 {
            public a() {
            }

            @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
            public void a() {
                C2612u2.b().c();
            }
        }

        public class b extends RunnableC2573n2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f23213a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f23214b;

            public class a implements InterfaceC2602s2<EnumC2597r2> {
                public a() {
                }

                @Override // com.medallia.digital.mobilesdk.InterfaceC2602s2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(EnumC2597r2 enumC2597r2) {
                    if (b.this.f23213a.equals(B2.upload.toString())) {
                        L0.c(b.this.f23214b);
                        C2612u2.b().a((Activity) S1.c().d().getBaseContext());
                    } else {
                        L0.c(b.this.f23214b);
                        C2612u2.b().a((Activity) S1.c().d().getBaseContext(), BaseFormCommunicator.this.mediaDataFromJS.e());
                    }
                }
            }

            public b(String str, String str2) {
                this.f23213a = str;
                this.f23214b = str2;
            }

            @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
            public void a() {
                C2612u2.b().a();
                BaseFormCommunicator baseFormCommunicator = BaseFormCommunicator.this;
                baseFormCommunicator.showCustomAlert(EnumC2597r2.videoTimeLimitation, baseFormCommunicator.formData, new a());
            }
        }

        public j(Intent intent) {
            this.f23210a = intent;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            String string = UUID.randomUUID().toString();
            String strD = BaseFormCommunicator.this.mediaDataFromJS.d();
            Intent intent = this.f23210a;
            if (intent == null || strD == null || intent.getData() == null) {
                J1.c("Can not handle Video Media Capture");
                return;
            }
            BaseFormCommunicator.this.handler.postDelayed(new a(), 1L);
            try {
                boolean zA = C2612u2.b().a(this.f23210a.getData(), BaseFormCommunicator.this.unSupportedVideoFormats);
                String strA = C2612u2.b().a(this.f23210a.getData(), string, strD);
                if (C2612u2.b().a(this.f23210a.getData(), BaseFormCommunicator.this.mediaDataFromJS.e())) {
                    BaseFormCommunicator.this.handler.postDelayed(new b(strD, strA), 500L);
                } else if (strA != null) {
                    BaseFormCommunicator baseFormCommunicator = BaseFormCommunicator.this;
                    baseFormCommunicator.mediaData = new C2622w2(string, null, strA, baseFormCommunicator.formId, baseFormCommunicator.formData.b(), B2.b(strD), System.currentTimeMillis(), BaseFormCommunicator.this.mediaDataFromJS.c(), 0);
                    BaseFormCommunicator baseFormCommunicator2 = BaseFormCommunicator.this;
                    baseFormCommunicator2.handleResponse(baseFormCommunicator2.mediaData, zA ? C2612u2.k.finishMediaRecording : C2612u2.k.unSupportedMediaFormat);
                }
            } catch (Exception e10) {
                J1.c(e10.getMessage());
                BaseFormCommunicator.this.handleResponse(null, C2612u2.k.finishMediaRecording);
            }
        }
    }

    public class k extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23217a;

        public k(String str) {
            this.f23217a = str;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            Toast.makeText(S1.c().b(), this.f23217a, 0).show();
        }
    }

    public enum l {
        MOBILE_DEVICE_DATA("mobileDeviceData"),
        DEVICE_RESOLUTION("deviceResolution"),
        DEVICE_LOCALE("deviceLocale"),
        DEVICE_VENDOR("deviceVendor");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f23224a;

        l(String str) {
            this.f23224a = str;
        }

        public String b() {
            return this.f23224a;
        }
    }

    public enum m {
        FORM_LANGUAGE("formLanguage");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f23227a;

        m(String str) {
            this.f23227a = str;
        }

        public String b() {
            return this.f23227a;
        }
    }

    public BaseFormCommunicator(O0 o10, N0 n10, FormTriggerType formTriggerType, FormViewType formViewType, H1 h10, boolean z10, Integer num) {
        this.listener = n10;
        this.formData = o10;
        if (o10 != null) {
            this.formId = o10.getFormId();
        }
        this.formTriggerType = formTriggerType;
        this.formViewType = formViewType;
        this.localizationContract = h10;
        this.isFeedbackSubmitIndicatorEnabled = z10;
        this.textAreaLimit = num;
        A1.b().a(this);
    }

    public BaseFormCommunicator(String str, N0 n10, FormTriggerType formTriggerType, FormViewType formViewType, H1 h10, boolean z10, Integer num) {
        this.listener = n10;
        this.formId = str;
        this.formData = X0.e().c(str);
        this.formTriggerType = formTriggerType;
        this.formViewType = formViewType;
        this.localizationContract = h10;
        this.isFeedbackSubmitIndicatorEnabled = z10;
        this.textAreaLimit = num;
        A1.b().a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$sendFeedbackToMobileSdk$0() {
        notifySendFeedback();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$sendFeedbackToMobileSdk$1(JSONObject jSONObject, String str, FormTriggerType formTriggerType) {
        sendFeedbackPayloadAndUpdateRatingCollectors(jSONObject);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$sendFeedbackToMobileSdk$2(JSONObject jSONObject, String str) {
        separateCustomParams(jSONObject);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$sendFeedbackToMobileSdk$3(G0 g10) {
        sendFeedback(g10);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$sendFeedbackToMobileSdk$4(Boolean bool) {
        this.hasMediaData = bool.booleanValue();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCustomAlert(EnumC2597r2 enumC2597r2, O0 o10, InterfaceC2602s2<EnumC2597r2> interfaceC2602s2) {
        S3.b().a().execute(new i(enumC2597r2, interfaceC2602s2, o10));
    }

    @JavascriptInterface
    public String asyncMediaAlertResponse(String str) {
        return asyncMediaResultResponse(str);
    }

    @JavascriptInterface
    public String asyncMediaCaptureResult(String str) {
        return asyncMediaResultResponse(str);
    }

    public String asyncMediaResultResponse(String str) {
        JSONObject jSONObject = this.runAsyncResults.get(str);
        this.runAsyncResults.remove(str);
        C2612u2.b().a();
        return jSONObject != null ? jSONObject.toString() : "";
    }

    public void checkWhichPermissionsGranted(ArrayList<String> arrayList) {
        S3.b().a().execute(new a(arrayList));
    }

    @JavascriptInterface
    public void close() {
        S3.b().a().execute(new e());
    }

    public void createMediaData() {
        S3.b().a().execute(new g());
    }

    @JavascriptInterface
    public String getCustomParams() {
        return getCustomParamsString();
    }

    public abstract String getCustomParamsString();

    @JavascriptInterface
    public String getDeviceData() {
        String strProvideDeviceData = provideDeviceData();
        J1.b(Dc.a.m(new StringBuilder("FormId: "), this.formId, " getDeviceData was called ", strProvideDeviceData));
        return strProvideDeviceData;
    }

    @JavascriptInterface
    public String getFontScale() {
        if (S1.c().b() == null || S1.c().b().getResources() == null || S1.c().b().getResources().getConfiguration() == null) {
            J1.e("can't get font scale - returning default value 1.0");
            return DEFAULT_FONT_SCALE;
        }
        J1.e("font scale: " + S1.c().b().getResources().getConfiguration().fontScale);
        return String.valueOf(S1.c().b().getResources().getConfiguration().fontScale);
    }

    public boolean getHasMediaData() {
        return this.hasMediaData;
    }

    public abstract C2607t2 getMediaCapture();

    public C2622w2 getMediaData() {
        return this.mediaData;
    }

    @JavascriptInterface
    public String getProvisions() {
        return getProvisionsData();
    }

    public abstract String getProvisionsData();

    @JavascriptInterface
    public String getSDKData() {
        return provideSdkData();
    }

    @JavascriptInterface
    public String getSecretToken() {
        C2498b c2498bA = C2518e1.c().a();
        J1.b(p246p8.a.h(this.formId, " getSecretToken was called", new StringBuilder("FormId: ")));
        if (c2498bA != null) {
            return c2498bA.a();
        }
        return null;
    }

    @JavascriptInterface
    public String getTextAreaLimit() {
        return String.valueOf(getTextAreaLimitInteger());
    }

    public Integer getTextAreaLimitInteger() {
        return this.textAreaLimit;
    }

    public void handlePermissionsDenied() {
        JSONObject jSONObject = new JSONObject();
        try {
            showCustomAlert(EnumC2597r2.permission, this.formData, null);
            jSONObject.put("action", C2612u2.k.denyPermission.b());
            jSONObject.put("captureData", "");
            invokeJSResponse(this.uniqueFunctionResult, jSONObject);
            J1.e("No Permissions Granted - result: " + jSONObject);
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public void handleResponse(C2622w2 c2622w2, C2612u2.k kVar) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        String strB = getMediaCapture() == null ? "" : getMediaCapture().b();
        try {
            jSONObject.put("action", kVar.b());
            jSONObject.put("captureData", jSONObject2.put("path", c2622w2 != null ? c2622w2.e() : "").put("mediaCaptureClientCorrelationId", c2622w2 != null ? c2622w2.d() : "").put("llChannelId", strB));
            invokeJSResponse(this.uniqueFunctionResult, jSONObject);
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public void handleStopAudioMediaCapture() {
        try {
            this.audioRecording = false;
            C2612u2.b().d();
            handleResponse(this.mediaData, C2612u2.k.finishMediaRecording);
        } catch (Exception e10) {
            J1.c(android.support.v4.media.session.c.i(e10, new StringBuilder("Failed to recording audio ")));
            L0.c(this.mediaData.e());
            handleResponse(null, C2612u2.k.allowAudioPermission);
        }
    }

    public void handleVideoMediaCapture(Intent intent) {
        S3.b().a().execute(new j(intent));
    }

    public void invokeJSResponse(String str, JSONObject jSONObject) {
        try {
            jsResolve(str, true, jSONObject);
        } catch (Exception e10) {
            try {
                jsResolve(str, false, jSONObject.put("error", e10.toString()));
            } catch (JSONException unused) {
                J1.c(e10.getMessage());
            }
        }
    }

    public abstract boolean isDarkMode();

    public abstract boolean isPreviewApp();

    public void jsResolve(String str, boolean z10, JSONObject jSONObject) {
        this.runAsyncResults.put(str, jSONObject);
        this.listener.mediaCaptureResult("javascript:" + str + ".callback(" + z10 + ")");
    }

    @JavascriptInterface
    public void mediaCaptureDeleted(String str, String str2) {
        this.uniqueFunctionResult = str;
        try {
            C2632y2 c2632y2 = new C2632y2(new JSONObject(str2));
            this.mediaDataFromJS = c2632y2;
            if (EnumC2597r2.valueOf(c2632y2.a()) != EnumC2597r2.forceDelete) {
                showCustomAlert(EnumC2597r2.valueOf(this.mediaDataFromJS.a()), this.formData, new h());
            } else {
                L0.c(this.mediaData.e());
                this.mediaData = null;
            }
        } catch (Exception e10) {
            J1.c(android.support.v4.media.session.c.i(e10, new StringBuilder("Can not create response object ")));
        }
    }

    @JavascriptInterface
    public void mediaCaptureSelected(String str, String str2) {
        boolean zIsRequestMediaCapturePermissions;
        C2607t2 mediaCaptureConfiguration;
        this.uniqueFunctionResult = str;
        boolean zA = r4.a();
        if (isPreviewApp() || V.c().a() == null || V.c().a().getSdkConfiguration() == null) {
            zIsRequestMediaCapturePermissions = true;
        } else {
            zIsRequestMediaCapturePermissions = V.c().a().getSdkConfiguration().getMedalliaDigitalBrain() != null ? V.c().a().getSdkConfiguration().getMedalliaDigitalBrain().isRequestMediaCapturePermissions() : true;
            if (V.c().a().getSdkConfiguration().getMedalliaDigitalClientConfig() != null && (mediaCaptureConfiguration = V.c().a().getSdkConfiguration().getMedalliaDigitalClientConfig().getMediaCaptureConfiguration()) != null) {
                this.unSupportedVideoFormats = mediaCaptureConfiguration.g();
            }
        }
        if (!zIsRequestMediaCapturePermissions) {
            showCustomAlert(EnumC2597r2.permission, this.formData, null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("action", C2612u2.k.denyPermission.b());
                jSONObject.put("captureData", "");
                invokeJSResponse(this.uniqueFunctionResult, jSONObject);
                J1.e("No Permissions Granted - result: " + jSONObject);
                return;
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
                return;
            }
        }
        if (str2 == null || str2.equals("undefined") || str2.isEmpty()) {
            J1.e("Media Data is not valid");
            return;
        }
        J1.b("Media data: ".concat(str2));
        try {
            C2632y2 c2632y2 = new C2632y2(new JSONObject(str2));
            this.mediaDataFromJS = c2632y2;
            int i10 = b.f23198a[EnumC2597r2.valueOf(c2632y2.a()).ordinal()];
            if (i10 == 1) {
                if (zA) {
                    showCustomAlert(EnumC2597r2.select, this.formData, new f());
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
            J1.c(android.support.v4.media.session.c.i(e11, new StringBuilder("Can not parse media data object ")));
        }
    }

    public abstract void notifySendFeedback();

    @Override // com.medallia.digital.mobilesdk.A1.h
    public void onBackground() {
        J1.e("From is in background");
        if (!this.audioRecording || this.mediaData == null) {
            return;
        }
        C2612u2.b().a(this.mediaData.e());
    }

    @Override // com.medallia.digital.mobilesdk.A1.h
    public void onForeground() {
    }

    public abstract String provideDeviceData();

    public abstract String provideSdkData();

    @JavascriptInterface
    public void ready() {
        S3.b().a().execute(new c());
    }

    @JavascriptInterface
    public void sendErrorToMobileSdk(String str) {
        J1.c(B.l.k("Live Form Error: ", str));
    }

    public abstract void sendFeedback(G0 g10);

    public abstract void sendFeedbackPayloadAndUpdateRatingCollectors(JSONObject jSONObject);

    @JavascriptInterface
    public void sendFeedbackToMobileSdk(String str) {
        J0.f23869a.a(this.formId, this.formTriggerType, this.formData, str, this.mediaData, this.audioRecording, getMediaCapture(), isPreviewApp(), new Q4(this, 4), new Ce.f(this, 1), new Function2() { // from class: com.medallia.digital.mobilesdk.v4
            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return this.f25385a.lambda$sendFeedbackToMobileSdk$2((JSONObject) obj, (String) obj2);
            }
        }, new Function1() { // from class: com.medallia.digital.mobilesdk.w4
            @Override // p174kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f25403a.lambda$sendFeedbackToMobileSdk$3((G0) obj);
            }
        }, new D7.b(this, 9));
    }

    public abstract void separateCustomParams(JSONObject jSONObject);

    public void setListener(N0 n10) {
        this.listener = n10;
    }

    public void showAccessibilityToastIfNeeded() {
        H1 h10;
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) S1.c().b().getSystemService("accessibility");
            if (accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && this.isFeedbackSubmitIndicatorEnabled) {
                String strA = "Feedback Submitted Successfully";
                if (this.formData != null && (h10 = this.localizationContract) != null) {
                    ResourceContract resourceContractF = h10.f();
                    strA = G1.e().a(resourceContractF != null ? resourceContractF.getLocalUrl() : null, this.formData.getFormLanguage(), G1.c.SUBMIT, (G1.a) null);
                }
                if (this.formData != null) {
                    S3.b().c().execute(new k(strA));
                }
            }
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    @JavascriptInterface
    public void submitFailed() {
        J1.e(p246p8.a.h(this.formId, " submitFailed was called", new StringBuilder("FormId: ")));
    }

    @JavascriptInterface
    public void submitPending() {
        submitPending(true);
    }

    @JavascriptInterface
    public void submitPending(boolean z10) {
        N0 n10;
        J1.e("FormId: " + this.formId + " submitPending was called - shouldClose = " + z10);
        if (z10 && (n10 = this.listener) != null) {
            n10.onClose();
        }
        showAccessibilityToastIfNeeded();
    }

    @JavascriptInterface
    public void submitSuccess() {
        S3.b().a().execute(new d());
    }
}
