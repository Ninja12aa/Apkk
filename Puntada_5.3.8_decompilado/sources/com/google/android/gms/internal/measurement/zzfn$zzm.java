package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;
import java.util.List;

/* loaded from: classes.dex */
public final class zzfn$zzm extends zzjk implements zzkv {
    private static final zzfn$zzm zzc;
    private static volatile zzlc zzd;
    private zzjq zze = zzjk.zzcf();
    private zzjq zzf = zzjk.zzcf();
    private zzjt zzg = zzjk.zzcg();
    private zzjt zzh = zzjk.zzcg();

    public final int zza() {
        return this.zzg.size();
    }

    public final int zzb() {
        return this.zzf.size();
    }

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        public final zza zza(Iterable iterable) {
            zzak();
            ((zzfn$zzm) this.zza).zza(iterable);
            return this;
        }

        public final zza zzb(Iterable iterable) {
            zzak();
            ((zzfn$zzm) this.zza).zzb(iterable);
            return this;
        }

        public final zza zzc(Iterable iterable) {
            zzak();
            ((zzfn$zzm) this.zza).zzc(iterable);
            return this;
        }

        public final zza zzd(Iterable iterable) {
            zzak();
            ((zzfn$zzm) this.zza).zzd(iterable);
            return this;
        }

        public final zza zza() {
            zzak();
            ((zzfn$zzm) this.zza).zzl();
            return this;
        }

        public final zza zzb() {
            zzak();
            ((zzfn$zzm) this.zza).zzm();
            return this;
        }

        public final zza zzc() {
            zzak();
            ((zzfn$zzm) this.zza).zzn();
            return this;
        }

        public final zza zzd() {
            zzak();
            ((zzfn$zzm) this.zza).zzo();
            return this;
        }

        private zza() {
            super(zzfn$zzm.zzc);
        }

        /* synthetic */ zza(zzfp zzfpVar) {
            this();
        }
    }

    public final int zzc() {
        return this.zzh.size();
    }

    public final int zzd() {
        return this.zze.size();
    }

    public static zza zze() {
        return (zza) zzc.zzcb();
    }

    public static zzfn$zzm zzg() {
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfp zzfpVar = null;
        switch (zzfp.zza[i - 1]) {
            case 1:
                return new zzfn$zzm();
            case 2:
                return new zza(zzfpVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", zzfn$zze.class, "zzh", zzfn$zzn.class});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzfn$zzm.class) {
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

    public final List zzh() {
        return this.zzg;
    }

    public final List zzi() {
        return this.zzf;
    }

    public final List zzj() {
        return this.zzh;
    }

    public final List zzk() {
        return this.zze;
    }

    static {
        zzfn$zzm zzfn_zzm = new zzfn$zzm();
        zzc = zzfn_zzm;
        zzjk.zza(zzfn$zzm.class, zzfn_zzm);
    }

    private zzfn$zzm() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(Iterable iterable) {
        zzjt zzjtVar = this.zzg;
        if (!zzjtVar.zzc()) {
            this.zzg = zzjk.zza(zzjtVar);
        }
        zzhq.zza(iterable, this.zzg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzb(Iterable iterable) {
        zzjq zzjqVar = this.zzf;
        if (!zzjqVar.zzc()) {
            this.zzf = zzjk.zza(zzjqVar);
        }
        zzhq.zza(iterable, this.zzf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzc(Iterable iterable) {
        zzjt zzjtVar = this.zzh;
        if (!zzjtVar.zzc()) {
            this.zzh = zzjk.zza(zzjtVar);
        }
        zzhq.zza(iterable, this.zzh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzd(Iterable iterable) {
        zzjq zzjqVar = this.zze;
        if (!zzjqVar.zzc()) {
            this.zze = zzjk.zza(zzjqVar);
        }
        zzhq.zza(iterable, this.zze);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzl() {
        this.zzg = zzjk.zzcg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzm() {
        this.zzf = zzjk.zzcf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzn() {
        this.zzh = zzjk.zzcg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzo() {
        this.zze = zzjk.zzcf();
    }
}
