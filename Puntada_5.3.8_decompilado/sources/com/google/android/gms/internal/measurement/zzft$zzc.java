package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;
import java.util.List;

/* loaded from: classes.dex */
public final class zzft$zzc extends zzjk implements zzkv {
    private static final zzft$zzc zzc;
    private static volatile zzlc zzd;
    private int zze;
    private zzjt zzf = zzjk.zzcg();
    private zzft$zza zzg;

    public final zzft$zza zza() {
        zzft$zza zzft_zza = this.zzg;
        return zzft_zza == null ? zzft$zza.zzc() : zzft_zza;
    }

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        private zza() {
            super(zzft$zzc.zzc);
        }

        /* synthetic */ zza(zzfu zzfuVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfu zzfuVar = null;
        switch (zzfu.zza[i - 1]) {
            case 1:
                return new zzft$zzc();
            case 2:
                return new zza(zzfuVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", zzft$zzd.class, "zzg"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzft$zzc.class) {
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

    public final List zzc() {
        return this.zzf;
    }

    static {
        zzft$zzc zzft_zzc = new zzft$zzc();
        zzc = zzft_zzc;
        zzjk.zza(zzft$zzc.class, zzft_zzc);
    }

    private zzft$zzc() {
    }
}
