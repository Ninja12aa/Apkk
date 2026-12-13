package com.google.android.gms.internal.p002firebaseauthapi;

import X4.w;
import X4.x;

/* loaded from: classes.dex */
final class zzafb implements zzafe {
    private final /* synthetic */ String zza;

    public zzafb(zzaez zzaezVar, String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafe
    public final void zza(x xVar, Object... objArr) {
        xVar.onCodeSent(this.zza, new w());
    }
}
