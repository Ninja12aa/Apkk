package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
final class zzkc implements zzkd {
    private static zzjt zzc(Object obj, long j) {
        return (zzjt) zzmg.zze(obj, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzkd
    public final void zzb(Object obj, long j) {
        zzc(obj, j).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzkd
    public final void zza(Object obj, Object obj2, long j) {
        zzjt zzc = zzc(obj, j);
        zzjt zzc2 = zzc(obj2, j);
        int size = zzc.size();
        int size2 = zzc2.size();
        if (size > 0 && size2 > 0) {
            if (!zzc.zzc()) {
                zzc = zzc.zza(size2 + size);
            }
            zzc.addAll(zzc2);
        }
        if (size > 0) {
            zzc2 = zzc;
        }
        zzmg.zza(obj, j, zzc2);
    }
}
