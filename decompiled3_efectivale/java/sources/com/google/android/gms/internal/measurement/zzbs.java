package com.google.android.gms.internal.measurement;

import android.os.Build;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class zzbs {
    public static final int zza;

    static {
        int i6;
        if (Build.VERSION.SDK_INT >= 31) {
            i6 = 33554432;
        } else {
            i6 = 0;
        }
        zza = i6;
    }
}
