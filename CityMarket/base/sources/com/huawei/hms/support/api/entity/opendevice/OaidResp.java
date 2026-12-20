package com.huawei.hms.support.api.entity.opendevice;

import android.app.PendingIntent;
import com.huawei.hms.core.aidl.a;

/* JADX INFO: loaded from: classes3.dex */
public class OaidResp extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @p373x8.a
    public String f22962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @p373x8.a
    public boolean f22963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @p373x8.a
    public PendingIntent f22964d;

    public String getId() {
        return this.f22962b;
    }

    public PendingIntent getSettingIntent() {
        return this.f22964d;
    }

    public boolean isTrackLimited() {
        return this.f22963c;
    }

    public void setId(String str) {
        this.f22962b = str;
    }

    public void setSettingIntent(PendingIntent pendingIntent) {
        this.f22964d = pendingIntent;
    }

    public void setTrackLimited(boolean z10) {
        this.f22963c = z10;
    }
}
