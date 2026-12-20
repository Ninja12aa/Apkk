package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
final class zzfx extends zzfu {
    private final zzfw zza = new zzfw();

    zzfx() {
    }

    @Override // com.google.android.gms.internal.measurement.zzfu
    public final void zza(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        this.zza.zza(th, true).add(th2);
    }
}
