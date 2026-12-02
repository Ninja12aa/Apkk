package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;

/* loaded from: classes.dex */
public final class zzfn$zze extends zzjk implements zzkv {
    private static final zzfn$zze zzc;
    private static volatile zzlc zzd;
    private int zze;
    private int zzf;
    private long zzg;

    public final int zza() {
        return this.zzf;
    }

    public final long zzb() {
        return this.zzg;
    }

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        public final zza zza(long j) {
            zzak();
            ((zzfn$zze) this.zza).zza(j);
            return this;
        }

        public final zza zza(int i) {
            zzak();
            ((zzfn$zze) this.zza).zza(i);
            return this;
        }

        private zza() {
            super(zzfn$zze.zzc);
        }

        /* synthetic */ zza(zzfp zzfpVar) {
            this();
        }
    }

    public static zza zzc() {
        return (zza) zzc.zzcb();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfp zzfpVar = null;
        switch (zzfp.zza[i - 1]) {
            case 1:
                return new zzfn$zze();
            case 2:
                return new zza(zzfpVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzfn$zze.class) {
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
        zzfn$zze zzfn_zze = new zzfn$zze();
        zzc = zzfn_zze;
        zzjk.zza(zzfn$zze.class, zzfn_zze);
    }

    private zzfn$zze() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(long j) {
        this.zze |= 2;
        this.zzg = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(int i) {
        this.zze |= 1;
        this.zzf = i;
    }

    public final boolean zze() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzf() {
        return (this.zze & 1) != 0;
    }
}
