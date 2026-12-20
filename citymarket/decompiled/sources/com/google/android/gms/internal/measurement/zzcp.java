package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class zzcp extends zzhn<zzcq, zzcp> implements zzix {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private zzcp() {
        super(r0);
        zzcq zzcqVar;
        zzcqVar = zzcq.zzn;
    }

    public final int zza() {
        return ((zzcq) this.zza).zzf();
    }

    public final zzco zzb(int i10) {
        return ((zzcq) this.zza).zzg(i10);
    }

    public final zzcp zzc(int i10, zzcn zzcnVar) {
        if (this.zzb) {
            zzax();
            this.zzb = false;
        }
        zzcq.zzn((zzcq) this.zza, i10, zzcnVar.zzaA());
        return this;
    }

    public final List<zzbv> zzd() {
        return Collections.unmodifiableList(((zzcq) this.zza).zzh());
    }

    public final zzcp zze() {
        if (this.zzb) {
            zzax();
            this.zzb = false;
        }
        ((zzcq) this.zza).zzj = zzhr.zzbE();
        return this;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    /* synthetic */ zzcp(zzcm zzcmVar) {
        super(r1);
        zzcq zzcqVar;
        zzcqVar = zzcq.zzn;
    }
}
