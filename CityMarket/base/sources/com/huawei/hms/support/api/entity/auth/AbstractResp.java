package com.huawei.hms.support.api.entity.auth;

import com.huawei.hms.core.aidl.f;
import p373x8.a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractResp implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @a
    public int f22952a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @a
    public String f22953b;

    public String getErrorReason() {
        return this.f22953b;
    }

    public int getRtnCode() {
        return this.f22952a;
    }

    public void setErrorReason(String str) {
        this.f22953b = str;
    }

    public void setRtnCode(int i10) {
        this.f22952a = i10;
    }
}
