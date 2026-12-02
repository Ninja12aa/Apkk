package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzaau {
    public static final int zza(int i, Object obj, Object obj2) {
        zzaat zzaatVar = (zzaat) obj;
        if (zzaatVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzaatVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final boolean zzb(Object obj) {
        return !((zzaat) obj).zze();
    }

    public static final Object zzc(Object obj, Object obj2) {
        zzaat zzaatVar = (zzaat) obj;
        zzaat zzaatVar2 = (zzaat) obj2;
        if (!zzaatVar2.isEmpty()) {
            if (!zzaatVar.zze()) {
                zzaatVar = zzaatVar.zzb();
            }
            zzaatVar.zzd(zzaatVar2);
        }
        return zzaatVar;
    }
}
