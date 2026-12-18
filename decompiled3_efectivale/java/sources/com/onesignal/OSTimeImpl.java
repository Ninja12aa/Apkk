package com.onesignal;

import android.os.SystemClock;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class OSTimeImpl implements OSTime {
    @Override // com.onesignal.OSTime
    public long getCurrentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // com.onesignal.OSTime
    public long getElapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }
}
