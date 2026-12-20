package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import io.reactivex.internal.operators.observable.C2913f1;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class ModelFactory {
    private static ModelFactory modelFactory;

    public static ModelFactory getInstance() {
        if (modelFactory == null) {
            modelFactory = new ModelFactory();
        }
        return modelFactory;
    }

    private boolean validate(C2498b c2498b) {
        if (c2498b.c() == null) {
            J1.f(R1.a.f24259l.toString());
            return false;
        }
        if (c2498b.d() == -1) {
            J1.f(R1.a.f24260m.toString());
            return false;
        }
        if (c2498b.b() == -1) {
            J1.f(R1.a.f24261n.toString());
            return false;
        }
        if (c2498b.e() == -1) {
            J1.f(R1.a.f24262o.toString());
            return false;
        }
        if (c2498b.a() != null) {
            return true;
        }
        J1.f(R1.a.f24263p.toString());
        return false;
    }

    private boolean validate(C2570n c2570n) {
        if (TextUtils.isEmpty(c2570n.b())) {
            J1.f(R1.a.f24249d.toString());
            return false;
        }
        if (c2570n.c() == -1) {
            J1.f(R1.a.f24245b.toString());
            return false;
        }
        if (!TextUtils.isEmpty(c2570n.a())) {
            return true;
        }
        J1.f(R1.a.f24247c.toString());
        return false;
    }

    private void validateConfiguration(ConfigurationContract configurationContract) {
        if (configurationContract != null) {
            configurationContract.validateFields();
        } else {
            J1.f(R1.a.f24269v.toString());
        }
    }

    private void validateFeedback(E0 e10) {
        if (e10 == null) {
            J1.f(R1.a.f24221E.toString());
        } else if (e10.a() == null) {
            J1.f(R1.a.f24221E.toString());
        }
    }

    private void validatePropertyConfiguration(PropertyConfigurationContract propertyConfigurationContract) {
        if (propertyConfigurationContract != null) {
            propertyConfigurationContract.validateFields();
        } else {
            J1.f(R1.a.f24269v.toString());
        }
    }

    public C2498b createAccessToken(String str) {
        if (TextUtils.isEmpty(str)) {
            J1.c(R1.a.f24258k.toString());
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            str = jSONObject.has("accessToken") ? jSONObject.get("accessToken").toString() : null;
        } catch (JSONException unused) {
        } catch (Exception e10) {
            J1.c(R1.a.f24258k + e10.getMessage());
        }
        C2498b c2498b = new C2498b(str);
        c2498b.a(str);
        if (validate(c2498b)) {
            return c2498b;
        }
        J1.c(R1.a.f24258k.toString());
        return null;
    }

    public C2570n createApiToken(String str) {
        if (TextUtils.isEmpty(str)) {
            J1.f(R1.a.f24243a.toString());
        } else {
            try {
                C2570n c2570n = new C2570n(str);
                c2570n.a(str);
                if (validate(c2570n)) {
                    return c2570n;
                }
                return null;
            } catch (Exception e10) {
                J1.c(R1.a.f24243a + e10.getMessage());
            }
        }
        return null;
    }

    public ConfigurationContract createConfiguration(String str) {
        try {
            ConfigurationContract configurationContract = new ConfigurationContract(new JSONObject(str));
            validateConfiguration(configurationContract);
            return configurationContract;
        } catch (Exception e10) {
            J1.c(R1.a.f24269v + e10.getMessage());
            return null;
        }
    }

    public EvaluationResult createEvaluationResult(String str) {
        if (str != null && !str.equals("null")) {
            try {
                return new EvaluationResult(new JSONObject(str));
            } catch (Exception e10) {
                J1.f(e10.getMessage());
            }
        }
        return null;
    }

    public E0 createFeedback(String str) {
        try {
            E0 e10 = new E0(new JSONObject(str));
            validateFeedback(e10);
            return e10;
        } catch (Exception e11) {
            J1.c(R1.a.f24221E + e11.getMessage());
            return null;
        }
    }

    public F0 createFeedbackContract(String str) {
        try {
            return new F0(new JSONObject(str));
        } catch (Exception e10) {
            J1.c(R1.a.f24225I + e10.getMessage());
            return null;
        }
    }

    public PropertyConfigurationContract createPropertyConfiguration(String str) {
        try {
            PropertyConfigurationContract propertyConfigurationContract = new PropertyConfigurationContract(new JSONObject(str));
            validatePropertyConfiguration(propertyConfigurationContract);
            return propertyConfigurationContract;
        } catch (Exception e10) {
            J1.c(R1.a.f24269v + e10.getMessage());
            return null;
        }
    }

    public Y2 createQuarantineValidation(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new Y2(new JSONObject(str));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
            return null;
        }
    }

    public TargetRuleEngineContract createTargetRuleEngine(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new TargetRuleEngineContract(new JSONObject(str));
        } catch (Exception e10) {
            J1.f(e10.getMessage());
            return null;
        }
    }

    public N3 createThankYouDataObject(String str) {
        N3 n10 = new N3();
        if (str != null) {
            try {
                return new N3(new JSONObject(str).getJSONObject("settings").getJSONObject("formMobileThankYouPromptSettingsContract"));
            } catch (Exception e10) {
                J1.f(e10.getMessage());
            }
        }
        return n10;
    }

    public ConfigurationUUID createUUID(String str) {
        try {
            return new ConfigurationUUID(new JSONObject(str));
        } catch (Exception e10) {
            J1.c(R1.a.f24265r + e10.getMessage());
            return null;
        }
    }

    public String customParameterContractsToJsonString(List<C2523f0> list) {
        if (list == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder("[");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).toJsonString());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    public JSONArray customParametersToJsonArray(ArrayList<CustomParameter> arrayList) {
        JSONArray jSONArray = new JSONArray();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            CustomParameter customParameter = arrayList.get(i10);
            i10++;
            JSONObject jSONObjectD = customParameter.d();
            if (jSONObjectD != null) {
                jSONArray.put(jSONObjectD);
            }
        }
        return jSONArray;
    }

    public String getAnalyticsAsJsonString(List<C2552k> list) {
        if (list == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder("[");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).toJsonString());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    public List<AppRatingContract> getAppRatingContractsArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new AppRatingContract(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    public String getAppRatingsAsJsonString(List<AppRatingContract> list) {
        if (list == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder("[");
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
            J1.c(e10.getMessage());
            return null;
        }
    }

    public ArrayList<Component> getComponentsArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList<Component> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new Component(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    public <T> ArrayList<T> getContractArray(String str, JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        C2913f1.p pVar = (ArrayList<T>) new ArrayList();
        try {
            Constructor<?> constructor = Class.forName(str).getConstructor(JSONObject.class);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                try {
                    pVar.add(constructor.newInstance(jSONArray.getJSONObject(i10)));
                } catch (JSONException e10) {
                    J1.c(e10.getMessage());
                    return pVar;
                }
            }
            return pVar;
        } catch (Exception e11) {
            J1.c(e11.getMessage());
            return pVar;
        }
    }

    public <K> String getContractsAsJsonString(List<K> list) {
        if (list == null) {
            return "null";
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (int i10 = 0; i10 < list.size(); i10++) {
                sb2.append(((Z) list.get(i10)).toJsonString());
                if (i10 < list.size() - 1) {
                    sb2.append(',');
                }
            }
            sb2.append(']');
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "null";
        }
    }

    public ArrayList<CustomParameter> getCustomParameterArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList<CustomParameter> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new CustomParameter(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    public ArrayList<C2523f0> getCustomParameterContractArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList<C2523f0> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new C2523f0(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    public List<SDKConfigurationFormContract> getFormContractsArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new SDKConfigurationFormContract(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    public String getFormsAsJsonString(List<SDKConfigurationFormContract> list) {
        if (list == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder("[");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).toJsonString());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    public ArrayList<M2> getPageArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList<M2> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new M2(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    public String getProvisionsAsJsonString(HashMap<String, Boolean> map) {
        if (map == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder("{");
        ArrayList arrayList = new ArrayList(map.keySet());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            try {
                sb2.append("\"");
                sb2.append((String) arrayList.get(i10));
                sb2.append("\":");
                sb2.append(map.get(arrayList.get(i10)));
                if (i10 < arrayList.size() - 1) {
                    sb2.append(',');
                }
            } catch (Exception e10) {
                J1.c(e10.getMessage());
                return "{}";
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public List<ResourceContract> getResourcesArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new ResourceContract(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    public String getResourcesAsJsonString(List<ResourceContract> list) {
        if (list == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder("[");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).toJsonString());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    public ArrayList<C2544i3> getRuleConversionContract(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList<C2544i3> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new C2544i3(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    public String getRuleConversionsAsJsonString(List<C2544i3> list) {
        if (list == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder("[");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).toJsonString());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    public ArrayList<Z2> getRulesArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList<Z2> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(new Z2(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    public ArrayList<String> getStringArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(jSONArray.getString(i10));
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    public String getStringArrayAsJsonString(ArrayList<String> arrayList) {
        if (arrayList == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder("[");
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (arrayList.get(i10) == null) {
                sb2.append("null");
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

    public HashMap<String, Boolean> getStringBooleanMap(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap<String, Boolean> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                map.put(next, jSONObject.isNull(next) ? null : Boolean.valueOf(jSONObject.getBoolean(next)));
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        return map;
    }

    public HashMap<String, Long> getStringLongMap(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap<String, Long> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                map.put(next, jSONObject.isNull(next) ? null : Long.valueOf(jSONObject.getLong(next)));
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        return map;
    }

    public String getStringLongMapAsJsonString(HashMap<String, Long> map) {
        if (map == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder("{");
        ArrayList arrayList = new ArrayList(map.keySet());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            try {
                sb2.append("\"");
                sb2.append((String) arrayList.get(i10));
                sb2.append("\":\"");
                sb2.append(map.get(arrayList.get(i10)));
                sb2.append("\"");
                if (i10 < arrayList.size() - 1) {
                    sb2.append(',');
                }
            } catch (Exception e10) {
                J1.c(e10.getMessage());
                return "{}";
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public HashMap<String, String> getStringMap(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                map.put(next, jSONObject.isNull(next) ? null : jSONObject.getString(next));
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        return map;
    }

    public String getStringMapAsJsonString(HashMap<String, String> map) {
        if (map == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder("{");
        ArrayList arrayList = new ArrayList(map.keySet());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            try {
                sb2.append("\"");
                sb2.append((String) arrayList.get(i10));
                sb2.append("\":\"");
                sb2.append(map.get(arrayList.get(i10)));
                sb2.append("\"");
                if (i10 < arrayList.size() - 1) {
                    sb2.append(',');
                }
            } catch (Exception e10) {
                J1.c(e10.getMessage());
                return "{}";
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public HashMap<String, P3> getStringThemeMap(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap<String, P3> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                map.put(next, jSONObject.isNull(next) ? null : new P3(jSONObject.getJSONObject(next)));
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        return map;
    }

    public String getThemesMapAsJsonString(HashMap<String, P3> map) {
        if (map == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder("{");
        ArrayList arrayList = new ArrayList(map.keySet());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            try {
                sb2.append("\"");
                sb2.append((String) arrayList.get(i10));
                sb2.append("\":");
                sb2.append(map.get(arrayList.get(i10)).b());
                if (i10 < arrayList.size() - 1) {
                    sb2.append(',');
                }
            } catch (Exception e10) {
                J1.c(e10.getMessage());
                return "{}";
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public <T> Y3<T> getTriggerChildContract(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.has("left") ? new C2497a4(jSONObject) : new Z3(jSONObject);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return null;
        }
    }

    public <T> ArrayList<Y3<T>> getTriggerChildesContract(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList<Y3<T>> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                if (jSONArray.getJSONObject(i10).has("left")) {
                    arrayList.add(new C2497a4(jSONArray.getJSONObject(i10)));
                } else {
                    arrayList.add(new Z3(jSONArray.getJSONObject(i10)));
                }
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        return arrayList;
    }

    public String rulesAsJsoString(List<Z2> list) {
        if (list == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder("[");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).toJsonString());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(']');
        return sb2.toString();
    }
}
