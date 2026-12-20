package com.google.firebase.crashlytics.internal.common;

import android.os.Process;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BackgroundPriorityRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC2436d implements Runnable {
    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        a();
    }
}
