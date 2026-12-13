package com.google.android.gms.internal.p002firebaseauthapi;

import X4.AbstractC0315o;
import X4.s;
import Y4.C0329g;
import Y4.M;
import Y4.W;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzacp extends zzaex<W, M> {
    private final s zzu;
    private final String zzv;
    private final String zzw;

    public zzacp(s sVar, String str, String str2) {
        super(2);
        D.g(sVar);
        this.zzu = sVar;
        D.d(str);
        this.zzv = str;
        this.zzw = str2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final String zza() {
        return "finalizeMfaSignIn";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaex
    public final void zzb() {
        C0329g zza = zzach.zza(this.zzc, this.zzk);
        AbstractC0315o abstractC0315o = this.zzd;
        if (abstractC0315o != null && !((C0329g) abstractC0315o).f7966b.f7952a.equalsIgnoreCase(zza.f7966b.f7952a)) {
            zza(new Status(17024, null, null, null));
        } else {
            ((M) this.zze).a(this.zzj, zza);
            zzb(new W(zza));
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final void zza(TaskCompletionSource taskCompletionSource, zzaef zzaefVar) {
        this.zzg = new zzafh(this, taskCompletionSource);
        zzaefVar.zza(this.zzv, this.zzu, this.zzw, this.zzb);
    }
}
