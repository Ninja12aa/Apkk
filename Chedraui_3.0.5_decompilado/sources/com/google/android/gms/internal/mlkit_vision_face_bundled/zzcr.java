package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.lang.annotation.Annotation;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
final class zzcr implements zzcw {
    private final int zza;
    private final zzcv zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcr(int i, zzcv zzcvVar) {
        this.zza = i;
        this.zzb = zzcvVar;
    }

    @Override // java.lang.annotation.Annotation
    public final Class<? extends Annotation> annotationType() {
        return zzcw.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcw)) {
            return false;
        }
        zzcw zzcwVar = (zzcw) obj;
        return this.zza == zzcwVar.zza() && this.zzb.equals(zzcwVar.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.zza ^ 14552422) + (this.zzb.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.zza + "intEncoding=" + this.zzb + ')';
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzcw
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzcw
    public final zzcv zzb() {
        return this.zzb;
    }
}
