package com.google.android.gms.internal.measurement;

import android.os.SystemClock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class hg extends com.google.common.base.C {
    @Override // com.google.common.base.C
    public final long a() {
        return SystemClock.elapsedRealtime() * 1000000;
    }
}
