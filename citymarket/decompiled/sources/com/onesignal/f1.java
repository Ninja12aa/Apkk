package com.onesignal;

/* loaded from: classes3.dex */
public abstract class f1 {
    public final void d(Runnable runnable, String str) {
        aa.k.f(runnable, "runnable");
        aa.k.f(str, "threadName");
        if (OSUtils.H()) {
            new Thread(runnable, str).start();
        } else {
            runnable.run();
        }
    }
}
