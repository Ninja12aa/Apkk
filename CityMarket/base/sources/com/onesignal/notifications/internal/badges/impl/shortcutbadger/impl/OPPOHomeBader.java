package com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl;

import Ra.a;
import Ra.b;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class OPPOHomeBader implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25911a = -1;

    @Override // Ra.a
    public final List<String> a() {
        return Collections.singletonList("com.oppo.launcher");
    }

    @Override // Ra.a
    public final void b(Context context, ComponentName componentName, int i10) throws b {
        if (this.f25911a == i10) {
            return;
        }
        this.f25911a = i10;
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("app_badge_count", i10);
            context.getContentResolver().call(Uri.parse("content://com.android.badge/badge"), "setAppBadgeCount", (String) null, bundle);
        } catch (Throwable unused) {
            throw new b("Unable to execute Badge By Content Provider");
        }
    }
}
