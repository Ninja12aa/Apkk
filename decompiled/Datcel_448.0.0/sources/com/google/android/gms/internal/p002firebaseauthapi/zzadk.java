package com.google.android.gms.internal.p002firebaseauthapi;

import X4.C0302b;
import Y4.M;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzadk extends zzaex<Void, M> {
    private final zzahe zzu;
    private final String zzv;

    public zzadk(String str, C0302b c0302b, String str2, String str3, String str4) {
        super(4);
        D.e(str, "email cannot be null or empty");
        zzahe zzaheVar = new zzahe(c0302b.f7542v);
        this.zzu = zzaheVar;
        zzaheVar.zzb(str);
        zzaheVar.zza(c0302b);
        zzaheVar.zzc(str2);
        zzaheVar.zza(str3);
        this.zzv = str4;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final String zza() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaex
    public final void zzb() {
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final void zza(TaskCompletionSource taskCompletionSource, zzaef zzaefVar) {
        this.zzg = new zzafh(this, taskCompletionSource);
        zzaefVar.zzb(this.zzu, this.zzb);
    }
}
