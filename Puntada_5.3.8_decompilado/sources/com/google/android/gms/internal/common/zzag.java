package com.google.android.gms.internal.common;

/* loaded from: classes.dex */
final class zzag extends zzab {
    private final zzaj zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzag(zzaj zzajVar, int i) {
        super(zzajVar.size(), i);
        this.zza = zzajVar;
    }

    @Override // com.google.android.gms.internal.common.zzab
    protected final Object zza(int i) {
        return this.zza.get(i);
    }
}
