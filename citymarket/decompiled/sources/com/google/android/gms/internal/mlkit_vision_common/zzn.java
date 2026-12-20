package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes.dex */
final class zzn<E> extends zzh<E> {
    private final zzp<E> zza;

    zzn(zzp<E> zzpVar, int i10) {
        super(zzpVar.size(), i10);
        this.zza = zzpVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzh
    protected final E zza(int i10) {
        return this.zza.get(i10);
    }
}
