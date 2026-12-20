package com.huawei.hms.support.api.client;

import com.huawei.hms.core.aidl.e;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface AidlApiClient extends ApiClient {
    List<String> getApiNameList();

    e getService();
}
