package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;

/* loaded from: classes.dex */
public final class zzff$zze extends zzjk implements zzkv {
    private static final zzff$zze zzc;
    private static volatile zzlc zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private zzff$zzc zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    public final int zza() {
        return this.zzf;
    }

    public final zzff$zzc zzb() {
        zzff$zzc zzff_zzc = this.zzh;
        return zzff_zzc == null ? zzff$zzc.zzb() : zzff_zzc;
    }

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        public final zza zza(String str) {
            zzak();
            ((zzff$zze) this.zza).zza(str);
            return this;
        }

        private zza() {
            super(zzff$zze.zzc);
        }

        /* synthetic */ zza(zzfg zzfgVar) {
            this();
        }
    }

    public static zza zzc() {
        return (zza) zzc.zzcb();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfg zzfgVar = null;
        switch (zzfg.zza[i - 1]) {
            case 1:
                return new zzff$zze();
            case 2:
                return new zza(zzfgVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzff$zze.class) {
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
        return this.zzg;
    }

    static {
        zzff$zze zzff_zze = new zzff$zze();
        zzc = zzff_zze;
        zzjk.zza(zzff$zze.class, zzff_zze);
    }

    private zzff$zze() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(String str) {
        str.getClass();
        this.zze |= 2;
        this.zzg = str;
    }

    public final boolean zzf() {
        return this.zzi;
    }

    public final boolean zzg() {
        return this.zzj;
    }

    public final boolean zzh() {
        return this.zzk;
    }

    public final boolean zzi() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzj() {
        return (this.zze & 32) != 0;
    }
}
