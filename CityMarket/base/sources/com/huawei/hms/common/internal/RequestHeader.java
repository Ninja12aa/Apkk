package com.huawei.hms.common.internal;

import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.core.aidl.f;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import org.json.JSONException;
import org.json.JSONObject;
import p373x8.a;

/* JADX INFO: loaded from: classes.dex */
public class RequestHeader implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @a
    public String f22796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @a
    public String f22797c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @a
    public String f22799e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @a
    public String f22801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @a
    public String f22802h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @a
    public int f22803i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @a
    public int f22804j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Parcelable f22805k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @a
    public String f22798d = "";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @a
    public String f22795a = "4.0";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @a
    public int f22800f = 61300303;

    public boolean fromJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f22795a = JsonUtil.getStringValue(jSONObject, "version");
            this.f22796b = JsonUtil.getStringValue(jSONObject, "srv_name");
            this.f22797c = JsonUtil.getStringValue(jSONObject, "api_name");
            this.f22798d = JsonUtil.getStringValue(jSONObject, HiAnalyticsConstant.BI_KEY_APP_ID);
            this.f22799e = JsonUtil.getStringValue(jSONObject, "pkg_name");
            this.f22800f = JsonUtil.getIntValue(jSONObject, HianalyticsBaseData.SDK_VERSION);
            this.f22803i = JsonUtil.getIntValue(jSONObject, "kitSdkVersion");
            this.f22804j = JsonUtil.getIntValue(jSONObject, "apiLevel");
            this.f22801g = JsonUtil.getStringValue(jSONObject, "session_id");
            this.f22802h = JsonUtil.getStringValue(jSONObject, CommonCode.MapKey.TRANSACTION_ID);
            return true;
        } catch (JSONException e10) {
            HMSLog.e("RequestHeader", "fromJson failed: " + e10.getMessage());
            return false;
        }
    }

    public String getActualAppID() {
        if (TextUtils.isEmpty(this.f22798d)) {
            return "";
        }
        String[] strArrSplit = this.f22798d.split("\\|");
        if (strArrSplit.length == 0) {
            return "";
        }
        return strArrSplit.length == 1 ? strArrSplit[0] : strArrSplit[1];
    }

    public int getApiLevel() {
        return this.f22804j;
    }

    public String getApiName() {
        return this.f22797c;
    }

    public String getAppID() {
        return this.f22798d;
    }

    public int getKitSdkVersion() {
        return this.f22803i;
    }

    public Parcelable getParcelable() {
        return this.f22805k;
    }

    public String getPkgName() {
        return this.f22799e;
    }

    public int getSdkVersion() {
        return this.f22800f;
    }

    public String getSessionId() {
        return this.f22801g;
    }

    public String getSrvName() {
        return this.f22796b;
    }

    public String getTransactionId() {
        return this.f22802h;
    }

    public String getVersion() {
        return this.f22795a;
    }

    public void setApiLevel(int i10) {
        this.f22804j = i10;
    }

    public void setApiName(String str) {
        this.f22797c = str;
    }

    public void setAppID(String str) {
        this.f22798d = str;
    }

    public void setKitSdkVersion(int i10) {
        this.f22803i = i10;
    }

    public void setParcelable(Parcelable parcelable) {
        this.f22805k = parcelable;
    }

    public void setPkgName(String str) {
        this.f22799e = str;
    }

    public void setSdkVersion(int i10) {
        this.f22800f = i10;
    }

    public void setSessionId(String str) {
        this.f22801g = str;
    }

    public void setSrvName(String str) {
        this.f22796b = str;
    }

    public void setTransactionId(String str) {
        this.f22802h = str;
    }

    public void setVersion(String str) {
        this.f22795a = str;
    }

    public String toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", this.f22795a);
            jSONObject.put("srv_name", this.f22796b);
            jSONObject.put("api_name", this.f22797c);
            jSONObject.put(HiAnalyticsConstant.BI_KEY_APP_ID, this.f22798d);
            jSONObject.put("pkg_name", this.f22799e);
            jSONObject.put(HianalyticsBaseData.SDK_VERSION, this.f22800f);
            jSONObject.put("kitSdkVersion", this.f22803i);
            jSONObject.put("apiLevel", this.f22804j);
            if (!TextUtils.isEmpty(this.f22801g)) {
                jSONObject.put("session_id", this.f22801g);
            }
            jSONObject.put(CommonCode.MapKey.TRANSACTION_ID, this.f22802h);
        } catch (JSONException e10) {
            HMSLog.e("RequestHeader", "toJson failed: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public String toString() {
        return "api_name:" + this.f22797c + ", app_id:" + this.f22798d + ", pkg_name:" + this.f22799e + ", sdk_version:" + this.f22800f + ", session_id:*, transaction_id:" + this.f22802h + ", kitSdkVersion:" + this.f22803i + ", apiLevel:" + this.f22804j;
    }
}
