package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class PropertyConfigurationContract extends AbstractC2492a<SDKConfigurationFormContract> {
    private Integer accountId;
    private ArrayList<C2523f0> customParameters;
    private boolean isDigitalAnalyticsEnabled;
    private boolean isOCQEnabled;
    private String mecIntegrationId;
    private ArrayList<String> omniChannelRulesIds;
    private String propertyType;
    private Integer textAreaLimit;
    private HashMap<String, P3> themes;

    public PropertyConfigurationContract(String str, String str2, List<ResourceContract> list, List<SDKConfigurationFormContract> list2, HashMap<String, Boolean> map, List<AppRatingContract> list3, HashMap<String, P3> map2) {
        super(str, str2, list, list2, map, list3);
        this.themes = map2;
    }

    public PropertyConfigurationContract(JSONObject jSONObject) {
        super(jSONObject);
        try {
            if (jSONObject.has("forms") && !jSONObject.isNull("forms")) {
                setForms(ModelFactory.getInstance().getFormContractsArray(jSONObject.getJSONArray("forms")));
            }
            if (jSONObject.has("themes") && !jSONObject.isNull("themes")) {
                this.themes = ModelFactory.getInstance().getStringThemeMap(jSONObject.getJSONObject("themes"));
            }
            if (jSONObject.has("isOCQEnabled") && !jSONObject.isNull("isOCQEnabled")) {
                this.isOCQEnabled = jSONObject.getBoolean("isOCQEnabled");
            }
            if (jSONObject.has("omniChannelRulesIds") && !jSONObject.isNull("omniChannelRulesIds")) {
                this.omniChannelRulesIds = ModelFactory.getInstance().getStringArray(jSONObject.getJSONArray("omniChannelRulesIds"));
            }
            if (jSONObject.has("textAreaLimit") && !jSONObject.isNull("textAreaLimit")) {
                this.textAreaLimit = Integer.valueOf(jSONObject.getInt("textAreaLimit"));
            }
            if (jSONObject.has("customParams") && !jSONObject.isNull("customParams")) {
                this.customParameters = ModelFactory.getInstance().getCustomParameterContractArray(jSONObject.getJSONArray("customParams"));
            }
            if (jSONObject.has("isDigitalAnalyticsEnabled") && !jSONObject.isNull("isDigitalAnalyticsEnabled")) {
                this.isDigitalAnalyticsEnabled = jSONObject.getBoolean("isDigitalAnalyticsEnabled");
            }
            if (jSONObject.has("mecIntegrationId") && !jSONObject.isNull("mecIntegrationId")) {
                this.mecIntegrationId = jSONObject.getString("mecIntegrationId");
            }
            if (jSONObject.has("accountId") && !jSONObject.isNull("accountId")) {
                this.accountId = Integer.valueOf(jSONObject.getInt("accountId"));
            }
            if (!jSONObject.has("propertyType") || jSONObject.isNull("propertyType")) {
                return;
            }
            this.propertyType = jSONObject.getString("propertyType");
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public Integer getAccountId() {
        return this.accountId;
    }

    public ArrayList<C2523f0> getCustomParameters() {
        return this.customParameters;
    }

    public String getMecIntegrationId() {
        return this.mecIntegrationId;
    }

    public ArrayList<String> getOmniChannelRulesIds() {
        return this.omniChannelRulesIds;
    }

    public String getPropertyType() {
        return this.propertyType;
    }

    public Integer getTextAreaLimit() {
        return this.textAreaLimit;
    }

    public HashMap<String, P3> getThemes() {
        return this.themes;
    }

    public boolean isDigitalAnalyticsEnabled() {
        return this.isDigitalAnalyticsEnabled;
    }

    public boolean isOCQEnabled() {
        return this.isOCQEnabled;
    }

    public String toJsonString() {
        try {
            return "{\"formJsonFileLocalUrl\":" + C2606t1.c(getFormJsonFileLocalUrl()) + ",\"globalConfigurationFileLocalUrl\":" + C2606t1.c(getGlobalConfigurationFileLocalUrl()) + ",\"formFileLocationQueryParam\":" + C2606t1.c(getFormFileLocationQueryParam()) + ",\"preloadFormJsonFileLocalUrl\":" + C2606t1.c(getPreloadFormJsonFileLocalUrl()) + ",\"globalResources\":" + ModelFactory.getInstance().getResourcesAsJsonString(getGlobalResources()) + ",\"forms\":" + ModelFactory.getInstance().getFormsAsJsonString(getForms()) + ",\"provisions\":" + ModelFactory.getInstance().getProvisionsAsJsonString(getProvisions()) + ",\"appRatings\":" + ModelFactory.getInstance().getAppRatingsAsJsonString(getAppRatings()) + ",\"themes\":" + ModelFactory.getInstance().getThemesMapAsJsonString(getThemes()) + ",\"isNewLiveFormEnable\":" + isNewLiveFormEnable() + ",\"isOCQEnabled\":" + isOCQEnabled() + ",\"omniChannelRulesIds\":" + ModelFactory.getInstance().getStringArrayAsJsonString(getOmniChannelRulesIds()) + ",\"textAreaLimit\":" + getTextAreaLimit() + ",\"customParameters\":" + ModelFactory.getInstance().customParameterContractsToJsonString(getCustomParameters()) + ",\"isDigitalAnalyticsEnabled\":" + isDigitalAnalyticsEnabled() + ",\"mecIntegrationId\":" + getMecIntegrationId() + ",\"accountId\":" + getAccountId() + ",\"propertyType\":" + C2606t1.c(getPropertyType()) + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
