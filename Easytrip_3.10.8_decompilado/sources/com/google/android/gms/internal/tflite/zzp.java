package com.google.android.gms.internal.tflite;

import android.content.ContentResolver;
import android.database.ContentObserver;
import androidx.collection.ArrayMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-tflite-impl@@16.3.0 */
/* loaded from: classes2.dex */
public final class zzp {
    private static final Map zza = new ArrayMap();
    private final ContentResolver zzb;
    private final ContentObserver zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void zza() {
        synchronized (zzp.class) {
            Map map = zza;
            Iterator it = map.values().iterator();
            if (it.hasNext()) {
                zzp zzpVar = (zzp) it.next();
                ContentResolver contentResolver = zzpVar.zzb;
                ContentObserver contentObserver = zzpVar.zzc;
                throw null;
            }
            map.clear();
        }
    }
}
