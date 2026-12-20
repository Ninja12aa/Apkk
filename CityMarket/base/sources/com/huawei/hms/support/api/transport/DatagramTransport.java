package com.huawei.hms.support.api.transport;

import com.huawei.hms.core.aidl.f;
import com.huawei.hms.support.api.client.ApiClient;

/* JADX INFO: loaded from: classes3.dex */
public interface DatagramTransport {

    public interface a {
        void a(int i10, f fVar);
    }

    void post(ApiClient apiClient, a aVar);

    void send(ApiClient apiClient, a aVar);
}
