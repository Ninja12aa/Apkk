package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;

/* compiled from: com.google.mlkit:barcode-scanning@@16.2.0 */
/* loaded from: classes.dex */
final class zzdd<T> implements zzdk<T> {
    private final zzcz zza;
    private final zzdx<?, ?> zzb;
    private final boolean zzc;
    private final zzbk<?> zzd;

    private zzdd(zzdx<?, ?> zzdxVar, zzbk<?> zzbkVar, zzcz zzczVar) {
        this.zzb = zzdxVar;
        this.zzc = zzbkVar.zzc(zzczVar);
        this.zzd = zzbkVar;
        this.zza = zzczVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> zzdd<T> zzf(zzdx<?, ?> zzdxVar, zzbk<?> zzbkVar, zzcz zzczVar) {
        return new zzdd<>(zzdxVar, zzbkVar, zzczVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdk
    public final int zza(T t) {
        zzdx<?, ?> zzdxVar = this.zzb;
        int zzb = zzdxVar.zzb(zzdxVar.zzc(t));
        if (!this.zzc) {
            return zzb;
        }
        this.zzd.zza(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdk
    public final int zzb(T t) {
        int hashCode = this.zzb.zzc(t).hashCode();
        if (!this.zzc) {
            return hashCode;
        }
        this.zzd.zza(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdk
    public final void zzc(T t) {
        this.zzb.zze(t);
        this.zzd.zzb(t);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdk
    public final void zzd(T t, T t2) {
        zzdm.zzD(this.zzb, t, t2);
        if (this.zzc) {
            zzdm.zzC(this.zzd, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdk
    public final boolean zze(T t, T t2) {
        if (!this.zzb.zzc(t).equals(this.zzb.zzc(t2))) {
            return false;
        }
        if (!this.zzc) {
            return true;
        }
        this.zzd.zza(t);
        this.zzd.zza(t2);
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdk
    public final void zzh(T t, zzbi zzbiVar) throws IOException {
        this.zzd.zza(t);
        throw null;
    }
}
