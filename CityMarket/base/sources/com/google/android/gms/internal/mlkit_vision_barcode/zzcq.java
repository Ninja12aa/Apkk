package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzcq extends zzbd {
    private final zzcs zza;

    public zzcq(zzcs zzcsVar, int i10) {
        super(zzcsVar.size(), i10);
        this.zza = zzcsVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbd
    public final Object zza(int i10) {
        return this.zza.get(i10);
    }
}
