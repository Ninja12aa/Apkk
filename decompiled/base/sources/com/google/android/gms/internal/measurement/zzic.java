package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.StrictMode;
import androidx.collection.ArrayMap;
import androidx.datastore.preferences.protobuf.ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.3.0 */
/* loaded from: classes.dex */
public abstract class zzic implements zzhk {
    private static final Map zza = new ArrayMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzic zza(Context context, String str, Runnable runnable) {
        if (!zzhb.zzb()) {
            synchronized (zzic.class) {
                ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0.m(zza.get(null));
                StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    throw null;
                } finally {
                }
            }
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void zzc() {
        synchronized (zzic.class) {
            Map map = zza;
            Iterator it = map.values().iterator();
            if (it.hasNext()) {
                ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
                throw null;
            }
            map.clear();
        }
    }
}
