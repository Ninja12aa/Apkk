package com.google.android.gms.internal.places;

/* loaded from: classes.dex */
abstract class zzbu {
    private static final zzbu zzkb;
    private static final zzbu zzkc;

    static {
        zzbt zzbtVar = null;
        zzkb = new zzbw();
        zzkc = new zzbv();
    }

    private zzbu() {
    }

    static zzbu zzca() {
        return zzkb;
    }

    static zzbu zzcb() {
        return zzkc;
    }

    abstract void zzb(Object obj, long j10);

    abstract <L> void zzb(Object obj, Object obj2, long j10);
}
