package com.facebook.appevents.internal;

import H1.w;
import android.content.SharedPreferences;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class AppLinkManager$preferences$2 extends m implements R4.a {
    public static final AppLinkManager$preferences$2 INSTANCE = new AppLinkManager$preferences$2();

    public AppLinkManager$preferences$2() {
        super(0);
    }

    @Override // R4.a
    public final SharedPreferences invoke() {
        return w.a().getSharedPreferences(AppLinkManager.APPLINK_INFO, 0);
    }
}
