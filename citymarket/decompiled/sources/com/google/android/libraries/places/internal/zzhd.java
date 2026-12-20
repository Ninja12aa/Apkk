package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.Api;

/* loaded from: classes2.dex */
abstract class zzhd extends zzgl {
    final CharSequence zzb;
    final zzgq zzc;
    int zzd = 0;
    int zze;

    protected zzhd(zzhe zzheVar, CharSequence charSequence) {
        zzgq zzgqVar;
        zzgqVar = zzheVar.zza;
        this.zzc = zzgqVar;
        this.zze = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.zzb = "2.6.0";
    }

    @Override // com.google.android.libraries.places.internal.zzgl
    protected final /* bridge */ /* synthetic */ Object zza() {
        int zzc;
        int i10 = this.zzd;
        while (true) {
            int i11 = this.zzd;
            if (i11 == -1) {
                zzb();
                return null;
            }
            int zzd = zzd(i11);
            if (zzd == -1) {
                zzd = this.zzb.length();
                this.zzd = -1;
                zzc = -1;
            } else {
                zzc = zzc(zzd);
                this.zzd = zzc;
            }
            if (zzc != i10) {
                if (i10 < zzd) {
                    this.zzb.charAt(i10);
                }
                if (i10 < zzd) {
                    this.zzb.charAt(zzd - 1);
                }
                int i12 = this.zze;
                if (i12 == 1) {
                    zzd = this.zzb.length();
                    this.zzd = -1;
                    if (zzd > i10) {
                        this.zzb.charAt(zzd - 1);
                    }
                } else {
                    this.zze = i12 - 1;
                }
                return this.zzb.subSequence(i10, zzd).toString();
            }
            int i13 = zzc + 1;
            this.zzd = i13;
            if (i13 > this.zzb.length()) {
                this.zzd = -1;
            }
        }
    }

    abstract int zzc(int i10);

    abstract int zzd(int i10);
}
