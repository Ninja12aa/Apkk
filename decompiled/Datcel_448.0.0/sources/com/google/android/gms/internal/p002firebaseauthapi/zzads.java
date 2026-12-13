package com.google.android.gms.internal.p002firebaseauthapi;

import Y4.C0333k;
import Y4.M;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzads extends zzaex<Void, M> {
    private final String zzaa;
    private final String zzab;
    private final String zzac;
    private final boolean zzad;
    private final String zzu;
    private final String zzv;
    private final String zzw;
    private final long zzx;
    private final boolean zzy;
    private final boolean zzz;

    public zzads(C0333k c0333k, String str, String str2, long j9, boolean z8, boolean z9, String str3, String str4, String str5, boolean z10) {
        super(8);
        D.g(c0333k);
        D.d(str);
        String str6 = c0333k.f7987a;
        D.d(str6);
        this.zzu = str6;
        this.zzv = str;
        this.zzw = str2;
        this.zzx = j9;
        this.zzy = z8;
        this.zzz = z9;
        this.zzaa = str3;
        this.zzab = str4;
        this.zzac = str5;
        this.zzad = z10;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final String zza() {
        return "startMfaEnrollment";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaex
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final void zza(TaskCompletionSource taskCompletionSource, zzaef zzaefVar) {
        this.zzg = new zzafh(this, taskCompletionSource);
        zzaefVar.zza(this.zzu, this.zzv, this.zzw, this.zzx, this.zzy, this.zzz, this.zzaa, this.zzab, this.zzac, this.zzad, this.zzb);
    }
}
