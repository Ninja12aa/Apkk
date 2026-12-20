package com.google.android.gms.internal.mlkit_vision_barcode;

import com.mastercard.gateway.android.sdk.AuthenticationHandler;
import io.flutter.Build;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzrf {
    private final zzvd zza;
    private final zzrc zzb;
    private final zzra zzc;
    private final zzrr zzd;
    private final zzru zze;
    private final zzfv zzf;
    private final zzut zzg;

    public /* synthetic */ zzrf(zzrd zzrdVar, zzre zzreVar) {
        this.zza = zzrdVar.zza;
        this.zzb = zzrdVar.zzb;
        this.zzc = zzrdVar.zzc;
        this.zzd = zzrdVar.zzd;
        this.zze = zzrdVar.zze;
        this.zzf = zzrdVar.zzf;
        this.zzg = zzrdVar.zzg;
    }

    @zzfe(zza = Build.API_LEVELS.API_33)
    public final zzfv zza() {
        return this.zzf;
    }

    @zzfe(zza = AuthenticationHandler.MIN_API_VERSION)
    public final zzra zzb() {
        return this.zzc;
    }

    @zzfe(zza = 2)
    public final zzrc zzc() {
        return this.zzb;
    }

    @zzfe(zza = 7)
    public final zzrr zzd() {
        return this.zzd;
    }

    @zzfe(zza = 58)
    public final zzru zze() {
        return this.zze;
    }

    @zzfe(zza = 106)
    public final zzut zzf() {
        return this.zzg;
    }

    @zzfe(zza = 1)
    public final zzvd zzg() {
        return this.zza;
    }
}
