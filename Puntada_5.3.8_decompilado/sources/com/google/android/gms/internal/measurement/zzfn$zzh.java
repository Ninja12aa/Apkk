package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;
import java.util.List;

/* loaded from: classes.dex */
public final class zzfn$zzh extends zzjk implements zzkv {
    private static final zzfn$zzh zzc;
    private static volatile zzlc zzd;
    private int zze;
    private long zzh;
    private float zzi;
    private double zzj;
    private String zzf = "";
    private String zzg = "";
    private zzjt zzk = zzjk.zzcg();

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        public final int zza() {
            return ((zzfn$zzh) this.zza).zzc();
        }

        public final zza zza(Iterable iterable) {
            zzak();
            ((zzfn$zzh) this.zza).zza(iterable);
            return this;
        }

        public final zza zza(zza zzaVar) {
            zzak();
            ((zzfn$zzh) this.zza).zze((zzfn$zzh) ((zzjk) zzaVar.zzai()));
            return this;
        }

        public final zza zzb() {
            zzak();
            ((zzfn$zzh) this.zza).zzo();
            return this;
        }

        public final zza zzc() {
            zzak();
            ((zzfn$zzh) this.zza).zzp();
            return this;
        }

        public final zza zzd() {
            zzak();
            ((zzfn$zzh) this.zza).zzq();
            return this;
        }

        public final zza zze() {
            zzak();
            ((zzfn$zzh) this.zza).zzr();
            return this;
        }

        public final zza zza(double d) {
            zzak();
            ((zzfn$zzh) this.zza).zza(d);
            return this;
        }

        public final zza zza(long j) {
            zzak();
            ((zzfn$zzh) this.zza).zza(j);
            return this;
        }

        public final zza zza(String str) {
            zzak();
            ((zzfn$zzh) this.zza).zza(str);
            return this;
        }

        public final zza zzb(String str) {
            zzak();
            ((zzfn$zzh) this.zza).zzb(str);
            return this;
        }

        public final String zzf() {
            return ((zzfn$zzh) this.zza).zzg();
        }

        public final String zzg() {
            return ((zzfn$zzh) this.zza).zzh();
        }

        private zza() {
            super(zzfn$zzh.zzc);
        }

        /* synthetic */ zza(zzfp zzfpVar) {
            this();
        }
    }

    public final double zza() {
        return this.zzj;
    }

    public final float zzb() {
        return this.zzi;
    }

    public final int zzc() {
        return this.zzk.size();
    }

    public final long zzd() {
        return this.zzh;
    }

    public static zza zze() {
        return (zza) zzc.zzcb();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfp zzfpVar = null;
        switch (zzfp.zza[i - 1]) {
            case 1:
                return new zzfn$zzh();
            case 2:
                return new zza(zzfpVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzfn$zzh.class});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzfn$zzh.class) {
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

    public final String zzg() {
        return this.zzf;
    }

    public final String zzh() {
        return this.zzg;
    }

    public final List zzi() {
        return this.zzk;
    }

    static {
        zzfn$zzh zzfn_zzh = new zzfn$zzh();
        zzc = zzfn_zzh;
        zzjk.zza(zzfn$zzh.class, zzfn_zzh);
    }

    private zzfn$zzh() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(Iterable iterable) {
        zzs();
        zzhq.zza(iterable, this.zzk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zze(zzfn$zzh zzfn_zzh) {
        zzfn_zzh.getClass();
        zzs();
        this.zzk.add(zzfn_zzh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzo() {
        this.zze &= -17;
        this.zzj = 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzp() {
        this.zze &= -5;
        this.zzh = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzq() {
        this.zzk = zzjk.zzcg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzr() {
        this.zze &= -3;
        this.zzg = zzc.zzg;
    }

    private final void zzs() {
        zzjt zzjtVar = this.zzk;
        if (zzjtVar.zzc()) {
            return;
        }
        this.zzk = zzjk.zza(zzjtVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(double d) {
        this.zze |= 16;
        this.zzj = d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(long j) {
        this.zze |= 4;
        this.zzh = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(String str) {
        str.getClass();
        this.zze |= 1;
        this.zzf = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzb(String str) {
        str.getClass();
        this.zze |= 2;
        this.zzg = str;
    }

    public final boolean zzj() {
        return (this.zze & 16) != 0;
    }

    public final boolean zzk() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzl() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzm() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzn() {
        return (this.zze & 2) != 0;
    }
}
