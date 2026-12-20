package com.google.android.gms.location.places.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.places.AutocompleteFilter;
import com.google.android.gms.location.places.zzm;
import com.google.android.gms.maps.model.LatLngBounds;

/* loaded from: classes2.dex */
final class zzo extends zzm.zzc<zzq> {
    private final /* synthetic */ String val$query;
    private final /* synthetic */ LatLngBounds zzbq;
    private final /* synthetic */ AutocompleteFilter zzbr;
    private final /* synthetic */ int zzbs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzo(zzh zzhVar, Api api, GoogleApiClient googleApiClient, String str, LatLngBounds latLngBounds, int i10, AutocompleteFilter autocompleteFilter) {
        super(api, googleApiClient);
        this.val$query = str;
        this.zzbq = latLngBounds;
        this.zzbs = i10;
        this.zzbr = autocompleteFilter;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* synthetic */ void doExecute(Api.AnyClient anyClient) {
        ((zzq) anyClient).zzb(new com.google.android.gms.location.places.zzm(this), this.val$query, this.zzbq, this.zzbs, this.zzbr);
    }
}
