package com.google.android.gms.internal.p002firebaseauthapi;

import X4.AbstractC0304d;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;

/* loaded from: classes.dex */
public final class zzafh<ResultT, CallbackT> implements zzaey<ResultT> {
    private final zzaex<ResultT, CallbackT> zza;
    private final TaskCompletionSource<ResultT> zzb;

    public zzafh(zzaex<ResultT, CallbackT> zzaexVar, TaskCompletionSource<ResultT> taskCompletionSource) {
        this.zza = zzaexVar;
        this.zzb = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaey
    public final void zza(ResultT resultt, Status status) {
        D.h(this.zzb, "completion source cannot be null");
        if (status == null) {
            this.zzb.setResult(resultt);
            return;
        }
        zzaex<ResultT, CallbackT> zzaexVar = this.zza;
        if (zzaexVar.zzq != null) {
            TaskCompletionSource<ResultT> taskCompletionSource = this.zzb;
            FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(zzaexVar.zzc);
            zzaex<ResultT, CallbackT> zzaexVar2 = this.zza;
            taskCompletionSource.setException(zzaei.zza(firebaseAuth, zzaexVar2.zzq, ("reauthenticateWithCredential".equals(zzaexVar2.zza()) || "reauthenticateWithCredentialWithData".equals(this.zza.zza())) ? this.zza.zzd : null));
            return;
        }
        AbstractC0304d abstractC0304d = zzaexVar.zzn;
        if (abstractC0304d != null) {
            this.zzb.setException(zzaei.zza(status, abstractC0304d, zzaexVar.zzo, zzaexVar.zzp));
        } else {
            this.zzb.setException(zzaei.zza(status));
        }
    }
}
