package com.huawei.hms.common.internal;

import p214n8.e;

/* JADX INFO: loaded from: classes.dex */
public class TaskApiCallWrapper<TResult> extends BaseContentWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TaskApiCall<? extends AnyClient, TResult> f22836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e<TResult> f22837b;

    public TaskApiCallWrapper(TaskApiCall<? extends AnyClient, TResult> taskApiCall, e<TResult> eVar) {
        super(1);
        this.f22836a = taskApiCall;
        this.f22837b = eVar;
    }

    public TaskApiCall<? extends AnyClient, TResult> getTaskApiCall() {
        return this.f22836a;
    }

    public e<TResult> getTaskCompletionSource() {
        return this.f22837b;
    }
}
