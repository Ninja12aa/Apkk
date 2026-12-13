package com.google.android.gms.internal.p002firebaseauthapi;

import X4.AbstractC0304d;
import Y4.C0329g;
import Y4.M;
import Y4.W;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;
import t2.c;

/* loaded from: classes.dex */
final class zzacw extends zzaex<W, M> {
    private final zzait zzu;

    public zzacw(AbstractC0304d abstractC0304d) {
        super(2);
        D.h(abstractC0304d, "credential cannot be null");
        this.zzu = c.F(abstractC0304d, null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final String zza() {
        return "linkFederatedCredential";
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
        zzaefVar.zza(((C0329g) this.zzd).f7965a.zzf(), this.zzu, this.zzb);
    }
}
