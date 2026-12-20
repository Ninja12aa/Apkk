package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes.dex */
final class zzai<E> extends zzab<E> {
    private final zzak<E> zza;

    zzai(zzak<E> zzakVar, int i10) {
        super(zzakVar.size(), i10);
        this.zza = zzakVar;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzab
    protected final E zza(int i10) {
        return this.zza.get(i10);
    }
}
