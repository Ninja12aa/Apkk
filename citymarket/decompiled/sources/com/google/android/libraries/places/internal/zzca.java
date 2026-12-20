package com.google.android.libraries.places.internal;

import com.google.android.gms.tasks.CancellationToken;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class zzca {
    private final zzen zza;

    protected zzca(zzen zzenVar) {
        this.zza = zzenVar;
    }

    protected final CancellationToken zza() {
        return this.zza.getCancellationToken();
    }

    protected final zzen zzb() {
        return this.zza;
    }

    protected abstract String zzc();

    protected abstract Map zzd();
}
