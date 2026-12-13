package com.google.android.gms.internal.p002firebaseauthapi;

import Q4.j;
import X4.u;
import X4.w;
import X4.x;

/* loaded from: classes.dex */
final class zzafs extends x {
    private final /* synthetic */ x zza;
    private final /* synthetic */ String zzb;

    public zzafs(x xVar, String str) {
        this.zza = xVar;
        this.zzb = str;
    }

    @Override // X4.x
    public final void onCodeAutoRetrievalTimeOut(String str) {
        zzaft.zza.remove(this.zzb);
        this.zza.onCodeAutoRetrievalTimeOut(str);
    }

    @Override // X4.x
    public final void onCodeSent(String str, w wVar) {
        this.zza.onCodeSent(str, wVar);
    }

    @Override // X4.x
    public final void onVerificationCompleted(u uVar) {
        zzaft.zza.remove(this.zzb);
        this.zza.onVerificationCompleted(uVar);
    }

    @Override // X4.x
    public final void onVerificationFailed(j jVar) {
        zzaft.zza.remove(this.zzb);
        this.zza.onVerificationFailed(jVar);
    }
}
