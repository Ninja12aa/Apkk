package io.sentry.android.replay.util;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class MainLooperHandler {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f9709a;

    public MainLooperHandler() {
        Looper mainLooper = Looper.getMainLooper();
        G5.i.e("getMainLooper(...)", mainLooper);
        this.f9709a = new Handler(mainLooper);
    }

    public final boolean a(Runnable runnable) {
        G5.i.f("runnable", runnable);
        return this.f9709a.post(runnable);
    }
}
