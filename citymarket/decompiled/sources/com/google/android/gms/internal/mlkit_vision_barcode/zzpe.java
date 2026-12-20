package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
final class zzpe extends zzpf {
    private zzpe() {
        super(null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzpf
    final void zza(Object obj, long j10) {
        ((zzot) zzra.zzn(obj, j10)).zzb();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzpf
    final <E> void zzb(Object obj, Object obj2, long j10) {
        zzot zzotVar = (zzot) zzra.zzn(obj, j10);
        zzot zzotVar2 = (zzot) zzra.zzn(obj2, j10);
        int size = zzotVar.size();
        int size2 = zzotVar2.size();
        if (size > 0 && size2 > 0) {
            if (!zzotVar.zza()) {
                zzotVar = zzotVar.zze(size2 + size);
            }
            zzotVar.addAll(zzotVar2);
        }
        if (size > 0) {
            zzotVar2 = zzotVar;
        }
        zzra.zzo(obj, j10, zzotVar2);
    }

    /* synthetic */ zzpe(zzpc zzpcVar) {
        super(null);
    }
}
