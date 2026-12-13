package com.google.android.gms.internal.p002firebaseauthapi;

import X4.C0305e;
import Y4.C0329g;
import Y4.M;
import Y4.W;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzact extends zzaex<W, M> {
    private final C0305e zzu;
    private final String zzv;

    public zzact(C0305e c0305e, String str) {
        super(2);
        D.h(c0305e, "credential cannot be null");
        this.zzu = c0305e;
        D.e(c0305e.f7549a, "email cannot be null");
        D.e(c0305e.f7550b, "password cannot be null");
        this.zzv = str;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final String zza() {
        return "linkEmailAuthCredential";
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
        C0305e c0305e = this.zzu;
        String str = c0305e.f7549a;
        String str2 = c0305e.f7550b;
        D.d(str2);
        zzaefVar.zza(str, str2, ((C0329g) this.zzd).f7965a.zzf(), this.zzd.h(), this.zzv, this.zzb);
    }
}
