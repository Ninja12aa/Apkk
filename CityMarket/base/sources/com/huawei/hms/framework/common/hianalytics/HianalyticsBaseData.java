package com.huawei.hms.framework.common.hianalytics;

import com.huawei.hms.framework.common.Logger;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class HianalyticsBaseData {
    public static final String EVENT_ID = "url_request";
    public static final int FALSE = 0;
    public static final String SDK_NAME = "sdk_name";
    public static final String SDK_TYPE = "sdk_type";
    public static final String SDK_VERSION = "sdk_version";
    public static final int TRUE = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap<String, String> f22893a;

    public HianalyticsBaseData() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        this.f22893a = linkedHashMap;
        linkedHashMap.put(SDK_TYPE, "UxPP");
        linkedHashMap.put(SDK_NAME, "networkkit");
    }

    public LinkedHashMap<String, String> get() {
        return this.f22893a;
    }

    public HianalyticsBaseData put(String str, long j10) {
        if (str == null) {
            Logger.v("HianalyticsBaseData", "key = null : value = " + j10);
        } else {
            this.f22893a.put(str, "" + j10);
        }
        return this;
    }

    public HianalyticsBaseData put(String str, String str2) {
        if (str == null || str2 == null) {
            Logger.v("HianalyticsBaseData", "key = " + str + " : value = " + str2);
        } else {
            this.f22893a.put(str, str2);
        }
        return this;
    }

    public HianalyticsBaseData put(LinkedHashMap<String, String> linkedHashMap) {
        if (linkedHashMap == null || linkedHashMap.isEmpty()) {
            Logger.v("HianalyticsBaseData", "data is null");
        } else {
            this.f22893a.putAll(linkedHashMap);
        }
        return this;
    }

    public HianalyticsBaseData putIfNotDefault(String str, long j10, long j11) {
        return j10 == j11 ? this : put(str, j10);
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : get().entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        } catch (JSONException e10) {
            Logger.w("HianalyticsBaseData", "catch JSONException", e10);
        }
        return jSONObject.toString();
    }
}
