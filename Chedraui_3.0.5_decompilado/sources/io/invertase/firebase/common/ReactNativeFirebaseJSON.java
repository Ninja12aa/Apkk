package io.invertase.firebase.common;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ReactNativeFirebaseJSON {
    private static ReactNativeFirebaseJSON sharedInstance = new ReactNativeFirebaseJSON();
    private JSONObject jsonObject;

    public String getRawJSON() {
        return "{}";
    }

    private ReactNativeFirebaseJSON() {
        try {
            this.jsonObject = new JSONObject("{}");
        } catch (JSONException unused) {
        }
    }

    public static ReactNativeFirebaseJSON getSharedInstance() {
        return sharedInstance;
    }

    public boolean contains(String key) {
        JSONObject jSONObject = this.jsonObject;
        if (jSONObject == null) {
            return false;
        }
        return jSONObject.has(key);
    }

    public boolean getBooleanValue(String key, boolean defaultValue) {
        JSONObject jSONObject = this.jsonObject;
        return jSONObject == null ? defaultValue : jSONObject.optBoolean(key, defaultValue);
    }

    public int getIntValue(String key, int defaultValue) {
        JSONObject jSONObject = this.jsonObject;
        return jSONObject == null ? defaultValue : jSONObject.optInt(key, defaultValue);
    }

    public long getLongValue(String key, long defaultValue) {
        JSONObject jSONObject = this.jsonObject;
        return jSONObject == null ? defaultValue : jSONObject.optLong(key, defaultValue);
    }

    public String getStringValue(String key, String defaultValue) {
        JSONObject jSONObject = this.jsonObject;
        return jSONObject == null ? defaultValue : jSONObject.optString(key, defaultValue);
    }

    public ArrayList<String> getArrayValue(String key) {
        ArrayList<String> arrayList = new ArrayList<>();
        JSONObject jSONObject = this.jsonObject;
        if (jSONObject == null) {
            return arrayList;
        }
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray(key);
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    arrayList.add(optJSONArray.getString(i));
                }
            }
        } catch (JSONException unused) {
        }
        return arrayList;
    }

    public WritableMap getAll() {
        WritableMap createMap = Arguments.createMap();
        JSONArray names = this.jsonObject.names();
        for (int i = 0; i < names.length(); i++) {
            try {
                String string = names.getString(i);
                SharedUtils.mapPutValue(string, this.jsonObject.get(string), createMap);
            } catch (JSONException unused) {
            }
        }
        return createMap;
    }
}
