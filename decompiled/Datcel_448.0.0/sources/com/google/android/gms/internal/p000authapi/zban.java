package com.google.android.gms.internal.p000authapi;

import D2.e;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractBinderC0549h;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zban extends AbstractBinderC0549h {
    final /* synthetic */ TaskCompletionSource zba;

    public zban(zbaq zbaqVar, TaskCompletionSource taskCompletionSource) {
        this.zba = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0550i
    public final void onResult(Status status) {
        e.G(status, null, this.zba);
    }
}
