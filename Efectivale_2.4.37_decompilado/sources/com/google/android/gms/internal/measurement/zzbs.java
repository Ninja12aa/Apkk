package com.google.android.gms.internal.measurement;

import android.os.Build;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
