package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzcf {
    public static <T> zzcb<T> zza(zzcb<T> zzcbVar) {
        if ((zzcbVar instanceof zzcd) || (zzcbVar instanceof zzcc)) {
            return zzcbVar;
        }
        if (zzcbVar instanceof Serializable) {
            return new zzcc(zzcbVar);
        }
        return new zzcd(zzcbVar);
    }

    public static <T> zzcb<T> zzb(@NullableDecl T t) {
        return new zzce(t);
    }
}
