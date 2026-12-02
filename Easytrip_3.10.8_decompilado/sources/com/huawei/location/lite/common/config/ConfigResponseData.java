package com.huawei.location.lite.common.config;

import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;
import com.google.gson.annotations.SerializedName;
import com.huawei.location.lite.common.http.response.BaseResponse;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public class ConfigResponseData extends BaseResponse {

    @SerializedName("data")
    private ArrayList<ConfigResponseItem> data;

    @Override // com.huawei.location.lite.common.http.response.BaseResponse
    public String getApiCode() {
        return String.valueOf(this.code);
    }

    public ArrayList<ConfigResponseItem> getData() {
        return this.data;
    }

    @Override // com.huawei.location.lite.common.http.response.BaseResponse
    public boolean isSuccess() {
        return TextUtils.equals(this.code, AppEventsConstants.EVENT_PARAM_VALUE_NO) || TextUtils.isEmpty(this.code);
    }
}
