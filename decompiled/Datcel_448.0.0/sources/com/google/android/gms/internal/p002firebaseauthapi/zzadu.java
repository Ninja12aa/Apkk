package com.google.android.gms.internal.p002firebaseauthapi;

import X4.x;
import X4.z;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzadu extends zzaex<Void, x> {
    private final zzaah zzu;

    public zzadu(z zVar, String str, String str2, long j9, boolean z8, boolean z9, String str3, String str4, String str5, boolean z10) {
        super(8);
        D.g(zVar);
        D.d(str);
        this.zzu = new zzaah(zVar, str, str2, j9, z8, z9, str3, str4, str5, z10);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final String zza() {
        return "startMfaSignInWithPhoneNumber";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaex
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final void zza(TaskCompletionSource taskCompletionSource, zzaef zzaefVar) {
        this.zzg = new zzafh(this, taskCompletionSource);
        zzaefVar.zza(this.zzu, this.zzb);
    }
}
