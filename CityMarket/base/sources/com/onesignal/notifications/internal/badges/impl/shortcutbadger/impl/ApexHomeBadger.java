package com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl;

import Ra.a;
import Ra.b;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ApexHomeBadger implements a {
    @Override // Ra.a
    public final List<String> a() {
        return Arrays.asList("com.anddoes.launcher");
    }

    @Override // Ra.a
    public final void b(Context context, ComponentName componentName, int i10) throws b {
        Intent intent = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        intent.putExtra("package", componentName.getPackageName());
        intent.putExtra("count", i10);
        intent.putExtra(Constants.CLASS, componentName.getClassName());
        if (Ta.a.a(context, intent)) {
            context.sendBroadcast(intent);
        } else {
            throw new b("unable to resolve intent: " + intent.toString());
        }
    }
}
