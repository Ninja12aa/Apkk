package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
final class zzbz<E> extends zzas<E> {
    private final zzcb<E> zza;

    zzbz(zzcb<E> zzcbVar, int i10) {
        super(zzcbVar.size(), i10);
        this.zza = zzcbVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzas
    protected final E zza(int i10) {
        return this.zza.get(i10);
    }
}
