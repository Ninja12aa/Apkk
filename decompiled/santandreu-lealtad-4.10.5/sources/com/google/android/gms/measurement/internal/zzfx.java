package com.google.android.gms.measurement.internal;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@23.2.0 */
/* loaded from: classes3.dex */
public final class zzfx {
    private static final Object zze = new Object();
    private final String zza;
    private final zzbo zzb;
    private final Object zzc;
    private final Object zzd = new Object();
    private volatile Object zzf = null;
    private volatile Object zzg = null;

    /* synthetic */ zzfx(String str, Object obj, Object obj2, zzbo zzboVar, byte[] bArr) {
        this.zza = str;
        this.zzc = obj;
        this.zzb = zzboVar;
    }

    public final String zza() {
        return this.zza;
    }

    public final Object zzb(Object obj) {
        List<zzfx> list;
        synchronized (this.zzd) {
        }
        if (obj != null) {
            return obj;
        }
        if (zzfr.zza == null) {
            return this.zzc;
        }
        synchronized (zze) {
            if (zzae.zza()) {
                return this.zzg == null ? this.zzc : this.zzg;
            }
            try {
                list = zzfy.zzbk;
                for (zzfx zzfxVar : list) {
                    if (zzae.zza()) {
                        throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                    }
                    Object obj2 = null;
                    try {
                        zzbo zzboVar = zzfxVar.zzb;
                        if (zzboVar != null) {
                            obj2 = zzboVar.zza();
                        }
                    } catch (IllegalStateException unused) {
                    }
                    synchronized (zze) {
                        zzfxVar.zzg = obj2;
                    }
                }
            } catch (SecurityException unused2) {
            }
            zzbo zzboVar2 = this.zzb;
            if (zzboVar2 != null) {
                try {
                    return zzboVar2.zza();
                } catch (IllegalStateException | SecurityException unused3) {
                }
            }
            return this.zzc;
        }
    }
}
