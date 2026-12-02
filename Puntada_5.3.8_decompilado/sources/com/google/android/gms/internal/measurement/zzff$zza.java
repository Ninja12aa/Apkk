package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzff$zzb;
import com.google.android.gms.internal.measurement.zzff$zze;
import com.google.android.gms.internal.measurement.zzjk;
import java.util.List;

/* loaded from: classes.dex */
public final class zzff$zza extends zzjk implements zzkv {
    private static final zzff$zza zzc;
    private static volatile zzlc zzd;
    private int zze;
    private int zzf;
    private zzjt zzg = zzjk.zzcg();
    private zzjt zzh = zzjk.zzcg();
    private boolean zzi;
    private boolean zzj;

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        public final int zza() {
            return ((zzff$zza) this.zza).zzb();
        }

        public final int zzb() {
            return ((zzff$zza) this.zza).zzc();
        }

        public final zza zza(int i, zzff$zzb.zza zzaVar) {
            zzak();
            ((zzff$zza) this.zza).zza(i, (zzff$zzb) ((zzjk) zzaVar.zzai()));
            return this;
        }

        public final zza zza(int i, zzff$zze.zza zzaVar) {
            zzak();
            ((zzff$zza) this.zza).zza(i, (zzff$zze) ((zzjk) zzaVar.zzai()));
            return this;
        }

        public final zzff$zzb zza(int i) {
            return ((zzff$zza) this.zza).zza(i);
        }

        public final zzff$zze zzb(int i) {
            return ((zzff$zza) this.zza).zzb(i);
        }

        private zza() {
            super(zzff$zza.zzc);
        }

        /* synthetic */ zza(zzfg zzfgVar) {
            this();
        }
    }

    public final int zza() {
        return this.zzf;
    }

    public final int zzb() {
        return this.zzh.size();
    }

    public final int zzc() {
        return this.zzg.size();
    }

    public final zzff$zzb zza(int i) {
        return (zzff$zzb) this.zzh.get(i);
    }

    public final zzff$zze zzb(int i) {
        return (zzff$zze) this.zzg.get(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfg zzfgVar = null;
        switch (zzfg.zza[i - 1]) {
            case 1:
                return new zzff$zza();
            case 2:
                return new zza(zzfgVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", zzff$zze.class, "zzh", zzff$zzb.class, "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzff$zza.class) {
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

    public final List zze() {
        return this.zzh;
    }

    public final List zzf() {
        return this.zzg;
    }

    static {
        zzff$zza zzff_zza = new zzff$zza();
        zzc = zzff_zza;
        zzjk.zza(zzff$zza.class, zzff_zza);
    }

    private zzff$zza() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(int i, zzff$zzb zzff_zzb) {
        zzff_zzb.getClass();
        zzjt zzjtVar = this.zzh;
        if (!zzjtVar.zzc()) {
            this.zzh = zzjk.zza(zzjtVar);
        }
        this.zzh.set(i, zzff_zzb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(int i, zzff$zze zzff_zze) {
        zzff_zze.getClass();
        zzjt zzjtVar = this.zzg;
        if (!zzjtVar.zzc()) {
            this.zzg = zzjk.zza(zzjtVar);
        }
        this.zzg.set(i, zzff_zze);
    }

    public final boolean zzg() {
        return (this.zze & 1) != 0;
    }
}
