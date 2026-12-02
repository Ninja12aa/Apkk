package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzfn$zzm;
import com.google.android.gms.internal.measurement.zzjk;

/* loaded from: classes.dex */
public final class zzfn$zzd extends zzjk implements zzkv {
    private static final zzfn$zzd zzc;
    private static volatile zzlc zzd;
    private int zze;
    private int zzf;
    private zzfn$zzm zzg;
    private zzfn$zzm zzh;
    private boolean zzi;

    public final int zza() {
        return this.zzf;
    }

    public static zza zzb() {
        return (zza) zzc.zzcb();
    }

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        public final zza zza(int i) {
            zzak();
            ((zzfn$zzd) this.zza).zza(i);
            return this;
        }

        public final zza zza(zzfn$zzm.zza zzaVar) {
            zzak();
            ((zzfn$zzd) this.zza).zza((zzfn$zzm) ((zzjk) zzaVar.zzai()));
            return this;
        }

        public final zza zza(boolean z) {
            zzak();
            ((zzfn$zzd) this.zza).zza(z);
            return this;
        }

        public final zza zza(zzfn$zzm zzfn_zzm) {
            zzak();
            ((zzfn$zzd) this.zza).zzb(zzfn_zzm);
            return this;
        }

        private zza() {
            super(zzfn$zzd.zzc);
        }

        /* synthetic */ zza(zzfp zzfpVar) {
            this();
        }
    }

    public final zzfn$zzm zzd() {
        zzfn$zzm zzfn_zzm = this.zzg;
        return zzfn_zzm == null ? zzfn$zzm.zzg() : zzfn_zzm;
    }

    public final zzfn$zzm zze() {
        zzfn$zzm zzfn_zzm = this.zzh;
        return zzfn_zzm == null ? zzfn$zzm.zzg() : zzfn_zzm;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfp zzfpVar = null;
        switch (zzfp.zza[i - 1]) {
            case 1:
                return new zzfn$zzd();
            case 2:
                return new zza(zzfpVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzfn$zzd.class) {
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

    static {
        zzfn$zzd zzfn_zzd = new zzfn$zzd();
        zzc = zzfn_zzd;
        zzjk.zza(zzfn$zzd.class, zzfn_zzd);
    }

    private zzfn$zzd() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(int i) {
        this.zze |= 1;
        this.zzf = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzfn$zzm zzfn_zzm) {
        zzfn_zzm.getClass();
        this.zzg = zzfn_zzm;
        this.zze |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(boolean z) {
        this.zze |= 8;
        this.zzi = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzb(zzfn$zzm zzfn_zzm) {
        zzfn_zzm.getClass();
        this.zzh = zzfn_zzm;
        this.zze |= 4;
    }

    public final boolean zzf() {
        return this.zzi;
    }

    public final boolean zzg() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzh() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzi() {
        return (this.zze & 4) != 0;
    }
}
