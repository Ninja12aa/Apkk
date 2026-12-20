package com.huawei.hms.support.api.entity.core;

import com.huawei.hms.core.aidl.f;
import com.huawei.hms.support.api.entity.auth.Scope;
import java.util.List;
import p373x8.a;

/* JADX INFO: loaded from: classes3.dex */
public class DisconnectInfo implements f {

    @a
    public List<String> apiNameList;

    @a
    public List<Scope> scopeList;

    public DisconnectInfo() {
    }

    public DisconnectInfo(List<Scope> list, List<String> list2) {
        this.scopeList = list;
        this.apiNameList = list2;
    }

    public List<String> getApiNameList() {
        return this.apiNameList;
    }

    public List<Scope> getScopeList() {
        return this.scopeList;
    }
}
