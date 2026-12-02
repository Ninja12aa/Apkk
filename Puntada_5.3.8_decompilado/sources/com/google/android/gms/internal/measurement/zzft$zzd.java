package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;
import java.util.List;

/* loaded from: classes.dex */
public final class zzft$zzd extends zzjk implements zzkv {
    private static final zzft$zzd zzc;
    private static volatile zzlc zzd;
    private int zze;
    private int zzf;
    private zzjt zzg = zzjk.zzcg();
    private String zzh = "";
    private String zzi = "";
    private boolean zzj;
    private double zzk;

    public final double zza() {
        return this.zzk;
    }

    /* loaded from: classes.dex */
    public static final class zzb extends zzjk.zzb implements zzkv {
        private zzb() {
            super(zzft$zzd.zzc);
        }

        /* synthetic */ zzb(zzfu zzfuVar) {
            this();
        }
    }

    public final zza zzb() {
        zza zza2 = zza.zza(this.zzf);
        return zza2 == null ? zza.UNKNOWN : zza2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfu zzfuVar = null;
        switch (zzfu.zza[i - 1]) {
            case 1:
                return new zzft$zzd();
            case 2:
                return new zzb(zzfuVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", zza.zzb(), "zzg", zzft$zzd.class, "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzft$zzd.class) {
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
        UNKNOWN(0),
        STRING(1),
        NUMBER(2),
        BOOLEAN(3),
        STATEMENT(4);

        private final int zzg;

        @Override // com.google.android.gms.internal.measurement.zzjp
        public final int zza() {
            return this.zzg;
        }

        public static zza zza(int i) {
            if (i == 0) {
                return UNKNOWN;
            }
            if (i == 1) {
                return STRING;
            }
            if (i == 2) {
                return NUMBER;
            }
            if (i == 3) {
                return BOOLEAN;
            }
            if (i != 4) {
                return null;
            }
            return STATEMENT;
        }

        public static zzjo zzb() {
            return zzfw.zza;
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
        return this.zzi;
    }

    public final List zzf() {
        return this.zzg;
    }

    static {
        zzft$zzd zzft_zzd = new zzft$zzd();
        zzc = zzft_zzd;
        zzjk.zza(zzft$zzd.class, zzft_zzd);
    }

    private zzft$zzd() {
    }

    public final boolean zzg() {
        return this.zzj;
    }

    public final boolean zzh() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzi() {
        return (this.zze & 16) != 0;
    }

    public final boolean zzj() {
        return (this.zze & 4) != 0;
    }
}
