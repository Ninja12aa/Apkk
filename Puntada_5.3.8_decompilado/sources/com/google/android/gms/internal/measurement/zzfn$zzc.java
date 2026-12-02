package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;

/* loaded from: classes.dex */
public final class zzfn$zzc extends zzjk implements zzkv {
    private static final zzfn$zzc zzc;
    private static volatile zzlc zzd;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    public static zza zza() {
        return (zza) zzc.zzcb();
    }

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        public final zza zza(boolean z) {
            zzak();
            ((zzfn$zzc) this.zza).zza(z);
            return this;
        }

        public final zza zzb(boolean z) {
            zzak();
            ((zzfn$zzc) this.zza).zzb(z);
            return this;
        }

        public final zza zzc(boolean z) {
            zzak();
            ((zzfn$zzc) this.zza).zzc(z);
            return this;
        }

        public final zza zzd(boolean z) {
            zzak();
            ((zzfn$zzc) this.zza).zzd(z);
            return this;
        }

        public final zza zze(boolean z) {
            zzak();
            ((zzfn$zzc) this.zza).zze(z);
            return this;
        }

        public final zza zzf(boolean z) {
            zzak();
            ((zzfn$zzc) this.zza).zzf(z);
            return this;
        }

        public final zza zzg(boolean z) {
            zzak();
            ((zzfn$zzc) this.zza).zzg(z);
            return this;
        }

        private zza() {
            super(zzfn$zzc.zzc);
        }

        /* synthetic */ zza(zzfp zzfpVar) {
            this();
        }
    }

    public static zzfn$zzc zzc() {
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfp zzfpVar = null;
        switch (zzfp.zza[i - 1]) {
            case 1:
                return new zzfn$zzc();
            case 2:
                return new zza(zzfpVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzfn$zzc.class) {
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
        zzfn$zzc zzfn_zzc = new zzfn$zzc();
        zzc = zzfn_zzc;
        zzjk.zza(zzfn$zzc.class, zzfn_zzc);
    }

    private zzfn$zzc() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(boolean z) {
        this.zze |= 32;
        this.zzk = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzb(boolean z) {
        this.zze |= 16;
        this.zzj = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzc(boolean z) {
        this.zze |= 1;
        this.zzf = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzd(boolean z) {
        this.zze |= 64;
        this.zzl = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zze(boolean z) {
        this.zze |= 2;
        this.zzg = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzf(boolean z) {
        this.zze |= 4;
        this.zzh = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzg(boolean z) {
        this.zze |= 8;
        this.zzi = z;
    }

    public final boolean zzd() {
        return this.zzk;
    }

    public final boolean zze() {
        return this.zzj;
    }

    public final boolean zzf() {
        return this.zzf;
    }

    public final boolean zzg() {
        return this.zzl;
    }

    public final boolean zzh() {
        return this.zzg;
    }

    public final boolean zzi() {
        return this.zzh;
    }

    public final boolean zzj() {
        return this.zzi;
    }
}
