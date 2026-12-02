package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;

/* loaded from: classes.dex */
public final class zzfn$zzg extends zzjk implements zzkv {
    private static final zzfn$zzg zzc;
    private static volatile zzlc zzd;
    private int zze;
    private String zzf = "";
    private long zzg;

    public static zza zza() {
        return (zza) zzc.zzcb();
    }

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        public final zza zza(long j) {
            zzak();
            ((zzfn$zzg) this.zza).zza(j);
            return this;
        }

        public final zza zza(String str) {
            zzak();
            ((zzfn$zzg) this.zza).zza(str);
            return this;
        }

        private zza() {
            super(zzfn$zzg.zzc);
        }

        /* synthetic */ zza(zzfp zzfpVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfp zzfpVar = null;
        switch (zzfp.zza[i - 1]) {
            case 1:
                return new zzfn$zzg();
            case 2:
                return new zza(zzfpVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzfn$zzg.class) {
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
        zzfn$zzg zzfn_zzg = new zzfn$zzg();
        zzc = zzfn_zzg;
        zzjk.zza(zzfn$zzg.class, zzfn_zzg);
    }

    private zzfn$zzg() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(long j) {
        this.zze |= 2;
        this.zzg = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(String str) {
        str.getClass();
        this.zze |= 1;
        this.zzf = str;
    }
}
