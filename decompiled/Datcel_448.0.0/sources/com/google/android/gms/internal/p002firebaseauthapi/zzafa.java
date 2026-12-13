package com.google.android.gms.internal.p002firebaseauthapi;

import X4.u;
import X4.x;

/* loaded from: classes.dex */
final class zzafa implements zzafe {
    private final /* synthetic */ u zza;

    public zzafa(zzaez zzaezVar, u uVar) {
        this.zza = uVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafe
    public final void zza(x xVar, Object... objArr) {
        xVar.onVerificationCompleted(this.zza);
    }
}
