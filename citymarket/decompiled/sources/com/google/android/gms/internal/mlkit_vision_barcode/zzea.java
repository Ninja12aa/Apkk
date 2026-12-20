package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.common.internal.Objects;

/* loaded from: classes.dex */
public final class zzea {
    private final zzix zza;
    private final Boolean zzb;
    private final Boolean zzc;
    private final zzip zzd;
    private final zzkp zze;
    private final zzcb<zzji> zzf;
    private final zzcb<zzjj> zzg;

    /* synthetic */ zzea(zzdz zzdzVar, zzdx zzdxVar) {
        zzix zzixVar;
        Boolean bool;
        zzip zzipVar;
        zzkp zzkpVar;
        zzcb<zzji> zzcbVar;
        zzcb<zzjj> zzcbVar2;
        zzixVar = zzdzVar.zza;
        this.zza = zzixVar;
        this.zzb = null;
        bool = zzdzVar.zzb;
        this.zzc = bool;
        zzipVar = zzdzVar.zzc;
        this.zzd = zzipVar;
        zzkpVar = zzdzVar.zzd;
        this.zze = zzkpVar;
        zzcbVar = zzdzVar.zze;
        this.zzf = zzcbVar;
        zzcbVar2 = zzdzVar.zzf;
        this.zzg = zzcbVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzea)) {
            return false;
        }
        zzea zzeaVar = (zzea) obj;
        return Objects.equal(this.zza, zzeaVar.zza) && Objects.equal(null, null) && Objects.equal(this.zzc, zzeaVar.zzc) && Objects.equal(this.zzd, zzeaVar.zzd) && Objects.equal(this.zze, zzeaVar.zze) && Objects.equal(this.zzf, zzeaVar.zzf) && Objects.equal(this.zzg, zzeaVar.zzg);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, null, this.zzc, this.zzd, this.zze, this.zzf, this.zzg);
    }

    @zzdm(zza = 1)
    public final zzix zza() {
        return this.zza;
    }

    @zzdm(zza = 3)
    public final Boolean zzb() {
        return this.zzc;
    }

    @zzdm(zza = 4)
    public final zzip zzc() {
        return this.zzd;
    }

    @zzdm(zza = 5)
    public final zzkp zzd() {
        return this.zze;
    }

    @zzdm(zza = 6)
    public final zzcb<zzji> zze() {
        return this.zzf;
    }

    @zzdm(zza = 7)
    public final zzcb<zzjj> zzf() {
        return this.zzg;
    }
}
