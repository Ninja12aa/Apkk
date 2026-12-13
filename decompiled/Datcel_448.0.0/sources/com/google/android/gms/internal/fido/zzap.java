package com.google.android.gms.internal.fido;

import h.e;

/* loaded from: classes.dex */
public final class zzap {
    public static int zza(int i9, int i10, String str) {
        String zza;
        if (i9 >= 0 && i9 < i10) {
            return i9;
        }
        if (i9 < 0) {
            zza = zzaq.zza("%s (%s) must not be negative", "index", Integer.valueOf(i9));
        } else {
            if (i10 < 0) {
                throw new IllegalArgumentException(e.i(i10, "negative size: "));
            }
            zza = zzaq.zza("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i9), Integer.valueOf(i10));
        }
        throw new IndexOutOfBoundsException(zza);
    }

    public static int zzb(int i9, int i10, String str) {
        if (i9 < 0 || i9 > i10) {
            throw new IndexOutOfBoundsException(zzf(i9, i10, "index"));
        }
        return i9;
    }

    public static void zzc(boolean z8) {
        if (!z8) {
            throw new IllegalArgumentException();
        }
    }

    public static void zzd(boolean z8, String str, char c3) {
        if (!z8) {
            throw new IllegalArgumentException(zzaq.zza(str, Character.valueOf(c3)));
        }
    }

    public static void zze(int i9, int i10, int i11) {
        if (i9 < 0 || i10 < i9 || i10 > i11) {
            throw new IndexOutOfBoundsException((i9 < 0 || i9 > i11) ? zzf(i9, i11, "start index") : (i10 < 0 || i10 > i11) ? zzf(i10, i11, "end index") : zzaq.zza("end index (%s) must not be less than start index (%s)", Integer.valueOf(i10), Integer.valueOf(i9)));
        }
    }

    private static String zzf(int i9, int i10, String str) {
        if (i9 < 0) {
            return zzaq.zza("%s (%s) must not be negative", str, Integer.valueOf(i9));
        }
        if (i10 >= 0) {
            return zzaq.zza("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i9), Integer.valueOf(i10));
        }
        throw new IllegalArgumentException(e.i(i10, "negative size: "));
    }
}
