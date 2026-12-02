package com.google.android.gms.internal.location;

import android.location.Location;
import android.os.IInterface;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationRequest;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface zzo extends IInterface {
    void I(zzdb zzdbVar, IStatusCallback iStatusCallback);

    void t(LastLocationRequest lastLocationRequest, zzq zzqVar);

    void x0(zzdb zzdbVar, LocationRequest locationRequest, IStatusCallback iStatusCallback);

    void y(zzdf zzdfVar);

    Location zzd();
}
