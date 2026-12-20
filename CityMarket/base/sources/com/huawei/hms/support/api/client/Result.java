package com.huawei.hms.support.api.client;

import com.huawei.hms.core.aidl.f;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Result implements f {
    private Status status = Status.FAILURE;

    public Status getStatus() {
        return this.status;
    }

    public void setStatus(Status status) {
        if (status == null) {
            return;
        }
        this.status = status;
    }
}
