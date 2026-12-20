package com.huawei.hms.support.api.entity.push;

import com.huawei.hms.core.aidl.f;
import p183l7.i;
import p373x8.a;

/* JADX INFO: loaded from: classes3.dex */
public class EnableNotifyReq implements f {

    @a
    private boolean enable;

    @a
    private String packageName;

    public String getPackageName() {
        return this.packageName;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("EnableNotifyReq{packageName='");
        sb2.append(this.packageName);
        sb2.append("', enable=");
        return i.j(sb2, this.enable, '}');
    }
}
