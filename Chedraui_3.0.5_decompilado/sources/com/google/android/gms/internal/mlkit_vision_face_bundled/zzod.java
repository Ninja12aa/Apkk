package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public class zzod {
    private static final zznd zzb = zznd.zza();
    protected volatile zzov zza;
    private volatile zzmr zzc;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzod)) {
            return false;
        }
        zzod zzodVar = (zzod) obj;
        zzov zzovVar = this.zza;
        zzov zzovVar2 = zzodVar.zza;
        if (zzovVar == null && zzovVar2 == null) {
            return zzb().equals(zzodVar.zzb());
        }
        if (zzovVar != null && zzovVar2 != null) {
            return zzovVar.equals(zzovVar2);
        }
        if (zzovVar != null) {
            zzodVar.zzc(zzovVar.zzs());
            return zzovVar.equals(zzodVar.zza);
        }
        zzc(zzovVar2.zzs());
        return this.zza.equals(zzovVar2);
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzc != null) {
            return ((zzmp) this.zzc).zza.length;
        }
        if (this.zza != null) {
            return this.zza.zzt();
        }
        return 0;
    }

    public final zzmr zzb() {
        if (this.zzc != null) {
            return this.zzc;
        }
        synchronized (this) {
            if (this.zzc != null) {
                return this.zzc;
            }
            if (this.zza == null) {
                this.zzc = zzmr.zzb;
            } else {
                this.zzc = this.zza.zzq();
            }
            return this.zzc;
        }
    }

    protected final void zzc(zzov zzovVar) {
        if (this.zza != null) {
            return;
        }
        synchronized (this) {
            if (this.zza == null) {
                try {
                    this.zza = zzovVar;
                    this.zzc = zzmr.zzb;
                } catch (zzoa unused) {
                    this.zza = zzovVar;
                    this.zzc = zzmr.zzb;
                }
            }
        }
    }
}
