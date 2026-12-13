package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
final class zzans {
    private static boolean zza(byte b9) {
        return b9 > -65;
    }

    public static /* synthetic */ void zza(byte b9, byte b10, byte b11, byte b12, char[] cArr, int i9) {
        if (!zza(b10)) {
            if ((((b10 + 112) + (b9 << 28)) >> 30) == 0 && !zza(b11) && !zza(b12)) {
                int i10 = ((b9 & 7) << 18) | ((b10 & 63) << 12) | ((b11 & 63) << 6) | (b12 & 63);
                cArr[i9] = (char) ((i10 >>> 10) + 55232);
                cArr[i9 + 1] = (char) ((i10 & 1023) + 56320);
                return;
            }
        }
        throw zzalf.zzd();
    }

    public static /* synthetic */ void zza(byte b9, char[] cArr, int i9) {
        cArr[i9] = (char) b9;
    }

    public static /* synthetic */ void zza(byte b9, byte b10, byte b11, char[] cArr, int i9) {
        if (!zza(b10) && ((b9 != -32 || b10 >= -96) && ((b9 != -19 || b10 < -96) && !zza(b11)))) {
            cArr[i9] = (char) (((b9 & 15) << 12) | ((b10 & 63) << 6) | (b11 & 63));
            return;
        }
        throw zzalf.zzd();
    }

    public static /* synthetic */ void zza(byte b9, byte b10, char[] cArr, int i9) {
        if (b9 >= -62 && !zza(b10)) {
            cArr[i9] = (char) (((b9 & 31) << 6) | (b10 & 63));
            return;
        }
        throw zzalf.zzd();
    }
}
