package com.google.android.gms.internal.measurement;

import com.fasterxml.jackson.core.base.GeneratorBase;
import com.google.android.gms.location.places.Place;
import com.google.common.base.Ascii;

/* loaded from: classes.dex */
final class zzkg {
    static /* synthetic */ boolean zza(byte b10) {
        return b10 >= 0;
    }

    static /* synthetic */ void zzb(byte b10, byte b11, char[] cArr, int i10) {
        if (b10 < -62 || zze(b11)) {
            throw zzib.zzf();
        }
        cArr[i10] = (char) (((b10 & Ascii.US) << 6) | (b11 & 63));
    }

    static /* synthetic */ void zzc(byte b10, byte b11, byte b12, char[] cArr, int i10) {
        if (!zze(b11)) {
            if (b10 == -32) {
                if (b11 >= -96) {
                    b10 = -32;
                }
            }
            if (b10 == -19) {
                if (b11 < -96) {
                    b10 = -19;
                }
            }
            if (!zze(b12)) {
                cArr[i10] = (char) (((b10 & Ascii.SI) << 12) | ((b11 & 63) << 6) | (b12 & 63));
                return;
            }
        }
        throw zzib.zzf();
    }

    static /* synthetic */ void zzd(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) {
        if (zze(b11) || (((b10 << Ascii.FS) + (b11 + 112)) >> 30) != 0 || zze(b12) || zze(b13)) {
            throw zzib.zzf();
        }
        int i11 = ((b10 & 7) << 18) | ((b11 & 63) << 12) | ((b12 & 63) << 6) | (b13 & 63);
        cArr[i10] = (char) ((i11 >>> 10) + 55232);
        cArr[i10 + 1] = (char) ((i11 & Place.TYPE_SUBLOCALITY_LEVEL_1) + GeneratorBase.SURR2_FIRST);
    }

    private static boolean zze(byte b10) {
        return b10 > -65;
    }
}
