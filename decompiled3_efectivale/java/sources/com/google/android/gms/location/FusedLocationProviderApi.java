package com.google.android.gms.location;

import android.location.Location;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Deprecated
/* loaded from: classes.dex */
public interface FusedLocationProviderApi {
    Location a(GoogleApiClient googleApiClient);

    PendingResult b(GoogleApiClient googleApiClient, LocationListener locationListener);

    PendingResult c(GoogleApiClient googleApiClient, LocationRequest locationRequest, LocationListener locationListener);
}
