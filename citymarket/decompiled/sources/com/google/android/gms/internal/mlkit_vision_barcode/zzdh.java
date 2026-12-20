package com.google.android.gms.internal.mlkit_vision_barcode;

import java.lang.annotation.Annotation;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
final class zzdh implements zzdm {
    private final int zza;
    private final zzdl zzb;

    zzdh(int i10, zzdl zzdlVar) {
        this.zza = i10;
        this.zzb = zzdlVar;
    }

    @Override // java.lang.annotation.Annotation
    public final Class<? extends Annotation> annotationType() {
        return zzdm.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdm)) {
            return false;
        }
        zzdm zzdmVar = (zzdm) obj;
        return this.zza == zzdmVar.zza() && this.zzb.equals(zzdmVar.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.zza ^ 14552422) + (this.zzb.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.zza + "intEncoding=" + this.zzb + PolyshapeWriter.KEY_ARG_END;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzdm
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzdm
    public final zzdl zzb() {
        return this.zzb;
    }
}
