package com.huawei.hms.common.api;

import com.huawei.hms.support.api.client.Result;

/* JADX INFO: loaded from: classes.dex */
public class Response<T extends Result> {
    protected T result;

    public Response() {
    }

    public Response(T t10) {
        this.result = t10;
    }

    public T getResult() {
        return this.result;
    }

    public void setResult(T t10) {
        this.result = t10;
    }
}
