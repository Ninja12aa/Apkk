package com.google.android.gms.internal.p002firebaseauthapi;

import X4.u;
import Y4.C0329g;
import Y4.M;
import Y4.W;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzadg extends zzaex<W, M> {
    private final zzaai zzu;

    public zzadg(u uVar, String str) {
        super(2);
        D.h(uVar, "credential cannot be null");
        uVar.f7571d = false;
        this.zzu = new zzaai(uVar, str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final String zza() {
        return "reauthenticateWithPhoneCredentialWithData";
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
