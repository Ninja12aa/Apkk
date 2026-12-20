package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class SDKConfigurationContract extends D {
    private CollectorsConfigurationContract collectorsConfigurations;
    private C2540i eventsConfigurations;
    private JSONObject features;
    private FormConfigurations formConfigurations;
    private MedalliaDigitalBrainConfigurationContract medalliaDigitalBrain;
    private MedalliaDigitalClientConfigurationContract medalliaDigitalClientConfig;
    private C2580o3 sdkVersionsContract;

    public SDKConfigurationContract() {
    }

    public SDKConfigurationContract(CollectorsConfigurationContract collectorsConfigurationContract, MedalliaDigitalClientConfigurationContract medalliaDigitalClientConfigurationContract, MedalliaDigitalBrainConfigurationContract medalliaDigitalBrainConfigurationContract) {
        this.collectorsConfigurations = collectorsConfigurationContract;
        this.medalliaDigitalClientConfig = medalliaDigitalClientConfigurationContract;
        this.medalliaDigitalBrain = medalliaDigitalBrainConfigurationContract;
    }

    public SDKConfigurationContract(JSONObject jSONObject) {
        try {
            if (jSONObject.has("collectorsConfigurations") && !jSONObject.isNull("collectorsConfigurations")) {
                this.collectorsConfigurations = new CollectorsConfigurationContract(jSONObject.getJSONObject("collectorsConfigurations"));
            }
            if (jSONObject.has("medalliaDigitalClientConfig") && !jSONObject.isNull("medalliaDigitalClientConfig")) {
                this.medalliaDigitalClientConfig = new MedalliaDigitalClientConfigurationContract(jSONObject.getJSONObject("medalliaDigitalClientConfig"));
            }
            if (jSONObject.has("medalliaDigitalBrain") && !jSONObject.isNull("medalliaDigitalBrain")) {
                this.medalliaDigitalBrain = new MedalliaDigitalBrainConfigurationContract(jSONObject.getJSONObject("medalliaDigitalBrain"));
            }
            if (jSONObject.has("formConfigurations") && !jSONObject.isNull("formConfigurations")) {
                this.formConfigurations = new FormConfigurations(jSONObject.getJSONObject("formConfigurations"));
            }
            if (jSONObject.has("analyticsEventsConfigurationContract") && !jSONObject.isNull("analyticsEventsConfigurationContract")) {
                this.eventsConfigurations = new C2540i(jSONObject.getJSONObject("analyticsEventsConfigurationContract"));
            }
            if (jSONObject.has("features") && !jSONObject.isNull("features")) {
                this.features = jSONObject.getJSONObject("features");
            }
            if (!jSONObject.has("sdkTerminationConfiguration") || jSONObject.isNull("sdkTerminationConfiguration")) {
                return;
            }
            this.sdkVersionsContract = new C2580o3(jSONObject.getJSONObject("sdkTerminationConfiguration"));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public CollectorsConfigurationContract getCollectorsConfigurations() {
        return this.collectorsConfigurations;
    }

    public C2540i getEventsConfigurations() {
        return this.eventsConfigurations;
    }

    public JSONObject getFeatures() {
        return this.features;
    }

    public FormConfigurations getFormConfigurations() {
        return this.formConfigurations;
    }

    public MedalliaDigitalBrainConfigurationContract getMedalliaDigitalBrain() {
        return this.medalliaDigitalBrain;
    }

    public MedalliaDigitalClientConfigurationContract getMedalliaDigitalClientConfig() {
        return this.medalliaDigitalClientConfig;
    }

    public C2580o3 getSdkVersionsContract() {
        return this.sdkVersionsContract;
    }

    public String toJsonString() {
        try {
            StringBuilder sb2 = new StringBuilder("{\"collectorsConfigurations\":");
            CollectorsConfigurationContract collectorsConfigurationContract = this.collectorsConfigurations;
            String jsonString = "null";
            sb2.append(collectorsConfigurationContract == null ? "null" : collectorsConfigurationContract.toJsonString());
            sb2.append(",\"medalliaDigitalClientConfig\":");
            MedalliaDigitalClientConfigurationContract medalliaDigitalClientConfigurationContract = this.medalliaDigitalClientConfig;
            sb2.append(medalliaDigitalClientConfigurationContract == null ? "null" : medalliaDigitalClientConfigurationContract.toJsonString());
            sb2.append(",\"medalliaDigitalBrain\":");
            MedalliaDigitalBrainConfigurationContract medalliaDigitalBrainConfigurationContract = this.medalliaDigitalBrain;
            sb2.append(medalliaDigitalBrainConfigurationContract == null ? "null" : medalliaDigitalBrainConfigurationContract.toJsonString());
            sb2.append(",\"formConfigurations\":");
            FormConfigurations formConfigurations = this.formConfigurations;
            sb2.append(formConfigurations == null ? "null" : formConfigurations.toJsonString());
            sb2.append(",\"analyticsEventsConfigurationContract\":");
            C2540i c2540i = this.eventsConfigurations;
            sb2.append(c2540i == null ? "null" : c2540i.e());
            sb2.append(",\"features\":");
            JSONObject jSONObject = this.features;
            sb2.append(jSONObject == null ? "null" : jSONObject.toString());
            sb2.append(",\"sdkVersionsContract\":");
            C2580o3 c2580o3 = this.sdkVersionsContract;
            if (c2580o3 != null) {
                jsonString = c2580o3.toJsonString();
            }
            sb2.append(jsonString);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
