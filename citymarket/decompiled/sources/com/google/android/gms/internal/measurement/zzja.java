package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
final class zzja<T> implements zzjh<T> {
    private final zziw zza;
    private final zzjv<?, ?> zzb;
    private final boolean zzc;
    private final zzhe<?> zzd;

    private zzja(zzjv<?, ?> zzjvVar, zzhe<?> zzheVar, zziw zziwVar) {
        this.zzb = zzjvVar;
        this.zzc = zzheVar.zza(zziwVar);
        this.zzd = zzheVar;
        this.zza = zziwVar;
    }

    static <T> zzja<T> zzf(zzjv<?, ?> zzjvVar, zzhe<?> zzheVar, zziw zziwVar) {
        return new zzja<>(zzjvVar, zzheVar, zziwVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final T zza() {
        return (T) this.zza.zzbH().zzaD();
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final boolean zzb(T t10, T t11) {
        if (!this.zzb.zzd(t10).equals(this.zzb.zzd(t11))) {
            return false;
        }
        if (!this.zzc) {
            return true;
        }
        this.zzd.zzb(t10);
        this.zzd.zzb(t11);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final int zzc(T t10) {
        int hashCode = this.zzb.zzd(t10).hashCode();
        if (!this.zzc) {
            return hashCode;
        }
        this.zzd.zzb(t10);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final void zzd(T t10, T t11) {
        zzjj.zzF(this.zzb, t10, t11);
        if (this.zzc) {
            zzjj.zzE(this.zzd, t10, t11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final int zze(T t10) {
        zzjv<?, ?> zzjvVar = this.zzb;
        int zzg = zzjvVar.zzg(zzjvVar.zzd(t10));
        if (!this.zzc) {
            return zzg;
        }
        this.zzd.zzb(t10);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzjh
    public final void zzh(T t10, byte[] bArr, int i10, int i11, zzgf zzgfVar) {
        zzhr zzhrVar = (zzhr) t10;
        if (zzhrVar.zzc == zzjw.zza()) {
            zzhrVar.zzc = zzjw.zzb();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final void zzi(T t10) {
        this.zzb.zze(t10);
        this.zzd.zzc(t10);
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final boolean zzj(T t10) {
        this.zzd.zzb(t10);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final void zzm(T t10, zzgz zzgzVar) {
        this.zzd.zzb(t10);
        throw null;
    }
}
