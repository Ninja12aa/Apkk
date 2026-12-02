package com.google.android.gms.measurement.internal;

/* loaded from: classes.dex */
public final class zzfj {
    private static final Object zza = new Object();
    private final String zzb;
    private final zzfh zzc;
    private final Object zzd;
    private final Object zze;
    private volatile Object zzf;
    private volatile Object zzg;

    public final Object zza(Object obj) {
        synchronized (this.zze) {
        }
        if (obj != null) {
            return obj;
        }
        if (zzfk.zza == null) {
            return this.zzd;
        }
        synchronized (zza) {
            try {
                if (zzab.zza()) {
                    return this.zzg == null ? this.zzd : this.zzg;
                }
                try {
                    for (zzfj zzfjVar : zzbf.zzcy()) {
                        if (zzab.zza()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object obj2 = null;
                        try {
                            zzfh zzfhVar = zzfjVar.zzc;
                            if (zzfhVar != null) {
                                obj2 = zzfhVar.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (zza) {
                            zzfjVar.zzg = obj2;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                zzfh zzfhVar2 = this.zzc;
                if (zzfhVar2 == null) {
                    return this.zzd;
                }
                try {
                    return zzfhVar2.zza();
                } catch (IllegalStateException unused3) {
                    return this.zzd;
                } catch (SecurityException unused4) {
                    return this.zzd;
                }
            } finally {
            }
        }
    }

    public final String zza() {
        return this.zzb;
    }

    private zzfj(String str, Object obj, Object obj2, zzfh zzfhVar, boolean z) {
        this.zze = new Object();
        this.zzf = null;
        this.zzg = null;
        this.zzb = str;
        this.zzd = obj;
        this.zzc = zzfhVar;
    }
}
