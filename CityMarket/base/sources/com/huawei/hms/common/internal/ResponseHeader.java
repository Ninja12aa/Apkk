package com.huawei.hms.common.internal;

import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.core.aidl.f;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import org.json.JSONException;
import org.json.JSONObject;
import p373x8.a;

/* JADX INFO: loaded from: classes.dex */
public class ResponseHeader implements f, ResponseErrorCode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @a
    public int f22817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @a
    public int f22818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @a
    public String f22819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @a
    public String f22820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @a
    public String f22821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @a
    public String f22822f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @a
    public String f22823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @a
    public String f22824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @a
    public String f22825i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @a
    public String f22826j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Parcelable f22827k;

    public ResponseHeader() {
    }

    public ResponseHeader(int i10, int i11, String str) {
        this.f22817a = i10;
        this.f22818b = i11;
        this.f22819c = str;
    }

    public boolean fromJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f22817a = JsonUtil.getIntValue(jSONObject, "status_code");
            this.f22818b = JsonUtil.getIntValue(jSONObject, "error_code");
            this.f22819c = JsonUtil.getStringValue(jSONObject, "error_reason");
            this.f22820d = JsonUtil.getStringValue(jSONObject, "srv_name");
            this.f22821e = JsonUtil.getStringValue(jSONObject, "api_name");
            this.f22822f = JsonUtil.getStringValue(jSONObject, HiAnalyticsConstant.BI_KEY_APP_ID);
            this.f22823g = JsonUtil.getStringValue(jSONObject, "pkg_name");
            this.f22824h = JsonUtil.getStringValue(jSONObject, "session_id");
            this.f22825i = JsonUtil.getStringValue(jSONObject, CommonCode.MapKey.TRANSACTION_ID);
            this.f22826j = JsonUtil.getStringValue(jSONObject, CommonCode.MapKey.HAS_RESOLUTION);
            return true;
        } catch (JSONException e10) {
            HMSLog.e("ResponseHeader", "fromJson failed: " + e10.getMessage());
            return false;
        }
    }

    public String getActualAppID() {
        if (TextUtils.isEmpty(this.f22822f)) {
            return "";
        }
        String[] strArrSplit = this.f22822f.split("\\|");
        if (strArrSplit.length == 0) {
            return "";
        }
        return strArrSplit.length == 1 ? strArrSplit[0] : strArrSplit[1];
    }

    public String getApiName() {
        return this.f22821e;
    }

    public String getAppID() {
        return this.f22822f;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public int getErrorCode() {
        return this.f22818b;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public String getErrorReason() {
        return this.f22819c;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public Parcelable getParcelable() {
        return this.f22827k;
    }

    public String getPkgName() {
        return this.f22823g;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public String getResolution() {
        return this.f22826j;
    }

    public String getSessionId() {
        return this.f22824h;
    }

    public String getSrvName() {
        return this.f22820d;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public int getStatusCode() {
        return this.f22817a;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public String getTransactionId() {
        return this.f22825i;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public boolean hasResolution() {
        return this.f22827k != null;
    }

    public boolean isSuccess() {
        return this.f22817a == 0;
    }

    public void setApiName(String str) {
        this.f22821e = str;
    }

    public void setAppID(String str) {
        this.f22822f = str;
    }

    public void setErrorCode(int i10) {
        this.f22818b = i10;
    }

    public void setErrorReason(String str) {
        this.f22819c = str;
    }

    public void setParcelable(Parcelable parcelable) {
        this.f22827k = parcelable;
    }

    public void setPkgName(String str) {
        this.f22823g = str;
    }

    public void setResolution(String str) {
        this.f22826j = str;
    }

    public void setSessionId(String str) {
        this.f22824h = str;
    }

    public void setSrvName(String str) {
        this.f22820d = str;
    }

    public void setStatusCode(int i10) {
        this.f22817a = i10;
    }

    public void setTransactionId(String str) {
        this.f22825i = str;
    }

    public String toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status_code", this.f22817a);
            jSONObject.put("error_code", this.f22818b);
            jSONObject.put("error_reason", this.f22819c);
            jSONObject.put("srv_name", this.f22820d);
            jSONObject.put("api_name", this.f22821e);
            jSONObject.put(HiAnalyticsConstant.BI_KEY_APP_ID, this.f22822f);
            jSONObject.put("pkg_name", this.f22823g);
            if (!TextUtils.isEmpty(this.f22824h)) {
                jSONObject.put("session_id", this.f22824h);
            }
            jSONObject.put(CommonCode.MapKey.TRANSACTION_ID, this.f22825i);
            jSONObject.put(CommonCode.MapKey.HAS_RESOLUTION, this.f22826j);
        } catch (JSONException e10) {
            HMSLog.e("ResponseHeader", "toJson failed: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public String toString() {
        return "status_code:" + this.f22817a + ", error_code:" + this.f22818b + ", api_name:" + this.f22821e + ", app_id:" + this.f22822f + ", pkg_name:" + this.f22823g + ", session_id:*, transaction_id:" + this.f22825i + ", resolution:" + this.f22826j;
    }
}
