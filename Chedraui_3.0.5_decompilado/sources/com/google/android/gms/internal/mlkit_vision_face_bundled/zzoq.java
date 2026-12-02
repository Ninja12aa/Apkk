package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
final class zzoq {
    public static final int zza(int i, Object obj, Object obj2) {
        zzop zzopVar = (zzop) obj;
        if (zzopVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzopVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final Object zzb(Object obj, Object obj2) {
        zzop zzopVar = (zzop) obj;
        zzop zzopVar2 = (zzop) obj2;
        if (!zzopVar2.isEmpty()) {
            if (!zzopVar.zze()) {
                zzopVar = zzopVar.zzb();
            }
            zzopVar.zzd(zzopVar2);
        }
        return zzopVar;
    }
}
