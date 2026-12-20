package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
final class zzdd extends zzda {
    private final zzdc zza = new zzdc();

    zzdd() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzda
    public final void zza(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        this.zza.zza(th, true).add(th2);
    }
}
