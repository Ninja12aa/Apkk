package com.huawei.hms.common.internal;

import android.app.Activity;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.entity.auth.Scope;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ClientSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<Scope> f22779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f22780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<String> f22781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f22782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SubAppInfo f22783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference<Activity> f22784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f22785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f22786j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f22787k;

    public ClientSettings(String str, String str2, List<Scope> list, String str3, List<String> list2) {
        this.f22777a = str;
        this.f22778b = str2;
        this.f22779c = list;
        this.f22780d = str3;
        this.f22781e = list2;
    }

    public ClientSettings(String str, String str2, List<Scope> list, String str3, List<String> list2, SubAppInfo subAppInfo) {
        this(str, str2, list, str3, list2);
        this.f22783g = subAppInfo;
    }

    public List<String> getApiName() {
        return this.f22781e;
    }

    public String getAppID() {
        return this.f22780d;
    }

    public String getClientClassName() {
        return this.f22778b;
    }

    public String getClientPackageName() {
        return this.f22777a;
    }

    public Activity getCpActivity() {
        WeakReference<Activity> weakReference = this.f22784h;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public String getCpID() {
        return this.f22782f;
    }

    public String getInnerHmsPkg() {
        return this.f22786j;
    }

    public List<Scope> getScopes() {
        return this.f22779c;
    }

    public SubAppInfo getSubAppID() {
        return this.f22783g;
    }

    public boolean isHasActivity() {
        return this.f22785i;
    }

    public boolean isUseInnerHms() {
        return this.f22787k;
    }

    public void setApiName(List<String> list) {
        this.f22781e = list;
    }

    public void setAppID(String str) {
        this.f22780d = str;
    }

    public void setClientClassName(String str) {
        this.f22778b = str;
    }

    public void setClientPackageName(String str) {
        this.f22777a = str;
    }

    public void setCpActivity(Activity activity) {
        this.f22784h = new WeakReference<>(activity);
        this.f22785i = true;
    }

    public void setCpID(String str) {
        this.f22782f = str;
    }

    public void setInnerHmsPkg(String str) {
        this.f22786j = str;
    }

    public void setScopes(List<Scope> list) {
        this.f22779c = list;
    }

    public void setSubAppId(SubAppInfo subAppInfo) {
        this.f22783g = subAppInfo;
    }

    public void setUseInnerHms(boolean z10) {
        this.f22787k = z10;
    }
}
