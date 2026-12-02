package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
final class zzom implements zzot {
    private final zzot[] zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzom(zzot... zzotVarArr) {
        this.zza = zzotVarArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzot
    public final zzos zzb(Class<?> cls) {
        zzot[] zzotVarArr = this.zza;
        for (int i = 0; i < 2; i++) {
            zzot zzotVar = zzotVarArr[i];
            if (zzotVar.zzc(cls)) {
                return zzotVar.zzb(cls);
            }
        }
        String valueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(valueOf.length() != 0 ? "No factory is available for message type: ".concat(valueOf) : new String("No factory is available for message type: "));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzot
    public final boolean zzc(Class<?> cls) {
        zzot[] zzotVarArr = this.zza;
        for (int i = 0; i < 2; i++) {
            if (zzotVarArr[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
