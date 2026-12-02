package com.google.android.gms.internal.tflite_java;

import java.util.concurrent.Executor;

/* compiled from: com.google.android.gms:play-services-tflite-java@@16.3.0 */
/* loaded from: classes2.dex */
enum zzm implements Executor {
    INSTANCE;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
