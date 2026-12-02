package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class zzmy extends zzij implements zzil {
    protected final zznc zzf;

    public zzu zzg() {
        return this.zzf.zzc();
    }

    public zzal zzh() {
        return this.zzf.zzf();
    }

    public zzgt zzm() {
        return this.zzf.zzi();
    }

    public zzmc zzn() {
        return this.zzf.zzn();
    }

    public zzna zzo() {
        return this.zzf.zzo();
    }

    public zznl g_() {
        return this.zzf.zzp();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzmy(zznc zzncVar) {
        super(zzncVar.zzk());
        Preconditions.checkNotNull(zzncVar);
        this.zzf = zzncVar;
    }
}
