package com.onesignal;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public class OSBackgroundManager {
    public final void runRunnableOnThread(@NotNull Runnable runnable, @NotNull String str) {
        h.f(runnable, "runnable");
        h.f(str, "threadName");
        if (OSUtils.isRunningOnMainThread()) {
            new Thread(runnable, str).start();
        } else {
            runnable.run();
        }
    }
}
