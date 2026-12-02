package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.mlkit:barcode-scanning@@16.2.0 */
/* loaded from: classes.dex */
final class zzcu {
    public static final int zza(int i, Object obj, Object obj2) {
        zzct zzctVar = (zzct) obj;
        if (zzctVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzctVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }
}
