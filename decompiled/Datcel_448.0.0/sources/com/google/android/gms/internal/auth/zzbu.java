package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.s;
import q3.C1166b;

/* loaded from: classes.dex */
final class zzbu implements s {
    private final Status zza;
    private C1166b zzb;

    public zzbu(Status status) {
        this.zza = status;
    }

    public final C1166b getResponse() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.api.s
    public final Status getStatus() {
        return this.zza;
    }

    public zzbu(C1166b c1166b) {
        this.zzb = c1166b;
        this.zza = Status.f9974e;
    }
}
