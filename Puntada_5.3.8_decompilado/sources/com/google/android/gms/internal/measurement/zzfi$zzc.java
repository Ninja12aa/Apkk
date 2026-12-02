package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;

/* loaded from: classes.dex */
public final class zzfi$zzc extends zzjk implements zzkv {
    private static final zzfi$zzc zzc;
    private static volatile zzlc zzd;
    private int zze;
    private String zzf = "";
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        public final int zza() {
            return ((zzfi$zzc) this.zza).zza();
        }

        public final zza zza(String str) {
            zzak();
            ((zzfi$zzc) this.zza).zza(str);
            return this;
        }

        public final String zzb() {
            return ((zzfi$zzc) this.zza).zzc();
        }

        private zza() {
            super(zzfi$zzc.zzc);
        }

        /* synthetic */ zza(zzfk zzfkVar) {
            this();
        }

        public final boolean zzc() {
            return ((zzfi$zzc) this.zza).zzd();
        }

        public final boolean zzd() {
            return ((zzfi$zzc) this.zza).zze();
        }

        public final boolean zze() {
            return ((zzfi$zzc) this.zza).zzf();
        }

        public final boolean zzf() {
            return ((zzfi$zzc) this.zza).zzg();
        }

        public final boolean zzg() {
            return ((zzfi$zzc) this.zza).zzh();
        }
    }

    public final int zza() {
        return this.zzi;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfk zzfkVar = null;
        switch (zzfk.zza[i - 1]) {
            case 1:
                return new zzfi$zzc();
            case 2:
                return new zza(zzfkVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzfi$zzc.class) {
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

    public final String zzc() {
        return this.zzf;
    }

    static {
        zzfi$zzc zzfi_zzc = new zzfi$zzc();
        zzc = zzfi_zzc;
        zzjk.zza(zzfi$zzc.class, zzfi_zzc);
    }

    private zzfi$zzc() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(String str) {
        str.getClass();
        this.zze |= 1;
        this.zzf = str;
    }

    public final boolean zzd() {
        return this.zzg;
    }

    public final boolean zze() {
        return this.zzh;
    }

    public final boolean zzf() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzg() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzh() {
        return (this.zze & 8) != 0;
    }
}
