package com.huawei.hms.support.api.entity.core;

import com.huawei.hms.core.aidl.f;
import com.huawei.hms.support.api.entity.auth.Scope;
import java.util.List;
import p373x8.a;

/* JADX INFO: loaded from: classes3.dex */
public class ConnectInfo implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @a
    private List<String> f22958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @a
    private List<Scope> f22959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @a
    private String f22960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @a
    private String f22961d;

    public ConnectInfo() {
    }

    public ConnectInfo(List<String> list, List<Scope> list2, String str, String str2) {
        this.f22958a = list;
        this.f22959b = list2;
        this.f22960c = str;
        this.f22961d = str2;
    }

    public List<String> getApiNameList() {
        return this.f22958a;
    }

    public String getFingerprint() {
        return this.f22960c;
    }

    public List<Scope> getScopeList() {
        return this.f22959b;
    }

    public String getSubAppID() {
        return this.f22961d;
    }

    public void setApiNameList(List<String> list) {
        this.f22958a = list;
    }

    public void setFingerprint(String str) {
        this.f22960c = str;
    }

    public void setScopeList(List<Scope> list) {
        this.f22959b = list;
    }

    public void setSubAppID(String str) {
        this.f22961d = str;
    }
}
