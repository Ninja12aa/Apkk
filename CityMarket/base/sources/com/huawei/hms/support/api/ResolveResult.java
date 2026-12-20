package com.huawei.hms.support.api;

import com.huawei.hms.support.api.client.Result;

/* JADX INFO: loaded from: classes3.dex */
public class ResolveResult<T> extends Result {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f22946a;

    public ResolveResult() {
        this.f22946a = null;
    }

    public ResolveResult(T t10) {
        this.f22946a = t10;
    }

    public T getValue() {
        return this.f22946a;
    }
}
