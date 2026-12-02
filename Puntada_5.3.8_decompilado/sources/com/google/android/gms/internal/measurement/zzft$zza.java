package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;
import java.util.List;

/* loaded from: classes.dex */
public final class zzft$zza extends zzjk implements zzkv {
    private static final zzft$zza zzc;
    private static volatile zzlc zzd;
    private zzjt zze = zzjk.zzcg();

    public final int zza() {
        return this.zze.size();
    }

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        private zza() {
            super(zzft$zza.zzc);
        }

        /* synthetic */ zza(zzfu zzfuVar) {
            this();
        }
    }

    public static zzft$zza zzc() {
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfu zzfuVar = null;
        switch (zzfu.zza[i - 1]) {
            case 1:
                return new zzft$zza();
            case 2:
                return new zza(zzfuVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", zzft$zzb.class});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzft$zza.class) {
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

    public final List zzd() {
        return this.zze;
    }

    static {
        zzft$zza zzft_zza = new zzft$zza();
        zzc = zzft_zza;
        zzjk.zza(zzft$zza.class, zzft_zza);
    }

    private zzft$zza() {
    }
}
