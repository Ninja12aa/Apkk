package com.google.android.gms.internal.measurement;

import androidx.camera.camera2.internal.Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0;
import com.google.android.gms.internal.measurement.zzjk;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public class zzix {
    static final zzix zza = new zzix(true);
    private static volatile zzix zzc;
    private final Map zzd = Collections.emptyMap();

    /* loaded from: classes.dex */
    private static final class zza {
        private final Object zza;
        private final int zzb;

        public final int hashCode() {
            return (System.identityHashCode(this.zza) * 65535) + this.zzb;
        }

        zza(Object obj, int i) {
            this.zza = obj;
            this.zzb = i;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return this.zza == zzaVar.zza && this.zzb == zzaVar.zzb;
        }
    }

    public static zzix zza() {
        zzix zzixVar = zzc;
        if (zzixVar != null) {
            return zzixVar;
        }
        synchronized (zzix.class) {
            try {
                zzix zzixVar2 = zzc;
                if (zzixVar2 != null) {
                    return zzixVar2;
                }
                zzix zza2 = zzji.zza(zzix.class);
                zzc = zza2;
                return zza2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzjk.zzf zza(zzkt zzktVar, int i) {
        Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(this.zzd.get(new zza(zzktVar, i)));
        return null;
    }

    private zzix(boolean z) {
    }
}
