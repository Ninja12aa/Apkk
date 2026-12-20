package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzbw extends zzhn<zzbx, zzbw> implements zzix {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private zzbw() {
        super(r0);
        zzbx zzbxVar;
        zzbxVar = zzbx.zzm;
    }

    public final String zza() {
        return ((zzbx) this.zza).zzc();
    }

    public final zzbw zzb(String str) {
        if (this.zzb) {
            zzax();
            this.zzb = false;
        }
        zzbx.zzp((zzbx) this.zza, str);
        return this;
    }

    public final int zzc() {
        return ((zzbx) this.zza).zze();
    }

    public final zzbz zzd(int i10) {
        return ((zzbx) this.zza).zzf(i10);
    }

    public final zzbw zze(int i10, zzbz zzbzVar) {
        if (this.zzb) {
            zzax();
            this.zzb = false;
        }
        zzbx.zzq((zzbx) this.zza, i10, zzbzVar);
        return this;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    /* synthetic */ zzbw(zzbt zzbtVar) {
        super(r1);
        zzbx zzbxVar;
        zzbxVar = zzbx.zzm;
    }
}
