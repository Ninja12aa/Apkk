package com.onesignal;

import android.content.Context;

/* loaded from: classes3.dex */
public final class m2 {

    /* renamed from: a, reason: collision with root package name */
    public static final m2 f25361a = new m2();

    private m2() {
    }

    public final boolean a(Context context) {
        aa.k.f(context, "context");
        return !aa.k.a("DISABLE", OSUtils.f(context, "com.onesignal.NotificationOpened.DEFAULT"));
    }

    public final boolean b(Context context) {
        aa.k.f(context, "context");
        return OSUtils.g(context, "com.onesignal.suppressLaunchURLs");
    }
}
