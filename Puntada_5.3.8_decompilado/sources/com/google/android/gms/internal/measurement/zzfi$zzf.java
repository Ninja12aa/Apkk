package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;

/* loaded from: classes.dex */
public final class zzfi$zzf extends zzjk implements zzkv {
    private static final zzfi$zzf zzc;
    private static volatile zzlc zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        private zza() {
            super(zzfi$zzf.zzc);
        }

        /* synthetic */ zza(zzfk zzfkVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfk zzfkVar = null;
        switch (zzfk.zza[i - 1]) {
            case 1:
                return new zzfi$zzf();
            case 2:
                return new zza(zzfkVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzfi$zzf.class) {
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
        zzfi$zzf zzfi_zzf = new zzfi$zzf();
        zzc = zzfi_zzf;
        zzjk.zza(zzfi$zzf.class, zzfi_zzf);
    }

    private zzfi$zzf() {
    }
}
