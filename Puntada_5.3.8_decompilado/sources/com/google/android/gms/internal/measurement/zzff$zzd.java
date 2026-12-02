package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;

/* loaded from: classes.dex */
public final class zzff$zzd extends zzjk implements zzkv {
    private static final zzff$zzd zzc;
    private static volatile zzlc zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    public final zza zza() {
        zza zza2 = zza.zza(this.zzf);
        return zza2 == null ? zza.UNKNOWN_COMPARISON_TYPE : zza2;
    }

    /* loaded from: classes.dex */
    public static final class zzb extends zzjk.zzb implements zzkv {
        private zzb() {
            super(zzff$zzd.zzc);
        }

        /* synthetic */ zzb(zzfg zzfgVar) {
            this();
        }
    }

    public static zzff$zzd zzc() {
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfg zzfgVar = null;
        switch (zzfg.zza[i - 1]) {
            case 1:
                return new zzff$zzd();
            case 2:
                return new zzb(zzfgVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", zza.zzb(), "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzff$zzd.class) {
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

    /* loaded from: classes.dex */
    public enum zza implements zzjp {
        UNKNOWN_COMPARISON_TYPE(0),
        LESS_THAN(1),
        GREATER_THAN(2),
        EQUAL(3),
        BETWEEN(4);

        private final int zzg;

        @Override // com.google.android.gms.internal.measurement.zzjp
        public final int zza() {
            return this.zzg;
        }

        public static zza zza(int i) {
            if (i == 0) {
                return UNKNOWN_COMPARISON_TYPE;
            }
            if (i == 1) {
                return LESS_THAN;
            }
            if (i == 2) {
                return GREATER_THAN;
            }
            if (i == 3) {
                return EQUAL;
            }
            if (i != 4) {
                return null;
            }
            return BETWEEN;
        }

        public static zzjo zzb() {
            return zzfh.zza;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
        }

        zza(int i) {
            this.zzg = i;
        }
    }

    public final String zzd() {
        return this.zzh;
    }

    public final String zze() {
        return this.zzj;
    }

    public final String zzf() {
        return this.zzi;
    }

    static {
        zzff$zzd zzff_zzd = new zzff$zzd();
        zzc = zzff_zzd;
        zzjk.zza(zzff$zzd.class, zzff_zzd);
    }

    private zzff$zzd() {
    }

    public final boolean zzg() {
        return this.zzg;
    }

    public final boolean zzh() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzi() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzj() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzk() {
        return (this.zze & 16) != 0;
    }

    public final boolean zzl() {
        return (this.zze & 8) != 0;
    }
}
