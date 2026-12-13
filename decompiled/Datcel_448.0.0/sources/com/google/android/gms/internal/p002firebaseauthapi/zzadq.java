package com.google.android.gms.internal.p002firebaseauthapi;

import X4.C0305e;
import Y4.C0329g;
import Y4.M;
import Y4.W;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzadq extends zzaex<W, M> {
    private final zzagp zzu;

    public zzadq(C0305e c0305e, String str) {
        super(2);
        D.h(c0305e, "credential cannot be null");
        this.zzu = new zzagp(c0305e, null, str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final String zza() {
        return "sendSignInLinkToEmail";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaex
    public final void zzb() {
        C0329g zza = zzach.zza(this.zzc, this.zzk);
        ((M) this.zze).a(this.zzj, zza);
        zzb(new W(zza));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final void zza(TaskCompletionSource taskCompletionSource, zzaef zzaefVar) {
        this.zzg = new zzafh(this, taskCompletionSource);
        zzaefVar.zza(this.zzu, this.zzb);
    }
}
