package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public abstract class zzio {
    private static volatile int zzd = 100;
    int zzb;

    public static long zza(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static int zze(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public abstract int zza(int i);

    public abstract int zzc();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzio zza(byte[] bArr, int i, int i2, boolean z) {
        zzin zzinVar = new zzin(bArr, i2);
        try {
            zzinVar.zza(i2);
            return zzinVar;
        } catch (zzjs e) {
            throw new IllegalArgumentException(e);
        }
    }

    private zzio() {
        this.zzb = zzd;
    }
}
