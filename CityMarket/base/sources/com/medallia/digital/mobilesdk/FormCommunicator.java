package com.medallia.digital.mobilesdk;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class FormCommunicator extends BaseFormCommunicator {
    public static final String NPS = "nps";

    public FormCommunicator(String str, N0 n10, FormTriggerType formTriggerType, FormViewType formViewType, H1 h10, boolean z10, Integer num) {
        super(str, n10, formTriggerType, formViewType, h10, z10, num);
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public String getCustomParamsString() {
        JSONObject jSONObject = new JSONObject();
        ArrayList<CustomParameter> customParameters = CollectorsInfrastructure.getInstance().getCustomParameters();
        if (customParameters != null) {
            try {
                int size = customParameters.size();
                int i10 = 0;
                while (i10 < size) {
                    CustomParameter customParameter = customParameters.get(i10);
                    i10++;
                    CustomParameter customParameter2 = customParameter;
                    jSONObject.put(customParameter2.b(), C2606t1.a((Object) String.valueOf(customParameter2.c())));
                }
            } catch (Exception e10) {
                J1.c("FormId: " + this.formId + " failed to getCustomParams " + e10.getMessage());
            }
        }
        String string = jSONObject.toString();
        J1.b(Dc.a.m(new StringBuilder("FormId: "), this.formId, " getCustomParams was called ", string));
        return string;
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public C2607t2 getMediaCapture() {
        if (V.c().a() == null || V.c().a().getSdkConfiguration() == null || V.c().a().getSdkConfiguration().getMedalliaDigitalClientConfig() == null || V.c().a().sdkConfiguration.getMedalliaDigitalClientConfig().getMediaCaptureConfiguration() == null) {
            return null;
        }
        return V.c().a().sdkConfiguration.getMedalliaDigitalClientConfig().getMediaCaptureConfiguration();
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public String getProvisionsData() {
        HashMap<String, Boolean> mapG = X0.e().g();
        JSONObject jSONObject = new JSONObject();
        if (mapG != null) {
            try {
                for (Map.Entry<String, Boolean> entry : mapG.entrySet()) {
                    jSONObject.put(entry.getKey(), C2606t1.a(entry.getValue()));
                }
            } catch (Exception e10) {
                J1.c("FormId: " + this.formId + " failed to getProvisions " + e10.getMessage());
            }
        }
        String string = jSONObject.toString();
        J1.b(Dc.a.m(new StringBuilder("FormId: "), this.formId, " getProvisions was called ", string));
        return string;
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public boolean isDarkMode() {
        O0 o10 = this.formData;
        if (o10 == null || !o10.isDarkModeEnabled()) {
            return false;
        }
        return MDAppearanceMode.dark.equals(R3.c().a());
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public boolean isPreviewApp() {
        return false;
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public void notifySendFeedback() {
        J0.f23869a.a(this.formId, this.formTriggerType, this.formViewType);
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public String provideDeviceData() {
        return J0.f23869a.a(this.formId, Boolean.valueOf(isDarkMode()), CollectorsInfrastructure.getInstance().getSDKVersion()).toString();
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public String provideSdkData() {
        JSONObject features;
        if (V.c().a() == null || V.c().a().getSdkConfiguration() == null || V.c().a().getSdkConfiguration().getFeatures() == null) {
            features = null;
        } else {
            features = V.c().a().getSdkConfiguration().getFeatures();
            J1.b("FormId: " + this.formId + " getSDKData was called " + features.toString());
        }
        try {
            PackageInfo packageInfo = S1.c().b().getPackageManager().getPackageInfo(S1.c().b().getPackageName(), 4096);
            if (packageInfo != null) {
                ArrayList arrayList = new ArrayList(Arrays.asList(packageInfo.requestedPermissions));
                if (!arrayList.contains("android.permission.CAMERA") && !arrayList.contains("android.permission.RECORD_AUDIO") && features != null && features.has("sdkSupportedFeatures")) {
                    try {
                        ArrayList<String> stringArray = ModelFactory.getInstance().getStringArray(features.getJSONArray("sdkSupportedFeatures"));
                        if (stringArray.contains("mediaCapture")) {
                            stringArray.remove("mediaCapture");
                            features.put("sdkSupportedFeatures", new JSONArray((Collection) stringArray));
                        }
                    } catch (JSONException e10) {
                        J1.c(e10.getMessage());
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e11) {
            J1.c(e11.getMessage());
        }
        if (features != null) {
            return features.toString();
        }
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public void sendFeedback(G0 g10) {
        J0.f23869a.a(g10);
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public void sendFeedbackPayloadAndUpdateRatingCollectors(JSONObject jSONObject) {
        J0.f23869a.a(jSONObject, this.formId, this.formTriggerType);
    }

    @Override // com.medallia.digital.mobilesdk.BaseFormCommunicator
    public void separateCustomParams(JSONObject jSONObject) {
        J0.f23869a.a(jSONObject, this.formId);
    }

    public void updateRatingCollectors(JSONObject jSONObject) {
        if (!jSONObject.has("components") || jSONObject.isNull("components")) {
            return;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("components");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                if (jSONObject2.has(S0.f24292a) && jSONObject2.has("value") && NPS.equals(jSONObject2.getString(S0.f24292a)) && !jSONObject2.isNull("value")) {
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
}
