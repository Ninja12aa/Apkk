package com.google.android.gms.internal.play_billing;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzgq {
    protected volatile zzhm zza;
    private final zzhm zzb;
    private volatile zzfg zzc;
    private volatile boolean zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzgq(zzhm zzhmVar) {
        if (zzhmVar == null) {
            throw new IllegalArgumentException("message cannot be null");
        }
        this.zza = zzhmVar;
        this.zzb = zzhmVar.zzl();
        int i = zzft.zzb;
        int i2 = zzet.zza;
        this.zzc = null;
        this.zzd = false;
    }

    public final boolean equals(Object obj) {
        return zzf().equals(obj);
    }

    public final int hashCode() {
        return zzf().hashCode();
    }

    public final String toString() {
        return zzf().toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zza(int i) {
        int zzy = zzfo.zzy(8);
        return zzy + zzy + zzfo.zzy(16) + zzfo.zzy(i) + zzb(3);
    }

    final int zzb(int i) {
        return zzfo.zzy(24) + zzc();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zzc() {
        int zzd = zzd();
        return zzfo.zzy(zzd) + zzd;
    }

    final int zzd() {
        return this.zzc != null ? this.zzc.zzd() : this.zza.zzn();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzfg zze() {
        if (this.zzc != null) {
            return this.zzc;
        }
        synchronized (this) {
            if (this.zzc != null) {
                return this.zzc;
            }
            this.zzc = this.zza.zzj();
            return this.zzc;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzhm zzf() {
        try {
            return this.zza;
        } catch (zzgs unused) {
            zzft.zzb();
            return this.zzb;
        }
    }
}
