package com.huawei.hms.common.internal;

import android.text.TextUtils;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ResponseWrap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ResponseHeader f22829b;

    public ResponseWrap(ResponseHeader responseHeader) {
        this.f22829b = responseHeader;
    }

    public boolean fromJson(String str) {
        if (this.f22829b == null) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f22829b.setStatusCode(JsonUtil.getIntValue(jSONObject, "status_code"));
            this.f22829b.setErrorCode(JsonUtil.getIntValue(jSONObject, "error_code"));
            this.f22829b.setErrorReason(JsonUtil.getStringValue(jSONObject, "error_reason"));
            this.f22829b.setSrvName(JsonUtil.getStringValue(jSONObject, "srv_name"));
            this.f22829b.setApiName(JsonUtil.getStringValue(jSONObject, "api_name"));
            this.f22829b.setAppID(JsonUtil.getStringValue(jSONObject, HiAnalyticsConstant.BI_KEY_APP_ID));
            this.f22829b.setPkgName(JsonUtil.getStringValue(jSONObject, "pkg_name"));
            this.f22829b.setSessionId(JsonUtil.getStringValue(jSONObject, "session_id"));
            this.f22829b.setTransactionId(JsonUtil.getStringValue(jSONObject, CommonCode.MapKey.TRANSACTION_ID));
            this.f22829b.setResolution(JsonUtil.getStringValue(jSONObject, CommonCode.MapKey.HAS_RESOLUTION));
            this.f22828a = JsonUtil.getStringValue(jSONObject, "body");
            return true;
        } catch (JSONException e10) {
            HMSLog.e("ResponseWrap", "fromJson failed: " + e10.getMessage());
            return false;
        }
    }

    public String getBody() {
        if (TextUtils.isEmpty(this.f22828a)) {
            this.f22828a = new JSONObject().toString();
        }
        return this.f22828a;
    }

    public ResponseHeader getResponseHeader() {
        return this.f22829b;
    }

    public void setBody(String str) {
        this.f22828a = str;
    }

    public void setResponseHeader(ResponseHeader responseHeader) {
        this.f22829b = responseHeader;
    }

    public String toJson() {
        if (this.f22829b == null) {
            return "{}";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status_code", this.f22829b.getStatusCode());
            jSONObject.put("error_code", this.f22829b.getErrorCode());
            jSONObject.put("error_reason", this.f22829b.getErrorReason());
            jSONObject.put("srv_name", this.f22829b.getSrvName());
            jSONObject.put("api_name", this.f22829b.getApiName());
            jSONObject.put(HiAnalyticsConstant.BI_KEY_APP_ID, this.f22829b.getAppID());
            jSONObject.put("pkg_name", this.f22829b.getPkgName());
            jSONObject.put(CommonCode.MapKey.TRANSACTION_ID, this.f22829b.getTransactionId());
            jSONObject.put(CommonCode.MapKey.HAS_RESOLUTION, this.f22829b.getResolution());
            String sessionId = this.f22829b.getSessionId();
            if (!TextUtils.isEmpty(sessionId)) {
                jSONObject.put("session_id", sessionId);
            }
            if (!TextUtils.isEmpty(this.f22828a)) {
                jSONObject.put("body", this.f22828a);
            }
        } catch (JSONException e10) {
            HMSLog.e("ResponseWrap", "toJson failed: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public String toString() {
        return "ResponseWrap{body='" + this.f22828a + "', responseHeader=" + this.f22829b + '}';
    }
}
