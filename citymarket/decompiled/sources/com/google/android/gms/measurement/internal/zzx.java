package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzlr;
import com.google.maps.android.BuildConfig;

/* loaded from: classes2.dex */
final class zzx extends zzw {
    final /* synthetic */ zzy zza;
    private final com.google.android.gms.internal.measurement.zzcg zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzx(zzy zzyVar, String str, int i10, com.google.android.gms.internal.measurement.zzcg zzcgVar) {
        super(str, i10);
        this.zza = zzyVar;
        this.zzh = zzcgVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzw
    final int zza() {
        return this.zzh.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzw
    final boolean zzb() {
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.zzw
    final boolean zzc() {
        return false;
    }

    final boolean zzd(Long l10, Long l11, com.google.android.gms.internal.measurement.zzdv zzdvVar, boolean z10) {
        zzek zze;
        String zze2;
        String str;
        Boolean zzf;
        zzlr.zzb();
        boolean zzn = this.zza.zzs.zzc().zzn(this.zzb, zzea.zzX);
        boolean zze3 = this.zzh.zze();
        boolean zzf2 = this.zzh.zzf();
        boolean zzh = this.zzh.zzh();
        boolean z11 = zze3 || zzf2 || zzh;
        Boolean bool = null;
        bool = null;
        if (z10 && !z11) {
            this.zza.zzs.zzau().zzk().zzc("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.zzc), this.zzh.zza() ? Integer.valueOf(this.zzh.zzb()) : null);
            return true;
        }
        com.google.android.gms.internal.measurement.zzbz zzd = this.zzh.zzd();
        boolean zzf3 = zzd.zzf();
        if (zzdvVar.zzf()) {
            if (zzd.zzc()) {
                zzf = zzw.zzg(zzdvVar.zzg(), zzd.zzd());
                bool = zzw.zze(zzf, zzf3);
            } else {
                zze = this.zza.zzs.zzau().zze();
                zze2 = this.zza.zzs.zzm().zze(zzdvVar.zzc());
                str = "No number filter for long property. property";
                zze.zzb(str, zze2);
            }
        } else if (!zzdvVar.zzh()) {
            if (zzdvVar.zzd()) {
                if (zzd.zza()) {
                    zzf = zzw.zzf(zzdvVar.zze(), zzd.zzb(), this.zza.zzs.zzau());
                } else if (!zzd.zzc()) {
                    zze = this.zza.zzs.zzau().zze();
                    zze2 = this.zza.zzs.zzm().zze(zzdvVar.zzc());
                    str = "No string or number filter defined. property";
                } else if (zzkk.zzl(zzdvVar.zze())) {
                    zzf = zzw.zzi(zzdvVar.zze(), zzd.zzd());
                } else {
                    this.zza.zzs.zzau().zze().zzc("Invalid user property value for Numeric number filter. property, value", this.zza.zzs.zzm().zze(zzdvVar.zzc()), zzdvVar.zze());
                }
                bool = zzw.zze(zzf, zzf3);
            } else {
                zze = this.zza.zzs.zzau().zze();
                zze2 = this.zza.zzs.zzm().zze(zzdvVar.zzc());
                str = "User property has no value, property";
            }
            zze.zzb(str, zze2);
        } else if (zzd.zzc()) {
            zzf = zzw.zzh(zzdvVar.zzi(), zzd.zzd());
            bool = zzw.zze(zzf, zzf3);
        } else {
            zze = this.zza.zzs.zzau().zze();
            zze2 = this.zza.zzs.zzm().zze(zzdvVar.zzc());
            str = "No number filter for double property. property";
            zze.zzb(str, zze2);
        }
        this.zza.zzs.zzau().zzk().zzb("Property filter result", bool == null ? BuildConfig.TRAVIS : bool);
        if (bool == null) {
            return false;
        }
        this.zzd = Boolean.TRUE;
        if (zzh && !bool.booleanValue()) {
            return true;
        }
        if (!z10 || this.zzh.zze()) {
            this.zze = bool;
        }
        if (bool.booleanValue() && z11 && zzdvVar.zza()) {
            long zzb = zzdvVar.zzb();
            if (l10 != null) {
                zzb = l10.longValue();
            }
            if (zzn && this.zzh.zze() && !this.zzh.zzf() && l11 != null) {
                zzb = l11.longValue();
            }
            if (this.zzh.zzf()) {
                this.zzg = Long.valueOf(zzb);
            } else {
                this.zzf = Long.valueOf(zzb);
            }
        }
        return true;
    }
}
