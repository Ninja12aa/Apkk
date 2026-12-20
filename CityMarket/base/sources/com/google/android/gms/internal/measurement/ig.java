package com.google.android.gms.internal.measurement;

import android.os.SystemClock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class ig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.common.base.C f18081a;

    static {
        com.google.common.base.C hgVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            hgVar = new gg();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            hgVar = new hg();
        }
        f18081a = hgVar;
    }
}
