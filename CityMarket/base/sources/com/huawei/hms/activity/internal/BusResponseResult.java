package com.huawei.hms.activity.internal;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class BusResponseResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Intent f22531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22532b;

    public int getCode() {
        return this.f22532b;
    }

    public Intent getIntent() {
        return this.f22531a;
    }

    public void setCode(int i10) {
        this.f22532b = i10;
    }

    public void setIntent(Intent intent) {
        this.f22531a = intent;
    }
}
