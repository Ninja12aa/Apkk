package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.GoogleApiClient;

/* loaded from: classes.dex */
final class zzag extends zzaf {
    private final /* synthetic */ com.google.android.gms.location.zzbe zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzag(zzae zzaeVar, GoogleApiClient googleApiClient, com.google.android.gms.location.zzbe zzbeVar) {
        super(googleApiClient);
        this.zza = zzbeVar;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* synthetic */ void doExecute(zzay zzayVar) {
        zzayVar.zza(this.zza, this);
    }
}
