package com.huawei.hms.update.ui;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class UpdateBean implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f22999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f23000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f23002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f23003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f23004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f23005h = true;

    public String getClientAppId() {
        return this.f23002e;
    }

    public String getClientAppName() {
        return this.f23003f;
    }

    public String getClientPackageName() {
        return this.f23000c;
    }

    public int getClientVersionCode() {
        return Integer.valueOf(this.f23001d).intValue();
    }

    public boolean getResolutionInstallHMS() {
        return this.f22999b;
    }

    public ArrayList getTypeList() {
        return this.f23004g;
    }

    public boolean isHmsOrApkUpgrade() {
        return Boolean.valueOf(this.f22998a).booleanValue();
    }

    public boolean isNeedConfirm() {
        return Boolean.valueOf(this.f23005h).booleanValue();
    }

    public void setClientAppId(String str) {
        this.f23002e = str;
    }

    public void setClientAppName(String str) {
        this.f23003f = str;
    }

    public void setClientPackageName(String str) {
        this.f23000c = str;
    }

    public void setClientVersionCode(int i10) {
        this.f23001d = i10;
    }

    public void setHmsOrApkUpgrade(boolean z10) {
        this.f22998a = z10;
    }

    public void setNeedConfirm(boolean z10) {
        this.f23005h = z10;
    }

    public void setResolutionInstallHMS(boolean z10) {
        this.f22999b = z10;
    }

    public void setTypeList(ArrayList arrayList) {
        this.f23004g = arrayList;
    }
}
