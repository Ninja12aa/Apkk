package com.google.android.gms.internal.measurement;

import androidx.datastore.preferences.protobuf.ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.Collections;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@21.3.0 */
/* loaded from: classes.dex */
public final class zzkn {
    static final zzkn zza = new zzkn(true);
    private static volatile zzkn zzd;
    private final Map zze = Collections.EMPTY_MAP;

    public final zzkz zzb(zzmi zzmiVar, int i) {
        ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0.m(this.zze.get(new zzkm(zzmiVar, i)));
        return null;
    }

    zzkn(boolean z) {
    }

    public static zzkn zza() {
        zzkn zzknVar = zzd;
        if (zzknVar != null) {
            return zzknVar;
        }
        synchronized (zzkn.class) {
            try {
                zzkn zzknVar2 = zzd;
                if (zzknVar2 != null) {
                    return zzknVar2;
                }
                zzkn zzb = zzkv.zzb(zzkn.class);
                zzd = zzb;
                return zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
