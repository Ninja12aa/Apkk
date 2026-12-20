package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzob {
    static final zzob zza = new zzob(true);
    private static volatile boolean zzb = false;
    private static volatile zzob zzc;
    private final Map zzd;

    zzob() {
        this.zzd = new HashMap();
    }

    public static zzob zza() {
        zzob zzobVar = zzc;
        if (zzobVar == null) {
            synchronized (zzob.class) {
                try {
                    zzobVar = zzc;
                    if (zzobVar == null) {
                        zzobVar = zza;
                        zzc = zzobVar;
                    }
                } finally {
                }
            }
        }
        return zzobVar;
    }

    zzob(boolean z10) {
        this.zzd = Collections.emptyMap();
    }
}
