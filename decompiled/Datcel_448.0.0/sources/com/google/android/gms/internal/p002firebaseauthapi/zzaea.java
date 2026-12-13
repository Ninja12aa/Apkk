package com.google.android.gms.internal.p002firebaseauthapi;

import X4.u;
import Y4.C0329g;
import Y4.M;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzaea extends zzaex<Void, M> {
    private final u zzu;

    public zzaea(u uVar) {
        super(2);
        D.g(uVar);
        this.zzu = uVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final String zza() {
        return "updatePhoneNumber";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaex
    public final void zzb() {
        ((M) this.zze).a(this.zzj, zzach.zza(this.zzc, this.zzk));
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final void zza(TaskCompletionSource taskCompletionSource, zzaef zzaefVar) {
        this.zzg = new zzafh(this, taskCompletionSource);
        zzaefVar.zza(new zzahr(((C0329g) this.zzd).f7965a.zzf(), zzafo.zza(this.zzu)), this.zzb);
    }
}
