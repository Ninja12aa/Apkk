package com.google.android.gms.internal.p001authapiphone;

import D2.e;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractBinderC0549h;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzu extends AbstractBinderC0549h {
    final /* synthetic */ TaskCompletionSource zza;

    public zzu(zzv zzvVar, TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0550i
    public final void onResult(Status status) {
        if (status.f9979a == 6) {
            this.zza.trySetException(D.k(status));
        } else {
            e.G(status, null, this.zza);
        }
    }
}
