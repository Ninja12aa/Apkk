package com.huawei.hms.activity.internal;

import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ForegroundInnerHeader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f22537c;

    public void fromJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f22535a = JsonUtil.getIntValue(jSONObject, "apkVersion");
            this.f22536b = JsonUtil.getStringValue(jSONObject, "action");
            this.f22537c = JsonUtil.getStringValue(jSONObject, "responseCallbackKey");
        } catch (JSONException e10) {
            HMSLog.e("ForegroundInnerHeader", "fromJson failed: " + e10.getMessage());
        }
    }

    public String getAction() {
        return this.f22536b;
    }

    public int getApkVersion() {
        return this.f22535a;
    }

    public String getResponseCallbackKey() {
        return this.f22537c;
    }

    public void setAction(String str) {
        this.f22536b = str;
    }

    public void setApkVersion(int i10) {
        this.f22535a = i10;
    }

    public void setResponseCallbackKey(String str) {
        this.f22537c = str;
    }

    public String toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("apkVersion", this.f22535a);
            jSONObject.put("action", this.f22536b);
            jSONObject.put("responseCallbackKey", this.f22537c);
        } catch (JSONException e10) {
            HMSLog.e("ForegroundInnerHeader", "ForegroundInnerHeader toJson failed: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public String toString() {
        return "apkVersion:" + this.f22535a + ", action:" + this.f22536b + ", responseCallbackKey:" + this.f22537c;
    }
}
