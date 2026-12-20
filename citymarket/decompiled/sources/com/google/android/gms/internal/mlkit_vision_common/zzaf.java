package com.google.android.gms.internal.mlkit_vision_common;

import java.lang.annotation.Annotation;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
final class zzaf implements zzak {
    private final int zza;
    private final zzaj zzb;

    zzaf(int i10, zzaj zzajVar) {
        this.zza = i10;
        this.zzb = zzajVar;
    }

    @Override // java.lang.annotation.Annotation
    public final Class<? extends Annotation> annotationType() {
        return zzak.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzak)) {
            return false;
        }
        zzak zzakVar = (zzak) obj;
        return this.zza == zzakVar.zza() && this.zzb.equals(zzakVar.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.zza ^ 14552422) + (this.zzb.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.zza + "intEncoding=" + this.zzb + PolyshapeWriter.KEY_ARG_END;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzak
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzak
    public final zzaj zzb() {
        return this.zzb;
    }
}
