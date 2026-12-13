package com.google.android.gms.internal.p002firebaseauthapi;

import X4.AbstractC0304d;
import Y4.C0329g;
import Y4.M;
import Y4.W;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;
import t2.c;

/* loaded from: classes.dex */
final class zzada extends zzaex<W, M> {
    private final zzait zzu;

    public zzada(AbstractC0304d abstractC0304d, String str) {
        super(2);
        D.h(abstractC0304d, "credential cannot be null");
        this.zzu = c.F(abstractC0304d, str).zza(false);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final String zza() {
        return "reauthenticateWithCredentialWithData";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaex
    public final void zzb() {
        C0329g zza = zzach.zza(this.zzc, this.zzk);
        if (!((C0329g) this.zzd).f7966b.f7952a.equalsIgnoreCase(zza.f7966b.f7952a)) {
            zza(new Status(17024, null, null, null));
        } else {
            ((M) this.zze).a(this.zzj, zza);
            zzb(new W(zza));
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final void zza(TaskCompletionSource taskCompletionSource, zzaef zzaefVar) {
        this.zzg = new zzafh(this, taskCompletionSource);
        zzaefVar.zza(this.zzu, this.zzb);
    }
}
