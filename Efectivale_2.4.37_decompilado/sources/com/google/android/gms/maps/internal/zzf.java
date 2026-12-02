package com.google.android.gms.maps.internal;

import android.os.IInterface;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.GoogleMapOptions;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface zzf extends IInterface {
    IMapViewDelegate a0(IObjectWrapper iObjectWrapper, GoogleMapOptions googleMapOptions);

    void h(IObjectWrapper iObjectWrapper, int i6);

    void x(IObjectWrapper iObjectWrapper, int i6);

    int zzd();

    ICameraUpdateFactoryDelegate zze();

    com.google.android.gms.internal.maps.zzi zzj();
}
