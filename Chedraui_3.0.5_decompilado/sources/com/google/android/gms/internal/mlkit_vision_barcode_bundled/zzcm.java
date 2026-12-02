package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: com.google.mlkit:barcode-scanning@@16.2.0 */
/* loaded from: classes.dex */
final class zzcm extends zzcn {
    private zzcm() {
        super(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzcm(zzck zzckVar) {
        super(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcn
    public final void zza(Object obj, long j) {
        ((zzcb) zzeh.zzf(obj, j)).zzb();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcn
    public final <E> void zzb(Object obj, Object obj2, long j) {
        zzcb zzcbVar = (zzcb) zzeh.zzf(obj, j);
        zzcb zzcbVar2 = (zzcb) zzeh.zzf(obj2, j);
        int size = zzcbVar.size();
        int size2 = zzcbVar2.size();
        if (size > 0 && size2 > 0) {
            if (!zzcbVar.zzc()) {
                zzcbVar = zzcbVar.zze(size2 + size);
            }
            zzcbVar.addAll(zzcbVar2);
        }
        if (size > 0) {
            zzcbVar2 = zzcbVar;
        }
        zzeh.zzs(obj, j, zzcbVar2);
    }
}
