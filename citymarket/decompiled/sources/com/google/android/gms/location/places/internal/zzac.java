package com.google.android.gms.location.places.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.places.PlaceFilter;
import com.google.android.gms.location.places.zzm;

/* loaded from: classes2.dex */
final class zzac extends zzm.zzd<zzae> {
    private final /* synthetic */ PlaceFilter zzbv;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzac(zzz zzzVar, Api api, GoogleApiClient googleApiClient, PlaceFilter placeFilter) {
        super(api, googleApiClient);
        this.zzbv = placeFilter;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* synthetic */ void doExecute(Api.AnyClient anyClient) {
        ((zzae) anyClient).zzb(new com.google.android.gms.location.places.zzm(this), this.zzbv);
    }
}
