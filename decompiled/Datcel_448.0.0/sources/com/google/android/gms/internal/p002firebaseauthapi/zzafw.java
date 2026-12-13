package com.google.android.gms.internal.p002firebaseauthapi;

import U4.e;
import com.google.android.gms.tasks.OnFailureListener;
import x3.C1439a;

/* loaded from: classes.dex */
final class zzafw implements OnFailureListener {
    public zzafw(zzafu zzafuVar) {
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        C1439a c1439a;
        c1439a = zzafu.zza;
        c1439a.c(e.h("SmsRetrieverClient failed to start: ", exc.getMessage()), new Object[0]);
    }
}
