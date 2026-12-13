package com.google.android.gms.internal.p002firebaseauthapi;

import X4.x;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
final class zzafc implements zzafe {
    private final /* synthetic */ Status zza;

    public zzafc(zzaez zzaezVar, Status status) {
        this.zza = status;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafe
    public final void zza(x xVar, Object... objArr) {
        xVar.onVerificationFailed(zzaei.zza(this.zza));
    }
}
