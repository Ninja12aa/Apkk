package com.huawei.hms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class DialogRedirectImpl extends DialogRedirect {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f22788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f22790c;

    public DialogRedirectImpl(Intent intent, Activity activity, int i10) {
        this.f22790c = intent;
        this.f22788a = activity;
        this.f22789b = i10;
    }

    @Override // com.huawei.hms.common.internal.DialogRedirect
    public final void redirect() {
        Activity activity;
        Intent intent = this.f22790c;
        if (intent == null || (activity = this.f22788a) == null) {
            return;
        }
        activity.startActivityForResult(intent, this.f22789b);
    }
}
