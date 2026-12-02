package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzfi$zzc;
import com.google.android.gms.internal.measurement.zzjk;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class zzfi$zzd extends zzjk implements zzkv {
    private static final zzfi$zzd zzc;
    private static volatile zzlc zzd;
    private int zze;
    private long zzf;
    private int zzh;
    private boolean zzm;
    private zzfi$zza zzr;
    private zzfi$zze zzs;
    private zzfi$zzh zzt;
    private zzfi$zzf zzu;
    private String zzg = "";
    private zzjt zzi = zzjk.zzcg();
    private zzjt zzj = zzjk.zzcg();
    private zzjt zzk = zzjk.zzcg();
    private String zzl = "";
    private zzjt zzn = zzjk.zzcg();
    private zzjt zzo = zzjk.zzcg();
    private String zzp = "";
    private String zzq = "";

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        public final int zza() {
            return ((zzfi$zzd) this.zza).zzb();
        }

        public final zzfi$zzc zza(int i) {
            return ((zzfi$zzd) this.zza).zza(i);
        }

        public final zza zzb() {
            zzak();
            ((zzfi$zzd) this.zza).zzt();
            return this;
        }

        public final zza zza(int i, zzfi$zzc.zza zzaVar) {
            zzak();
            ((zzfi$zzd) this.zza).zza(i, (zzfi$zzc) ((zzjk) zzaVar.zzai()));
            return this;
        }

        public final String zzc() {
            return ((zzfi$zzd) this.zza).zzj();
        }

        public final List zzd() {
            return Collections.unmodifiableList(((zzfi$zzd) this.zza).zzk());
        }

        public final List zze() {
            return Collections.unmodifiableList(((zzfi$zzd) this.zza).zzl());
        }

        private zza() {
            super(zzfi$zzd.zzc);
        }

        /* synthetic */ zza(zzfk zzfkVar) {
            this();
        }
    }

    public final int zza() {
        return this.zzn.size();
    }

    public final int zzb() {
        return this.zzj.size();
    }

    public final long zzc() {
        return this.zzf;
    }

    public final zzfi$zza zzd() {
        zzfi$zza zzfi_zza = this.zzr;
        return zzfi_zza == null ? zzfi$zza.zzb() : zzfi_zza;
    }

    public final zzfi$zzc zza(int i) {
        return (zzfi$zzc) this.zzj.get(i);
    }

    public static zza zze() {
        return (zza) zzc.zzcb();
    }

    public static zzfi$zzd zzg() {
        return zzc;
    }

    public final zzfi$zzh zzh() {
        zzfi$zzh zzfi_zzh = this.zzt;
        return zzfi_zzh == null ? zzfi$zzh.zzc() : zzfi_zzh;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfk zzfkVar = null;
        switch (zzfk.zza[i - 1]) {
            case 1:
                return new zzfi$zzd();
            case 2:
                return new zza(zzfkVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0010\u0000\u0001\u0001\u0012\u0010\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", zzfi$zzg.class, "zzj", zzfi$zzc.class, "zzk", zzff$zza.class, "zzl", "zzm", "zzn", zzft$zzc.class, "zzo", zzfi$zzb.class, "zzp", "zzq", "zzr", "zzs", "zzt", "zzu"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzfi$zzd.class) {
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

    public final String zzi() {
        return this.zzg;
    }

    public final String zzj() {
        return this.zzp;
    }

    public final List zzk() {
        return this.zzk;
    }

    public final List zzl() {
        return this.zzo;
    }

    public final List zzm() {
        return this.zzn;
    }

    public final List zzn() {
        return this.zzi;
    }

    static {
        zzfi$zzd zzfi_zzd = new zzfi$zzd();
        zzc = zzfi_zzd;
        zzjk.zza(zzfi$zzd.class, zzfi_zzd);
    }

    private zzfi$zzd() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzt() {
        this.zzk = zzjk.zzcg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(int i, zzfi$zzc zzfi_zzc) {
        zzfi_zzc.getClass();
        zzjt zzjtVar = this.zzj;
        if (!zzjtVar.zzc()) {
            this.zzj = zzjk.zza(zzjtVar);
        }
        this.zzj.set(i, zzfi_zzc);
    }

    public final boolean zzo() {
        return this.zzm;
    }

    public final boolean zzp() {
        return (this.zze & 128) != 0;
    }

    public final boolean zzq() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzr() {
        return (this.zze & 512) != 0;
    }

    public final boolean zzs() {
        return (this.zze & 1) != 0;
    }
}
