package com.facebook.appevents;

import N1.w;

/* loaded from: classes.dex */
public final class AppEventsManager {
    public static final AppEventsManager INSTANCE = new AppEventsManager();

    private AppEventsManager() {
    }

    public static final void start() {
        if (S1.a.b(AppEventsManager.class)) {
            return;
        }
        try {
            AppEventsManager$start$1 appEventsManager$start$1 = new AppEventsManager$start$1();
            w wVar = w.f2740a;
            w.f2744e.add(appEventsManager$start$1);
            w.d();
        } catch (Throwable th) {
            S1.a.a(AppEventsManager.class, th);
        }
    }
}
