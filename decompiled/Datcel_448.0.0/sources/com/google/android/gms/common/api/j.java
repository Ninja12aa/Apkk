package com.google.android.gms.common.api;

import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public class j extends Exception {

    @Deprecated
    protected final Status mStatus;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j(Status status) {
        super(r4.toString());
        int i9 = status.f9979a;
        String str = status.f9980b;
        str = str == null ? StringUtils.EMPTY : str;
        StringBuilder sb = new StringBuilder(String.valueOf(i9).length() + 2 + String.valueOf(str).length());
        sb.append(i9);
        sb.append(": ");
        sb.append(str);
        this.mStatus = status;
    }

    public Status getStatus() {
        return this.mStatus;
    }

    public int getStatusCode() {
        return this.mStatus.f9979a;
    }

    @Deprecated
    public String getStatusMessage() {
        return this.mStatus.f9980b;
    }
}
