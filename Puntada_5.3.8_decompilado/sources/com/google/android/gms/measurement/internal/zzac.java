package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzff$zzc;
import com.google.android.gms.internal.measurement.zzff$zze;
import com.google.android.gms.internal.measurement.zzfn$zzo;
import com.google.android.gms.internal.measurement.zzoc;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzac extends zzz {
    private zzff$zze zzg;
    private final /* synthetic */ zzu zzh;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.zzz
    public final int zza() {
        return this.zzg.zza();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.zzz
    public final boolean zzb() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.zzz
    public final boolean zzc() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzac(zzu zzuVar, String str, int i, zzff$zze zzff_zze) {
        super(str, i);
        this.zzh = zzuVar;
        this.zzg = zzff_zze;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zza(Long l, Long l2, zzfn$zzo zzfn_zzo, boolean z) {
        boolean z2 = zzoc.zza() && this.zzh.zze().zzf(this.zza, zzbf.zzbi);
        boolean zzf = this.zzg.zzf();
        boolean zzg = this.zzg.zzg();
        boolean zzh = this.zzg.zzh();
        boolean z3 = zzf || zzg || zzh;
        Boolean bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        if (z && !z3) {
            this.zzh.zzj().zzp().zza("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.zzb), this.zzg.zzi() ? Integer.valueOf(this.zzg.zza()) : null);
            return true;
        }
        zzff$zzc zzb = this.zzg.zzb();
        boolean zzf2 = zzb.zzf();
        if (zzfn_zzo.zzk()) {
            if (!zzb.zzh()) {
                this.zzh.zzj().zzu().zza("No number filter for long property. property", this.zzh.zzi().zzc(zzfn_zzo.zzg()));
            } else {
                bool = zzz.zza(zzz.zza(zzfn_zzo.zzc(), zzb.zzc()), zzf2);
            }
        } else if (zzfn_zzo.zzi()) {
            if (!zzb.zzh()) {
                this.zzh.zzj().zzu().zza("No number filter for double property. property", this.zzh.zzi().zzc(zzfn_zzo.zzg()));
            } else {
                bool = zzz.zza(zzz.zza(zzfn_zzo.zza(), zzb.zzc()), zzf2);
            }
        } else if (zzfn_zzo.zzm()) {
            if (!zzb.zzj()) {
                if (!zzb.zzh()) {
                    this.zzh.zzj().zzu().zza("No string or number filter defined. property", this.zzh.zzi().zzc(zzfn_zzo.zzg()));
                } else if (zznl.zzb(zzfn_zzo.zzh())) {
                    bool = zzz.zza(zzz.zza(zzfn_zzo.zzh(), zzb.zzc()), zzf2);
                } else {
                    this.zzh.zzj().zzu().zza("Invalid user property value for Numeric number filter. property, value", this.zzh.zzi().zzc(zzfn_zzo.zzg()), zzfn_zzo.zzh());
                }
            } else {
                bool = zzz.zza(zzz.zza(zzfn_zzo.zzh(), zzb.zzd(), this.zzh.zzj()), zzf2);
            }
        } else {
            this.zzh.zzj().zzu().zza("User property has no value, property", this.zzh.zzi().zzc(zzfn_zzo.zzg()));
        }
        this.zzh.zzj().zzp().zza("Property filter result", bool == null ? "null" : bool);
        if (bool == null) {
            return false;
        }
        this.zzc = Boolean.TRUE;
        if (zzh && !bool.booleanValue()) {
            return true;
        }
        if (!z || this.zzg.zzf()) {
            this.zzd = bool;
        }
        if (bool.booleanValue() && z3 && zzfn_zzo.zzl()) {
            long zzd = zzfn_zzo.zzd();
            if (l != null) {
                zzd = l.longValue();
            }
            if (z2 && this.zzg.zzf() && !this.zzg.zzg() && l2 != null) {
                zzd = l2.longValue();
            }
            if (this.zzg.zzg()) {
                this.zzf = Long.valueOf(zzd);
            } else {
                this.zze = Long.valueOf(zzd);
            }
        }
        return true;
    }
}
