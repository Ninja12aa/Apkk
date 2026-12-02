package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzfn$zzk;
import com.google.android.gms.internal.measurement.zzjk;
import java.util.List;

/* loaded from: classes.dex */
public final class zzfn$zzj extends zzjk implements zzkv {
    private static final zzfn$zzj zzc;
    private static volatile zzlc zzd;
    private int zze;
    private zzjt zzf = zzjk.zzcg();
    private String zzg = "";
    private String zzh = "";
    private int zzi;

    /* loaded from: classes.dex */
    public static final class zzb extends zzjk.zzb implements zzkv {
        public final int zza() {
            return ((zzfn$zzj) this.zza).zza();
        }

        public final zzb zza(zzfn$zzk.zza zzaVar) {
            zzak();
            ((zzfn$zzj) this.zza).zza((zzfn$zzk) ((zzjk) zzaVar.zzai()));
            return this;
        }

        public final zzb zza(String str) {
            zzak();
            ((zzfn$zzj) this.zza).zza(str);
            return this;
        }

        public final zzfn$zzk zza(int i) {
            return ((zzfn$zzj) this.zza).zza(0);
        }

        private zzb() {
            super(zzfn$zzj.zzc);
        }

        /* synthetic */ zzb(zzfp zzfpVar) {
            this();
        }
    }

    public final int zza() {
        return this.zzf.size();
    }

    public static zzb zzb() {
        return (zzb) zzc.zzcb();
    }

    /* loaded from: classes.dex */
    public enum zza implements zzjp {
        SDK(0),
        SGTM(1);

        private final int zzd;

        @Override // com.google.android.gms.internal.measurement.zzjp
        public final int zza() {
            return this.zzd;
        }

        public static zza zza(int i) {
            if (i == 0) {
                return SDK;
            }
            if (i != 1) {
                return null;
            }
            return SGTM;
        }

        public static zzjo zzb() {
            return zzfr.zza;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
        }

        zza(int i) {
            this.zzd = i;
        }
    }

    public final zzfn$zzk zza(int i) {
        return (zzfn$zzk) this.zzf.get(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfp zzfpVar = null;
        switch (zzfp.zza[i - 1]) {
            case 1:
                return new zzfn$zzj();
            case 2:
                return new zzb(zzfpVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zze", "zzf", zzfn$zzk.class, "zzg", "zzh", "zzi", zza.zzb()});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzfn$zzj.class) {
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

    public final String zzd() {
        return this.zzh;
    }

    public final List zze() {
        return this.zzf;
    }

    static {
        zzfn$zzj zzfn_zzj = new zzfn$zzj();
        zzc = zzfn_zzj;
        zzjk.zza(zzfn$zzj.class, zzfn_zzj);
    }

    private zzfn$zzj() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzfn$zzk zzfn_zzk) {
        zzfn_zzk.getClass();
        zzjt zzjtVar = this.zzf;
        if (!zzjtVar.zzc()) {
            this.zzf = zzjk.zza(zzjtVar);
        }
        this.zzf.add(zzfn_zzk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(String str) {
        str.getClass();
        this.zze |= 2;
        this.zzh = str;
    }

    public final boolean zzf() {
        return (this.zze & 2) != 0;
    }
}
