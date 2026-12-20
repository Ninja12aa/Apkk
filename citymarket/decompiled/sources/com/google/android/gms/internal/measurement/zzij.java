package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
final class zzij extends zzik {
    private zzij() {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzik
    final void zza(Object obj, long j10) {
        ((zzhy) zzkf.zzn(obj, j10)).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzik
    final <E> void zzb(Object obj, Object obj2, long j10) {
        zzhy zzhyVar = (zzhy) zzkf.zzn(obj, j10);
        zzhy zzhyVar2 = (zzhy) zzkf.zzn(obj2, j10);
        int size = zzhyVar.size();
        int size2 = zzhyVar2.size();
        if (size > 0 && size2 > 0) {
            if (!zzhyVar.zza()) {
                zzhyVar = zzhyVar.zze(size2 + size);
            }
            zzhyVar.addAll(zzhyVar2);
        }
        if (size > 0) {
            zzhyVar2 = zzhyVar;
        }
        zzkf.zzo(obj, j10, zzhyVar2);
    }

    /* synthetic */ zzij(zzih zzihVar) {
        super(null);
    }
}
