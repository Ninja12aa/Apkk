package com.google.android.gms.maps.internal;

import android.os.IInterface;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.GoogleMapOptions;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface zzf extends IInterface {
    IMapViewDelegate a0(IObjectWrapper iObjectWrapper, GoogleMapOptions googleMapOptions);

    void h(IObjectWrapper iObjectWrapper, int i6);

    void x(IObjectWrapper iObjectWrapper, int i6);

    int zzd();

    ICameraUpdateFactoryDelegate zze();

    com.google.android.gms.internal.maps.zzi zzj();
}
