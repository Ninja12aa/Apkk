package com.huawei.location.lite.common.plug;

import com.huawei.location.lite.common.plug.PluginRespResult;

/* loaded from: classes5.dex */
public interface IPluginResult<T extends PluginRespResult> {
    void onResult(T t);
}
