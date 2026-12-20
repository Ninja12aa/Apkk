package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.Broadcasts;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class FormCommunicatorPreviews extends BaseFormCommunicator {
    private final l0 clientRequestData;
    private final String customParams;
    private final String features;
    private final z4 mediaCaptureConfiguration;
    private final String provisions;
    private final String token;

    FormCommunicatorPreviews(h2 h2Var, x3 x3Var, m2 m2Var, g2 g2Var, z4 z4Var, boolean z10, Integer num) {
        super(h2Var, g2Var, (FormTriggerType) null, (FormViewType) null, x3Var, z10, num);
        this.clientRequestData = new l0(m2Var.d());
        this.token = m2Var.e();
        this.provisions = m2Var.c();
        this.customParams = m2Var.a();
        this.mediaCaptureConfiguration = z4Var;
        this.features = m2Var.b();
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    String getCustomParamsString() {
        return this.customParams;
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    protected z4 getMediaCapture() {
        return this.mediaCaptureConfiguration;
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    String getProvisionsData() {
        return this.provisions;
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    protected boolean isPreviewApp() {
        return true;
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    void notifySendFeedback() {
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    String provideDeviceData() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("osVersion", j3.a((Object) CollectorsInfrastructure.getInstance().getOSVersion()));
            jSONObject.put("sdkVersion", j3.a((Object) "4.4.0"));
            jSONObject.put("appVersion", j3.a((Object) CollectorsInfrastructure.getInstance().getAppVersion()));
            jSONObject.put("osType", "Android");
            jSONObject.put("deviceId", j3.a((Object) CollectorsInfrastructure.getInstance().getDeviceId()));
            jSONObject.put("deviceModel", j3.a((Object) CollectorsInfrastructure.getInstance().getDeviceModel()));
            jSONObject.put("appId", j3.a((Object) CollectorsInfrastructure.getInstance().getAppId()));
        } catch (JSONException e10) {
            z3.c("FormId: " + this.formId + " failed to getDeviceData " + e10.getMessage());
        }
        String jSONObject2 = jSONObject.toString();
        z3.b("FormId: " + this.formId + " getDeviceData was called " + jSONObject2);
        return jSONObject2;
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    String provideSdkData() {
        return this.features;
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    void sendFeedback(a2 a2Var) {
        Broadcasts.d.a(Broadcasts.d.a.formSubmitted, this.formId);
        new f7(q4.h().j(), this.clientRequestData, a2Var, Boolean.TRUE, this.token, new a()).c();
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    protected void sendFeedbackPayloadAndUpdateRatingCollectors(JSONObject jSONObject) {
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    void separateCustomParams(JSONObject jSONObject) {
    }

    class a implements m6<Void> {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(Void r12) {
        }
    }
}
