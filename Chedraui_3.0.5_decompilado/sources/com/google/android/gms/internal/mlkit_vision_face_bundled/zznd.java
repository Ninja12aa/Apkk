package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zznd {
    static final zznd zza = new zznd(true);
    private static volatile boolean zzb = false;
    private static volatile zznd zzc;
    private final Map<zznc, zznq<?, ?>> zzd;

    zznd() {
        this.zzd = new HashMap();
    }

    public static zznd zza() {
        zznd zzndVar = zzc;
        if (zzndVar == null) {
            synchronized (zznd.class) {
                zzndVar = zzc;
                if (zzndVar == null) {
                    zzndVar = zza;
                    zzc = zzndVar;
                }
            }
        }
        return zzndVar;
    }

    public static zznd zzb() {
        return new zznd();
    }

    public final <ContainingType extends zzov> zznq<ContainingType, ?> zzc(ContainingType containingtype, int i) {
        return (zznq) this.zzd.get(new zznc(containingtype, i));
    }

    public final void zzd(zznq<?, ?> zznqVar) {
        Map<zznc, zznq<?, ?>> map = this.zzd;
        ContainingType containingtype = zznqVar.zza;
        zznp zznpVar = zznqVar.zzd;
        map.put(new zznc(containingtype, 202056002), zznqVar);
    }

    zznd(boolean z) {
        this.zzd = Collections.emptyMap();
    }
}
