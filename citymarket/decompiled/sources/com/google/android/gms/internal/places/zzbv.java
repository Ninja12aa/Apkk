package com.google.android.gms.internal.places;

/* loaded from: classes.dex */
final class zzbv extends zzbu {
    private zzbv() {
        super();
    }

    private static <E> zzbh<E> zzc(Object obj, long j10) {
        return (zzbh) zzdy.zzp(obj, j10);
    }

    @Override // com.google.android.gms.internal.places.zzbu
    final void zzb(Object obj, long j10) {
        zzc(obj, j10).zzab();
    }

    @Override // com.google.android.gms.internal.places.zzbu
    final <E> void zzb(Object obj, Object obj2, long j10) {
        zzbh zzc = zzc(obj, j10);
        zzbh zzc2 = zzc(obj2, j10);
        int size = zzc.size();
        int size2 = zzc2.size();
        if (size > 0 && size2 > 0) {
            if (!zzc.zzaa()) {
                zzc = zzc.zzh(size2 + size);
            }
            zzc.addAll(zzc2);
        }
        if (size > 0) {
            zzc2 = zzc;
        }
        zzdy.zzb(obj, j10, zzc2);
    }
}
