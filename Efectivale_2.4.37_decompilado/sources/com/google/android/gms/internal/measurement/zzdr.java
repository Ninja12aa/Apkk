package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import t1.e;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzdr extends zzdt {
    final /* synthetic */ Long zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ Bundle zzd;
    final /* synthetic */ boolean zze;
    final /* synthetic */ boolean zzf;
    final /* synthetic */ zzee zzg;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdr(zzee zzeeVar, Long l6, String str, String str2, Bundle bundle, boolean z6, boolean z7) {
        super(zzeeVar, true);
        this.zzg = zzeeVar;
        this.zza = l6;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = bundle;
        this.zze = z6;
        this.zzf = z7;
    }

    @Override // com.google.android.gms.internal.measurement.zzdt
    final void zza() {
        long longValue;
        zzcc zzccVar;
        Long l6 = this.zza;
        if (l6 == null) {
            longValue = this.zzh;
        } else {
            longValue = l6.longValue();
        }
        long j6 = longValue;
        zzccVar = this.zzg.zzj;
        ((zzcc) e.m(zzccVar)).logEvent(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, j6);
    }
}
