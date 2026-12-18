package com.google.android.gms.internal.location;

import android.location.Location;
import android.os.IInterface;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationRequest;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface zzo extends IInterface {
    void I(zzdb zzdbVar, IStatusCallback iStatusCallback);

    void t(LastLocationRequest lastLocationRequest, zzq zzqVar);

    void x0(zzdb zzdbVar, LocationRequest locationRequest, IStatusCallback iStatusCallback);

    void y(zzdf zzdfVar);

    Location zzd();
}
