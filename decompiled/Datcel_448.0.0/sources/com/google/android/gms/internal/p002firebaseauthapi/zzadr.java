package com.google.android.gms.internal.p002firebaseauthapi;

import Y4.C0333k;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzadr extends zzaex<zzaij, Void> {
    private final zzaim zzu;

    public zzadr(C0333k c0333k, String str) {
        super(12);
        D.g(c0333k);
        String str2 = c0333k.f7987a;
        D.d(str2);
        this.zzu = zzaim.zza(str2, str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final String zza() {
        return "startMfaEnrollment";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaex
    public final void zzb() {
        zzb(this.zzt);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final void zza(TaskCompletionSource taskCompletionSource, zzaef zzaefVar) {
        this.zzg = new zzafh(this, taskCompletionSource);
        zzaefVar.zza(this.zzu, this.zzb);
    }
}
