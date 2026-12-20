package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class PropertyConfigurationContract extends a<SDKConfigurationFormContract> {
    private ArrayList<b1> customParameters;
    private boolean isOCQEnabled;
    private ArrayList<String> omniChannelRulesIds;
    private Integer textAreaLimit;
    private HashMap<String, s7> themes;

    protected PropertyConfigurationContract(String str, String str2, List<ResourceContract> list, List<SDKConfigurationFormContract> list2, HashMap<String, Boolean> hashMap, List<AppRatingContract> list3, HashMap<String, s7> hashMap2) {
        super(str, str2, list, list2, hashMap, list3);
        this.themes = hashMap2;
    }

    public ArrayList<b1> getCustomParameters() {
        return this.customParameters;
    }

    public ArrayList<String> getOmniChannelRulesIds() {
        return this.omniChannelRulesIds;
    }

    public Integer getTextAreaLimit() {
        return this.textAreaLimit;
    }

    protected HashMap<String, s7> getThemes() {
        return this.themes;
    }

    public boolean isOCQEnabled() {
        return this.isOCQEnabled;
    }

    protected String toJsonString() {
        try {
            return "{\"formJsonFileLocalUrl\":" + j3.c(getFormJsonFileLocalUrl()) + ",\"globalConfigurationFileLocalUrl\":" + j3.c(getGlobalConfigurationFileLocalUrl()) + ",\"formFileLocationQueryParam\":" + j3.c(getFormFileLocationQueryParam()) + ",\"preloadFormJsonFileLocalUrl\":" + j3.c(getPreloadFormJsonFileLocalUrl()) + ",\"globalResources\":" + ModelFactory.getInstance().getResourcesAsJsonString(getGlobalResources()) + ",\"forms\":" + ModelFactory.getInstance().getFormsAsJsonString(getForms()) + ",\"provisions\":" + ModelFactory.getInstance().getProvisionsAsJsonString(getProvisions()) + ",\"appRatings\":" + ModelFactory.getInstance().getAppRatingsAsJsonString(getAppRatings()) + ",\"themes\":" + ModelFactory.getInstance().getThemesMapAsJsonString(getThemes()) + ",\"isNewLiveFormEnable\":" + isNewLiveFormEnable() + ",\"isOCQEnabled\":" + isOCQEnabled() + ",\"omniChannelRulesIds\":" + ModelFactory.getInstance().getStringArrayAsJsonString(getOmniChannelRulesIds()) + ",\"textAreaLimit\":" + getTextAreaLimit() + ",\"customParameters\":" + ModelFactory.getInstance().customParameterContractsToJsonString(getCustomParameters()) + "}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    PropertyConfigurationContract(JSONObject jSONObject) {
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
            if (!jSONObject.has("customParams") || jSONObject.isNull("customParams")) {
                return;
            }
            this.customParameters = ModelFactory.getInstance().getCustomParameterContractArray(jSONObject.getJSONArray("customParams"));
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }
}
