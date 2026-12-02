package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.location.LocationRequest;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class d extends g {

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ ListenerHolder f7641r;

    /* renamed from: s, reason: collision with root package name */
    final /* synthetic */ LocationRequest f7642s;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, GoogleApiClient googleApiClient, ListenerHolder listenerHolder, LocationRequest locationRequest) {
        super(googleApiClient);
        this.f7641r = listenerHolder;
        this.f7642s = locationRequest;
    }

    @Override // com.google.android.gms.common.api.internal.a
    protected final /* bridge */ /* synthetic */ void q(Api.AnyClient anyClient) {
        ((v) anyClient).t0(new f(this.f7641r), this.f7642s, h.d(this));
    }
}
