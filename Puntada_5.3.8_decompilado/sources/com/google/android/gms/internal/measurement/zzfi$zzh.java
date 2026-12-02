package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;

/* loaded from: classes.dex */
public final class zzfi$zzh extends zzjk implements zzkv {
    private static final zzfi$zzh zzc;
    private static volatile zzlc zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private int zzi;

    public final int zza() {
        return this.zzi;
    }

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        private zza() {
            super(zzfi$zzh.zzc);
        }

        /* synthetic */ zza(zzfk zzfkVar) {
            this();
        }
    }

    public static zzfi$zzh zzc() {
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfk zzfkVar = null;
        switch (zzfk.zza[i - 1]) {
            case 1:
                return new zzfi$zzh();
            case 2:
                return new zza(zzfkVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzfi$zzh.class) {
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
        return this.zzg;
    }

    public final String zze() {
        return this.zzf;
    }

    static {
        zzfi$zzh zzfi_zzh = new zzfi$zzh();
        zzc = zzfi_zzh;
        zzjk.zza(zzfi$zzh.class, zzfi_zzh);
    }

    private zzfi$zzh() {
    }
}
