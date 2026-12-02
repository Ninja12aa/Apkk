package com.google.android.gms.internal.mlkit_vision_common;

/* compiled from: com.google.mlkit:vision-common@@16.5.0 */
/* loaded from: classes.dex */
final class zzm<E> extends zzh<E> {
    private final zzo<E> zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzm(zzo<E> zzoVar, int i) {
        super(zzoVar.size(), i);
        this.zza = zzoVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzh
    protected final E zza(int i) {
        return this.zza.get(i);
    }
}
