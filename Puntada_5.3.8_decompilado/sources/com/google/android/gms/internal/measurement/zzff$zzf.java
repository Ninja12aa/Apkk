package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;
import java.util.List;

/* loaded from: classes.dex */
public final class zzff$zzf extends zzjk implements zzkv {
    private static final zzff$zzf zzc;
    private static volatile zzlc zzd;
    private int zze;
    private int zzf;
    private boolean zzh;
    private String zzg = "";
    private zzjt zzi = zzjk.zzcg();

    public final int zza() {
        return this.zzi.size();
    }

    /* loaded from: classes.dex */
    public static final class zzb extends zzjk.zzb implements zzkv {
        private zzb() {
            super(zzff$zzf.zzc);
        }

        /* synthetic */ zzb(zzfg zzfgVar) {
            this();
        }
    }

    public final zza zzb() {
        zza zza2 = zza.zza(this.zzf);
        return zza2 == null ? zza.UNKNOWN_MATCH_TYPE : zza2;
    }

    public static zzff$zzf zzd() {
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfg zzfgVar = null;
        switch (zzfg.zza[i - 1]) {
            case 1:
                return new zzff$zzf();
            case 2:
                return new zzb(zzfgVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zze", "zzf", zza.zzb(), "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzff$zzf.class) {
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
        UNKNOWN_MATCH_TYPE(0),
        REGEXP(1),
        BEGINS_WITH(2),
        ENDS_WITH(3),
        PARTIAL(4),
        EXACT(5),
        IN_LIST(6);

        private final int zzi;

        @Override // com.google.android.gms.internal.measurement.zzjp
        public final int zza() {
            return this.zzi;
        }

        public static zza zza(int i) {
            switch (i) {
                case 0:
                    return UNKNOWN_MATCH_TYPE;
                case 1:
                    return REGEXP;
                case 2:
                    return BEGINS_WITH;
                case 3:
                    return ENDS_WITH;
                case 4:
                    return PARTIAL;
                case 5:
                    return EXACT;
                case 6:
                    return IN_LIST;
                default:
                    return null;
            }
        }

        public static zzjo zzb() {
            return zzfj.zza;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzi + " name=" + name() + '>';
        }

        zza(int i) {
            this.zzi = i;
        }
    }

    public final String zze() {
        return this.zzg;
    }

    public final List zzf() {
        return this.zzi;
    }

    static {
        zzff$zzf zzff_zzf = new zzff$zzf();
        zzc = zzff_zzf;
        zzjk.zza(zzff$zzf.class, zzff_zzf);
    }

    private zzff$zzf() {
    }

    public final boolean zzg() {
        return this.zzh;
    }

    public final boolean zzh() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzi() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzj() {
        return (this.zze & 1) != 0;
    }
}
