package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
final class zzoi extends zzoj {
    private zzoi() {
        super(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzoi(zzog zzogVar) {
        super(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzoj
    public final void zza(Object obj, long j) {
        ((zznx) zzqf.zzf(obj, j)).zzb();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzoj
    public final <E> void zzb(Object obj, Object obj2, long j) {
        zznx zznxVar = (zznx) zzqf.zzf(obj, j);
        zznx zznxVar2 = (zznx) zzqf.zzf(obj2, j);
        int size = zznxVar.size();
        int size2 = zznxVar2.size();
        if (size > 0 && size2 > 0) {
            if (!zznxVar.zzc()) {
                zznxVar = zznxVar.zzd(size2 + size);
            }
            zznxVar.addAll(zznxVar2);
        }
        if (size > 0) {
            zznxVar2 = zznxVar;
        }
        zzqf.zzs(obj, j, zznxVar2);
    }
}
