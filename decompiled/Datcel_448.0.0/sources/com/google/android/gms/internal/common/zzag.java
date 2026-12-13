package com.google.android.gms.internal.common;

/* loaded from: classes.dex */
final class zzag extends zzab {
    private final zzaj zza;

    public zzag(zzaj zzajVar, int i9) {
        super(zzajVar.size(), i9);
        this.zza = zzajVar;
    }

    @Override // com.google.android.gms.internal.common.zzab
    public final Object zza(int i9) {
        return this.zza.get(i9);
    }
}
