package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public final class zzbc {
    public static long zza(long j9, long j10) {
        long j11 = j9 + j10;
        zzbb.zza(((j9 ^ j10) < 0) | ((j9 ^ j11) >= 0), "checkedAdd", j9, j10);
        return j11;
    }

    public static long zzb(long j9, long j10) {
        long j11 = j9 - 1;
        zzbb.zza(((1 ^ j9) >= 0) | ((j9 ^ j11) >= 0), "checkedSubtract", j9, 1L);
        return j11;
    }
}
