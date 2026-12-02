package com.huawei.location.lite.common.http.callback;

import com.huawei.location.lite.common.http.exception.OnErrorException;
import com.huawei.location.lite.common.http.exception.OnFailureException;
import com.huawei.location.lite.common.http.response.BaseResponse;

/* loaded from: classes5.dex */
public interface IHttpCallback<T extends BaseResponse> {
    void onError(OnErrorException onErrorException);

    void onFailure(OnFailureException onFailureException);

    void onSuccess(T t);
}
