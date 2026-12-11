package com.google.firebase;

import android.os.SystemClock;

/* loaded from: classes.dex */
public abstract class StartupTime {
    public static StartupTime create(long j, long j6, long j7) {
        return new AutoValue_StartupTime(j, j6, j7);
    }

    public static StartupTime now() {
        return create(System.currentTimeMillis(), SystemClock.elapsedRealtime(), SystemClock.uptimeMillis());
    }

    public abstract long getElapsedRealtime();

    public abstract long getEpochMillis();

    public abstract long getUptimeMillis();
}
