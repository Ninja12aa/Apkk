package com.agontuk.RNFusedLocation;

/* loaded from: classes.dex */
public interface LocationProvider {
    void getCurrentLocation(LocationOptions locationOptions);

    boolean onActivityResult(int requestCode, int resultCode);

    void removeLocationUpdates();

    void requestLocationUpdates(LocationOptions locationOptions);
}
