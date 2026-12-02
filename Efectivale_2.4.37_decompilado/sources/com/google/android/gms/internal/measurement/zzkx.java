package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class zzkx extends zzkz {
    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzkx(zzkw zzkwVar) {
        super(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzkz
    public final void zza(Object obj, long j6) {
        ((zzkl) zzmx.zzf(obj, j6)).zzb();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzkz
    public final void zzb(Object obj, Object obj2, long j6) {
        zzkl zzklVar = (zzkl) zzmx.zzf(obj, j6);
        zzkl zzklVar2 = (zzkl) zzmx.zzf(obj2, j6);
        int size = zzklVar.size();
        int size2 = zzklVar2.size();
        if (size > 0 && size2 > 0) {
            if (!zzklVar.zzc()) {
                zzklVar = zzklVar.zzd(size2 + size);
            }
            zzklVar.addAll(zzklVar2);
        }
        if (size > 0) {
            zzklVar2 = zzklVar;
        }
        zzmx.zzs(obj, j6, zzklVar2);
    }

    private zzkx() {
        super(null);
    }
}
