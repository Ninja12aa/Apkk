package com.google.android.gms.internal.p002firebaseauthapi;

import X4.F;
import Y4.C0329g;
import Y4.M;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzadz extends zzaex<Void, M> {
    private final F zzu;

    public zzadz(F f9) {
        super(2);
        D.h(f9, "request cannot be null");
        this.zzu = f9;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final String zza() {
        return "updateProfile";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaex
    public final void zzb() {
        ((M) this.zze).a(this.zzj, zzach.zza(this.zzc, this.zzk));
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final void zza(TaskCompletionSource taskCompletionSource, zzaef zzaefVar) {
        this.zzg = new zzafh(this, taskCompletionSource);
        zzaefVar.zza(((C0329g) this.zzd).f7965a.zzf(), this.zzu, this.zzb);
    }
}
