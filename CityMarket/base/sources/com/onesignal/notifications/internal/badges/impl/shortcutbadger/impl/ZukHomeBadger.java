package com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl;

import Ra.a;
import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ZukHomeBadger implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f25917a = Uri.parse("content://com.android.badge/badge");

    @Override // Ra.a
    public final List<String> a() {
        return Collections.singletonList("com.zui.launcher");
    }

    @Override // Ra.a
    @TargetApi(11)
    public final void b(Context context, ComponentName componentName, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("app_badge_count", i10);
        context.getContentResolver().call(this.f25917a, "setAppBadgeCount", (String) null, bundle);
    }
}
