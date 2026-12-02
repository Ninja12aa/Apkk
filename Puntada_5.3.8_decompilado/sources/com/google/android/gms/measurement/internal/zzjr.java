package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzjr extends zzat {
    private final /* synthetic */ zziv zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzjr(zziv zzivVar, zzil zzilVar) {
        super(zzilVar);
        this.zza = zzivVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzat
    public final void zzb() {
        zzat zzatVar;
        if (this.zza.zzu.zzah()) {
            zzatVar = this.zza.zzp;
            zzatVar.zza(2000L);
        }
    }
}
