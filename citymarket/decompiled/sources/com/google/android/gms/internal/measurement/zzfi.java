package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzfi implements zzes {
    private static final Map<String, zzfi> zza = new androidx.collection.a();
    private final SharedPreferences zzb;
    private final SharedPreferences.OnSharedPreferenceChangeListener zzc;

    static zzfi zza(Context context, String str) {
        zzfi zzfiVar;
        if (zzek.zza()) {
            throw null;
        }
        synchronized (zzfi.class) {
            try {
                zzfiVar = zza.get(null);
                if (zzfiVar == null) {
                    StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        throw null;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zzfiVar;
    }

    static synchronized void zzb() {
        synchronized (zzfi.class) {
            Map<String, zzfi> map = zza;
            Iterator<zzfi> it = map.values().iterator();
            if (it.hasNext()) {
                SharedPreferences sharedPreferences = it.next().zzb;
                throw null;
            }
            map.clear();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzes
    public final Object zze(String str) {
        throw null;
    }
}
