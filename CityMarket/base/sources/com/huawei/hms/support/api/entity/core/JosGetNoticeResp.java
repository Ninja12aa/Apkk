package com.huawei.hms.support.api.entity.core;

import android.content.Intent;
import p373x8.a;

/* JADX INFO: loaded from: classes3.dex */
public class JosGetNoticeResp extends JosBaseResp {

    @a
    private Intent noticeIntent;

    private static <T> T get(T t10) {
        return t10;
    }

    public Intent getNoticeIntent() {
        return (Intent) get(this.noticeIntent);
    }

    public void setNoticeIntent(Intent intent) {
        this.noticeIntent = intent;
    }
}
