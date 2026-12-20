package com.huawei.hms.support.api;

import com.huawei.hms.core.aidl.f;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.Status;

/* JADX INFO: loaded from: classes3.dex */
public class ResolvePendingResult<T extends f> extends PendingResultImpl<ResolveResult<T>, T> {
    public ResolvePendingResult(ApiClient apiClient, String str, f fVar, Class<T> cls) {
        super(apiClient, str, fVar, cls);
    }

    public static <R extends f> ResolvePendingResult<R> build(ApiClient apiClient, String str, f fVar, Class<R> cls) {
        return new ResolvePendingResult<>(apiClient, str, fVar, cls);
    }

    public T get() {
        return (T) await().getValue();
    }

    @Override // com.huawei.hms.support.api.PendingResultImpl
    public ResolveResult<T> onComplete(T t10) {
        ResolveResult<T> resolveResult = new ResolveResult<>(t10);
        resolveResult.setStatus(new Status(0));
        return resolveResult;
    }
}
