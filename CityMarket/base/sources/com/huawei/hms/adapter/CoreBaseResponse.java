package com.huawei.hms.adapter;

import android.app.PendingIntent;
import android.content.Intent;
import com.huawei.hms.core.aidl.f;
import p373x8.a;

/* JADX INFO: loaded from: classes.dex */
public class CoreBaseResponse implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @a
    public String f22580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @a
    public String f22581b;

    @a
    public Intent intent;

    @a
    public PendingIntent pendingIntent;

    public Intent getIntent() {
        return this.intent;
    }

    public String getJsonBody() {
        return this.f22581b;
    }

    public String getJsonHeader() {
        return this.f22580a;
    }

    public PendingIntent getPendingIntent() {
        return this.pendingIntent;
    }

    public void setIntent(Intent intent) {
        this.intent = intent;
    }

    public void setJsonBody(String str) {
        this.f22581b = str;
    }

    public void setJsonHeader(String str) {
        this.f22580a = str;
    }

    public void setPendingIntent(PendingIntent pendingIntent) {
        this.pendingIntent = pendingIntent;
    }
}
