package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class ConfigurationContract extends D {
    ConfigurationUUID configurationUUID;
    KillStatus killStatus;
    H1 localization;
    PropertyConfigurationContract propertyConfiguration;
    SDKConfigurationContract sdkConfiguration;
    J3 targetEvaluatorContract;
    TargetRuleEngineContract targetRuleEngine;

    public ConfigurationContract(PropertyConfigurationContract propertyConfigurationContract, ConfigurationUUID configurationUUID, SDKConfigurationContract sDKConfigurationContract, TargetRuleEngineContract targetRuleEngineContract) {
        this.propertyConfiguration = propertyConfigurationContract;
        this.configurationUUID = configurationUUID;
        this.sdkConfiguration = sDKConfigurationContract;
        this.targetRuleEngine = targetRuleEngineContract;
    }

    public ConfigurationContract(PropertyConfigurationContract propertyConfigurationContract, ConfigurationUUID configurationUUID, SDKConfigurationContract sDKConfigurationContract, TargetRuleEngineContract targetRuleEngineContract, KillStatus killStatus) {
        this.propertyConfiguration = propertyConfigurationContract;
        this.configurationUUID = configurationUUID;
        this.sdkConfiguration = sDKConfigurationContract;
        this.targetRuleEngine = targetRuleEngineContract;
        this.killStatus = killStatus;
    }

    public ConfigurationContract(PropertyConfigurationContract propertyConfigurationContract, ConfigurationUUID configurationUUID, SDKConfigurationContract sDKConfigurationContract, TargetRuleEngineContract targetRuleEngineContract, KillStatus killStatus, H1 h10, J3 j10) {
        this.propertyConfiguration = propertyConfigurationContract;
        this.configurationUUID = configurationUUID;
        this.sdkConfiguration = sDKConfigurationContract;
        this.targetRuleEngine = targetRuleEngineContract;
        this.killStatus = killStatus;
        this.localization = h10;
        this.targetEvaluatorContract = j10;
    }

    public ConfigurationContract(PropertyConfigurationContract propertyConfigurationContract, SDKConfigurationContract sDKConfigurationContract, TargetRuleEngineContract targetRuleEngineContract) {
        this.propertyConfiguration = propertyConfigurationContract;
        this.sdkConfiguration = sDKConfigurationContract;
        this.targetRuleEngine = targetRuleEngineContract;
    }

    public ConfigurationContract(JSONObject jSONObject) {
        try {
            if (jSONObject.has("propertyConfiguration") && !jSONObject.isNull("propertyConfiguration")) {
                this.propertyConfiguration = new PropertyConfigurationContract(jSONObject.getJSONObject("propertyConfiguration"));
            }
            if (jSONObject.has("configurationUUID") && !jSONObject.isNull("configurationUUID")) {
                this.configurationUUID = new ConfigurationUUID(jSONObject.getJSONObject("configurationUUID"));
            }
            if (jSONObject.has("sdkConfiguration") && !jSONObject.isNull("sdkConfiguration")) {
                this.sdkConfiguration = new SDKConfigurationContract(jSONObject.getJSONObject("sdkConfiguration"));
            }
            if (jSONObject.has("targetRuleEngine") && !jSONObject.isNull("targetRuleEngine")) {
                this.targetRuleEngine = new TargetRuleEngineContract(jSONObject.getJSONObject("targetRuleEngine"));
            }
            if (jSONObject.has("killConfiguration") && !jSONObject.isNull("killConfiguration")) {
                this.killStatus = new KillStatus(jSONObject.getJSONObject("killConfiguration"));
            }
            if (jSONObject.has("localization") && !jSONObject.isNull("localization")) {
                this.localization = new H1(jSONObject.getJSONObject("localization"));
            }
            if (!jSONObject.has("targetEvaluatorContract") || jSONObject.isNull("targetEvaluatorContract")) {
                return;
            }
            this.targetEvaluatorContract = new J3(jSONObject.getJSONObject("targetEvaluatorContract"));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public ConfigurationUUID getConfigurationUUID() {
        return this.configurationUUID;
    }

    public KillStatus getKillStatus() {
        return this.killStatus;
    }

    public H1 getLocalization() {
        return this.localization;
    }

    public PropertyConfigurationContract getPropertyConfiguration() {
        return this.propertyConfiguration;
    }

    public SDKConfigurationContract getSdkConfiguration() {
        return this.sdkConfiguration;
    }

    public J3 getTargetEvaluatorContract() {
        return this.targetEvaluatorContract;
    }

    public TargetRuleEngineContract getTargetRuleEngine() {
        return this.targetRuleEngine;
    }

    public String toJsonString() {
        try {
            String jsonString = "null";
            StringBuilder sb2 = new StringBuilder("{\"propertyConfiguration\":");
            PropertyConfigurationContract propertyConfigurationContract = this.propertyConfiguration;
            sb2.append(propertyConfigurationContract == null ? "null" : propertyConfigurationContract.toJsonString());
            sb2.append(",\"configurationUUID\":");
            ConfigurationUUID configurationUUID = this.configurationUUID;
            sb2.append(configurationUUID == null ? "null" : configurationUUID.toJsonString());
            sb2.append(",\"sdkConfiguration\":");
            SDKConfigurationContract sDKConfigurationContract = this.sdkConfiguration;
            sb2.append(sDKConfigurationContract == null ? "null" : sDKConfigurationContract.toJsonString());
            sb2.append(",\"targetRuleEngine\":");
            TargetRuleEngineContract targetRuleEngineContract = this.targetRuleEngine;
            sb2.append(targetRuleEngineContract == null ? "null" : targetRuleEngineContract.toJsonString());
            sb2.append(",\"killConfiguration\":");
            KillStatus killStatus = this.killStatus;
            sb2.append(killStatus == null ? "null" : killStatus.toJsonString());
            sb2.append(",\"localization\":");
            H1 h10 = this.localization;
            sb2.append(h10 == null ? "null" : h10.toJsonString());
            sb2.append(",\"targetEvaluatorContract\":");
            J3 j10 = this.targetEvaluatorContract;
            if (j10 != null) {
                jsonString = j10.toJsonString();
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
