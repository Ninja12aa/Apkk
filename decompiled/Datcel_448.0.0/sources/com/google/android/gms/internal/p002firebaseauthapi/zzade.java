package com.google.android.gms.internal.p002firebaseauthapi;

import Y4.C0329g;
import Y4.M;
import Y4.W;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzade extends zzaex<W, M> {
    private final String zzu;
    private final String zzv;
    private final String zzw;
    private final String zzx;

    public zzade(String str, String str2, String str3, String str4) {
        super(2);
        D.e(str, "email cannot be null or empty");
        D.e(str2, "password cannot be null or empty");
        this.zzu = str;
        this.zzv = str2;
        this.zzw = str3;
        this.zzx = str4;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final String zza() {
        return "reauthenticateWithEmailPasswordWithData";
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
        zzaefVar.zzb(this.zzu, this.zzv, this.zzw, this.zzx, this.zzb);
    }
}
