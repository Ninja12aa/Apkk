package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
abstract class zzjz extends zzjy {
    private boolean zza;

    zzjz(zzki zzkiVar) {
        super(zzkiVar);
        this.zzf.zzM();
    }

    final boolean zzY() {
        return this.zza;
    }

    protected final void zzZ() {
        if (!zzY()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    protected abstract boolean zzaA();

    public final void zzaa() {
        if (this.zza) {
            throw new IllegalStateException("Can't initialize twice");
        }
        zzaA();
        this.zzf.zzN();
        this.zza = true;
    }
}
