package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzfn$zzh;
import com.google.android.gms.internal.measurement.zzjk;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class zzfn$zzf extends zzjk implements zzkv {
    private static final zzfn$zzf zzc;
    private static volatile zzlc zzd;
    private int zze;
    private zzjt zzf = zzjk.zzcg();
    private String zzg = "";
    private long zzh;
    private long zzi;
    private int zzj;

    /* loaded from: classes.dex */
    public static final class zza extends zzjk.zzb implements zzkv {
        public final int zza() {
            return ((zzfn$zzf) this.zza).zzb();
        }

        public final long zzb() {
            return ((zzfn$zzf) this.zza).zzc();
        }

        public final long zzc() {
            return ((zzfn$zzf) this.zza).zzd();
        }

        public final zza zza(Iterable iterable) {
            zzak();
            ((zzfn$zzf) this.zza).zza(iterable);
            return this;
        }

        public final zza zza(zzfn$zzh.zza zzaVar) {
            zzak();
            ((zzfn$zzf) this.zza).zza((zzfn$zzh) ((zzjk) zzaVar.zzai()));
            return this;
        }

        public final zza zza(zzfn$zzh zzfn_zzh) {
            zzak();
            ((zzfn$zzf) this.zza).zza(zzfn_zzh);
            return this;
        }

        public final zza zzd() {
            zzak();
            ((zzfn$zzf) this.zza).zzl();
            return this;
        }

        public final zza zza(int i) {
            zzak();
            ((zzfn$zzf) this.zza).zzb(i);
            return this;
        }

        public final zza zza(String str) {
            zzak();
            ((zzfn$zzf) this.zza).zza(str);
            return this;
        }

        public final zza zza(int i, zzfn$zzh.zza zzaVar) {
            zzak();
            ((zzfn$zzf) this.zza).zza(i, (zzfn$zzh) ((zzjk) zzaVar.zzai()));
            return this;
        }

        public final zza zza(int i, zzfn$zzh zzfn_zzh) {
            zzak();
            ((zzfn$zzf) this.zza).zza(i, zzfn_zzh);
            return this;
        }

        public final zza zza(long j) {
            zzak();
            ((zzfn$zzf) this.zza).zza(j);
            return this;
        }

        public final zza zzb(long j) {
            zzak();
            ((zzfn$zzf) this.zza).zzb(j);
            return this;
        }

        public final zzfn$zzh zzb(int i) {
            return ((zzfn$zzf) this.zza).zza(i);
        }

        public final String zze() {
            return ((zzfn$zzf) this.zza).zzg();
        }

        public final List zzf() {
            return Collections.unmodifiableList(((zzfn$zzf) this.zza).zzh());
        }

        private zza() {
            super(zzfn$zzf.zzc);
        }

        /* synthetic */ zza(zzfp zzfpVar) {
            this();
        }

        public final boolean zzg() {
            return ((zzfn$zzf) this.zza).zzk();
        }
    }

    public final int zza() {
        return this.zzj;
    }

    public final int zzb() {
        return this.zzf.size();
    }

    public final long zzc() {
        return this.zzi;
    }

    public final long zzd() {
        return this.zzh;
    }

    public static zza zze() {
        return (zza) zzc.zzcb();
    }

    public final zzfn$zzh zza(int i) {
        return (zzfn$zzh) this.zzf.get(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final Object zza(int i, Object obj, Object obj2) {
        zzfp zzfpVar = null;
        switch (zzfp.zza[i - 1]) {
            case 1:
                return new zzfn$zzf();
            case 2:
                return new zza(zzfpVar);
            case 3:
                return zzjk.zza(zzc, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", zzfn$zzh.class, "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                zzlc zzlcVar = zzd;
                if (zzlcVar == null) {
                    synchronized (zzfn$zzf.class) {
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

    public final String zzg() {
        return this.zzg;
    }

    public final List zzh() {
        return this.zzf;
    }

    static {
        zzfn$zzf zzfn_zzf = new zzfn$zzf();
        zzc = zzfn_zzf;
        zzjk.zza(zzfn$zzf.class, zzfn_zzf);
    }

    private zzfn$zzf() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(Iterable iterable) {
        zzm();
        zzhq.zza(iterable, this.zzf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzfn$zzh zzfn_zzh) {
        zzfn_zzh.getClass();
        zzm();
        this.zzf.add(zzfn_zzh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzl() {
        this.zzf = zzjk.zzcg();
    }

    private final void zzm() {
        zzjt zzjtVar = this.zzf;
        if (zzjtVar.zzc()) {
            return;
        }
        this.zzf = zzjk.zza(zzjtVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzb(int i) {
        zzm();
        this.zzf.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(String str) {
        str.getClass();
        this.zze |= 1;
        this.zzg = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(int i, zzfn$zzh zzfn_zzh) {
        zzfn_zzh.getClass();
        zzm();
        this.zzf.set(i, zzfn_zzh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(long j) {
        this.zze |= 4;
        this.zzi = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzb(long j) {
        this.zze |= 2;
        this.zzh = j;
    }

    public final boolean zzi() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzj() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzk() {
        return (this.zze & 2) != 0;
    }
}
