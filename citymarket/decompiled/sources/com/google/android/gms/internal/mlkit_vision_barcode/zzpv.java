package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
final class zzpv<T> implements zzqc<T> {
    private final zzpr zza;
    private final zzqp<?, ?> zzb;
    private final boolean zzc;
    private final zzoc<?> zzd;

    private zzpv(zzqp<?, ?> zzqpVar, zzoc<?> zzocVar, zzpr zzprVar) {
        this.zzb = zzqpVar;
        this.zzc = zzocVar.zza(zzprVar);
        this.zzd = zzocVar;
        this.zza = zzprVar;
    }

    static <T> zzpv<T> zzf(zzqp<?, ?> zzqpVar, zzoc<?> zzocVar, zzpr zzprVar) {
        return new zzpv<>(zzqpVar, zzocVar, zzprVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqc
    public final boolean zza(T t10, T t11) {
        if (!this.zzb.zzb(t10).equals(this.zzb.zzb(t11))) {
            return false;
        }
        if (!this.zzc) {
            return true;
        }
        this.zzd.zzb(t10);
        this.zzd.zzb(t11);
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqc
    public final int zzb(T t10) {
        int hashCode = this.zzb.zzb(t10).hashCode();
        if (!this.zzc) {
            return hashCode;
        }
        this.zzd.zzb(t10);
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqc
    public final void zzc(T t10, T t11) {
        zzqe.zzF(this.zzb, t10, t11);
        if (this.zzc) {
            zzqe.zzE(this.zzd, t10, t11);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqc
    public final int zzd(T t10) {
        zzqp<?, ?> zzqpVar = this.zzb;
        int zze = zzqpVar.zze(zzqpVar.zzb(t10));
        if (!this.zzc) {
            return zze;
        }
        this.zzd.zzb(t10);
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqc
    public final void zze(T t10) {
        this.zzb.zzc(t10);
        this.zzd.zzc(t10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqc
    public final void zzh(T t10, zzoa zzoaVar) {
        this.zzd.zzb(t10);
        throw null;
    }
}
