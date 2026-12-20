package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes.dex */
final class zzaz extends zzaw {
    private final zzay zza = new zzay();

    zzaz() {
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzaw
    public final void zza(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        this.zza.zza(th, true).add(th2);
    }
}
