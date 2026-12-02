package com.google.android.gms.internal.mlkit_vision_face_bundled;

import android.os.Binder;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzl {
    public static <V> V zza(zzm<V> zzmVar) {
        try {
            return zzmVar.zza();
        } catch (SecurityException unused) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return zzmVar.zza();
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }
}
