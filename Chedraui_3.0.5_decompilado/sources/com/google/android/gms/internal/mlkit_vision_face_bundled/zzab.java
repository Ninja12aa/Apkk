package com.google.android.gms.internal.mlkit_vision_face_bundled;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import androidx.collection.ArrayMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzab implements zzn {
    private static final Map<String, zzab> zza = new ArrayMap();
    private final SharedPreferences zzb;
    private final SharedPreferences.OnSharedPreferenceChangeListener zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzab zza(Context context, String str) {
        zzab zzabVar;
        if (!zzf.zza()) {
            synchronized (zzab.class) {
                zzabVar = zza.get(null);
                if (zzabVar == null) {
                    StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        throw null;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                        throw th;
                    }
                }
            }
            return zzabVar;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void zzc() {
        synchronized (zzab.class) {
            Map<String, zzab> map = zza;
            Iterator<zzab> it = map.values().iterator();
            if (it.hasNext()) {
                zzab next = it.next();
                SharedPreferences sharedPreferences = next.zzb;
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = next.zzc;
                throw null;
            }
            map.clear();
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzn
    public final Object zzb(String str) {
        throw null;
    }
}
