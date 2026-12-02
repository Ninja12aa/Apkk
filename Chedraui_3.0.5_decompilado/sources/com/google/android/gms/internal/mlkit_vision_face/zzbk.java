package com.google.android.gms.internal.mlkit_vision_face;

/* compiled from: com.google.android.gms:play-services-mlkit-face-detection@@16.2.0 */
/* loaded from: classes.dex */
final class zzbk<E> extends zzad<E> {
    private final zzbm<E> zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbk(zzbm<E> zzbmVar, int i) {
        super(zzbmVar.size(), i);
        this.zza = zzbmVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zzad
    protected final E zza(int i) {
        return this.zza.get(i);
    }
}
