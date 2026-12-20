package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
public class zzoz {
    private static final zzob zzb = zzob.zza();
    protected volatile zzpr zza;
    private volatile zzns zzc;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzoz)) {
            return false;
        }
        zzoz zzozVar = (zzoz) obj;
        zzpr zzprVar = this.zza;
        zzpr zzprVar2 = zzozVar.zza;
        if (zzprVar == null && zzprVar2 == null) {
            return zzb().equals(zzozVar.zzb());
        }
        if (zzprVar != null && zzprVar2 != null) {
            return zzprVar.equals(zzprVar2);
        }
        if (zzprVar != null) {
            zzozVar.zzc(zzprVar.zzi());
            return zzprVar.equals(zzozVar.zza);
        }
        zzc(zzprVar2.zzi());
        return this.zza.equals(zzprVar2);
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzc != null) {
            return ((zznq) this.zzc).zza.length;
        }
        if (this.zza != null) {
            return this.zza.zzg();
        }
        return 0;
    }

    public final zzns zzb() {
        if (this.zzc != null) {
            return this.zzc;
        }
        synchronized (this) {
            try {
                if (this.zzc != null) {
                    return this.zzc;
                }
                this.zzc = this.zza == null ? zzns.zzb : this.zza.zzc();
                return this.zzc;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final void zzc(zzpr zzprVar) {
        if (this.zza != null) {
            return;
        }
        synchronized (this) {
            if (this.zza == null) {
                try {
                    this.zza = zzprVar;
                    this.zzc = zzns.zzb;
                } catch (zzow unused) {
                    this.zza = zzprVar;
                    this.zzc = zzns.zzb;
                }
            }
        }
    }
}
