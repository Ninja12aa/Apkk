package com.google.android.gms.internal.p002firebaseauthapi;

import X4.x;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzaee extends zzaex<Void, x> {
    private final zzaib zzu;

    public zzaee(zzaib zzaibVar) {
        super(8);
        D.g(zzaibVar);
        this.zzu = zzaibVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final String zza() {
        return "verifyPhoneNumber";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaex
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final void zza(TaskCompletionSource taskCompletionSource, zzaef zzaefVar) {
        this.zzg = new zzafh(this, taskCompletionSource);
        zzaefVar.zza(this.zzu, this.zzb);
    }
}
