package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;
import java.util.List;

/* loaded from: classes.dex */
public final class zzff$zzb extends zzjk implements zzkv {
    private static final zzff$zzb zzc;
    private static volatile zzlc zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private zzjt zzh = zzjk.zzcg();
    private boolean zzi;
    private zzff$zzd zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        public final int zza() {
            return ((zzff$zzb) this.zza).zza();
        }

        public final zza zza(String str) {
            zzak();
            ((zzff$zzb) this.zza).zza(str);
            return this;
        }

        public final zza zza(int i, zzff$zzc zzff_zzc) {
            zzak();
            ((zzff$zzb) this.zza).zza(i, zzff_zzc);
            return this;
        }

        public final zzff$zzc zza(int i) {
            return ((zzff$zzb) this.zza).zza(i);
        }

        public final String zzb() {
            return ((zzff$zzb) this.zza).zzf();
        }

        private zza() {
            super(zzff$zzb.zzc);
        }

        /* synthetic */ zza(zzfg zzfgVar) {
            this();
        }
    }

    public final int zza() {
        return this.zzh.size();
    }

    public final int zzb() {
        return this.zzf;
    }

    public static zza zzc() {
        return (zza) zzc.zzcb();
    }

    public final zzff$zzc zza(int i) {
        return (zzff$zzc) this.zzh.get(i);
    }

    public final zzff$zzd zze() {
        zzff$zzd zzff_zzd = this.zzj;
        return zzff_zzd == null ? zzff$zzd.zzc() : zzff_zzd;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfg zzfgVar = null;
        switch (zzfg.zza[i - 1]) {
            case 1:
                return new zzff$zzb();
            case 2:
                return new zza(zzfgVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", zzff$zzc.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzff$zzb.class) {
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

    public final String zzf() {
        return this.zzg;
    }

    public final List zzg() {
        return this.zzh;
    }

    static {
        zzff$zzb zzff_zzb = new zzff$zzb();
        zzc = zzff_zzb;
        zzjk.zza(zzff$zzb.class, zzff_zzb);
    }

    private zzff$zzb() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(String str) {
        str.getClass();
        this.zze |= 2;
        this.zzg = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(int i, zzff$zzc zzff_zzc) {
        zzff_zzc.getClass();
        zzjt zzjtVar = this.zzh;
        if (!zzjtVar.zzc()) {
            this.zzh = zzjk.zza(zzjtVar);
        }
        this.zzh.set(i, zzff_zzc);
    }

    public final boolean zzh() {
        return this.zzk;
    }

    public final boolean zzi() {
        return this.zzl;
    }

    public final boolean zzj() {
        return this.zzm;
    }

    public final boolean zzk() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzl() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzm() {
        return (this.zze & 64) != 0;
    }
}
