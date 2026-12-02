package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class zzmy {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void zza(byte b7, byte b8, byte b9, byte b10, char[] cArr, int i6) {
        if (!zze(b8) && (((b7 << 28) + (b8 + 112)) >> 30) == 0 && !zze(b9) && !zze(b10)) {
            int i7 = ((b7 & 7) << 18) | ((b8 & 63) << 12) | ((b9 & 63) << 6) | (b10 & 63);
            cArr[i6] = (char) ((i7 >>> 10) + 55232);
            cArr[i6 + 1] = (char) ((i7 & 1023) + 56320);
            return;
        }
        throw zzko.zzc();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void zzb(byte b7, byte b8, byte b9, char[] cArr, int i6) {
        if (!zze(b8)) {
            if (b7 == -32) {
                if (b8 >= -96) {
                    b7 = -32;
                }
            }
            if (b7 == -19) {
                if (b8 < -96) {
                    b7 = -19;
                }
            }
            if (!zze(b9)) {
                cArr[i6] = (char) (((b7 & 15) << 12) | ((b8 & 63) << 6) | (b9 & 63));
                return;
            }
        }
        throw zzko.zzc();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void zzc(byte b7, byte b8, char[] cArr, int i6) {
        if (b7 >= -62 && !zze(b8)) {
            cArr[i6] = (char) (((b7 & 31) << 6) | (b8 & 63));
            return;
        }
        throw zzko.zzc();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ boolean zzd(byte b7) {
        if (b7 >= 0) {
            return true;
        }
        return false;
    }

    private static boolean zze(byte b7) {
        if (b7 > -65) {
            return true;
        }
        return false;
    }
}
