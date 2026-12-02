package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.mlkit:common@@17.2.0 */
/* loaded from: classes.dex */
public final class zzah<E> extends zzab<E> {
    private final zzaj<E> zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzah(zzaj<E> zzajVar, int i) {
        super(zzajVar.size(), i);
        this.zza = zzajVar;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzab
    protected final E zza(int i) {
        return this.zza.get(i);
    }
}
