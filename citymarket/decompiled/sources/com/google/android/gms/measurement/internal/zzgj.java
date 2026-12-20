package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
abstract class zzgj extends zzgi {
    private boolean zza;

    zzgj(zzfp zzfpVar) {
        super(zzfpVar);
        this.zzs.zzJ();
    }

    protected abstract boolean zza();

    protected void zzaz() {
    }

    final boolean zzu() {
        return this.zza;
    }

    protected final void zzv() {
        if (!zzu()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void zzx() {
        if (this.zza) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (zza()) {
            return;
        }
        this.zzs.zzK();
        this.zza = true;
    }

    public final void zzy() {
        if (this.zza) {
            throw new IllegalStateException("Can't initialize twice");
        }
        zzaz();
        this.zzs.zzK();
        this.zza = true;
    }
}
