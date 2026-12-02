package com.google.android.gms.location;

import android.location.Location;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Deprecated
/* loaded from: classes.dex */
public interface FusedLocationProviderApi {
    Location a(GoogleApiClient googleApiClient);

    PendingResult b(GoogleApiClient googleApiClient, LocationListener locationListener);

    PendingResult c(GoogleApiClient googleApiClient, LocationRequest locationRequest, LocationListener locationListener);
}
