package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.common.internal.Objects;

/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.2.0 */
/* loaded from: classes.dex */
public final class zzlb {
    private final zzcb<zzky> zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzlb(zzla zzlaVar, zzkz zzkzVar) {
        zzcb<zzky> zzcbVar;
        zzcbVar = zzlaVar.zza;
        this.zza = zzcbVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzlb) {
            return Objects.equal(this.zza, ((zzlb) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza);
    }

    public final zzcb<zzky> zza() {
        return this.zza;
    }
}
