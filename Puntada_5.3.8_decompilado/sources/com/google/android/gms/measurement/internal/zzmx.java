package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class zzmx extends zzmy {
    private boolean zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzmx(zznc zzncVar) {
        super(zzncVar);
        this.zzf.zzu();
    }

    protected abstract boolean zzc();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzal() {
        if (!zzan()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void zzam() {
        if (this.zza) {
            throw new IllegalStateException("Can't initialize twice");
        }
        zzc();
        this.zzf.zzt();
        this.zza = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzan() {
        return this.zza;
    }
}
