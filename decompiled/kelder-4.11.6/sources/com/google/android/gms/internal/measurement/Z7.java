package com.google.android.gms.internal.measurement;

import android.os.SystemClock;

/* loaded from: classes.dex */
public abstract class Z7 {

    /* renamed from: a, reason: collision with root package name */
    public static final Y7 f7230a;

    static {
        Y7 y7;
        try {
            SystemClock.elapsedRealtimeNanos();
            y7 = new Y7(0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            y7 = new Y7(1);
        }
        f7230a = y7;
    }
}
