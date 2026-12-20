package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public class zzie {
    private static final zzhd zzb = zzhd.zza();
    protected volatile zziw zza;
    private volatile zzgr zzc;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzie)) {
            return false;
        }
        zzie zzieVar = (zzie) obj;
        zziw zziwVar = this.zza;
        zziw zziwVar2 = zzieVar.zza;
        if (zziwVar == null && zziwVar2 == null) {
            return zzb().equals(zzieVar.zzb());
        }
        if (zziwVar != null && zziwVar2 != null) {
            return zziwVar.equals(zziwVar2);
        }
        if (zziwVar != null) {
            zzieVar.zzc(zziwVar.zzbK());
            return zziwVar.equals(zzieVar.zza);
        }
        zzc(zziwVar2.zzbK());
        return this.zza.equals(zziwVar2);
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzc != null) {
            return ((zzgp) this.zzc).zza.length;
        }
        if (this.zza != null) {
            return this.zza.zzbw();
        }
        return 0;
    }

    public final zzgr zzb() {
        if (this.zzc != null) {
            return this.zzc;
        }
        synchronized (this) {
            try {
                if (this.zzc != null) {
                    return this.zzc;
                }
                this.zzc = this.zza == null ? zzgr.zzb : this.zza.zzbo();
                return this.zzc;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final void zzc(zziw zziwVar) {
        if (this.zza != null) {
            return;
        }
        synchronized (this) {
            if (this.zza == null) {
                try {
                    this.zza = zziwVar;
                    this.zzc = zzgr.zzb;
                } catch (zzib unused) {
                    this.zza = zziwVar;
                    this.zzc = zzgr.zzb;
                }
            }
        }
    }
}
