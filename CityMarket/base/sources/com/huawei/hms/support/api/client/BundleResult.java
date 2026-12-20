package com.huawei.hms.support.api.client;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public class BundleResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bundle f22951b;

    public BundleResult(int i10, Bundle bundle) {
        this.f22950a = i10;
        this.f22951b = bundle;
    }

    public int getResultCode() {
        return this.f22950a;
    }

    public Bundle getRspBody() {
        return this.f22951b;
    }

    public void setResultCode(int i10) {
        this.f22950a = i10;
    }

    public void setRspBody(Bundle bundle) {
        this.f22951b = bundle;
    }
}
