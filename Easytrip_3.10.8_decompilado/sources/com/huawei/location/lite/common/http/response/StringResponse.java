package com.huawei.location.lite.common.http.response;

import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;

/* loaded from: classes5.dex */
public class StringResponse extends BaseResponse {
    private String body;

    @Override // com.huawei.location.lite.common.http.response.BaseResponse
    public String getApiCode() {
        return this.code;
    }

    public String getBody() {
        return this.body;
    }

    @Override // com.huawei.location.lite.common.http.response.BaseResponse
    public boolean isSuccess() {
        return TextUtils.equals(this.code, AppEventsConstants.EVENT_PARAM_VALUE_NO);
    }
}
