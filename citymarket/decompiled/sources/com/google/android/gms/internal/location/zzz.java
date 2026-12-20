package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;

/* loaded from: classes.dex */
final class zzz extends zzah {
    private final BaseImplementation.ResultHolder<Status> zza;

    public zzz(BaseImplementation.ResultHolder<Status> resultHolder) {
        this.zza = resultHolder;
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void a_() {
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void zza(zzac zzacVar) {
        this.zza.setResult(zzacVar.getStatus());
    }
}
