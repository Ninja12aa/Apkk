package com.huawei.hms.support.api.entity.push;

import com.huawei.hms.core.aidl.f;
import p373x8.a;

/* JADX INFO: loaded from: classes3.dex */
public class SubscribeNotificationResp implements f {

    @a
    private int retCode = -1;

    @a
    private String subscribeResults;

    public int getRetCode() {
        return this.retCode;
    }

    public String getSubscribeResults() {
        return this.subscribeResults;
    }

    public void setRetCode(int i10) {
        this.retCode = i10;
    }

    public void setSubscribeResults(String str) {
        this.subscribeResults = str;
    }
}
