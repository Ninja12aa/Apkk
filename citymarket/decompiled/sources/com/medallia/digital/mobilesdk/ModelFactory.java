package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import com.medallia.digital.mobilesdk.f4;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class ModelFactory {
    private static ModelFactory modelFactory;

    ModelFactory() {
    }

    public static ModelFactory getInstance() {
        if (modelFactory == null) {
            modelFactory = new ModelFactory();
        }
        return modelFactory;
    }

    private boolean validate(b bVar) {
        f4.a aVar;
        if (bVar.c() == null) {
            aVar = f4.a.f23396o;
        } else if (bVar.d() == -1) {
            aVar = f4.a.f23397p;
        } else if (bVar.b() == -1) {
            aVar = f4.a.f23398q;
        } else if (bVar.e() == -1) {
            aVar = f4.a.f23399r;
        } else {
            if (bVar.a() != null) {
                return true;
            }
            aVar = f4.a.f23400s;
        }
        z3.f(aVar.toString());
        return false;
    }

    private void validateConfiguration(ConfigurationContract configurationContract) {
        if (configurationContract != null) {
            configurationContract.validateFields();
        } else {
            z3.f(f4.a.f23406y.toString());
        }
    }

    private void validateFeedback(y1 y1Var) {
        if (y1Var == null || y1Var.a() == null) {
            z3.f(f4.a.H.toString());
        }
    }

    private void validatePropertyConfiguration(PropertyConfigurationContract propertyConfigurationContract) {
        if (propertyConfigurationContract != null) {
            propertyConfigurationContract.validateFields();
        } else {
            z3.f(f4.a.f23406y.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected b createAccessToken(String str) {
        b bVar;
        JSONObject jSONObject;
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
            } catch (Exception e10) {
                z3.c(f4.a.f23395n + e10.getMessage());
            }
            if (jSONObject.has("accessToken")) {
                str = jSONObject.get("accessToken").toString();
                bVar = new b(str);
                bVar.a(str);
                if (validate(bVar)) {
                    return bVar;
                }
            }
            str = null;
            bVar = new b(str);
            bVar.a(str);
            if (validate(bVar)) {
            }
        }
        z3.c(f4.a.f23395n.toString());
        return null;
    }

    protected n createApiToken(String str) {
        if (TextUtils.isEmpty(str)) {
            z3.f(f4.a.f23382d.toString());
        } else {
            try {
                n nVar = new n(str);
                nVar.a(str);
                if (validate(nVar)) {
                    return nVar;
                }
                return null;
            } catch (Exception e10) {
                z3.c(f4.a.f23382d + e10.getMessage());
            }
        }
        return null;
    }

    protected ConfigurationContract createConfiguration(String str) {
        try {
            ConfigurationContract configurationContract = new ConfigurationContract(new JSONObject(str));
            validateConfiguration(configurationContract);
            return configurationContract;
        } catch (Exception e10) {
            z3.c(f4.a.f23406y + e10.getMessage());
            return null;
        }
    }

    protected EvaluationResult createEvaluationResult(String str) {
        if (str != null && !str.equals(com.google.maps.android.BuildConfig.TRAVIS)) {
            try {
                return new EvaluationResult(new JSONObject(str));
            } catch (Exception e10) {
                z3.f(e10.getMessage());
            }
        }
        return null;
    }

    protected y1 createFeedback(String str) {
        try {
            y1 y1Var = new y1(new JSONObject(str));
            validateFeedback(y1Var);
            return y1Var;
        } catch (Exception e10) {
            z3.c(f4.a.H + e10.getMessage());
            return null;
        }
    }

    protected z1 createFeedbackContract(String str) {
        try {
            return new z1(new JSONObject(str));
        } catch (Exception e10) {
            z3.c(f4.a.L + e10.getMessage());
            return null;
        }
    }

    protected PropertyConfigurationContract createPropertyConfiguration(String str) {
        try {
            PropertyConfigurationContract propertyConfigurationContract = new PropertyConfigurationContract(new JSONObject(str));
            validatePropertyConfiguration(propertyConfigurationContract);
            return propertyConfigurationContract;
        } catch (Exception e10) {
            z3.c(f4.a.f23406y + e10.getMessage());
            return null;
        }
    }

    public e6 createQuarantineValidation(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new e6(new JSONObject(str));
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
            return null;
        }
    }

    protected TargetRuleEngineContract createTargetRuleEngine(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new TargetRuleEngineContract(new JSONObject(str));
        } catch (Exception e10) {
            z3.f(e10.getMessage());
            return null;
        }
    }

    protected q7 createThankYouDataObject(String str) {
        q7 q7Var = new q7();
        if (str == null) {
            return q7Var;
        }
        try {
            return new q7(new JSONObject(str).getJSONObject("settings").getJSONObject("formMobileThankYouPromptSettingsContract"));
        } catch (Exception e10) {
            z3.f(e10.getMessage());
            return q7Var;
        }
    }

    protected b8 createTransitionType(String str) {
        String string;
        if (str != null) {
            try {
                string = new JSONObject(str).getJSONObject("settings").getJSONObject("formBasicSettings").getString("transitionType");
            } catch (Exception e10) {
                z3.c(e10.getMessage());
            }
            return b8.a(string);
        }
        string = null;
        return b8.a(string);
    }

    protected ConfigurationUUID createUUID(String str) {
        try {
            return new ConfigurationUUID(new JSONObject(str));
        } catch (Exception e10) {
            z3.c(f4.a.f23402u + e10.getMessage());
            return null;
        }
    }

    protected String customParameterContractsToJsonString(List<b1> list) {
        if (list == null) {
            return com.google.maps.android.BuildConfig.TRAVIS;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).toJsonString());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    protected JSONArray customParametersToJsonArray(ArrayList<CustomParameter> arrayList) {
        JSONArray jSONArray = new JSONArray();
        Iterator<CustomParameter> it = arrayList.iterator();
        while (it.hasNext()) {
            JSONObject d10 = it.next().d();
            if (d10 != null) {
                jSONArray.put(d10);
            }
        }
        return jSONArray;
    }

    protected String getAnalyticsAsJsonString(List<i> list) {
        if (list == null) {
            return com.google.maps.android.BuildConfig.TRAVIS;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).toJsonString());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    protected List<AppRatingContract> getAppRatingContractsArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new AppRatingContract(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    protected String getAppRatingsAsJsonString(List<AppRatingContract> list) {
        if (list == null) {
            return com.google.maps.android.BuildConfig.TRAVIS;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).toJsonString());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    public String getCUuid(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("uuid") || jSONObject.isNull("uuid")) {
                return null;
            }
            return jSONObject.getString("uuid");
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return null;
        }
    }

    protected ArrayList<Component> getComponentsArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList<Component> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new Component(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    protected <T> ArrayList<T> getContractArray(String str, JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        com.genexus.android.controls.maps.google.f fVar = (ArrayList<T>) new ArrayList();
        try {
            Constructor<?> constructor = Class.forName(str).getConstructor(JSONObject.class);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                try {
                    fVar.add(constructor.newInstance(jSONArray.getJSONObject(i10)));
                } catch (JSONException e10) {
                    z3.c(e10.getMessage());
                    return fVar;
                }
            }
        } catch (Exception e11) {
            z3.c(e11.getMessage());
        }
        return fVar;
    }

    protected <K> String getContractsAsJsonString(List<K> list) {
        if (list == null) {
            return com.google.maps.android.BuildConfig.TRAVIS;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (int i10 = 0; i10 < list.size(); i10++) {
                sb2.append(((x0) list.get(i10)).toJsonString());
                if (i10 < list.size() - 1) {
                    sb2.append(',');
                }
            }
            sb2.append(']');
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return com.google.maps.android.BuildConfig.TRAVIS;
        }
    }

    protected ArrayList<CustomParameter> getCustomParameterArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList<CustomParameter> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new CustomParameter(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    protected ArrayList<b1> getCustomParameterContractArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList<b1> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new b1(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    List<SDKConfigurationFormContract> getFormContractsArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new SDKConfigurationFormContract(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    protected String getFormsAsJsonString(List<SDKConfigurationFormContract> list) {
        if (list == null) {
            return com.google.maps.android.BuildConfig.TRAVIS;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).toJsonString());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    protected ArrayList<r5> getPageArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList<r5> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new r5(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    protected String getProvisionsAsJsonString(HashMap<String, Boolean> hashMap) {
        if (hashMap == null) {
            return com.google.maps.android.BuildConfig.TRAVIS;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('{');
        ArrayList arrayList = new ArrayList(hashMap.keySet());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            try {
                sb2.append("\"");
                sb2.append((String) arrayList.get(i10));
                sb2.append("\":");
                sb2.append(hashMap.get(arrayList.get(i10)));
                if (i10 < arrayList.size() - 1) {
                    sb2.append(',');
                }
            } catch (Exception e10) {
                z3.c(e10.getMessage());
                return "{}";
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    protected List<ResourceContract> getResourcesArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new ResourceContract(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    protected String getResourcesAsJsonString(List<ResourceContract> list) {
        if (list == null) {
            return com.google.maps.android.BuildConfig.TRAVIS;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).toJsonString());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    protected ArrayList<o6> getRuleConversionContract(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList<o6> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new o6(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    protected String getRuleConversionsAsJsonString(List<o6> list) {
        if (list == null) {
            return com.google.maps.android.BuildConfig.TRAVIS;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).toJsonString());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    public ArrayList<f6> getRulesArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList<f6> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new f6(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    protected ArrayList<String> getStringArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(jSONArray.getString(i10));
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    protected String getStringArrayAsJsonString(ArrayList<String> arrayList) {
        if (arrayList == null) {
            return com.google.maps.android.BuildConfig.TRAVIS;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (arrayList.get(i10) == null) {
                sb2.append(com.google.maps.android.BuildConfig.TRAVIS);
            } else {
                sb2.append("\"");
                sb2.append(arrayList.get(i10));
                sb2.append("\"");
            }
            if (i10 < arrayList.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    protected HashMap<String, Boolean> getStringBooleanMap(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap<String, Boolean> hashMap = new HashMap<>();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            try {
                String next = keys.next();
                hashMap.put(next, jSONObject.isNull(next) ? null : Boolean.valueOf(jSONObject.getBoolean(next)));
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        return hashMap;
    }

    protected HashMap<String, Long> getStringLongMap(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap<String, Long> hashMap = new HashMap<>();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            try {
                String next = keys.next();
                hashMap.put(next, jSONObject.isNull(next) ? null : Long.valueOf(jSONObject.getLong(next)));
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        return hashMap;
    }

    protected String getStringLongMapAsJsonString(HashMap<String, Long> hashMap) {
        if (hashMap == null) {
            return com.google.maps.android.BuildConfig.TRAVIS;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('{');
        ArrayList arrayList = new ArrayList(hashMap.keySet());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            try {
                sb2.append("\"");
                sb2.append((String) arrayList.get(i10));
                sb2.append("\":\"");
                sb2.append(hashMap.get(arrayList.get(i10)));
                sb2.append("\"");
                if (i10 < arrayList.size() - 1) {
                    sb2.append(',');
                }
            } catch (Exception e10) {
                z3.c(e10.getMessage());
                return "{}";
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    protected HashMap<String, String> getStringMap(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            try {
                String next = keys.next();
                hashMap.put(next, jSONObject.isNull(next) ? null : jSONObject.getString(next));
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        return hashMap;
    }

    protected String getStringMapAsJsonString(HashMap<String, String> hashMap) {
        if (hashMap == null) {
            return com.google.maps.android.BuildConfig.TRAVIS;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('{');
        ArrayList arrayList = new ArrayList(hashMap.keySet());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            try {
                sb2.append("\"");
                sb2.append((String) arrayList.get(i10));
                sb2.append("\":\"");
                sb2.append(hashMap.get(arrayList.get(i10)));
                sb2.append("\"");
                if (i10 < arrayList.size() - 1) {
                    sb2.append(',');
                }
            } catch (Exception e10) {
                z3.c(e10.getMessage());
                return "{}";
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    protected HashMap<String, s7> getStringThemeMap(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap<String, s7> hashMap = new HashMap<>();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            try {
                String next = keys.next();
                hashMap.put(next, jSONObject.isNull(next) ? null : new s7(jSONObject.getJSONObject(next)));
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        return hashMap;
    }

    protected String getThemesMapAsJsonString(HashMap<String, s7> hashMap) {
        if (hashMap == null) {
            return com.google.maps.android.BuildConfig.TRAVIS;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('{');
        ArrayList arrayList = new ArrayList(hashMap.keySet());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            try {
                sb2.append("\"");
                sb2.append((String) arrayList.get(i10));
                sb2.append("\":");
                sb2.append(hashMap.get(arrayList.get(i10)).b());
                if (i10 < arrayList.size() - 1) {
                    sb2.append(',');
                }
            } catch (Exception e10) {
                z3.c(e10.getMessage());
                return "{}";
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    protected <T> d8<T> getTriggerChildContract(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.has("left") ? new f8(jSONObject) : new e8(jSONObject);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return null;
        }
    }

    protected <T> ArrayList<d8<T>> getTriggerChildesContract(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList<d8<T>> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(jSONArray.getJSONObject(i10).has("left") ? new f8<>(jSONArray.getJSONObject(i10)) : new e8<>(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    public String rulesAsJsoString(List<f6> list) {
        if (list == null) {
            return com.google.maps.android.BuildConfig.TRAVIS;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).toJsonString());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    private boolean validate(n nVar) {
        f4.a aVar;
        if (TextUtils.isEmpty(nVar.b())) {
            aVar = f4.a.f23388g;
        } else if (nVar.c() == -1) {
            aVar = f4.a.f23384e;
        } else {
            if (!TextUtils.isEmpty(nVar.a())) {
                return true;
            }
            aVar = f4.a.f23386f;
        }
        z3.f(aVar.toString());
        return false;
    }
}
