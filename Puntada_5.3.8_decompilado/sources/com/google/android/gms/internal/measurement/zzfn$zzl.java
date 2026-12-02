package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzfn$zzg;
import com.google.android.gms.internal.measurement.zzjk;

/* loaded from: classes.dex */
public final class zzfn$zzl extends zzjk implements zzkv {
    private static final zzfn$zzl zzc;
    private static volatile zzlc zzd;
    private int zze;
    private int zzf = 1;
    private zzjt zzg = zzjk.zzcg();

    public static zzb zza() {
        return (zzb) zzc.zzcb();
    }

    /* loaded from: classes.dex */
    public enum zza implements zzjp {
        RADS(1),
        PROVISIONING(2);

        private final int zzd;

        @Override // com.google.android.gms.internal.measurement.zzjp
        public final int zza() {
            return this.zzd;
        }

        public static zza zza(int i) {
            if (i == 1) {
                return RADS;
            }
            if (i != 2) {
                return null;
            }
            return PROVISIONING;
        }

        public static zzjo zzb() {
            return zzfs.zza;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
        }

        zza(int i) {
            this.zzd = i;
        }
    }

    /* loaded from: classes.dex */
    public static final class zzb extends zzjk.zzb implements zzkv {
        public final zzb zza(zzfn$zzg.zza zzaVar) {
            zzak();
            ((zzfn$zzl) this.zza).zza((zzfn$zzg) ((zzjk) zzaVar.zzai()));
            return this;
        }

        private zzb() {
            super(zzfn$zzl.zzc);
        }

        /* synthetic */ zzb(zzfp zzfpVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfp zzfpVar = null;
        switch (zzfp.zza[i - 1]) {
            case 1:
                return new zzfn$zzl();
            case 2:
                return new zzb(zzfpVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zze", "zzf", zza.zzb(), "zzg", zzfn$zzg.class});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzfn$zzl.class) {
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
        zzfn$zzl zzfn_zzl = new zzfn$zzl();
        zzc = zzfn_zzl;
        zzjk.zza(zzfn$zzl.class, zzfn_zzl);
    }

    private zzfn$zzl() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzfn$zzg zzfn_zzg) {
        zzfn_zzg.getClass();
        zzjt zzjtVar = this.zzg;
        if (!zzjtVar.zzc()) {
            this.zzg = zzjk.zza(zzjtVar);
        }
        this.zzg.add(zzfn_zzg);
    }
}
