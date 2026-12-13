package com.google.android.gms.internal.p002firebaseauthapi;

import Y4.C0335m;
import Y4.M;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* loaded from: classes.dex */
final class zzacn extends zzaex<C0335m, M> {
    private final String zzu;
    private final String zzv;

    public zzacn(String str, String str2) {
        super(3);
        D.e(str, "email cannot be null or empty");
        this.zzu = str;
        this.zzv = str2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final String zza() {
        return "fetchSignInMethodsForEmail";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaex
    public final void zzb() {
        List<String> zza;
        if (this.zzl.zza() == null) {
            zza = zzaj.zzh();
        } else {
            zza = this.zzl.zza();
            D.g(zza);
        }
        zzb(new C0335m(zza));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final void zza(TaskCompletionSource taskCompletionSource, zzaef zzaefVar) {
        this.zzg = new zzafh(this, taskCompletionSource);
        zzaefVar.zze(this.zzu, this.zzv, this.zzb);
    }
}
