package com.google.android.gms.internal.p002firebaseauthapi;

import X4.AbstractC0315o;
import X4.C0305e;
import Y4.C0329g;
import Y4.M;
import Y4.W;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzacy extends zzaex<W, M> {
    private final C0305e zzu;

    public zzacy(C0305e c0305e) {
        super(2);
        D.h(c0305e, "credential cannot be null");
        this.zzu = c0305e;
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
        AbstractC0315o abstractC0315o = this.zzd;
        c0305e.getClass();
        c0305e.f7552d = ((C0329g) abstractC0315o).f7965a.zzf();
        c0305e.f7553e = true;
        zzaefVar.zza(new zzagp(c0305e, null, null), this.zzb);
    }
}
