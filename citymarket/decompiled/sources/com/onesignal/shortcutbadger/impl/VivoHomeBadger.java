package com.onesignal.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.google.firebase.messaging.Constants;
import j7.a;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public class VivoHomeBadger implements a {
    @Override // j7.a
    public List a() {
        return Arrays.asList("com.vivo.launcher");
    }

    @Override // j7.a
    public void b(Context context, ComponentName componentName, int i10) {
        Intent intent = new Intent("launcher.action.CHANGE_APPLICATION_NOTIFICATION_NUM");
        intent.putExtra(Constants.FirelogAnalytics.PARAM_PACKAGE_NAME, context.getPackageName());
        intent.putExtra("className", componentName.getClassName());
        intent.putExtra("notificationNum", i10);
        context.sendBroadcast(intent);
    }
}
