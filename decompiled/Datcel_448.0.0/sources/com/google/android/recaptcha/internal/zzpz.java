package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzpz {
    static {
        zzmj zzi = zzml.zzi();
        zzi.zzf(-315576000000L);
        zzi.zze(-999999999);
        zzmj zzi2 = zzml.zzi();
        zzi2.zzf(315576000000L);
        zzi2.zze(999999999);
        zzmj zzi3 = zzml.zzi();
        zzi3.zzf(0L);
        zzi3.zze(0);
    }

    public static zzml zza(long j9) {
        int i9 = (int) (j9 % 1000000000);
        long j10 = j9 / 1000000000;
        if (i9 <= -1000000000 || i9 >= 1000000000) {
            j10 = zzkk.zza(j10, i9 / 1000000000);
            i9 %= 1000000000;
        }
        if (j10 > 0 && i9 < 0) {
            i9 += 1000000000;
            j10--;
        }
        if (j10 < 0 && i9 > 0) {
            i9 -= 1000000000;
            j10++;
        }
        zzmj zzi = zzml.zzi();
        zzi.zzf(j10);
        zzi.zze(i9);
        zzml zzmlVar = (zzml) zzi.zzk();
        long zzg = zzmlVar.zzg();
        int zzf = zzmlVar.zzf();
        if (zzg >= -315576000000L && zzg <= 315576000000L && zzf >= -999999999 && zzf < 1000000000 && ((zzg >= 0 && zzf >= 0) || (zzg <= 0 && zzf <= 0))) {
            return zzmlVar;
        }
        throw new IllegalArgumentException("Duration is not valid. See proto definition for valid values. Seconds (" + zzg + ") must be in range [-315,576,000,000, +315,576,000,000]. Nanos (" + zzf + ") must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds");
    }
}
