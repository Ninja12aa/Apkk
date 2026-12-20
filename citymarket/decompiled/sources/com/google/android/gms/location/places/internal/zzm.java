package com.google.android.gms.location.places.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* loaded from: classes2.dex */
final class zzm extends com.google.android.gms.location.places.zze<zzq> {
    private final /* synthetic */ String zzbm;
    private final /* synthetic */ int zzbn;
    private final /* synthetic */ int zzbo;
    private final /* synthetic */ int zzbp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzm(zzh zzhVar, Api api, GoogleApiClient googleApiClient, String str, int i10, int i11, int i12) {
        super(api, googleApiClient);
        this.zzbm = str;
        this.zzbn = i10;
        this.zzbo = i11;
        this.zzbp = i12;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* synthetic */ void doExecute(Api.AnyClient anyClient) {
        ((zzq) anyClient).zzb(new com.google.android.gms.location.places.zzf(this), this.zzbm, this.zzbn, this.zzbo, this.zzbp);
    }
}
