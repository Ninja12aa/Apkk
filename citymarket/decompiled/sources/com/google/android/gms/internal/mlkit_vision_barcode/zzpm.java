package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzpm {
    zzpm() {
    }

    public static final int zza(int i10, Object obj, Object obj2) {
        zzpl zzplVar = (zzpl) obj;
        if (zzplVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzplVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }
}
