package com.huawei.hms.common;

import com.huawei.hms.support.api.client.Status;

/* JADX INFO: loaded from: classes.dex */
public class ApiException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Status f22683a;

    public ApiException(Status status) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(status.getStatusCode());
        sb2.append(": ");
        sb2.append(status.getStatusMessage() != null ? status.getStatusMessage() : "");
        super(sb2.toString());
        this.f22683a = status;
    }

    public int getStatusCode() {
        return this.f22683a.getStatusCode();
    }

    @Deprecated
    public String getStatusMessage() {
        return this.f22683a.getStatusMessage();
    }
}
