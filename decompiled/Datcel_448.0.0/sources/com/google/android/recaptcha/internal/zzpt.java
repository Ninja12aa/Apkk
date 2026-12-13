package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
final class zzpt {
    public static /* bridge */ /* synthetic */ void zza(byte b9, byte b10, byte b11, byte b12, char[] cArr, int i9) {
        if (!zze(b10)) {
            if ((((b10 + 112) + (b9 << 28)) >> 30) == 0 && !zze(b11) && !zze(b12)) {
                int i10 = ((b9 & 7) << 18) | ((b10 & 63) << 12) | ((b11 & 63) << 6) | (b12 & 63);
                cArr[i9] = (char) ((i10 >>> 10) + 55232);
                cArr[i9 + 1] = (char) ((i10 & 1023) + 56320);
                return;
            }
        }
        throw new zznn("Protocol message had invalid UTF-8.");
    }

    public static /* bridge */ /* synthetic */ void zzb(byte b9, byte b10, byte b11, char[] cArr, int i9) {
        if (!zze(b10)) {
            if (b9 == -32) {
                if (b10 >= -96) {
                    b9 = -32;
                }
            }
            if (b9 == -19) {
                if (b10 < -96) {
                    b9 = -19;
                }
            }
            if (!zze(b11)) {
                cArr[i9] = (char) (((b9 & 15) << 12) | ((b10 & 63) << 6) | (b11 & 63));
                return;
            }
        }
        throw new zznn("Protocol message had invalid UTF-8.");
    }

    public static /* bridge */ /* synthetic */ void zzc(byte b9, byte b10, char[] cArr, int i9) {
        if (b9 < -62 || zze(b10)) {
            throw new zznn("Protocol message had invalid UTF-8.");
        }
        cArr[i9] = (char) (((b9 & 31) << 6) | (b10 & 63));
    }

    public static /* bridge */ /* synthetic */ boolean zzd(byte b9) {
        return b9 >= 0;
    }

    private static boolean zze(byte b9) {
        return b9 > -65;
    }
}
