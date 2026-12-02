package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;

/* loaded from: classes.dex */
public final class zzff$zzc extends zzjk implements zzkv {
    private static final zzff$zzc zzc;
    private static volatile zzlc zzd;
    private int zze;
    private zzff$zzf zzf;
    private zzff$zzd zzg;
    private boolean zzh;
    private String zzi = "";

    public static zzff$zzc zzb() {
        return zzc;
    }

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        public final zza zza(String str) {
            zzak();
            ((zzff$zzc) this.zza).zza(str);
            return this;
        }

        private zza() {
            super(zzff$zzc.zzc);
        }

        /* synthetic */ zza(zzfg zzfgVar) {
            this();
        }
    }

    public final zzff$zzd zzc() {
        zzff$zzd zzff_zzd = this.zzg;
        return zzff_zzd == null ? zzff$zzd.zzc() : zzff_zzd;
    }

    public final zzff$zzf zzd() {
        zzff$zzf zzff_zzf = this.zzf;
        return zzff_zzf == null ? zzff$zzf.zzd() : zzff_zzf;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfg zzfgVar = null;
        switch (zzfg.zza[i - 1]) {
            case 1:
                return new zzff$zzc();
            case 2:
                return new zza(zzfgVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzff$zzc.class) {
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

    public final String zze() {
        return this.zzi;
    }

    static {
        zzff$zzc zzff_zzc = new zzff$zzc();
        zzc = zzff_zzc;
        zzjk.zza(zzff$zzc.class, zzff_zzc);
    }

    private zzff$zzc() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(String str) {
        str.getClass();
        this.zze |= 8;
        this.zzi = str;
    }

    public final boolean zzf() {
        return this.zzh;
    }

    public final boolean zzg() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzh() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzi() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzj() {
        return (this.zze & 1) != 0;
    }
}
