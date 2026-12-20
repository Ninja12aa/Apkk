package com.medallia.digital.mobilesdk;

import android.content.Intent;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final J0 f23869a = new J0();

    public static final class a implements InterfaceC2532g3<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ G0 f23870a;

        public a(G0 g10) {
            this.f23870a = g10;
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 error) {
            Intrinsics.checkNotNullParameter(error, "error");
            J1.c(B.l.k("Submit feedback failed: ", error.getMessage()));
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            J1.e("Submit feedback sent successfully");
            Broadcasts.i.a(Broadcasts.i.a.submitFeedback);
            J0 j10 = J0.f23869a;
            String str2 = str == null ? "" : str;
            String strB = this.f23870a.b();
            String str3 = strB == null ? "" : strB;
            String formId = this.f23870a.getFormId();
            String str4 = formId == null ? "" : formId;
            FormTriggerType formTriggerTypeC = this.f23870a.c();
            Intrinsics.checkNotNullExpressionValue(formTriggerTypeC, "getFormTriggerType(...)");
            String strA = this.f23870a.a();
            j10.a(str2, str3, str4, formTriggerTypeC, strA == null ? "" : strA);
        }
    }

    public static final class b extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f23872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2622w2 f23873c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f23874d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f23875e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ p203md.n<JSONObject, String, FormTriggerType, Unit> f23876f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ FormTriggerType f23877g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ O0 f23878h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function2<JSONObject, String, Unit> f23879i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function1<G0, Unit> f23880j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f23881k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C2607t2 f23882l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f23883m;

        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, String str2, C2622w2 c2622w2, Function1<? super Boolean, Unit> function1, Function0<Unit> function0, p203md.n<? super JSONObject, ? super String, ? super FormTriggerType, Unit> nVar, FormTriggerType formTriggerType, O0 o10, Function2<? super JSONObject, ? super String, Unit> function2, Function1<? super G0, Unit> function3, boolean z10, C2607t2 c2607t2, boolean z11) {
            this.f23871a = str;
            this.f23872b = str2;
            this.f23873c = c2622w2;
            this.f23874d = function1;
            this.f23875e = function0;
            this.f23876f = nVar;
            this.f23877g = formTriggerType;
            this.f23878h = o10;
            this.f23879i = function2;
            this.f23880j = function3;
            this.f23881k = z10;
            this.f23882l = c2607t2;
            this.f23883m = z11;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() throws Throwable {
            String string;
            if (C2638z3.b().a(C2638z3.a.SDK_STOPPED, false)) {
                J1.e("Feedback can’t be sent because of stop sdk");
                return;
            }
            if (new C2611u1().a()) {
                J1.e("Submit sdk was cancelled by sdk kill");
                return;
            }
            J1.e(androidx.camera.camera2.pipe.internal.j.m("FormId: ", this.f23871a, " sendFeedbackToMobileSdk was called - feedbackData = ", this.f23872b));
            if (this.f23873c != null) {
                this.f23874d.invoke(Boolean.TRUE);
            }
            this.f23875e.invoke();
            O3.e().b(this.f23871a);
            String str = this.f23872b;
            if (str == null || str.equals("undefined") || this.f23872b.length() == 0) {
                J1.e("Submit feedback data - null");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(this.f23872b);
                JSONObject jSONObject2 = new JSONObject();
                if (!jSONObject.has("uuid") || jSONObject.isNull("uuid")) {
                    string = null;
                } else {
                    string = jSONObject.getString("uuid");
                    jSONObject2.put("uuid", C2606t1.a((Object) string));
                }
                if (jSONObject.has("dynamicData") && !jSONObject.isNull("dynamicData")) {
                    jSONObject2.put("dynamicData", C2606t1.a(jSONObject.getJSONObject("dynamicData")));
                }
                C2561l2 c2561l2C = C2561l2.c();
                C2638z3.a aVar = C2638z3.a.OCQ_USER_ID;
                if (c2561l2C.a(aVar) != null) {
                    String strA = C2561l2.c().a(aVar);
                    Intrinsics.checkNotNullExpressionValue(strA, "getValue(...)");
                    if (strA.length() > 0) {
                        jSONObject.put("cuid", C2561l2.c().a(aVar));
                    }
                }
                this.f23876f.a(jSONObject2, this.f23871a, this.f23877g);
                J0 j10 = J0.f23869a;
                j10.b(jSONObject);
                j10.a(jSONObject, this.f23878h);
                j10.a(jSONObject);
                this.f23879i.invoke(jSONObject, this.f23871a);
                jSONObject.put("appearanceMode", R3.c().a());
                O0 o10 = this.f23878h;
                if ((o10 != null ? o10.getInviteData() : null) != null) {
                    jSONObject.put("mobileInvitationType", this.f23878h.getInviteData().getType());
                }
                this.f23880j.invoke(new G0(jSONObject.toString(), jSONObject2.has("uuid") ? jSONObject2.getString("uuid") : null, this.f23871a, this.f23877g, System.currentTimeMillis(), 0));
                C2622w2 c2622w2 = this.f23873c;
                if (c2622w2 != null) {
                    if (this.f23881k) {
                        C2612u2.b().a(this.f23873c.e());
                        return;
                    }
                    c2622w2.a(string);
                    C2537h2.d().a(this.f23873c, this.f23882l, Boolean.valueOf(this.f23883m));
                    if (this.f23883m) {
                        return;
                    }
                    AnalyticsBridge.getInstance().reportMediaCaptureCollectedEvent(this.f23873c);
                }
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }
    }

    private J0() {
    }

    private final JSONArray a(String str) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObjectOptJSONObject2 = new JSONObject(str).optJSONObject("dynamicData");
            if (jSONObjectOptJSONObject2 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("pages")) == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                return null;
            }
            return jSONObjectOptJSONObject.optJSONArray("components");
        } catch (Exception unused) {
            J1.b("Failed to extract components from feedbackJson");
            return null;
        }
    }

    private final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C2603s3 c2603s3 = C2603s3.f25276a;
        String strF = c2603s3.f();
        if (strF != null) {
            jSONObject.put("leadId", strF);
        }
        String strG = c2603s3.g();
        if (strG != null) {
            jSONObject.put("screenName", strG);
        }
        if (jSONObject.length() > 0) {
            return jSONObject;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(JSONObject jSONObject) {
        C2603s3 c2603s3 = C2603s3.f25276a;
        if (c2603s3.m() && c2603s3.n() && jSONObject != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObjectA = a();
                if (jSONObjectA != null) {
                    jSONObject2.put("decibel", jSONObjectA);
                }
                JSONArray jSONArrayC = c();
                if (jSONArrayC != null) {
                    jSONObject2.put("recordedSessions", jSONArrayC);
                }
                JSONObject jSONObjectB = b();
                if (jSONObjectB != null) {
                    jSONObject2.put("mxo", jSONObjectB);
                }
                jSONObject.put("integrations", jSONObject2);
            } catch (Exception e10) {
                J1.b(e10.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(JSONObject jSONObject, O0 o10) {
        String formLanguage;
        if (jSONObject != null) {
            if (o10 != null) {
                try {
                    formLanguage = o10.getFormLanguage();
                } catch (Exception e10) {
                    J1.b(e10.getMessage());
                    return;
                }
            } else {
                formLanguage = null;
            }
            if (formLanguage == null) {
                return;
            }
            jSONObject.put(BaseFormCommunicator.m.FORM_LANGUAGE.b(), C2606t1.a((Object) o10.getFormLanguage()));
        }
    }

    private final JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C2603s3 c2603s3 = C2603s3.f25276a;
        String strJ = c2603s3.j();
        if (strJ != null) {
            jSONObject.put("tid", strJ);
        }
        String strI = c2603s3.i();
        if (strI != null) {
            jSONObject.put("interactionName", strI);
        }
        String strK = c2603s3.k();
        if (strK != null) {
            jSONObject.put("webviewUrl", strK);
        }
        if (jSONObject.length() > 0) {
            return jSONObject;
        }
        return null;
    }

    private final JSONArray c() throws JSONException {
        String strH = C2603s3.f25276a.h();
        if (strH == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sessionId", strH);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("integrationName", "decibelInsight");
        jSONObject2.put(Constants.PARAMETERS, jSONObject);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject2);
        return jSONArray;
    }

    private final void c(JSONObject jSONObject) {
        if (!jSONObject.has("components") || jSONObject.isNull("components")) {
            return;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("components");
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                if (jSONObject2.has(S0.f24292a) && jSONObject2.has("value") && FormCommunicator.NPS.equals(jSONObject2.getString(S0.f24292a)) && !jSONObject2.isNull("value")) {
                    try {
                        Intent intent = new Intent("com.medallia.digital.mobilesdk.NPSCollectorFilter");
                        intent.putExtra("com.medallia.digital.mobilesdk.NPSCollector", jSONObject2.getInt("value"));
                        C2543i2.a(S1.c().b()).a(intent);
                    } catch (Exception e10) {
                        J1.c(e10.getMessage());
                    }
                }
                if (jSONObject2.has("isCsat") && jSONObject2.has("value") && !jSONObject2.isNull("isCsat") && jSONObject2.getBoolean("isCsat") && !jSONObject2.isNull("value")) {
                    try {
                        Intent intent2 = new Intent("com.medallia.digital.mobilesdk.CSATCollectorFilter");
                        intent2.putExtra("com.medallia.digital.mobilesdk.CSATCollector", jSONObject2.getInt("value"));
                        C2543i2.a(S1.c().b()).a(intent2);
                    } catch (Exception e11) {
                        J1.c(e11.getMessage());
                    }
                }
            }
        } catch (Exception e12) {
            J1.c(e12.getMessage());
        }
    }

    @NotNull
    public final JSONObject a(@Nullable String str, @Nullable Boolean bool, @Nullable String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            J1.b("sdkVersion = " + str2);
            jSONObject.put("osVersion", C2606t1.a((Object) CollectorsInfrastructure.getInstance().getOSVersion()));
            jSONObject.put("sdkVersion", C2606t1.a((Object) str2));
            jSONObject.put("appVersion", C2606t1.a((Object) CollectorsInfrastructure.getInstance().getAppVersion()));
            jSONObject.put("osType", "Android");
            jSONObject.put("deviceId", C2606t1.a((Object) CollectorsInfrastructure.getInstance().getDeviceId()));
            jSONObject.put("deviceModel", C2606t1.a((Object) CollectorsInfrastructure.getInstance().getDeviceModel()));
            jSONObject.put("appId", C2606t1.a((Object) CollectorsInfrastructure.getInstance().getAppId()));
            J1.b("isDarkMode = " + bool);
            jSONObject.put("isDarkMode", bool);
            return jSONObject;
        } catch (JSONException e10) {
            J1.c(androidx.camera.camera2.pipe.internal.j.m("FormId: ", str, " failed to getDeviceDataJson ", e10.getMessage()));
            return jSONObject;
        }
    }

    public final void a(@NotNull G0 feedbackData) {
        Intrinsics.checkNotNullParameter(feedbackData, "feedbackData");
        C2555k2.f().a(feedbackData, new a(feedbackData));
    }

    public final void a(@NotNull String formId, @Nullable FormTriggerType formTriggerType, @Nullable FormViewType formViewType) {
        Intrinsics.checkNotNullParameter(formId, "formId");
        Intent intent = new Intent("com.medallia.digital.mobilesdk.LastSubmitTimestampCollectorFilter");
        intent.putExtra("com.medallia.digital.mobilesdk.LastSubmitTimestampCollector", System.currentTimeMillis());
        C2543i2.a(S1.c().b()).a(intent);
        Broadcasts.e.a(Broadcasts.e.a.formSubmitted, formId, formTriggerType, formViewType);
    }

    public final void a(@NotNull String formId, @Nullable FormTriggerType formTriggerType, @Nullable O0 o10, @Nullable String str, @Nullable C2622w2 c2622w2, boolean z10, @Nullable C2607t2 c2607t2, boolean z11, @NotNull Function0<Unit> notifySendFeedback, @NotNull p203md.n<? super JSONObject, ? super String, ? super FormTriggerType, Unit> sendFeedbackPayloadAndUpdateRatingCollectors, @NotNull Function2<? super JSONObject, ? super String, Unit> separateCustomParams, @NotNull Function1<? super G0, Unit> sendFeedback, @NotNull Function1<? super Boolean, Unit> notifyHasMediaData) {
        Intrinsics.checkNotNullParameter(formId, "formId");
        Intrinsics.checkNotNullParameter(notifySendFeedback, "notifySendFeedback");
        Intrinsics.checkNotNullParameter(sendFeedbackPayloadAndUpdateRatingCollectors, "sendFeedbackPayloadAndUpdateRatingCollectors");
        Intrinsics.checkNotNullParameter(separateCustomParams, "separateCustomParams");
        Intrinsics.checkNotNullParameter(sendFeedback, "sendFeedback");
        Intrinsics.checkNotNullParameter(notifyHasMediaData, "notifyHasMediaData");
        S3.b().a().execute(new b(formId, str, c2622w2, notifyHasMediaData, notifySendFeedback, sendFeedbackPayloadAndUpdateRatingCollectors, formTriggerType, o10, separateCustomParams, sendFeedback, z10, c2607t2, z11));
    }

    public final void a(@NotNull String feedbackUuid, @NotNull String ccid, @NotNull String formId, @NotNull FormTriggerType formTriggerType, @NotNull String feedbackJson) {
        Intrinsics.checkNotNullParameter(feedbackUuid, "feedbackUuid");
        Intrinsics.checkNotNullParameter(ccid, "ccid");
        Intrinsics.checkNotNullParameter(formId, "formId");
        Intrinsics.checkNotNullParameter(formTriggerType, "formTriggerType");
        Intrinsics.checkNotNullParameter(feedbackJson, "feedbackJson");
        JSONArray jSONArrayA = a(feedbackJson);
        C2603s3 c2603s3 = C2603s3.f25276a;
        if (c2603s3.m() && c2603s3.n()) {
            c2603s3.a(feedbackUuid, ccid, formId, formTriggerType.name(), jSONArrayA);
        }
    }

    public final void a(@NotNull JSONObject feedbackJsonObject, @NotNull String formId) {
        Intrinsics.checkNotNullParameter(feedbackJsonObject, "feedbackJsonObject");
        Intrinsics.checkNotNullParameter(formId, "formId");
        try {
            for (SDKConfigurationFormContract sDKConfigurationFormContract : V.c().a().getPropertyConfiguration().getForms()) {
                if (Intrinsics.a(sDKConfigurationFormContract.getFormId(), formId)) {
                    if (sDKConfigurationFormContract.getCustomParams() != null) {
                        JSONArray jSONArray = new JSONArray(C2606t1.e(sDKConfigurationFormContract.getCustomParams()));
                        HashMap map = new HashMap();
                        int length = jSONArray.length();
                        for (int i10 = 0; i10 < length; i10++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i10);
                            map.put(jSONObject.getString(S0.f24293b), jSONObject);
                        }
                        JSONArray jSONArray2 = new JSONArray();
                        Iterator<CustomParameter> it = CollectorsInfrastructure.getInstance().getCustomParameters().iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            CustomParameter next = it.next();
                            if (map.get(next.b()) != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put(S0.f24293b, next.b());
                                jSONObject2.put("value", next.c());
                                jSONArray2.put(jSONObject2);
                            }
                        }
                        JSONObject jSONObject3 = feedbackJsonObject.getJSONObject("dynamicData");
                        jSONObject3.put("customParams", jSONArray2);
                        feedbackJsonObject.put("dynamicData", jSONObject3);
                        return;
                    }
                    return;
                }
            }
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public final void a(@Nullable JSONObject jSONObject, @NotNull String formId, @Nullable FormTriggerType formTriggerType) {
        JSONObject jSONObjectA;
        Intrinsics.checkNotNullParameter(formId, "formId");
        try {
            if (jSONObject == null) {
                J1.f("feedbackContract is null");
                return;
            }
            JSONObject jSONObject2 = (!jSONObject.has("dynamicData") || jSONObject.isNull("dynamicData")) ? null : jSONObject.getJSONObject("dynamicData");
            if (jSONObject2 != null && jSONObject2.has("pages") && !jSONObject2.isNull("pages")) {
                if (!jSONObject.has("uuid") || jSONObject.isNull("uuid")) {
                    jSONObject.put("uuid", UUID.randomUUID().toString());
                }
                JSONArray jSONArray = new JSONArray();
                if (jSONObject2.has("pages") && !jSONObject2.isNull("pages")) {
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("pages");
                    int length = jSONArray2.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i10);
                        if (jSONObject3 != null && jSONObject3.has("components") && !jSONObject3.isNull("components")) {
                            JSONArray jSONArray3 = jSONObject3.getJSONArray("components");
                            int length2 = jSONArray3.length();
                            for (int i11 = 0; i11 < length2; i11++) {
                                jSONArray.put(jSONArray3.get(i11));
                            }
                        }
                    }
                }
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("components", C2606t1.a(jSONArray));
                String string = jSONObject.getString("uuid");
                if (V.c().a() == null || V.c().a().getSdkConfiguration() == null || V.c().a().getSdkConfiguration().getFormConfigurations() == null || (jSONObjectA = I0.a(jSONObject4, V.c().a().getSdkConfiguration().getFormConfigurations())) == null) {
                    return;
                }
                c(jSONObjectA);
                Broadcasts.e.a(Broadcasts.e.a.feedbackPayload, formId, formTriggerType, string, jSONObjectA.toString());
                C2603s3 c2603s3 = C2603s3.f25276a;
                if (c2603s3.m() && c2603s3.n()) {
                    Intrinsics.c(string);
                    c2603s3.a(string);
                    return;
                }
                return;
            }
            J1.f("dynamicData is null");
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public final void b(@NotNull JSONObject feedbackBody) {
        Intrinsics.checkNotNullParameter(feedbackBody, "feedbackBody");
        try {
            BaseFormCommunicator.l lVar = BaseFormCommunicator.l.MOBILE_DEVICE_DATA;
            JSONObject jSONObject = (!feedbackBody.has(lVar.b()) || feedbackBody.isNull(lVar.b())) ? null : feedbackBody.getJSONObject(lVar.b());
            if (jSONObject != null) {
                jSONObject.put(BaseFormCommunicator.l.DEVICE_RESOLUTION.b(), C2606t1.a((Object) CollectorsInfrastructure.getInstance().getDeviceResolution()));
                jSONObject.put(BaseFormCommunicator.l.DEVICE_LOCALE.b(), C2606t1.a((Object) CollectorsInfrastructure.getInstance().getLanguage()));
                jSONObject.put(BaseFormCommunicator.l.DEVICE_VENDOR.b(), C2606t1.a((Object) CollectorsInfrastructure.getInstance().getDeviceVendor()));
                feedbackBody.put(lVar.b(), jSONObject);
            }
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }
}
