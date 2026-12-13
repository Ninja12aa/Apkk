package com.google.android.gms.internal.p002firebaseauthapi;

import X4.AbstractC0315o;
import X4.Q;
import Y4.C0329g;
import Y4.InterfaceC0338p;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;

/* loaded from: classes.dex */
final class zzaco extends zzaex<Void, InterfaceC0338p> {
    public zzaco() {
        super(5);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final String zza() {
        return "delete";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaex
    public final void zzb() {
        Q q4 = (Q) ((InterfaceC0338p) this.zze);
        FirebaseAuth firebaseAuth = q4.f7532b;
        AbstractC0315o abstractC0315o = firebaseAuth.f10927f;
        if (abstractC0315o != null && ((C0329g) abstractC0315o).f7966b.f7952a.equalsIgnoreCase(((C0329g) q4.f7531a).f7966b.f7952a)) {
            firebaseAuth.q();
        }
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final void zza(TaskCompletionSource taskCompletionSource, zzaef zzaefVar) {
        this.zzg = new zzafh(this, taskCompletionSource);
        zzaefVar.zza(((C0329g) this.zzd).f7965a.zzf(), this.zzb);
    }
}
