package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;
import java.util.List;

/* loaded from: classes.dex */
public final class zzfi$zza extends zzjk implements zzkv {
    private static final zzfi$zza zzc;
    private static volatile zzlc zzd;
    private int zze;
    private boolean zzi;
    private zzjt zzf = zzjk.zzcg();
    private zzjt zzg = zzjk.zzcg();
    private zzjt zzh = zzjk.zzcg();
    private zzjt zzj = zzjk.zzcg();

    /* loaded from: classes.dex */
    public static final class zza extends zzjk implements zzkv {
        private static final zza zzc;
        private static volatile zzlc zzd;
        private int zze;
        private int zzf;
        private int zzg;

        /* renamed from: com.google.android.gms.internal.measurement.zzfi$zza$zza$zza, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0009zza extends zzjk.zzb implements zzkv {
            private C0009zza() {
                super(zza.zzc);
            }

            /* synthetic */ C0009zza(zzfk zzfkVar) {
                this();
            }
        }

        public final zzd zzb() {
            zzd zza = zzd.zza(this.zzg);
            return zza == null ? zzd.CONSENT_STATUS_UNSPECIFIED : zza;
        }

        public final zze zzc() {
            zze zza = zze.zza(this.zzf);
            return zza == null ? zze.CONSENT_TYPE_UNSPECIFIED : zza;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzjk
        public final Object zza(int i, Object obj, Object obj2) {
            zzfk zzfkVar = null;
            switch (zzfk.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0009zza(zzfkVar);
                case 3:
                    return zzjk.zza(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", zze.zzb(), "zzg", zzd.zzb()});
                case 4:
                    return zzc;
                case 5:
                    zzlc zzlcVar = zzd;
                    if (zzlcVar == null) {
                        synchronized (zza.class) {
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
            zza zzaVar = new zza();
            zzc = zzaVar;
            zzjk.zza(zza.class, zzaVar);
        }

        private zza() {
        }
    }

    /* loaded from: classes.dex */
    public static final class zzc extends zzjk implements zzkv {
        private static final zzc zzc;
        private static volatile zzlc zzd;
        private int zze;
        private int zzf;
        private int zzg;

        /* loaded from: classes.dex */
        public static final class zza extends zzjk.zzb implements zzkv {
            private zza() {
                super(zzc.zzc);
            }

            /* synthetic */ zza(zzfk zzfkVar) {
                this();
            }
        }

        public final zze zzb() {
            zze zza2 = zze.zza(this.zzg);
            return zza2 == null ? zze.CONSENT_TYPE_UNSPECIFIED : zza2;
        }

        public final zze zzc() {
            zze zza2 = zze.zza(this.zzf);
            return zza2 == null ? zze.CONSENT_TYPE_UNSPECIFIED : zza2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzjk
        public final Object zza(int i, Object obj, Object obj2) {
            zzfk zzfkVar = null;
            switch (zzfk.zza[i - 1]) {
                case 1:
                    return new zzc();
                case 2:
                    return new zza(zzfkVar);
                case 3:
                    return zzjk.zza(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", zze.zzb(), "zzg", zze.zzb()});
                case 4:
                    return zzc;
                case 5:
                    zzlc zzlcVar = zzd;
                    if (zzlcVar == null) {
                        synchronized (zzc.class) {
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
            zzc zzcVar = new zzc();
            zzc = zzcVar;
            zzjk.zza(zzc.class, zzcVar);
        }

        private zzc() {
        }
    }

    /* loaded from: classes.dex */
    public static final class zzf extends zzjk implements zzkv {
        private static final zzf zzc;
        private static volatile zzlc zzd;
        private int zze;
        private String zzf = "";
        private String zzg = "";

        /* loaded from: classes.dex */
        public static final class zza extends zzjk.zzb implements zzkv {
            private zza() {
                super(zzf.zzc);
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
                    return new zzf();
                case 2:
                    return new zza(zzfkVar);
                case 3:
                    return zzjk.zza(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
                case 4:
                    return zzc;
                case 5:
                    zzlc zzlcVar = zzd;
                    if (zzlcVar == null) {
                        synchronized (zzf.class) {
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

        public final String zzb() {
            return this.zzf;
        }

        static {
            zzf zzfVar = new zzf();
            zzc = zzfVar;
            zzjk.zza(zzf.class, zzfVar);
        }

        private zzf() {
        }
    }

    /* loaded from: classes.dex */
    public static final class zzb extends zzjk.zzb implements zzkv {
        private zzb() {
            super(zzfi$zza.zzc);
        }

        /* synthetic */ zzb(zzfk zzfkVar) {
            this();
        }
    }

    public static zzfi$zza zzb() {
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfk zzfkVar = null;
        switch (zzfk.zza[i - 1]) {
            case 1:
                return new zzfi$zza();
            case 2:
                return new zzb(zzfkVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zze", "zzf", zza.class, "zzg", zzc.class, "zzh", zzf.class, "zzi", "zzj", zza.class});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzfi$zza.class) {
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
    public enum zzd implements zzjp {
        CONSENT_STATUS_UNSPECIFIED(0),
        GRANTED(1),
        DENIED(2);

        private final int zze;

        @Override // com.google.android.gms.internal.measurement.zzjp
        public final int zza() {
            return this.zze;
        }

        public static zzd zza(int i) {
            if (i == 0) {
                return CONSENT_STATUS_UNSPECIFIED;
            }
            if (i == 1) {
                return GRANTED;
            }
            if (i != 2) {
                return null;
            }
            return DENIED;
        }

        public static zzjo zzb() {
            return zzfl.zza;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zzd.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
        }

        zzd(int i) {
            this.zze = i;
        }
    }

    /* loaded from: classes.dex */
    public enum zze implements zzjp {
        CONSENT_TYPE_UNSPECIFIED(0),
        AD_STORAGE(1),
        ANALYTICS_STORAGE(2),
        AD_USER_DATA(3),
        AD_PERSONALIZATION(4);

        private final int zzg;

        @Override // com.google.android.gms.internal.measurement.zzjp
        public final int zza() {
            return this.zzg;
        }

        public static zze zza(int i) {
            if (i == 0) {
                return CONSENT_TYPE_UNSPECIFIED;
            }
            if (i == 1) {
                return AD_STORAGE;
            }
            if (i == 2) {
                return ANALYTICS_STORAGE;
            }
            if (i == 3) {
                return AD_USER_DATA;
            }
            if (i != 4) {
                return null;
            }
            return AD_PERSONALIZATION;
        }

        public static zzjo zzb() {
            return zzfm.zza;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zze.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
        }

        zze(int i) {
            this.zzg = i;
        }
    }

    public final List zzc() {
        return this.zzh;
    }

    public final List zzd() {
        return this.zzf;
    }

    public final List zze() {
        return this.zzg;
    }

    public final List zzf() {
        return this.zzj;
    }

    static {
        zzfi$zza zzfi_zza = new zzfi$zza();
        zzc = zzfi_zza;
        zzjk.zza(zzfi$zza.class, zzfi_zza);
    }

    private zzfi$zza() {
    }

    public final boolean zzg() {
        return this.zzi;
    }

    public final boolean zzh() {
        return (this.zze & 1) != 0;
    }
}
