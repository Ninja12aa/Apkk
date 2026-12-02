package com.google.android.gms.internal.measurement;

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzfr extends zzka implements zzlm {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private zzfr() {
        super(r0);
        zzfs zzfsVar;
        zzfsVar = zzfs.zza;
    }

    public final int zza() {
        return ((zzfs) this.zza).zzb();
    }

    public final long zzb() {
        return ((zzfs) this.zza).zzc();
    }

    public final long zzc() {
        return ((zzfs) this.zza).zzd();
    }

    public final zzfr zzd(Iterable iterable) {
        if (this.zzb) {
            zzaI();
            this.zzb = false;
        }
        zzfs.zzm((zzfs) this.zza, iterable);
        return this;
    }

    public final zzfr zze(zzfv zzfvVar) {
        if (this.zzb) {
            zzaI();
            this.zzb = false;
        }
        zzfs.zzk((zzfs) this.zza, (zzfw) zzfvVar.zzaE());
        return this;
    }

    public final zzfr zzf(zzfw zzfwVar) {
        if (this.zzb) {
            zzaI();
            this.zzb = false;
        }
        zzfs.zzk((zzfs) this.zza, zzfwVar);
        return this;
    }

    public final zzfr zzg() {
        if (this.zzb) {
            zzaI();
            this.zzb = false;
        }
        ((zzfs) this.zza).zzf = zzke.zzbD();
        return this;
    }

    public final zzfr zzh(int i6) {
        if (this.zzb) {
            zzaI();
            this.zzb = false;
        }
        zzfs.zzo((zzfs) this.zza, i6);
        return this;
    }

    public final zzfr zzi(String str) {
        if (this.zzb) {
            zzaI();
            this.zzb = false;
        }
        zzfs.zzp((zzfs) this.zza, str);
        return this;
    }

    public final zzfr zzj(int i6, zzfv zzfvVar) {
        if (this.zzb) {
            zzaI();
            this.zzb = false;
        }
        zzfs.zzj((zzfs) this.zza, i6, (zzfw) zzfvVar.zzaE());
        return this;
    }

    public final zzfr zzk(int i6, zzfw zzfwVar) {
        if (this.zzb) {
            zzaI();
            this.zzb = false;
        }
        zzfs.zzj((zzfs) this.zza, i6, zzfwVar);
        return this;
    }

    public final zzfr zzl(long j6) {
        if (this.zzb) {
            zzaI();
            this.zzb = false;
        }
        zzfs.zzr((zzfs) this.zza, j6);
        return this;
    }

    public final zzfr zzm(long j6) {
        if (this.zzb) {
            zzaI();
            this.zzb = false;
        }
        zzfs.zzq((zzfs) this.zza, j6);
        return this;
    }

    public final zzfw zzn(int i6) {
        return ((zzfs) this.zza).zzg(i6);
    }

    public final String zzo() {
        return ((zzfs) this.zza).zzh();
    }

    public final List zzp() {
        return DesugarCollections.unmodifiableList(((zzfs) this.zza).zzi());
    }

    public final boolean zzq() {
        return ((zzfs) this.zza).zzu();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ zzfr(zzfj zzfjVar) {
        super(r1);
        zzfs zzfsVar;
        zzfsVar = zzfs.zza;
    }
}
