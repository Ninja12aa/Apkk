package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;
import java.util.List;

/* loaded from: classes.dex */
public final class zzfn$zzn extends zzjk implements zzkv {
    private static final zzfn$zzn zzc;
    private static volatile zzlc zzd;
    private int zze;
    private int zzf;
    private zzjq zzg = zzjk.zzcf();

    public final int zza() {
        return this.zzg.size();
    }

    public final int zzb() {
        return this.zzf;
    }

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        public final zza zza(Iterable iterable) {
            zzak();
            ((zzfn$zzn) this.zza).zza(iterable);
            return this;
        }

        public final zza zza(int i) {
            zzak();
            ((zzfn$zzn) this.zza).zzb(i);
            return this;
        }

        private zza() {
            super(zzfn$zzn.zzc);
        }

        /* synthetic */ zza(zzfp zzfpVar) {
            this();
        }
    }

    public final long zza(int i) {
        return this.zzg.zzb(i);
    }

    public static zza zzc() {
        return (zza) zzc.zzcb();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfp zzfpVar = null;
        switch (zzfp.zza[i - 1]) {
            case 1:
                return new zzfn$zzn();
            case 2:
                return new zza(zzfpVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzfn$zzn.class) {
                        try {
                            zzlcVar = zzd;
                            if (zzlcVar == null) {
                                zzlcVar = new zzjk.zza(zzc);
                                zzd = zzlcVar;
                            }
                        } finally {
                        }
                    }
                }
                return zzlcVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final List zze() {
        return this.zzg;
    }

    static {
        zzfn$zzn zzfn_zzn = new zzfn$zzn();
        zzc = zzfn_zzn;
        zzjk.zza(zzfn$zzn.class, zzfn_zzn);
    }

    private zzfn$zzn() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(Iterable iterable) {
        zzjq zzjqVar = this.zzg;
        if (!zzjqVar.zzc()) {
            this.zzg = zzjk.zza(zzjqVar);
        }
        zzhq.zza(iterable, this.zzg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzb(int i) {
        this.zze |= 1;
        this.zzf = i;
    }

    public final boolean zzf() {
        return (this.zze & 1) != 0;
    }
}
