package com.google.android.gms.internal.places;

import com.fasterxml.jackson.core.base.GeneratorBase;
import com.google.android.gms.location.places.Place;
import com.google.common.base.Ascii;

/* loaded from: classes.dex */
final class zzdz {
    /* JADX INFO: Access modifiers changed from: private */
    public static void zzb(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) {
        if (zzh(b11) || (((b10 << Ascii.FS) + (b11 + 112)) >> 30) != 0 || zzh(b12) || zzh(b13)) {
            throw zzbk.zzbu();
        }
        int i11 = ((b10 & 7) << 18) | ((b11 & 63) << 12) | ((b12 & 63) << 6) | (b13 & 63);
        cArr[i10] = (char) ((i11 >>> 10) + 55232);
        cArr[i10 + 1] = (char) ((i11 & Place.TYPE_SUBLOCALITY_LEVEL_1) + GeneratorBase.SURR2_FIRST);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zze(byte b10) {
        return b10 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzf(byte b10) {
        return b10 < -32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzg(byte b10) {
        return b10 < -16;
    }

    private static boolean zzh(byte b10) {
        return b10 > -65;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzb(byte b10, byte b11, byte b12, char[] cArr, int i10) {
        if (zzh(b11) || ((b10 == -32 && b11 < -96) || ((b10 == -19 && b11 >= -96) || zzh(b12)))) {
            throw zzbk.zzbu();
        }
        cArr[i10] = (char) (((b10 & Ascii.SI) << 12) | ((b11 & 63) << 6) | (b12 & 63));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzb(byte b10, byte b11, char[] cArr, int i10) {
        if (b10 < -62 || zzh(b11)) {
            throw zzbk.zzbu();
        }
        cArr[i10] = (char) (((b10 & Ascii.US) << 6) | (b11 & 63));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzb(byte b10, char[] cArr, int i10) {
        cArr[i10] = (char) b10;
    }
}
