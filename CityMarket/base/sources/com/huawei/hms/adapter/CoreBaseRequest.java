package com.huawei.hms.adapter;

import android.os.Parcelable;
import com.huawei.hms.core.aidl.f;
import p373x8.a;

/* JADX INFO: loaded from: classes.dex */
class CoreBaseRequest implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @a
    public String f22577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @a
    public String f22578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @a
    public Parcelable f22579c;

    public String getJsonHeader() {
        return this.f22578b;
    }

    public String getJsonObject() {
        return this.f22577a;
    }

    public Parcelable getParcelable() {
        return this.f22579c;
    }

    public void setJsonHeader(String str) {
        this.f22578b = str;
    }

    public void setJsonObject(String str) {
        this.f22577a = str;
    }

    public void setParcelable(Parcelable parcelable) {
        this.f22579c = parcelable;
    }
}
