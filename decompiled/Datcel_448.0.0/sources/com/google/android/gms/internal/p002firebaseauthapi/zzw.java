package com.google.android.gms.internal.p002firebaseauthapi;

import h.e;

/* loaded from: classes.dex */
public final class zzw {
    public static int zza(int i9, int i10) {
        String zza;
        if (i9 >= 0 && i9 < i10) {
            return i9;
        }
        if (i9 < 0) {
            zza = zzae.zza("%s (%s) must not be negative", "index", Integer.valueOf(i9));
        } else {
            if (i10 < 0) {
                throw new IllegalArgumentException(e.i(i10, "negative size: "));
            }
            zza = zzae.zza("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i9), Integer.valueOf(i10));
        }
        throw new IndexOutOfBoundsException(zza);
    }

    public static int zzb(int i9, int i10) {
        if (i9 < 0 || i9 > i10) {
            throw new IndexOutOfBoundsException(zzb(i9, i10, "index"));
        }
        return i9;
    }

    private static String zzb(int i9, int i10, String str) {
        if (i9 < 0) {
            return zzae.zza("%s (%s) must not be negative", str, Integer.valueOf(i9));
        }
        if (i10 >= 0) {
            return zzae.zza("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i9), Integer.valueOf(i10));
        }
        throw new IllegalArgumentException(e.i(i10, "negative size: "));
    }

    public static int zza(int i9, int i10, String str) {
        if (i9 < 0 || i9 > i10) {
            throw new IndexOutOfBoundsException(zzb(i9, i10, str));
        }
        return i9;
    }

    public static <T> T zza(T t5) {
        t5.getClass();
        return t5;
    }

    public static void zza(boolean z8, Object obj) {
        if (!z8) {
            throw new IllegalArgumentException(zzr.zza(obj));
        }
    }

    public static void zza(int i9, int i10, int i11) {
        String zzb;
        if (i9 < 0 || i10 < i9 || i10 > i11) {
            if (i9 < 0 || i9 > i11) {
                zzb = zzb(i9, i11, "start index");
            } else if (i10 >= 0 && i10 <= i11) {
                zzb = zzae.zza("end index (%s) must not be less than start index (%s)", Integer.valueOf(i10), Integer.valueOf(i9));
            } else {
                zzb = zzb(i10, i11, "end index");
            }
            throw new IndexOutOfBoundsException(zzb);
        }
    }
}
