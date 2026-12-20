package com.medallia.digital.mobilesdk;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class FormCommunicatorPreviews extends BaseFormCommunicator {
    private final K clientRequestData;
    private final String customParams;
    private final String features;
    private final C2607t2 mediaCaptureConfiguration;
    private final String provisions;
    private final String token;

    public class a implements InterfaceC2532g3<String> {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
        }
    }

    public FormCommunicatorPreviews(O0 o10, H1 h10, V0 v10, N0 n10, C2607t2 c2607t2, boolean z10, Integer num) {
        super(o10, n10, (FormTriggerType) null, (FormViewType) null, h10, z10, num);
        this.clientRequestData = new K(v10.d());
        this.token = v10.e();
        this.provisions = v10.c();
        this.customParams = v10.a();
        this.mediaCaptureConfiguration = c2607t2;
        this.features = v10.b();
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public String getCustomParamsString() {
        return this.customParams;
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public C2607t2 getMediaCapture() {
        return this.mediaCaptureConfiguration;
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public String getProvisionsData() {
        return this.provisions;
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public boolean isDarkMode() {
        O0 o10 = this.formData;
        if (o10 == null || !o10.isDarkModeEnabled()) {
            return false;
        }
        return MDAppearanceMode.dark.equals(this.formData.d());
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public boolean isPreviewApp() {
        return true;
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public void notifySendFeedback() {
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public String provideDeviceData() {
        return J0.f23869a.a(this.formId, Boolean.valueOf(isDarkMode()), "4.11.3").toString();
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public String provideSdkData() {
        return this.features;
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public void sendFeedback(G0 g10) {
        Broadcasts.e.a(Broadcasts.e.a.formSubmitted, this.formId);
        new D3(C2555k2.f().h(), this.clientRequestData, g10, Boolean.TRUE, this.token, new a()).c();
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public void sendFeedbackPayloadAndUpdateRatingCollectors(JSONObject jSONObject) {
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public void separateCustomParams(JSONObject jSONObject) {
        try {
            if (getCustomParams() != null) {
                JSONObject jSONObject2 = new JSONObject(getCustomParams());
                JSONArray jSONArray = new JSONArray();
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(S0.f24293b, next);
                        jSONObject3.put("value", jSONObject2.get(next));
                        jSONArray.put(jSONObject3);
                    }
                }
                JSONObject jSONObject4 = jSONObject.getJSONObject("dynamicData");
                jSONObject4.put("customParams", jSONArray);
                jSONObject.put("dynamicData", jSONObject4);
            }
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }
}
