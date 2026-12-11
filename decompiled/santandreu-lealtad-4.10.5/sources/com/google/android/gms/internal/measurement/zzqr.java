package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@23.2.0 */
/* loaded from: classes3.dex */
final class zzqr {
    private final boolean zza;
    private final int zzb;
    private final int zzc;

    zzqr() {
        this.zzb = 2;
        this.zzc = 2;
        this.zza = true;
    }

    zzqr(int i) {
        this.zzb = 2;
        this.zzc = i;
        this.zza = false;
    }

    zzqr(int i, int i2) {
        this.zzb = i;
        this.zzc = i2;
        this.zza = false;
    }

    final zzmd zza() {
        if (this.zza) {
            return zzmd.zzb();
        }
        int i = this.zzb;
        zzmc zza = zzmd.zza();
        zza.zza(i);
        zza.zzb(this.zzc);
        return (zzmd) zza.zzbd();
    }

    final int zzb() {
        return this.zzc;
    }

    final /* synthetic */ int zzc() {
        return this.zzb;
    }
}
